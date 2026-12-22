[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Development and Testing Philosophy

LegacyChain has been developed incrementally with regression tests around each feature.

The usual workflow is:

```text
identify behavior
-> write targeted JUnit test
-> implement/refactor
-> run mvn test
-> inspect failure
-> correct one issue at a time
-> keep regression test
```

Test coverage currently spans:

- blockchain construction and Genesis behavior;
- proof of work;
- linked hashes;
- block heights;
- transaction validity;
- deterministic transaction IDs;
- defensive signature handling;
- balances;
- overspending;
- nonce sequencing;
- reward correctness;
- Merkle roots;
- Merkle proofs;
- mempool admission;
- pending dependencies;
- mining lifecycle;
- mapper round trips;
- persistence round trips;
- restored-chain continuation;
- invalid persisted state;
- deterministic wallet addresses, address format, and invalid public-key encodings.

The intent is not only to prove successful cases, but to preserve invariants against regressions as the architecture evolves.
