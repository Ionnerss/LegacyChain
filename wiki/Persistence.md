[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Persistence

Persistence is implemented as a layered conversion pipeline rather than serializing mutable domain objects directly.

<img width="2912" height="600" alt="image" src="https://github.com/user-attachments/assets/a6512158-1e7b-40d6-815f-f37871c72afd" />

### Snapshot records

Persistence uses three snapshot records:

- `TransactionSnapshot`
- `BlockSnapshot`
- `BlockchainSnapshot`

Snapshots contain persistence-friendly data such as Base64-encoded public keys/signatures and lists of nested snapshots.

`BlockSnapshot` and `BlockchainSnapshot` defensively copy their list components, so the snapshot graph is not externally mutable through those lists.

### Transaction mapping

`TransactionMapper` converts:

```text
Transaction <-> TransactionSnapshot
```

Public keys are serialized as Base64 strings containing their encoded X.509 key form.

On restore, Ed25519 `PublicKey` objects are rebuilt through `KeyFactory` and `X509EncodedKeySpec`.

Normal transactions are reconstructed and then validated cryptographically. Reward transactions are reconstructed through the reward restoration path and validated structurally.

### Block mapping

`BlockMapper` converts:

```text
Block <-> BlockSnapshot
```

A restored block receives:

- restored transactions;
- persisted previous hash;
- persisted timestamp;
- persisted nonce;
- persisted height.

The live block object recomputes its Merkle root from transaction IDs and recalculates its hash from the restored header state.

The JSON snapshot therefore does not need to trust a persisted block hash or Merkle root as authoritative values.

### Blockchain mapping

`BlockchainMapper` converts:

```text
Blockchain <-> BlockchainSnapshot
```

The snapshot contains:

- difficulty;
- full confirmed chain;
- ordered pending transactions.

During restoration:

1. every snapshot block is converted back to a live block;
2. pending transaction snapshots are converted back to live transactions;
3. `Blockchain.restoreBlockchain(...)` validates the confirmed chain;
4. each pending transaction is re-submitted through `submitTransaction(...)`.

This final step is important: an invalid persisted mempool cannot bypass nonce, balance, duplicate, or transaction-validity rules simply because it came from disk.

### JSON codec

`BlockchainSnapshotJsonCodec` uses Jackson 3 to convert:

```text
BlockchainSnapshot <-> JSON String
```

Malformed or structurally incompatible JSON is translated to `IllegalArgumentException` at the codec boundary while preserving the underlying Jackson exception as the cause.

### File storage

`BlockchainFileStore` provides:

```text
save(BlockchainSnapshot, Path)
load(Path)
```

`save(...)` converts the snapshot to JSON and writes it with `Files.writeString(...)`.

`load(...)` reads the file with `Files.readString(...)` and parses the result through the JSON codec.

Filesystem errors remain `IOException` failures, while invalid JSON/data is treated as invalid input.

### Persistence validation coverage

The persistence tests cover:

- snapshot mapping;
- transaction round trips;
- block round trips;
- blockchain round trips;
- JSON round trips;
- writing JSON to disk;
- save/load preservation;
- loading a blockchain and continuing to mine;
- missing files;
- malformed JSON;
- valid JSON containing a broken chain link;
- valid JSON containing an invalid pending transaction.
