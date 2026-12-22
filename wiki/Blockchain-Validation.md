[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Blockchain Validation

`Blockchain.isValid()` does substantially more than verify that hashes point to each other.

The chain is replayed from Genesis forward.

<img width="3200" height="656" alt="image" src="https://github.com/user-attachments/assets/6fd8a399-ea29-477b-9bfd-d4b85fb61e49" />

### Genesis validation

Validation checks that Genesis:

- has a reproducible stored hash;
- satisfies proof of work;
- contains no transactions;
- points to previous hash `"0"`;
- has height `0`;
- has the expected empty Merkle root.

### Every later block

Validation checks:

- stored block hash equals recalculated block hash;
- `previousHash` equals the actual prior block hash;
- proof-of-work target is satisfied;
- stored block height matches its chain index;
- stored Merkle root matches the block transaction IDs.

### Transaction replay

Validation then replays transaction state historically.

For `NORMAL` transactions it checks:

- transaction validity;
- expected sender nonce;
- sufficient historical sender balance;
- debit/credit state transition.

For `REWARD` transactions it checks:

- the reward is the last transaction in the block;
- reward amount matches the configured fixed reward;
- reward transaction itself is valid;
- reward height matches block height;
- exactly one reward exists in each non-Genesis block.

This replay model is important for persistence: a loaded chain must pass the same historical rules as a chain produced in memory.
