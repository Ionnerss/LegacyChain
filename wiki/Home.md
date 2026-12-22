> **Status: In progress** — LegacyChain is an educational, single-process Java proof-of-work blockchain built from scratch. It is not production cryptocurrency software.

This wiki is the technical reference for LegacyChain. For the repository and quick start, see the [README](https://github.com/Ionnerss/LegacyChain).

## Documentation

- [Getting Started](Getting-Started) — Setup, build, configuration and example lifecycles
- [Architecture](Architecture) — Component layout, transaction and persistence flows
- [Transactions and Wallets](Transactions-and-Wallets) — Transaction types, canonical signing data, identity and addresses
- [Ledger State](Ledger-State) — Confirmed balances, nonces and replay model
- [Mempool and Mining](Mempool-and-Mining) — Submission rules, dependencies and mining lifecycle
- [Blocks and Proof of Work](Blocks-and-Proof-of-Work) — Block headers, Genesis and difficulty
- [Merkle Trees and Proofs](Merkle-Trees-and-Proofs) — Merkle commitments and inclusion proofs
- [Blockchain Validation](Blockchain-Validation) — Historical replay and validation invariants
- [Persistence](Persistence) — Snapshot records, JSON mapping, file storage and validation
- [API Guide](API-Guide) — Important API semantics, compatibility rules and failure modes
- [Testing and Development](Testing-and-Development) — Regression coverage and development workflow
- [Roadmap and Limitations](Roadmap-and-Limitations) — Milestones, planned features and production disclaimer

## Project Goals

LegacyChain is primarily a learning and portfolio project. Its purpose is to make the mechanics of a blockchain explicit enough to reason about, test, and explain.

The current design emphasizes:

- deterministic hashing and transaction identity;
- Ed25519 public/private-key signatures;
- block hash chaining;
- proof-of-work mining;
- transaction replay protection through sender nonces;
- balance reconstruction from confirmed chain history;
- historical validation instead of trusting cached state;
- Merkle commitments and inclusion proofs;
- separation between transaction submission and mining;
- ordered pending-transaction validation;
- persistence through typed snapshots, JSON serialization, and file storage;
- defensive copying and immutable views at important boundaries;
- targeted JUnit regression tests for normal and adversarial cases.

LegacyChain is currently a **single-process, account/balance-replay blockchain**. It is not a UTXO implementation and does not yet implement distributed consensus, peer-to-peer networking, chain reorganization, or production-grade storage.

## Current Feature Set

### Implemented

- SHA-256 hashing
- Linked blocks through `previousHash`
- Genesis block creation and validation
- Configurable proof-of-work difficulty
- Block heights
- Multiple transactions per block
- Immutable/defensive transaction and block data exposure
- Ed25519 wallet keypairs
- Ed25519 transaction signing and verification
- `NORMAL` and `REWARD` transaction types
- Deterministic transaction IDs
- Reward-height binding for mining-reward transaction IDs
- Fixed mining reward
- Historical balance replay
- Overspending prevention
- Sender nonces and replay protection
- Historical nonce validation
- Ordered mempool / pending transactions
- Duplicate pending-transaction rejection
- Pending-balance and pending-nonce validation
- Pending dependency handling in insertion order
- Separate transaction submission and mining
- Mining of all currently pending transactions
- Reward-only mining when the mempool is empty
- Merkle roots
- Merkle trees
- Merkle inclusion proof generation and verification
- Persistence snapshots for transactions, blocks, and blockchain state
- JSON snapshot serialization with Jackson
- JSON file save/load
- Blockchain restoration with full validation
- Mempool restoration through normal submission validation
- Regression tests for malformed JSON, missing files, broken chain links, and invalid restored pending state

- Deterministic wallet-address derivation and `Wallet.getAddress()`

### In Progress

- Further wallet-address integration and validation, as needed

### Planned

- Wallet/private-key persistence
- Transaction and block lookup APIs
- CLI and/or REST interface
- Block explorer
- CI automation and expanded project documentation
- Finite block capacity
- Transaction fees
- Miner transaction-selection policy
- Fee/priority-based pending transaction ordering
- Dynamic difficulty
- Reward schedule / halving-style issuance rules
- Peer-to-peer networking
- Multiple nodes
- Chain synchronization
- Cumulative-work chain selection
- Reorganization logic
- Distributed consensus behavior

## Project Status

**LegacyChain is in active development.**

The local JSON persistence pipeline and basic wallet-address derivation are implemented. Wallet/private-key persistence and higher-level usability APIs remain planned. Address-based transaction routing is not implemented.
