# LegacyChain

> **Status: In progress** — An educational Java proof-of-work blockchain built from scratch.

LegacyChain explores blockchain internals through a test-driven, single-process ledger. It uses an account/balance-replay model rather than UTXOs and prioritizes explicit validation and understandable core mechanics.

## Features

- SHA-256 block hashing, configurable proof of work and mining rewards
- Ed25519 wallets, deterministic wallet addresses and signed transactions
- Deterministic transaction IDs, balance replay and nonce-based replay protection
- Ordered mempool, transaction submission and mining
- Merkle roots, inclusion proofs and historical chain validation
- JSON file persistence with validated blockchain and mempool restoration

## Technologies

Java 25 · Maven · JUnit Jupiter · Jackson

## Quick start

Requires JDK 25, Maven and Git.

```bash
git clone https://github.com/Ionnerss/LegacyChain.git
cd LegacyChain/LegacyChain
mvn test
```

The project is currently exercised through its Java APIs and JUnit tests; there is no CLI or REST entry point yet.

## Documentation

See the [LegacyChain Wiki](https://github.com/Ionnerss/LegacyChain/wiki) for architecture, transaction and mining rules, persistence, API examples, testing and the roadmap.

**Next:** wallet/private-key persistence, querying APIs and higher-level interfaces.

LegacyChain is an educational implementation, not a production blockchain or a system for securing real assets.
