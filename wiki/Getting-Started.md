[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Building and Testing

### Requirements

- JDK 25
- Maven
- Git

### Clone

```bash
git clone https://github.com/Ionnerss/LegacyChain.git
cd LegacyChain/LegacyChain
```

The second `LegacyChain` is the current Maven project directory containing `pom.xml`.

### Compile

```bash
mvn compile
```

### Run the full test suite

```bash
mvn test
```

### Typical development configuration

Use a low proof-of-work difficulty for tests and local experimentation. Difficulty `2` is common in the current tests because it exercises the mining logic without making the test suite unnecessarily expensive.

---

## Configuration

LegacyChain currently has deliberately small configuration surface area.

### Java / build configuration

The Maven project currently targets:

- **Java 25**
- **Maven Compiler Plugin 3.14.0**
- **Maven Surefire Plugin 3.5.4**
- **JUnit Jupiter 5.14.2** for tests
- **Jackson Databind 3.2.3** for JSON persistence

Jackson 3 uses the `tools.jackson.*` package/group naming used in the current source.

### Runtime blockchain configuration

#### Difficulty

Difficulty is supplied when constructing a blockchain:

```text
Blockchain(difficulty)
```

Allowed range:

```text
1..64
```

#### Mining reward

The current block reward is fixed internally at:

```text
50
```

It is not externally configurable yet.

#### Persistence path

There is no global persistence-directory configuration. Callers pass a `Path` directly to `BlockchainFileStore.save(...)` and `load(...)`.

### Not configurable yet

The following do not currently have configuration because the associated features are not implemented yet:

- block capacity;
- transaction fees;
- fee-selection policy;
- reward schedule;
- dynamic difficulty adjustment;
- network port / peer configuration;
- node identity;
- chain data directory;
- wallet/key-store path;
- API server settings.

These may become explicit configuration surfaces as the project grows.

---

## Example Lifecycle

A typical conceptual flow is:

```java
Blockchain chain = new Blockchain(2);

Wallet alice = new Wallet();
Wallet bob = new Wallet();
Wallet miner = new Wallet();

// Reward-only block funds Alice.
chain.minePendingTransactions(alice.getPublicKey());

int nonce = chain.getNextNonce(alice.getPublicKey());
Transaction tx = alice.createTransaction(bob.getPublicKey(), 10, nonce);

chain.submitTransaction(tx);
chain.minePendingTransactions(miner.getPublicKey());
```

After mining:

- Alice's confirmed balance is reduced by the transfer;
- Bob's confirmed balance is increased;
- the miner receives the block reward;
- Alice's confirmed next nonce advances;
- the pending list is cleared;
- the new block commits to its transaction list through its Merkle root;
- `isValid()` can replay and validate the resulting chain.

A persistence lifecycle is:

```java
BlockchainMapper mapper = new BlockchainMapper();
BlockchainSnapshot snapshot = mapper.toSnapshot(chain);

BlockchainFileStore.save(snapshot, path);

BlockchainSnapshot loadedSnapshot = BlockchainFileStore.load(path);
Blockchain loadedChain = mapper.fromSnapshot(loadedSnapshot);
```

The restored chain can continue accepting and mining transactions if the persisted state is valid.
