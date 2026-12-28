package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class NioByteString extends com.google.protobuf.ByteString.LeafByteString {
    private final java.nio.ByteBuffer buffer;

    NioByteString(java.nio.ByteBuffer byteBuffer) {
        com.google.protobuf.Internal.checkNotNull(byteBuffer, "buffer");
        this.buffer = byteBuffer.slice().order(java.nio.ByteOrder.nativeOrder());
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) throws java.io.IOException {
        throw new java.io.InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private java.nio.ByteBuffer slice(int i9, int i10) {
        if (i9 < this.buffer.position() || i10 > this.buffer.limit() || i9 > i10) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Invalid indices [%d, %d]", java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10)));
        }
        java.nio.ByteBuffer slice = this.buffer.slice();
        slice.position(i9 - this.buffer.position());
        slice.limit(i10 - this.buffer.position());
        return slice;
    }

    private java.lang.Object writeReplace() {
        return com.google.protobuf.ByteString.copyFrom(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    public java.nio.ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.ByteString
    public java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList() {
        return java.util.Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString
    public byte byteAt(int i9) {
        try {
            return this.buffer.get(i9);
        } catch (java.lang.ArrayIndexOutOfBoundsException e9) {
            throw e9;
        } catch (java.lang.IndexOutOfBoundsException e10) {
            throw new java.lang.ArrayIndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.protobuf.ByteString
    public void copyTo(java.nio.ByteBuffer byteBuffer) {
        byteBuffer.put(this.buffer.slice());
    }

    @Override // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] bArr, int i9, int i10, int i11) {
        java.nio.ByteBuffer slice = this.buffer.slice();
        slice.position(i9);
        slice.get(bArr, i10, i11);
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
        if (size() != byteString.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        return obj instanceof com.google.protobuf.NioByteString ? this.buffer.equals(((com.google.protobuf.NioByteString) obj).buffer) : obj instanceof com.google.protobuf.RopeByteString ? obj.equals(this) : this.buffer.equals(byteString.asReadOnlyByteBuffer());
    }

    @Override // com.google.protobuf.ByteString.LeafByteString
    boolean equalsRange(com.google.protobuf.ByteString byteString, int i9, int i10) {
        return substring(0, i10).equals(byteString.substring(i9, i10 + i9));
    }

    @Override // com.google.protobuf.ByteString
    public byte internalByteAt(int i9) {
        return byteAt(i9);
    }

    @Override // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
        return com.google.protobuf.Utf8.isValidUtf8(this.buffer);
    }

    @Override // com.google.protobuf.ByteString
    public com.google.protobuf.CodedInputStream newCodedInput() {
        return com.google.protobuf.CodedInputStream.newInstance(this.buffer, true);
    }

    @Override // com.google.protobuf.ByteString
    public java.io.InputStream newInput() {
        return new java.io.InputStream() { // from class: com.google.protobuf.NioByteString.1
            private final java.nio.ByteBuffer buf;

            {
                this.buf = com.google.protobuf.NioByteString.this.buffer.slice();
            }

            @Override // java.io.InputStream
            public int available() throws java.io.IOException {
                return this.buf.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int i9) {
                this.buf.mark();
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public int read() throws java.io.IOException {
                if (this.buf.hasRemaining()) {
                    return this.buf.get() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public void reset() throws java.io.IOException {
                try {
                    this.buf.reset();
                } catch (java.nio.InvalidMarkException e9) {
                    throw new java.io.IOException(e9);
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i9, int i10) throws java.io.IOException {
                if (!this.buf.hasRemaining()) {
                    return -1;
                }
                int min = java.lang.Math.min(i10, this.buf.remaining());
                this.buf.get(bArr, i9, min);
                return min;
            }
        };
    }

    @Override // com.google.protobuf.ByteString
    protected int partialHash(int i9, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + this.buffer.get(i12);
        }
        return i9;
    }

    @Override // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int i9, int i10, int i11) {
        return com.google.protobuf.Utf8.partialIsValidUtf8(i9, this.buffer, i10, i11 + i10);
    }

    @Override // com.google.protobuf.ByteString
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.protobuf.ByteString
    public com.google.protobuf.ByteString substring(int i9, int i10) {
        try {
            return new com.google.protobuf.NioByteString(slice(i9, i10));
        } catch (java.lang.ArrayIndexOutOfBoundsException e9) {
            throw e9;
        } catch (java.lang.IndexOutOfBoundsException e10) {
            throw new java.lang.ArrayIndexOutOfBoundsException(e10.getMessage());
        }
    }

    @Override // com.google.protobuf.ByteString
    protected java.lang.String toStringInternal(java.nio.charset.Charset charset) {
        byte[] byteArray;
        int length;
        int i9;
        if (this.buffer.hasArray()) {
            byteArray = this.buffer.array();
            i9 = this.buffer.arrayOffset() + this.buffer.position();
            length = this.buffer.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            i9 = 0;
        }
        return new java.lang.String(byteArray, i9, length, charset);
    }

    @Override // com.google.protobuf.ByteString
    public void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
        outputStream.write(toByteArray());
    }

    @Override // com.google.protobuf.ByteString
    void writeToInternal(java.io.OutputStream outputStream, int i9, int i10) throws java.io.IOException {
        if (!this.buffer.hasArray()) {
            com.google.protobuf.ByteBufferWriter.write(slice(i9, i10 + i9), outputStream);
        } else {
            outputStream.write(this.buffer.array(), this.buffer.arrayOffset() + this.buffer.position() + i9, i10);
        }
    }

    @Override // com.google.protobuf.ByteString
    void writeTo(com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException {
        byteOutput.writeLazy(this.buffer.slice());
    }
}
