package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class LongArrayList extends com.google.protobuf.AbstractProtobufList<java.lang.Long> implements com.google.protobuf.Internal.LongList, java.util.RandomAccess, com.google.protobuf.PrimitiveNonBoxingCollection {
    private static final com.google.protobuf.LongArrayList EMPTY_LIST;
    private long[] array;
    private int size;

    static {
        com.google.protobuf.LongArrayList longArrayList = new com.google.protobuf.LongArrayList(new long[0], 0);
        EMPTY_LIST = longArrayList;
        longArrayList.makeImmutable();
    }

    LongArrayList() {
        this(new long[10], 0);
    }

    public static com.google.protobuf.LongArrayList emptyList() {
        return EMPTY_LIST;
    }

    private void ensureIndexInRange(int i9) {
        if (i9 < 0 || i9 >= this.size) {
            throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
        }
    }

    private java.lang.String makeOutOfBoundsExceptionMessage(int i9) {
        return "Index:" + i9 + ", Size:" + this.size;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends java.lang.Long> collection) {
        ensureIsMutable();
        com.google.protobuf.Internal.checkNotNull(collection);
        if (!(collection instanceof com.google.protobuf.LongArrayList)) {
            return super.addAll(collection);
        }
        com.google.protobuf.LongArrayList longArrayList = (com.google.protobuf.LongArrayList) collection;
        int i9 = longArrayList.size;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.size;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        long[] jArr = this.array;
        if (i11 > jArr.length) {
            this.array = java.util.Arrays.copyOf(jArr, i11);
        }
        java.lang.System.arraycopy(longArrayList.array, 0, this.array, this.size, longArrayList.size);
        this.size = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public void addLong(long j9) {
        ensureIsMutable();
        int i9 = this.size;
        long[] jArr = this.array;
        if (i9 == jArr.length) {
            long[] jArr2 = new long[((i9 * 3) / 2) + 1];
            java.lang.System.arraycopy(jArr, 0, jArr2, 0, i9);
            this.array = jArr2;
        }
        long[] jArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        jArr3[i10] = j9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.protobuf.LongArrayList)) {
            return super.equals(obj);
        }
        com.google.protobuf.LongArrayList longArrayList = (com.google.protobuf.LongArrayList) obj;
        if (this.size != longArrayList.size) {
            return false;
        }
        long[] jArr = longArrayList.array;
        for (int i9 = 0; i9 < this.size; i9++) {
            if (this.array[i9] != jArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long getLong(int i9) {
        ensureIndexInRange(i9);
        return this.array[i9];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.size; i10++) {
            i9 = (i9 * 31) + com.google.protobuf.Internal.hashLong(this.array[i10]);
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Long)) {
            return -1;
        }
        long longValue = ((java.lang.Long) obj).longValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[i9] == longValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i9, int i10) {
        ensureIsMutable();
        if (i10 < i9) {
            throw new java.lang.IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.array;
        java.lang.System.arraycopy(jArr, i10, jArr, i9, this.size - i10);
        this.size -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.LongList
    public long setLong(int i9, long j9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        long[] jArr = this.array;
        long j10 = jArr[i9];
        jArr[i9] = j9;
        return j10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private LongArrayList(long[] jArr, int i9) {
        this.array = jArr;
        this.size = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Long get(int i9) {
        return java.lang.Long.valueOf(getLong(i9));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.protobuf.Internal.ProtobufList<java.lang.Long> mutableCopyWithCapacity2(int i9) {
        if (i9 >= this.size) {
            return new com.google.protobuf.LongArrayList(java.util.Arrays.copyOf(this.array, i9), this.size);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Long remove(int i9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        long[] jArr = this.array;
        long j9 = jArr[i9];
        if (i9 < this.size - 1) {
            java.lang.System.arraycopy(jArr, i9 + 1, jArr, i9, (r3 - i9) - 1);
        }
        this.size--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Long.valueOf(j9);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Long set(int i9, java.lang.Long l9) {
        return java.lang.Long.valueOf(setLong(i9, l9.longValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Long l9) {
        addLong(l9.longValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Long l9) {
        addLong(i9, l9.longValue());
    }

    private void addLong(int i9, long j9) {
        int i10;
        ensureIsMutable();
        if (i9 >= 0 && i9 <= (i10 = this.size)) {
            long[] jArr = this.array;
            if (i10 < jArr.length) {
                java.lang.System.arraycopy(jArr, i9, jArr, i9 + 1, i10 - i9);
            } else {
                long[] jArr2 = new long[((i10 * 3) / 2) + 1];
                java.lang.System.arraycopy(jArr, 0, jArr2, 0, i9);
                java.lang.System.arraycopy(this.array, i9, jArr2, i9 + 1, this.size - i9);
                this.array = jArr2;
            }
            this.array[i9] = j9;
            this.size++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
    }
}
