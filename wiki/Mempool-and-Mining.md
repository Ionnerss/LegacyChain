[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Mempool and Mining

Pending transactions are stored in insertion order.

The current architecture is:

```text
create transaction
-> submit transaction
-> pending transaction list
-> mine pending transactions
-> confirmed block
```

### Submission validation

<img width="3512" height="832" alt="image" src="https://github.com/user-attachments/assets/bd77827c-285f-4d1e-b7d3-2143f0c6b49e" />

`Blockchain.submitTransaction(...)` rejects:

- `null` transactions;
- reward transactions;
- cryptographically invalid transactions;
- duplicate pending transaction IDs;
- old nonces;
- skipped nonces;
- pending overspending.

It starts from the sender's confirmed balance and confirmed next nonce, then replays the existing pending list in order to derive the sender's effective pending state.

If an earlier pending transaction sends funds **to** the new transaction's sender, those funds can become available to the later transaction.

If an earlier pending transaction spends funds **from** the same sender, the available pending balance decreases and the expected pending nonce advances.

This means ordering matters.

Example:

```text
confirmed: Alice = 50, Bob = 0

pending #1: Alice -> Bob 30
pending #2: Bob   -> Carol 20
```

The second transaction can be valid because Bob's incoming funds appear earlier in the pending order.

The reverse order would not be valid because Bob would try to spend before the incoming pending transfer exists.

### Mining

<img width="4472" height="224" alt="image" src="https://github.com/user-attachments/assets/102be183-8d4f-4282-b9e7-9b128b41b879" />

`minePendingTransactions(miner)` currently:

1. snapshots the current pending list;
2. validates the transactions again while building the block;
3. appends one automatic reward transaction;
4. mines the block;
5. appends it to the chain;
6. clears the mempool only after successful block creation.

All current pending transactions are mined together. Finite block capacity and miner transaction selection are future features.

### Empty mempool behavior

Mining with an empty mempool is allowed. It creates a reward-only block.

This behavior is useful for funding wallets during tests and models a miner producing an otherwise empty block.
