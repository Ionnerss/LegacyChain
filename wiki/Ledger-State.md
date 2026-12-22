[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Core Ledger Model

LegacyChain uses a **balance-replay model**, not Bitcoin-style UTXOs.

There is no authoritative mutable balance table stored as blockchain state. Instead, `Blockchain.getBalance(PublicKey)` scans confirmed blocks and reconstructs the requested balance by replaying transactions:

- a `REWARD` transaction credits its recipient;
- a `NORMAL` transaction debits its sender;
- a `NORMAL` transaction credits its recipient.

This approach is intentionally simple and makes the ledger state derivable from history.

Confirmed sender nonces follow the same philosophy. `getNextNonce(PublicKey)` scans confirmed `NORMAL` transactions and counts the sender's committed transactions.

This matters because confirmed state and pending state are deliberately different concepts.

---

## Balances and Nonces

### Confirmed balance

`Blockchain.getBalance(...)` reflects only confirmed blocks.

Pending transactions do not directly change the result of `getBalance(...)`.

### Confirmed next nonce

`Blockchain.getNextNonce(...)` also reflects only confirmed transactions.

This is intentional.

For example, if a sender has confirmed nonce history ending at `0`, then:

```text
getNextNonce(sender) == 1
```

Even if that sender already has a pending transaction with nonce `1`, `getNextNonce(sender)` remains `1` until the transaction is mined.

Pending nonce adjustment happens inside mempool validation instead of changing the meaning of `getNextNonce(...)`.
