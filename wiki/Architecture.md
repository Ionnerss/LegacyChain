[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Architecture

<img width="4832" height="584" alt="image" src="https://github.com/user-attachments/assets/1e17ac64-a890-4837-86ac-f93335fd36b8" />

At a high level, the transaction lifecycle is:

```text
Wallet
  |
  | createTransaction(...)
  v
Signed NORMAL Transaction
  |
  | Blockchain.submitTransaction(...)
  v
Ordered Mempool
  |
  | Blockchain.minePendingTransactions(miner)
  v
Block + automatic REWARD transaction
  |
  v
Confirmed Blockchain
```

Persistence is deliberately separated from the live domain model:

```text
Blockchain
    |
    | BlockchainMapper.toSnapshot(...)
    v
BlockchainSnapshot
    |
    | BlockchainSnapshotJsonCodec.toJson(...)
    v
JSON String
    |
    | BlockchainFileStore.save(...)
    v
Filesystem

Filesystem
    |
    | BlockchainFileStore.load(...)
    v
BlockchainSnapshot
    |
    | BlockchainMapper.fromSnapshot(...)
    v
Validated Blockchain
```

The important design principle is that deserialization does **not** bypass ledger rules. Restored blocks are reconstructed, the confirmed chain is validated, and restored pending transactions are passed back through normal mempool submission rules.

<img width="3104" height="824" alt="image" src="https://github.com/user-attachments/assets/1ca70ece-b10d-4b69-92ea-7f8a9bd2e278" />

---

## Project Structure

The repository currently contains the Maven project inside the `LegacyChain/` directory:

```text
LegacyChain/
├── pom.xml
└── src/
    ├── main/java/legacychain/
    │   ├── core/
    │   │   ├── Block.java
    │   │   ├── Blockchain.java
    │   │   ├── Transaction.java
    │   │   └── TransactionType.java
    │   ├── crypto/
    │   │   ├── HashUtil.java
    │   │   └── SignatureUtil.java
    │   ├── merkle/
    │   │   └── MerkleUtil.java
    │   ├── persistence/
    │   │   ├── TransactionMapper.java
    │   │   ├── BlockMapper.java
    │   │   ├── BlockchainMapper.java
    │   │   ├── BlockchainSnapshotJsonCodec.java
    │   │   ├── BlockchainFileStore.java
    │   │   └── snapshot/
    │   │       ├── TransactionSnapshot.java
    │   │       ├── BlockSnapshot.java
    │   │       └── BlockchainSnapshot.java
    │   └── wallet/
    │       ├── AddressUtil.java
    │       └── Wallet.java
    └── test/java/legacychain/
        ├── core/
        ├── merkle/
        ├── persistence/
        └── wallet/
```

There is currently no production CLI or REST entry point. The project is primarily exercised through its domain APIs and JUnit tests.
