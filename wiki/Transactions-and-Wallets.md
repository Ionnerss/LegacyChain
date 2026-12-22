[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Transactions

LegacyChain supports two transaction types:

```text
NORMAL
REWARD
```

### NORMAL transactions

A normal transaction contains:

- sender `PublicKey`;
- recipient `PublicKey`;
- positive amount;
- Ed25519 signature;
- non-negative sender nonce;
- deterministic transaction ID;
- type `NORMAL`;
- reward height sentinel of `-1` internally.

A wallet signs canonical transaction data containing:

```text
NORMAL
| Base64(sender public key)
| Base64(recipient public key)
| amount
| nonce
```

The transaction ID is then derived from the signing data plus the Base64-encoded signature.

Consequences:

- changing the sender changes the ID;
- changing the recipient changes the ID;
- changing the amount changes the ID;
- changing the nonce changes the ID;
- changing the signature changes the ID;
- identical signed transaction data deterministically reproduces the same ID.

`Transaction.isValid()` recomputes the stored transaction ID and then verifies the Ed25519 signature for `NORMAL` transactions.

### REWARD transactions

Reward transactions are structurally different:

- sender is `null`;
- signature is `null`;
- nonce is not applicable;
- recipient is the miner;
- amount is the fixed block reward;
- `rewardHeight` identifies the block receiving the reward;
- type is `REWARD`.

The reward transaction ID includes the recipient, reward amount, and reward height. The height prevents identical rewards to the same miner at different blocks from collapsing to the same transaction ID.

Reward transactions are created by the mining path. Although restoration support exists through `Transaction.restoreReward(...)`, normal mempool submission explicitly rejects reward transactions.

---

## Wallets and Signatures

Each `Wallet` currently creates a fresh Ed25519 keypair at construction time.

```text
new Wallet()
    -> new private key
    -> new public key
    -> new identity
```

The wallet exposes its public key but keeps the private key internal.

`Wallet.createTransaction(...)`:

1. validates the recipient and amount;
2. builds the canonical signing data;
3. signs it using the wallet's private Ed25519 key;
4. creates a `NORMAL` transaction containing the signature and caller-supplied nonce.

`SignatureUtil.verify(...)` performs the corresponding Ed25519 verification.

### Wallet addresses

`Wallet.getAddress()` returns a deterministic address derived by `AddressUtil.deriveAddress(PublicKey)`. The format is the prefix `LC` followed by the 64-character hexadecimal SHA-256 digest of the public key's encoded bytes (66 characters total). The utility rejects a null key and a null or empty encoding.

Transactions still use public keys, not address strings, and Ed25519 signature verification remains unchanged. Address-based transaction routing and broader address integration are not established by this feature.

### Important current limitation

Blockchain persistence does **not** persist wallet private keys.

A loaded blockchain still contains the historical public keys embedded in transactions, but creating a new `Wallet()` after restart creates a completely new identity. A user cannot recover the ability to spend as an old wallet without the original private key.

Dedicated wallet/key persistence is therefore a separate planned feature.
