package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class ByteString implements java.lang.Iterable<java.lang.Byte>, java.io.Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final com.google.protobuf.ByteString EMPTY = new com.google.protobuf.ByteString.LiteralByteString(com.google.protobuf.Internal.EMPTY_BYTE_ARRAY);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final java.util.Comparator<com.google.protobuf.ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final com.google.protobuf.ByteString.ByteArrayCopier byteArrayCopier;
    private int hash = 0;

    static abstract class AbstractByteIterator implements com.google.protobuf.ByteString.ByteIterator {
        AbstractByteIterator() {
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new java.lang.UnsupportedOperationException();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public final java.lang.Byte next() {
            return java.lang.Byte.valueOf(nextByte());
        }
    }

    private static final class ArraysByteArrayCopier implements com.google.protobuf.ByteString.ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        @Override // com.google.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] bArr, int i9, int i10) {
            return java.util.Arrays.copyOfRange(bArr, i9, i10 + i9);
        }
    }

    private static final class BoundedByteString extends com.google.protobuf.ByteString.LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] bArr, int i9, int i10) {
            super(bArr);
            com.google.protobuf.ByteString.checkRange(i9, i9 + i10, bArr.length);
            this.bytesOffset = i9;
            this.bytesLength = i10;
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
            throw new java.io.InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        public byte byteAt(int i9) {
            com.google.protobuf.ByteString.checkIndex(i9, size());
            return this.bytes[this.bytesOffset + i9];
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        protected void copyToInternal(byte[] bArr, int i9, int i10, int i11) {
            java.lang.System.arraycopy(this.bytes, getOffsetIntoBytes() + i9, bArr, i10, i11);
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString
        protected int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        byte internalByteAt(int i9) {
            return this.bytes[this.bytesOffset + i9];
        }

        @Override // com.google.protobuf.ByteString.LiteralByteString, com.google.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        java.lang.Object writeReplace() {
            return com.google.protobuf.ByteString.wrap(toByteArray());
        }
    }

    private interface ByteArrayCopier {
        byte[] copyFrom(byte[] bArr, int i9, int i10);
    }

    public interface ByteIterator extends java.util.Iterator<java.lang.Byte> {
        byte nextByte();
    }

    static final class CodedBuilder {
        private final byte[] buffer;
        private final com.google.protobuf.CodedOutputStream output;

        public com.google.protobuf.ByteString build() {
            this.output.checkNoSpaceLeft();
            return new com.google.protobuf.ByteString.LiteralByteString(this.buffer);
        }

        public com.google.protobuf.CodedOutputStream getCodedOutput() {
            return this.output;
        }

        private CodedBuilder(int i9) {
            byte[] bArr = new byte[i9];
            this.buffer = bArr;
            this.output = com.google.protobuf.CodedOutputStream.newInstance(bArr);
        }
    }

    static abstract class LeafByteString extends com.google.protobuf.ByteString {
        LeafByteString() {
        }

        abstract boolean equalsRange(com.google.protobuf.ByteString byteString, int i9, int i10);

        @Override // com.google.protobuf.ByteString
        protected final int getTreeDepth() {
            return 0;
        }

        @Override // com.google.protobuf.ByteString
        protected final boolean isBalanced() {
            return true;
        }

        @Override // com.google.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ java.util.Iterator<java.lang.Byte> iterator() {
            return super.iterator2();
        }

        @Override // com.google.protobuf.ByteString
        void writeToReverse(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException {
            writeTo(byteOutput);
        }
    }

    private static class LiteralByteString extends com.google.protobuf.ByteString.LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] bArr) {
            bArr.getClass();
            this.bytes = bArr;
        }

        @Override // com.google.protobuf.ByteString
        public final java.nio.ByteBuffer asReadOnlyByteBuffer() {
            return java.nio.ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.protobuf.ByteString
        public final java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList() {
            return java.util.Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // com.google.protobuf.ByteString
        public byte byteAt(int i9) {
            return this.bytes[i9];
        }

        @Override // com.google.protobuf.ByteString
        public final void copyTo(java.nio.ByteBuffer byteBuffer) {
            byteBuffer.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.ByteString
        protected void copyToInternal(byte[] bArr, int i9, int i10, int i11) {
            java.lang.System.arraycopy(this.bytes, i9, bArr, i10, i11);
        }

        @Override // com.google.protobuf.ByteString
        public final boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof com.google.protobuf.ByteString) || size() != ((com.google.protobuf.ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof com.google.protobuf.ByteString.LiteralByteString)) {
                return obj.equals(this);
            }
            com.google.protobuf.ByteString.LiteralByteString literalByteString = (com.google.protobuf.ByteString.LiteralByteString) obj;
            int peekCachedHashCode = peekCachedHashCode();
            int peekCachedHashCode2 = literalByteString.peekCachedHashCode();
            if (peekCachedHashCode == 0 || peekCachedHashCode2 == 0 || peekCachedHashCode == peekCachedHashCode2) {
                return equalsRange(literalByteString, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.ByteString.LeafByteString
        final boolean equalsRange(com.google.protobuf.ByteString byteString, int i9, int i10) {
            if (i10 > byteString.size()) {
                throw new java.lang.IllegalArgumentException("Length too large: " + i10 + size());
            }
            int i11 = i9 + i10;
            if (i11 > byteString.size()) {
                throw new java.lang.IllegalArgumentException("Ran off end of other: " + i9 + ", " + i10 + ", " + byteString.size());
            }
            if (!(byteString instanceof com.google.protobuf.ByteString.LiteralByteString)) {
                return byteString.substring(i9, i11).equals(substring(0, i10));
            }
            com.google.protobuf.ByteString.LiteralByteString literalByteString = (com.google.protobuf.ByteString.LiteralByteString) byteString;
            byte[] bArr = this.bytes;
            byte[] bArr2 = literalByteString.bytes;
            int offsetIntoBytes = getOffsetIntoBytes() + i10;
            int offsetIntoBytes2 = getOffsetIntoBytes();
            int offsetIntoBytes3 = literalByteString.getOffsetIntoBytes() + i9;
            while (offsetIntoBytes2 < offsetIntoBytes) {
                if (bArr[offsetIntoBytes2] != bArr2[offsetIntoBytes3]) {
                    return false;
                }
                offsetIntoBytes2++;
                offsetIntoBytes3++;
            }
            return true;
        }

        protected int getOffsetIntoBytes() {
            return 0;
        }

        @Override // com.google.protobuf.ByteString
        byte internalByteAt(int i9) {
            return this.bytes[i9];
        }

        @Override // com.google.protobuf.ByteString
        public final boolean isValidUtf8() {
            int offsetIntoBytes = getOffsetIntoBytes();
            return com.google.protobuf.Utf8.isValidUtf8(this.bytes, offsetIntoBytes, size() + offsetIntoBytes);
        }

        @Override // com.google.protobuf.ByteString
        public final com.google.protobuf.CodedInputStream newCodedInput() {
            return com.google.protobuf.CodedInputStream.newInstance(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        @Override // com.google.protobuf.ByteString
        public final java.io.InputStream newInput() {
            return new java.io.ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.protobuf.ByteString
        protected final int partialHash(int i9, int i10, int i11) {
            return com.google.protobuf.Internal.partialHash(i9, this.bytes, getOffsetIntoBytes() + i10, i11);
        }

        @Override // com.google.protobuf.ByteString
        protected final int partialIsValidUtf8(int i9, int i10, int i11) {
            int offsetIntoBytes = getOffsetIntoBytes() + i10;
            return com.google.protobuf.Utf8.partialIsValidUtf8(i9, this.bytes, offsetIntoBytes, i11 + offsetIntoBytes);
        }

        @Override // com.google.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // com.google.protobuf.ByteString
        public final com.google.protobuf.ByteString substring(int i9, int i10) {
            int checkRange = com.google.protobuf.ByteString.checkRange(i9, i10, size());
            return checkRange == 0 ? com.google.protobuf.ByteString.EMPTY : new com.google.protobuf.ByteString.BoundedByteString(this.bytes, getOffsetIntoBytes() + i9, checkRange);
        }

        @Override // com.google.protobuf.ByteString
        protected final java.lang.String toStringInternal(java.nio.charset.Charset charset) {
            return new java.lang.String(this.bytes, getOffsetIntoBytes(), size(), charset);
        }

        @Override // com.google.protobuf.ByteString
        public final void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(toByteArray());
        }

        @Override // com.google.protobuf.ByteString
        final void writeToInternal(java.io.OutputStream outputStream, int i9, int i10) throws java.io.IOException {
            outputStream.write(this.bytes, getOffsetIntoBytes() + i9, i10);
        }

        @Override // com.google.protobuf.ByteString
        final void writeTo(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException {
            byteOutput.writeLazy(this.bytes, getOffsetIntoBytes(), size());
        }
    }

    private static final class SystemByteArrayCopier implements com.google.protobuf.ByteString.ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        @Override // com.google.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] bArr, int i9, int i10) {
            byte[] bArr2 = new byte[i10];
            java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
            return bArr2;
        }
    }

    static {
        byteArrayCopier = com.google.protobuf.Android.isOnAndroidDevice() ? new com.google.protobuf.ByteString.SystemByteArrayCopier() : new com.google.protobuf.ByteString.ArraysByteArrayCopier();
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new java.util.Comparator<com.google.protobuf.ByteString>() { // from class: com.google.protobuf.ByteString.2
            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.ByteString$ByteIterator, java.util.Iterator] */
            /* JADX WARN: Type inference failed for: r1v0, types: [com.google.protobuf.ByteString$ByteIterator, java.util.Iterator] */
            @Override // java.util.Comparator
            public int compare(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteString byteString2) {
                ?? iterator2 = byteString.iterator2();
                ?? iterator22 = byteString2.iterator2();
                while (iterator2.hasNext() && iterator22.hasNext()) {
                    int compareTo = java.lang.Integer.valueOf(com.google.protobuf.ByteString.toInt(iterator2.nextByte())).compareTo(java.lang.Integer.valueOf(com.google.protobuf.ByteString.toInt(iterator22.nextByte())));
                    if (compareTo != 0) {
                        return compareTo;
                    }
                }
                return java.lang.Integer.valueOf(byteString.size()).compareTo(java.lang.Integer.valueOf(byteString2.size()));
            }
        };
    }

    ByteString() {
    }

    private static com.google.protobuf.ByteString balancedConcat(java.util.Iterator<com.google.protobuf.ByteString> it, int i9) {
        if (i9 < 1) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("length (%s) must be >= 1", java.lang.Integer.valueOf(i9)));
        }
        if (i9 == 1) {
            return it.next();
        }
        int i10 = i9 >>> 1;
        return balancedConcat(it, i10).concat(balancedConcat(it, i9 - i10));
    }

    static void checkIndex(int i9, int i10) {
        if (((i10 - (i9 + 1)) | i9) < 0) {
            if (i9 < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException("Index < 0: " + i9);
            }
            throw new java.lang.ArrayIndexOutOfBoundsException("Index > length: " + i9 + ", " + i10);
        }
    }

    @com.google.protobuf.CanIgnoreReturnValue
    static int checkRange(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new java.lang.IndexOutOfBoundsException("Beginning index: " + i9 + " < 0");
        }
        if (i10 < i9) {
            throw new java.lang.IndexOutOfBoundsException("Beginning index larger than ending index: " + i9 + ", " + i10);
        }
        throw new java.lang.IndexOutOfBoundsException("End index: " + i10 + " >= " + i11);
    }

    public static com.google.protobuf.ByteString copyFrom(byte[] bArr, int i9, int i10) {
        checkRange(i9, i9 + i10, bArr.length);
        return new com.google.protobuf.ByteString.LiteralByteString(byteArrayCopier.copyFrom(bArr, i9, i10));
    }

    public static com.google.protobuf.ByteString copyFromUtf8(java.lang.String str) {
        return new com.google.protobuf.ByteString.LiteralByteString(str.getBytes(com.google.protobuf.Internal.UTF_8));
    }

    public static final com.google.protobuf.ByteString empty() {
        return EMPTY;
    }

    private static int extractHexDigit(java.lang.String str, int i9) {
        int hexDigit = hexDigit(str.charAt(i9));
        if (hexDigit != -1) {
            return hexDigit;
        }
        throw new java.lang.NumberFormatException("Invalid hexString " + str + " must only contain [0-9a-fA-F] but contained " + str.charAt(i9) + " at index " + i9);
    }

    public static com.google.protobuf.ByteString fromHex(@com.google.protobuf.CompileTimeConstant java.lang.String str) {
        if (str.length() % 2 != 0) {
            throw new java.lang.NumberFormatException("Invalid hexString " + str + " of length " + str.length() + " must be even.");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr[i9] = (byte) (extractHexDigit(str, i10 + 1) | (extractHexDigit(str, i10) << 4));
        }
        return new com.google.protobuf.ByteString.LiteralByteString(bArr);
    }

    private static int hexDigit(char c9) {
        if (c9 >= '0' && c9 <= '9') {
            return c9 - '0';
        }
        if (c9 >= 'A' && c9 <= 'F') {
            return c9 - '7';
        }
        if (c9 < 'a' || c9 > 'f') {
            return -1;
        }
        return c9 - 'W';
    }

    static com.google.protobuf.ByteString.CodedBuilder newCodedBuilder(int i9) {
        return new com.google.protobuf.ByteString.CodedBuilder(i9);
    }

    public static com.google.protobuf.ByteString.Output newOutput(int i9) {
        return new com.google.protobuf.ByteString.Output(i9);
    }

    private static com.google.protobuf.ByteString readChunk(java.io.InputStream inputStream, int i9) throws java.io.IOException {
        byte[] bArr = new byte[i9];
        int i10 = 0;
        while (i10 < i9) {
            int read = inputStream.read(bArr, i10, i9 - i10);
            if (read == -1) {
                break;
            }
            i10 += read;
        }
        if (i10 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i10);
    }

    public static com.google.protobuf.ByteString readFrom(java.io.InputStream inputStream) throws java.io.IOException {
        return readFrom(inputStream, MIN_READ_FROM_CHUNK_SIZE, MAX_READ_FROM_CHUNK_SIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte b9) {
        return b9 & 255;
    }

    private java.lang.String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return com.google.protobuf.TextFormatEscaper.escapeBytes(this);
        }
        return com.google.protobuf.TextFormatEscaper.escapeBytes(substring(0, 47)) + "...";
    }

    public static java.util.Comparator<com.google.protobuf.ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    static com.google.protobuf.ByteString wrap(java.nio.ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new com.google.protobuf.NioByteString(byteBuffer);
        }
        return wrap(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
    }

    public abstract java.nio.ByteBuffer asReadOnlyByteBuffer();

    public abstract java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i9);

    public final com.google.protobuf.ByteString concat(com.google.protobuf.ByteString byteString) {
        if (com.google.protobuf.Reader.READ_DONE - size() >= byteString.size()) {
            return com.google.protobuf.RopeByteString.concatenate(this, byteString);
        }
        throw new java.lang.IllegalArgumentException("ByteString would be too long: " + size() + "+" + byteString.size());
    }

    public abstract void copyTo(java.nio.ByteBuffer byteBuffer);

    public void copyTo(byte[] bArr, int i9) {
        copyTo(bArr, 0, i9, size());
    }

    protected abstract void copyToInternal(byte[] bArr, int i9, int i10, int i11);

    public final boolean endsWith(com.google.protobuf.ByteString byteString) {
        return size() >= byteString.size() && substring(size() - byteString.size()).equals(byteString);
    }

    public abstract boolean equals(java.lang.Object obj);

    protected abstract int getTreeDepth();

    public final int hashCode() {
        int i9 = this.hash;
        if (i9 == 0) {
            int size = size();
            i9 = partialHash(size, 0, size);
            if (i9 == 0) {
                i9 = 1;
            }
            this.hash = i9;
        }
        return i9;
    }

    abstract byte internalByteAt(int i9);

    protected abstract boolean isBalanced();

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public abstract com.google.protobuf.CodedInputStream newCodedInput();

    public abstract java.io.InputStream newInput();

    protected abstract int partialHash(int i9, int i10, int i11);

    protected abstract int partialIsValidUtf8(int i9, int i10, int i11);

    protected final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(com.google.protobuf.ByteString byteString) {
        return size() >= byteString.size() && substring(0, byteString.size()).equals(byteString);
    }

    public final com.google.protobuf.ByteString substring(int i9) {
        return substring(i9, size());
    }

    public abstract com.google.protobuf.ByteString substring(int i9, int i10);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return com.google.protobuf.Internal.EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final java.lang.String toString(java.lang.String str) throws java.io.UnsupportedEncodingException {
        try {
            return toString(java.nio.charset.Charset.forName(str));
        } catch (java.nio.charset.UnsupportedCharsetException e9) {
            java.io.UnsupportedEncodingException unsupportedEncodingException = new java.io.UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e9);
            throw unsupportedEncodingException;
        }
    }

    protected abstract java.lang.String toStringInternal(java.nio.charset.Charset charset);

    public final java.lang.String toStringUtf8() {
        return toString(com.google.protobuf.Internal.UTF_8);
    }

    abstract void writeTo(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException;

    public abstract void writeTo(java.io.OutputStream outputStream) throws java.io.IOException;

    final void writeTo(java.io.OutputStream outputStream, int i9, int i10) throws java.io.IOException {
        checkRange(i9, i9 + i10, size());
        if (i10 > 0) {
            writeToInternal(outputStream, i9, i10);
        }
    }

    abstract void writeToInternal(java.io.OutputStream outputStream, int i9, int i10) throws java.io.IOException;

    abstract void writeToReverse(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException;

    public static com.google.protobuf.ByteString.Output newOutput() {
        return new com.google.protobuf.ByteString.Output(CONCATENATE_BY_COPY_SIZE);
    }

    public static com.google.protobuf.ByteString readFrom(java.io.InputStream inputStream, int i9) throws java.io.IOException {
        return readFrom(inputStream, i9, i9);
    }

    @java.lang.Deprecated
    public final void copyTo(byte[] bArr, int i9, int i10, int i11) {
        checkRange(i9, i9 + i11, size());
        checkRange(i10, i10 + i11, bArr.length);
        if (i11 > 0) {
            copyToInternal(bArr, i9, i10, i11);
        }
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator, reason: merged with bridge method [inline-methods] */
    public java.util.Iterator<java.lang.Byte> iterator2() {
        return new com.google.protobuf.ByteString.AbstractByteIterator() { // from class: com.google.protobuf.ByteString.1
            private final int limit;
            private int position = 0;

            {
                this.limit = com.google.protobuf.ByteString.this.size();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.position < this.limit;
            }

            @Override // com.google.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                int i9 = this.position;
                if (i9 >= this.limit) {
                    throw new java.util.NoSuchElementException();
                }
                this.position = i9 + 1;
                return com.google.protobuf.ByteString.this.internalByteAt(i9);
            }
        };
    }

    public static com.google.protobuf.ByteString copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static com.google.protobuf.ByteString readFrom(java.io.InputStream inputStream, int i9, int i10) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (true) {
            com.google.protobuf.ByteString readChunk = readChunk(inputStream, i9);
            if (readChunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(readChunk);
            i9 = java.lang.Math.min(i9 * 2, i10);
        }
    }

    public static final class Output extends java.io.OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
        private byte[] buffer;
        private int bufferPos;
        private final java.util.ArrayList<com.google.protobuf.ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        Output(int i9) {
            if (i9 < 0) {
                throw new java.lang.IllegalArgumentException("Buffer size < 0");
            }
            this.initialCapacity = i9;
            this.flushedBuffers = new java.util.ArrayList<>();
            this.buffer = new byte[i9];
        }

        private byte[] copyArray(byte[] bArr, int i9) {
            byte[] bArr2 = new byte[i9];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, java.lang.Math.min(bArr.length, i9));
            return bArr2;
        }

        private void flushFullBuffer(int i9) {
            this.flushedBuffers.add(new com.google.protobuf.ByteString.LiteralByteString(this.buffer));
            int length = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = length;
            this.buffer = new byte[java.lang.Math.max(this.initialCapacity, java.lang.Math.max(i9, length >>> 1))];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int i9 = this.bufferPos;
            byte[] bArr = this.buffer;
            if (i9 >= bArr.length) {
                this.flushedBuffers.add(new com.google.protobuf.ByteString.LiteralByteString(this.buffer));
                this.buffer = EMPTY_BYTE_ARRAY;
            } else if (i9 > 0) {
                this.flushedBuffers.add(new com.google.protobuf.ByteString.LiteralByteString(copyArray(bArr, i9)));
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }

        public synchronized void reset() {
            this.flushedBuffers.clear();
            this.flushedBuffersTotalBytes = 0;
            this.bufferPos = 0;
        }

        public synchronized int size() {
            return this.flushedBuffersTotalBytes + this.bufferPos;
        }

        public synchronized com.google.protobuf.ByteString toByteString() {
            flushLastBuffer();
            return com.google.protobuf.ByteString.copyFrom(this.flushedBuffers);
        }

        public java.lang.String toString() {
            return java.lang.String.format("<ByteString.Output@%s size=%d>", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i9) {
            try {
                if (this.bufferPos == this.buffer.length) {
                    flushFullBuffer(1);
                }
                byte[] bArr = this.buffer;
                int i10 = this.bufferPos;
                this.bufferPos = i10 + 1;
                bArr[i10] = (byte) i9;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }

        public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
            com.google.protobuf.ByteString[] byteStringArr;
            byte[] bArr;
            int i9;
            synchronized (this) {
                java.util.ArrayList<com.google.protobuf.ByteString> arrayList = this.flushedBuffers;
                byteStringArr = (com.google.protobuf.ByteString[]) arrayList.toArray(new com.google.protobuf.ByteString[arrayList.size()]);
                bArr = this.buffer;
                i9 = this.bufferPos;
            }
            for (com.google.protobuf.ByteString byteString : byteStringArr) {
                byteString.writeTo(outputStream);
            }
            outputStream.write(copyArray(bArr, i9));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i9, int i10) {
            try {
                byte[] bArr2 = this.buffer;
                int length = bArr2.length;
                int i11 = this.bufferPos;
                if (i10 <= length - i11) {
                    java.lang.System.arraycopy(bArr, i9, bArr2, i11, i10);
                    this.bufferPos += i10;
                } else {
                    int length2 = bArr2.length - i11;
                    java.lang.System.arraycopy(bArr, i9, bArr2, i11, length2);
                    int i12 = i10 - length2;
                    flushFullBuffer(i12);
                    java.lang.System.arraycopy(bArr, i9 + length2, this.buffer, 0, i12);
                    this.bufferPos = i12;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static com.google.protobuf.ByteString copyFrom(java.nio.ByteBuffer byteBuffer, int i9) {
        checkRange(0, i9, byteBuffer.remaining());
        byte[] bArr = new byte[i9];
        byteBuffer.get(bArr);
        return new com.google.protobuf.ByteString.LiteralByteString(bArr);
    }

    static com.google.protobuf.ByteString wrap(byte[] bArr) {
        return new com.google.protobuf.ByteString.LiteralByteString(bArr);
    }

    public final java.lang.String toString(java.nio.charset.Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    static com.google.protobuf.ByteString wrap(byte[] bArr, int i9, int i10) {
        return new com.google.protobuf.ByteString.BoundedByteString(bArr, i9, i10);
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()), truncateAndEscapeForDisplay());
    }

    public static com.google.protobuf.ByteString copyFrom(java.nio.ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static com.google.protobuf.ByteString copyFrom(java.lang.String str, java.lang.String str2) throws java.io.UnsupportedEncodingException {
        return new com.google.protobuf.ByteString.LiteralByteString(str.getBytes(str2));
    }

    public static com.google.protobuf.ByteString copyFrom(java.lang.String str, java.nio.charset.Charset charset) {
        return new com.google.protobuf.ByteString.LiteralByteString(str.getBytes(charset));
    }

    public static com.google.protobuf.ByteString copyFrom(java.lang.Iterable<com.google.protobuf.ByteString> iterable) {
        int size;
        if (!(iterable instanceof java.util.Collection)) {
            java.util.Iterator<com.google.protobuf.ByteString> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        } else {
            size = ((java.util.Collection) iterable).size();
        }
        if (size == 0) {
            return EMPTY;
        }
        return balancedConcat(iterable.iterator(), size);
    }
}
