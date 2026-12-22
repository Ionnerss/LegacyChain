[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## API Guide and Important Traps

This section documents behaviors that are easy to misunderstand when using the current APIs.

### 1. `new Blockchain(difficulty)` already creates Genesis

Do not assume a new chain has size `0`.

Immediately after construction:

```text
size() == 1
```

because Genesis is created and mined in the constructor.

### 2. High difficulty becomes expensive very quickly

Difficulty counts leading hexadecimal zeroes, not binary zero bits.

Each additional difficulty level is approximately 16x more expected proof-of-work effort. Test code generally uses a small difficulty such as `2` for this reason.

### 3. `getBalance(...)` is confirmed-only

Pending transactions do not alter `getBalance(...)`.

If you need to reason about whether a new pending transaction is admissible, `submitTransaction(...)` handles the effective pending balance internally.

### 4. `getNextNonce(...)` is confirmed-only

This is one of the most important API semantics in the project.

`getNextNonce(sender)` intentionally ignores the mempool.

Pending nonce advancement is calculated during `submitTransaction(...)` by replaying earlier pending transactions from that sender.

Do not manually redefine `getNextNonce(...)` as "confirmed + pending" unless the surrounding design is intentionally changed.

### 5. Creating a transaction does not submit it

`Wallet.createTransaction(...)` only creates and signs the transaction.

The caller must separately call:

```text
Blockchain.submitTransaction(transaction)
```

Submission also does not mine it.

Mining is a separate operation:

```text
Blockchain.minePendingTransactions(minerPublicKey)
```

### 6. Pending order is semantically meaningful

The mempool is currently an ordered list.

A later pending transaction may spend funds received by an earlier pending transaction, but it cannot spend an incoming transfer that has not yet appeared in the pending order.

Changing the data structure or ordering policy can therefore change validity semantics and must be done carefully.

### 7. `minePendingTransactions(...)` currently mines everything

There is no block-capacity limit or fee-based selection yet.

The method snapshots all current pending transactions, mines them into one block, then clears the mempool after success.

When finite block capacity is added, this behavior will need to change from "clear everything" to selective removal of the transactions actually included.

### 8. Empty mempool mining is valid

Calling `minePendingTransactions(...)` with no pending transactions still creates a block containing the automatic miner reward.

### 9. Do not manually add reward transactions to a block candidate

The internal block-building path rejects supplied reward transactions and appends exactly one reward automatically.

This prevents callers from inserting arbitrary mining rewards through the normal transaction list.

### 10. `addBlock(...)` is an internal/package-level API

The intended external workflow is:

```text
Wallet -> create -> submit -> mempool -> mine -> block
```

Direct block addition is not the normal public workflow.

### 11. `new Wallet()` always means a new identity

The constructor generates a fresh Ed25519 keypair.

Creating another `Wallet` does not restore an existing wallet, even if a blockchain containing the old public key was loaded from disk.

Wallet persistence is a separate future feature.

### 12. Blockchain persistence is not wallet persistence

Saving the blockchain preserves public ledger history and pending transactions.

It does not preserve private signing keys.

This distinction is critical: loading the chain does not automatically restore the ability to authorize new transactions from old wallet identities.

### 13. `TransactionSnapshot` currently contains `transactonNonce`

The current record component is named:

```text
transactonNonce
```

rather than `transactionNonce`.

Because Jackson derives JSON field names from record components, this spelling is part of the current persisted JSON schema. Renaming it later is not just a cosmetic Java refactor; existing JSON files would need compatibility handling or migration.

### 14. Hash/signature canonical formats are effectively protocol rules

Transaction IDs and signatures depend on exact canonical strings. Block hashes depend on exact field ordering and concatenation.

Changing any of the following can invalidate previously created data:

- field order;
- delimiters;
- public-key encoding;
- transaction type text;
- amount/nonce representation;
- block header field ordering;
- Merkle conventions.

Treat these formats as consensus-like compatibility rules even though LegacyChain is currently single-process.

### 15. Merkle conventions are project-specific and must stay consistent

Current rules include:

- empty root = `SHA256("")`;
- one leaf = transaction ID directly;
- parent = `SHA256(left + right)`;
- odd count = duplicate final node.

Changing one side of this convention without changing validation/proof code will invalidate blocks or proofs.

### 16. Returned collections are intentionally protected

Examples include:

- block transaction lists;
- pending transaction getter results;
- snapshot lists;
- Merkle proof lists.

Code should not assume these collections can be modified in place. Make a mutable copy when a test or transformation needs to replace elements.

### 17. `Transaction.getSignature()` returns a defensive copy

Mutating the returned byte array does not mutate the transaction's stored signature.

This prevents callers from changing transaction identity after construction through the getter.

### 18. Snapshot loading and blockchain restoration are different validation layers

A JSON file can be syntactically valid and still represent an invalid blockchain.

For example:

```text
valid JSON
-> valid BlockchainSnapshot
-> broken block previousHash
-> BlockchainMapper.fromSnapshot(...)
-> rejected by blockchain validation
```

Likewise, a valid confirmed chain can still contain an invalid persisted mempool transaction, which is rejected when restoration replays it through `submitTransaction(...)`.

### 19. File save currently overwrites the target file

The file store writes the complete current JSON snapshot to the caller-provided path.

There is currently no:

- append log;
- atomic temp-file swap;
- backup rotation;
- file locking;
- schema version header;
- automatic directory creation.

These are possible future persistence improvements.

### 20. Missing file and invalid file are different failures

A missing/unreadable file is an I/O problem and surfaces as `IOException`.

Malformed or incompatible JSON is an invalid-data problem and surfaces as `IllegalArgumentException` from the codec boundary.
