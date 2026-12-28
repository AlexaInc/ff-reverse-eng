package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class RopeByteString extends com.google.protobuf.ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, com.google.protobuf.Reader.READ_DONE};
    private static final long serialVersionUID = 1;
    private final com.google.protobuf.ByteString left;
    private final int leftLength;
    private final com.google.protobuf.ByteString right;
    private final int totalLength;
    private final int treeDepth;

    private static class Balancer {
        private final java.util.ArrayDeque<com.google.protobuf.ByteString> prefixesStack;

        private Balancer() {
            this.prefixesStack = new java.util.ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.protobuf.ByteString balance(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteString byteString2) {
            doBalance(byteString);
            doBalance(byteString2);
            com.google.protobuf.ByteString pop = this.prefixesStack.pop();
            while (!this.prefixesStack.isEmpty()) {
                pop = new com.google.protobuf.RopeByteString(this.prefixesStack.pop(), pop);
            }
            return pop;
        }

        private void doBalance(com.google.protobuf.ByteString byteString) {
            if (byteString.isBalanced()) {
                insert(byteString);
                return;
            }
            if (byteString instanceof com.google.protobuf.RopeByteString) {
                com.google.protobuf.RopeByteString ropeByteString = (com.google.protobuf.RopeByteString) byteString;
                doBalance(ropeByteString.left);
                doBalance(ropeByteString.right);
            } else {
                throw new java.lang.IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
        }

        private int getDepthBinForLength(int i9) {
            int binarySearch = java.util.Arrays.binarySearch(com.google.protobuf.RopeByteString.minLengthByDepth, i9);
            return binarySearch < 0 ? (-(binarySearch + 1)) - 1 : binarySearch;
        }

        private void insert(com.google.protobuf.ByteString byteString) {
            int depthBinForLength = getDepthBinForLength(byteString.size());
            int minLength = com.google.protobuf.RopeByteString.minLength(depthBinForLength + 1);
            if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= minLength) {
                this.prefixesStack.push(byteString);
                return;
            }
            int minLength2 = com.google.protobuf.RopeByteString.minLength(depthBinForLength);
            com.google.protobuf.ByteString pop = this.prefixesStack.pop();
            while (true) {
                if (this.prefixesStack.isEmpty() || this.prefixesStack.peek().size() >= minLength2) {
                    break;
                } else {
                    pop = new com.google.protobuf.RopeByteString(this.prefixesStack.pop(), pop);
                }
            }
            com.google.protobuf.RopeByteString ropeByteString = new com.google.protobuf.RopeByteString(pop, byteString);
            while (!this.prefixesStack.isEmpty()) {
                if (this.prefixesStack.peek().size() >= com.google.protobuf.RopeByteString.minLength(getDepthBinForLength(ropeByteString.size()) + 1)) {
                    break;
                } else {
                    ropeByteString = new com.google.protobuf.RopeByteString(this.prefixesStack.pop(), ropeByteString);
                }
            }
            this.prefixesStack.push(ropeByteString);
        }
    }

    private static final class PieceIterator implements java.util.Iterator<com.google.protobuf.ByteString.LeafByteString> {
        private final java.util.ArrayDeque<com.google.protobuf.RopeByteString> breadCrumbs;
        private com.google.protobuf.ByteString.LeafByteString next;

        private com.google.protobuf.ByteString.LeafByteString getLeafByLeft(com.google.protobuf.ByteString byteString) {
            while (byteString instanceof com.google.protobuf.RopeByteString) {
                com.google.protobuf.RopeByteString ropeByteString = (com.google.protobuf.RopeByteString) byteString;
                this.breadCrumbs.push(ropeByteString);
                byteString = ropeByteString.left;
            }
            return (com.google.protobuf.ByteString.LeafByteString) byteString;
        }

        private com.google.protobuf.ByteString.LeafByteString getNextNonEmptyLeaf() {
            com.google.protobuf.ByteString.LeafByteString leafByLeft;
            do {
                java.util.ArrayDeque<com.google.protobuf.RopeByteString> arrayDeque = this.breadCrumbs;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByLeft = getLeafByLeft(this.breadCrumbs.pop().right);
            } while (leafByLeft.isEmpty());
            return leafByLeft;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }

        private PieceIterator(com.google.protobuf.ByteString byteString) {
            if (!(byteString instanceof com.google.protobuf.RopeByteString)) {
                this.breadCrumbs = null;
                this.next = (com.google.protobuf.ByteString.LeafByteString) byteString;
                return;
            }
            com.google.protobuf.RopeByteString ropeByteString = (com.google.protobuf.RopeByteString) byteString;
            java.util.ArrayDeque<com.google.protobuf.RopeByteString> arrayDeque = new java.util.ArrayDeque<>(ropeByteString.getTreeDepth());
            this.breadCrumbs = arrayDeque;
            arrayDeque.push(ropeByteString);
            this.next = getLeafByLeft(ropeByteString.left);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public com.google.protobuf.ByteString.LeafByteString next() {
            com.google.protobuf.ByteString.LeafByteString leafByteString = this.next;
            if (leafByteString == null) {
                throw new java.util.NoSuchElementException();
            }
            this.next = getNextNonEmptyLeaf();
            return leafByteString;
        }
    }

    static com.google.protobuf.ByteString concatenate(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString.size() + byteString2.size();
        if (size < 128) {
            return concatenateBytes(byteString, byteString2);
        }
        if (byteString instanceof com.google.protobuf.RopeByteString) {
            com.google.protobuf.RopeByteString ropeByteString = (com.google.protobuf.RopeByteString) byteString;
            if (ropeByteString.right.size() + byteString2.size() < 128) {
                return new com.google.protobuf.RopeByteString(ropeByteString.left, concatenateBytes(ropeByteString.right, byteString2));
            }
            if (ropeByteString.left.getTreeDepth() > ropeByteString.right.getTreeDepth() && ropeByteString.getTreeDepth() > byteString2.getTreeDepth()) {
                return new com.google.protobuf.RopeByteString(ropeByteString.left, new com.google.protobuf.RopeByteString(ropeByteString.right, byteString2));
            }
        }
        return size >= minLength(java.lang.Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1) ? new com.google.protobuf.RopeByteString(byteString, byteString2) : new com.google.protobuf.RopeByteString.Balancer().balance(byteString, byteString2);
    }

    private static com.google.protobuf.ByteString concatenateBytes(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteString byteString2) {
        int size = byteString.size();
        int size2 = byteString2.size();
        byte[] bArr = new byte[size + size2];
        byteString.copyTo(bArr, 0, 0, size);
        byteString2.copyTo(bArr, 0, size, size2);
        return com.google.protobuf.ByteString.wrap(bArr);
    }

    private boolean equalsFragments(com.google.protobuf.ByteString byteString) {
        com.google.protobuf.RopeByteString.PieceIterator pieceIterator = new com.google.protobuf.RopeByteString.PieceIterator(this);
        com.google.protobuf.ByteString.LeafByteString next = pieceIterator.next();
        com.google.protobuf.RopeByteString.PieceIterator pieceIterator2 = new com.google.protobuf.RopeByteString.PieceIterator(byteString);
        com.google.protobuf.ByteString.LeafByteString next2 = pieceIterator2.next();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int size = next.size() - i9;
            int size2 = next2.size() - i10;
            int min = java.lang.Math.min(size, size2);
            if (!(i9 == 0 ? next.equalsRange(next2, i10, min) : next2.equalsRange(next, i9, min))) {
                return false;
            }
            i11 += min;
            int i12 = this.totalLength;
            if (i11 >= i12) {
                if (i11 == i12) {
                    return true;
                }
                throw new java.lang.IllegalStateException();
            }
            if (min == size) {
                i9 = 0;
                next = pieceIterator.next();
            } else {
                i9 += min;
                next = next;
            }
            if (min == size2) {
                next2 = pieceIterator2.next();
                i10 = 0;
            } else {
                i10 += min;
            }
        }
    }

    static int minLength(int i9) {
        int[] iArr = minLengthByDepth;
        return i9 >= iArr.length ? com.google.protobuf.Reader.READ_DONE : iArr[i9];
    }

    static com.google.protobuf.RopeByteString newInstanceForTest(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteString byteString2) {
        return new com.google.protobuf.RopeByteString(byteString, byteString2);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
        throw new java.io.InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.google.protobuf.ByteString
    public java.nio.ByteBuffer asReadOnlyByteBuffer() {
        return java.nio.ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.google.protobuf.RopeByteString.PieceIterator pieceIterator = new com.google.protobuf.RopeByteString.PieceIterator(this);
        while (pieceIterator.hasNext()) {
            arrayList.add(pieceIterator.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i9) {
        com.google.protobuf.ByteString.checkIndex(i9, this.totalLength);
        return internalByteAt(i9);
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(java.nio.ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] bArr, int i9, int i10, int i11) {
        int i12 = i9 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            this.left.copyToInternal(bArr, i9, i10, i11);
        } else {
            if (i9 >= i13) {
                this.right.copyToInternal(bArr, i9 - i13, i10, i11);
                return;
            }
            int i14 = i13 - i9;
            this.left.copyToInternal(bArr, i9, i10, i14);
            this.right.copyToInternal(bArr, 0, i10 + i14, i11 - i14);
        }
    }

    @Override // com.google.protobuf.ByteString
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.protobuf.ByteString)) {
            return false;
        }
        com.google.protobuf.ByteString byteString = (com.google.protobuf.ByteString) obj;
        if (this.totalLength != byteString.size()) {
            return false;
        }
        if (this.totalLength == 0) {
            return true;
        }
        int peekCachedHashCode = peekCachedHashCode();
        int peekCachedHashCode2 = byteString.peekCachedHashCode();
        if (peekCachedHashCode == 0 || peekCachedHashCode2 == 0 || peekCachedHashCode == peekCachedHashCode2) {
            return equalsFragments(byteString);
        }
        return false;
    }

    @Override // com.google.protobuf.ByteString
    protected int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.google.protobuf.ByteString
    byte internalByteAt(int i9) {
        int i10 = this.leftLength;
        return i9 < i10 ? this.left.internalByteAt(i9) : this.right.internalByteAt(i9 - i10);
    }

    @Override // com.google.protobuf.ByteString
    protected boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        int partialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        com.google.protobuf.ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(partialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.google.protobuf.ByteString
    public com.google.protobuf.CodedInputStream newCodedInput() {
        return com.google.protobuf.CodedInputStream.newInstance((java.lang.Iterable<java.nio.ByteBuffer>) asReadOnlyByteBufferList(), true);
    }

    @Override // com.google.protobuf.ByteString
    public java.io.InputStream newInput() {
        return new com.google.protobuf.RopeByteString.RopeInputStream();
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int i9, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            return this.left.partialHash(i9, i10, i11);
        }
        if (i10 >= i13) {
            return this.right.partialHash(i9, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return this.right.partialHash(this.left.partialHash(i9, i10, i14), 0, i11 - i14);
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int i9, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.leftLength;
        if (i12 <= i13) {
            return this.left.partialIsValidUtf8(i9, i10, i11);
        }
        if (i10 >= i13) {
            return this.right.partialIsValidUtf8(i9, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i9, i10, i14), 0, i11 - i14);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.google.protobuf.ByteString
    public com.google.protobuf.ByteString substring(int i9, int i10) {
        int checkRange = com.google.protobuf.ByteString.checkRange(i9, i10, this.totalLength);
        if (checkRange == 0) {
            return com.google.protobuf.ByteString.EMPTY;
        }
        if (checkRange == this.totalLength) {
            return this;
        }
        int i11 = this.leftLength;
        return i10 <= i11 ? this.left.substring(i9, i10) : i9 >= i11 ? this.right.substring(i9 - i11, i10 - i11) : new com.google.protobuf.RopeByteString(this.left.substring(i9), this.right.substring(0, i10 - this.leftLength));
    }

    @Override // com.google.protobuf.ByteString
    protected java.lang.String toStringInternal(java.nio.charset.Charset charset) {
        return new java.lang.String(toByteArray(), charset);
    }

    java.lang.Object writeReplace() {
        return com.google.protobuf.ByteString.wrap(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(java.io.OutputStream outputStream, int i9, int i10) throws java.io.IOException {
        int i11 = i9 + i10;
        int i12 = this.leftLength;
        if (i11 <= i12) {
            this.left.writeToInternal(outputStream, i9, i10);
        } else {
            if (i9 >= i12) {
                this.right.writeToInternal(outputStream, i9 - i12, i10);
                return;
            }
            int i13 = i12 - i9;
            this.left.writeToInternal(outputStream, i9, i13);
            this.right.writeToInternal(outputStream, 0, i10 - i13);
        }
    }

    @Override // com.google.protobuf.ByteString
    void writeToReverse(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException {
        this.right.writeToReverse(byteOutput);
        this.left.writeToReverse(byteOutput);
    }

    private RopeByteString(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = size + byteString2.size();
        this.treeDepth = java.lang.Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    @Override // com.google.protobuf.ByteString, java.lang.Iterable
    /* renamed from: iterator */
    public java.util.Iterator<java.lang.Byte> iterator2() {
        return new com.google.protobuf.ByteString.AbstractByteIterator() { // from class: com.google.protobuf.RopeByteString.1
            com.google.protobuf.ByteString.ByteIterator current = nextPiece();
            final com.google.protobuf.RopeByteString.PieceIterator pieces;

            {
                this.pieces = new com.google.protobuf.RopeByteString.PieceIterator(com.google.protobuf.RopeByteString.this);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.google.protobuf.ByteString$ByteIterator] */
            private com.google.protobuf.ByteString.ByteIterator nextPiece() {
                if (this.pieces.hasNext()) {
                    return this.pieces.next().iterator2();
                }
                return null;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.current != null;
            }

            @Override // com.google.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                com.google.protobuf.ByteString.ByteIterator byteIterator = this.current;
                if (byteIterator == null) {
                    throw new java.util.NoSuchElementException();
                }
                byte nextByte = byteIterator.nextByte();
                if (!this.current.hasNext()) {
                    this.current = nextPiece();
                }
                return nextByte;
            }
        };
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException {
        this.left.writeTo(byteOutput);
        this.right.writeTo(byteOutput);
    }

    private class RopeInputStream extends java.io.InputStream {
        private com.google.protobuf.ByteString.LeafByteString currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private com.google.protobuf.RopeByteString.PieceIterator pieceIterator;

        public RopeInputStream() {
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.currentPiece != null) {
                int i9 = this.currentPieceIndex;
                int i10 = this.currentPieceSize;
                if (i9 == i10) {
                    this.currentPieceOffsetInRope += i10;
                    this.currentPieceIndex = 0;
                    if (!this.pieceIterator.hasNext()) {
                        this.currentPiece = null;
                        this.currentPieceSize = 0;
                    } else {
                        com.google.protobuf.ByteString.LeafByteString next = this.pieceIterator.next();
                        this.currentPiece = next;
                        this.currentPieceSize = next.size();
                    }
                }
            }
        }

        private int availableInternal() {
            return com.google.protobuf.RopeByteString.this.size() - (this.currentPieceOffsetInRope + this.currentPieceIndex);
        }

        private void initialize() {
            com.google.protobuf.RopeByteString.PieceIterator pieceIterator = new com.google.protobuf.RopeByteString.PieceIterator(com.google.protobuf.RopeByteString.this);
            this.pieceIterator = pieceIterator;
            com.google.protobuf.ByteString.LeafByteString next = pieceIterator.next();
            this.currentPiece = next;
            this.currentPieceSize = next.size();
            this.currentPieceIndex = 0;
            this.currentPieceOffsetInRope = 0;
        }

        private int readSkipInternal(byte[] bArr, int i9, int i10) {
            int i11 = i10;
            while (i11 > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.currentPiece == null) {
                    break;
                }
                int min = java.lang.Math.min(this.currentPieceSize - this.currentPieceIndex, i11);
                if (bArr != null) {
                    this.currentPiece.copyTo(bArr, this.currentPieceIndex, i9, min);
                    i9 += min;
                }
                this.currentPieceIndex += min;
                i11 -= min;
            }
            return i10 - i11;
        }

        @Override // java.io.InputStream
        public int available() throws java.io.IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public void mark(int i9) {
            this.mark = this.currentPieceOffsetInRope + this.currentPieceIndex;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i9, int i10) {
            bArr.getClass();
            if (i9 < 0 || i10 < 0 || i10 > bArr.length - i9) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            int readSkipInternal = readSkipInternal(bArr, i9, i10);
            if (readSkipInternal != 0) {
                return readSkipInternal;
            }
            if (i10 > 0 || availableInternal() == 0) {
                return -1;
            }
            return readSkipInternal;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            initialize();
            readSkipInternal(null, 0, this.mark);
        }

        @Override // java.io.InputStream
        public long skip(long j9) {
            if (j9 < 0) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            if (j9 > 2147483647L) {
                j9 = 2147483647L;
            }
            return readSkipInternal(null, 0, (int) j9);
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            advanceIfCurrentPieceFullyRead();
            com.google.protobuf.ByteString.LeafByteString leafByteString = this.currentPiece;
            if (leafByteString == null) {
                return -1;
            }
            int i9 = this.currentPieceIndex;
            this.currentPieceIndex = i9 + 1;
            return leafByteString.byteAt(i9) & 255;
        }
    }
}
