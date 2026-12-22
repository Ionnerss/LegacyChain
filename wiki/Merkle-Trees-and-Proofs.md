[Home](Home) · [Repository](https://github.com/Ionnerss/LegacyChain)

## Merkle Trees and Proofs

Blocks commit to their ordered transaction IDs through a Merkle root.

Current conventions are:

### Empty transaction list

```text
Merkle root = SHA256("")
```

### One transaction

```text
Merkle root = transaction ID
```

The leaf is not hashed again.

### Two child nodes

```text
parent = SHA256(leftHash + rightHash)
```

### Odd node count

The final node is duplicated before computing its parent.

<img width="2000" height="992" alt="image" src="https://github.com/user-attachments/assets/1fc6f3f6-f3d0-4e35-9b5f-ead978968373" />


LegacyChain also implements Merkle inclusion proof generation and verification using sibling hashes plus left/right position metadata.

At the current API boundary, `calculateMerkleRoot(...)` is public, while proof generation/verification helpers remain package-level implementation APIs used by the Merkle package/tests.
