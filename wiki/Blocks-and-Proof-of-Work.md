[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Blocks and Proof of Work

A block contains:

- stored hash;
- previous block hash;
- immutable transaction list;
- timestamp;
- nonce;
- height;
- Merkle root.

The block hash is calculated from the current block-header-style state:

```text
previousHash + timestamp + height + merkleRoot + nonce
```

and then SHA-256 hashed.

Transactions are committed indirectly through the Merkle root.

### Proof of work

Mining requires the hexadecimal block hash to begin with a number of zero characters equal to the configured difficulty:

```text
difficulty = 2
hash must start with "00"
```

Mining increments the block nonce until the target is reached.

Because each hexadecimal character has 16 possible values, increasing difficulty by one represents roughly another factor of 16 in expected search work.

Difficulty is validated in the range `1..64`.

### Genesis block

Constructing a new `Blockchain` immediately creates and mines Genesis.

Genesis conventions are:

- chain index `0`;
- height `0`;
- previous hash `"0"`;
- empty transaction list;
- empty-list Merkle root;
- valid proof of work for the configured difficulty.

A newly constructed blockchain is therefore not empty.
