package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class BooleanArrayList extends com.google.protobuf.AbstractProtobufList<java.lang.Boolean> implements com.google.protobuf.Internal.BooleanList, java.util.RandomAccess, com.google.protobuf.PrimitiveNonBoxingCollection {
    private static final com.google.protobuf.BooleanArrayList EMPTY_LIST;
    private boolean[] array;
    private int size;

    static {
        com.google.protobuf.BooleanArrayList booleanArrayList = new com.google.protobuf.BooleanArrayList(new boolean[0], 0);
        EMPTY_LIST = booleanArrayList;
        booleanArrayList.makeImmutable();
    }

    BooleanArrayList() {
        this(new boolean[10], 0);
    }

    public static com.google.protobuf.BooleanArrayList emptyList() {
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
    public boolean addAll(java.util.Collection<? extends java.lang.Boolean> collection) {
        ensureIsMutable();
        com.google.protobuf.Internal.checkNotNull(collection);
        if (!(collection instanceof com.google.protobuf.BooleanArrayList)) {
            return super.addAll(collection);
        }
        com.google.protobuf.BooleanArrayList booleanArrayList = (com.google.protobuf.BooleanArrayList) collection;
        int i9 = booleanArrayList.size;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.size;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        boolean[] zArr = this.array;
        if (i11 > zArr.length) {
            this.array = java.util.Arrays.copyOf(zArr, i11);
        }
        java.lang.System.arraycopy(booleanArrayList.array, 0, this.array, this.size, booleanArrayList.size);
        this.size = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public void addBoolean(boolean z9) {
        ensureIsMutable();
        int i9 = this.size;
        boolean[] zArr = this.array;
        if (i9 == zArr.length) {
            boolean[] zArr2 = new boolean[((i9 * 3) / 2) + 1];
            java.lang.System.arraycopy(zArr, 0, zArr2, 0, i9);
            this.array = zArr2;
        }
        boolean[] zArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        zArr3[i10] = z9;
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
        if (!(obj instanceof com.google.protobuf.BooleanArrayList)) {
            return super.equals(obj);
        }
        com.google.protobuf.BooleanArrayList booleanArrayList = (com.google.protobuf.BooleanArrayList) obj;
        if (this.size != booleanArrayList.size) {
            return false;
        }
        boolean[] zArr = booleanArrayList.array;
        for (int i9 = 0; i9 < this.size; i9++) {
            if (this.array[i9] != zArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean getBoolean(int i9) {
        ensureIndexInRange(i9);
        return this.array[i9];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.size; i10++) {
            i9 = (i9 * 31) + com.google.protobuf.Internal.hashBoolean(this.array[i10]);
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Boolean)) {
            return -1;
        }
        boolean booleanValue = ((java.lang.Boolean) obj).booleanValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[i9] == booleanValue) {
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
        boolean[] zArr = this.array;
        java.lang.System.arraycopy(zArr, i10, zArr, i9, this.size - i10);
        this.size -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.BooleanList
    public boolean setBoolean(int i9, boolean z9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        boolean[] zArr = this.array;
        boolean z10 = zArr[i9];
        zArr[i9] = z9;
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private BooleanArrayList(boolean[] zArr, int i9) {
        this.array = zArr;
        this.size = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Boolean get(int i9) {
        return java.lang.Boolean.valueOf(getBoolean(i9));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity, reason: merged with bridge method [inline-methods] */
    public com.google.protobuf.Internal.ProtobufList<java.lang.Boolean> mutableCopyWithCapacity2(int i9) {
        if (i9 >= this.size) {
            return new com.google.protobuf.BooleanArrayList(java.util.Arrays.copyOf(this.array, i9), this.size);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Boolean remove(int i9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        boolean[] zArr = this.array;
        boolean z9 = zArr[i9];
        if (i9 < this.size - 1) {
            java.lang.System.arraycopy(zArr, i9 + 1, zArr, i9, (r2 - i9) - 1);
        }
        this.size--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Boolean.valueOf(z9);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Boolean set(int i9, java.lang.Boolean bool) {
        return java.lang.Boolean.valueOf(setBoolean(i9, bool.booleanValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Boolean bool) {
        addBoolean(bool.booleanValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Boolean bool) {
        addBoolean(i9, bool.booleanValue());
    }

    private void addBoolean(int i9, boolean z9) {
        int i10;
        ensureIsMutable();
        if (i9 >= 0 && i9 <= (i10 = this.size)) {
            boolean[] zArr = this.array;
            if (i10 < zArr.length) {
                java.lang.System.arraycopy(zArr, i9, zArr, i9 + 1, i10 - i9);
            } else {
                boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
                java.lang.System.arraycopy(zArr, 0, zArr2, 0, i9);
                java.lang.System.arraycopy(this.array, i9, zArr2, i9 + 1, this.size - i9);
                this.array = zArr2;
            }
            this.array[i9] = z9;
            this.size++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
    }
}
