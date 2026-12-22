[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Roadmap

### Completed milestones

- [x] Maven/JUnit project foundation
- [x] SHA-256 hashing
- [x] Block hash chaining
- [x] Genesis block
- [x] Proof of work / difficulty
- [x] Multiple transactions per block
- [x] Defensive/immutable data exposure
- [x] Ed25519 wallets
- [x] Digital signatures
- [x] NORMAL / REWARD transaction model
- [x] Mining rewards
- [x] Balance replay
- [x] Overspending prevention
- [x] Historical state replay
- [x] Transaction nonces / replay protection
- [x] Block heights
- [x] Deterministic transaction IDs
- [x] Reward-height binding
- [x] Merkle tree and Merkle root
- [x] Merkle inclusion proofs
- [x] Ordered mempool
- [x] Pending nonce/balance validation
- [x] Submission/mining separation
- [x] Pending transaction mining
- [x] Transaction/block/blockchain snapshot mapping
- [x] JSON snapshot serialization
- [x] Filesystem save/load
- [x] Validated blockchain restoration
- [x] Persistence corruption/error regression tests

### Active milestone

- [x] Deterministic wallet-address derivation and stable textual representation
- [x] Reject null keys and null/empty key encodings
- [x] Expose derived addresses through `Wallet.getAddress()`
- [ ] Further address integration and validation, as needed (transactions still use public keys)

### Near-term planned work

- [ ] Wallet/private-key persistence
- [ ] Transaction lookup by ID
- [ ] Block lookup by index/hash/identifier
- [ ] CLI and/or REST interface
- [ ] Block explorer
- [ ] GitHub Actions CI
- [ ] Expanded architecture/user documentation

### Deferred realism improvements

- [ ] Finite block capacity
- [ ] Transaction fees
- [ ] Miner transaction-selection policy
- [ ] Priority/fee-based mempool structure
- [ ] Dynamic difficulty adjustment
- [ ] Reward reduction / issuance schedule

### Long-term / stretch work

- [ ] P2P networking
- [ ] Multiple nodes
- [ ] Chain synchronization
- [ ] Cumulative-work chain selection
- [ ] Reorganization logic
- [ ] Distributed consensus behavior

---

## Current Limitations

LegacyChain is intentionally not production-ready.

Current limitations include:

- single Java process only;
- no peer-to-peer network;
- no node discovery;
- no distributed consensus;
- no cumulative-work competing-chain selection;
- no chain reorganization support;
- no UTXO model;
- no transaction fees;
- no finite block size/capacity;
- no miner selection policy beyond current list order;
- fixed mining reward;
- fixed per-chain difficulty with no adjustment algorithm;
- no wallet/private-key persistence;
- wallet addresses can be derived, but transactions still require public keys;
- no CLI or REST interface;
- no transaction/block explorer;
- no schema-versioned persistence format;
- no atomic/transactional file persistence;
- no database-backed storage;
- no concurrency/thread-safety guarantees;
- no production key-management protections;
- no adversarial network/security model.

These limitations are deliberate boundaries of the current learning phase, not claims that the system is secure for real assets.

---

## Security and Production Disclaimer

LegacyChain is an educational implementation.

It should **not** be treated as a secure cryptocurrency, production blockchain, wallet, custody system, or financial network.

Among other things, production blockchain software would require substantially more work around:

- consensus and network adversaries;
- durable/transactional storage;
- private-key encryption and secure key management;
- protocol versioning;
- canonical serialization specifications;
- denial-of-service resistance;
- concurrency;
- network-level validation;
- chain selection and reorganization;
- economic rules;
- fee markets;
- resource limits;
- auditing and formal security review.

LegacyChain deliberately exposes and tests the underlying mechanics first so these later concerns can be introduced from a well-understood base.
