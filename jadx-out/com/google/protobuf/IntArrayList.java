package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class IntArrayList extends com.google.protobuf.AbstractProtobufList<java.lang.Integer> implements com.google.protobuf.Internal.IntList, java.util.RandomAccess, com.google.protobuf.PrimitiveNonBoxingCollection {
    private static final com.google.protobuf.IntArrayList EMPTY_LIST;
    private int[] array;
    private int size;

    static {
        com.google.protobuf.IntArrayList intArrayList = new com.google.protobuf.IntArrayList(new int[0], 0);
        EMPTY_LIST = intArrayList;
        intArrayList.makeImmutable();
    }

    IntArrayList() {
        this(new int[10], 0);
    }

    public static com.google.protobuf.IntArrayList emptyList() {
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
    public boolean addAll(java.util.Collection<? extends java.lang.Integer> collection) {
        ensureIsMutable();
        com.google.protobuf.Internal.checkNotNull(collection);
        if (!(collection instanceof com.google.protobuf.IntArrayList)) {
            return super.addAll(collection);
        }
        com.google.protobuf.IntArrayList intArrayList = (com.google.protobuf.IntArrayList) collection;
        int i9 = intArrayList.size;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.size;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        int[] iArr = this.array;
        if (i11 > iArr.length) {
            this.array = java.util.Arrays.copyOf(iArr, i11);
        }
        java.lang.System.arraycopy(intArrayList.array, 0, this.array, this.size, intArrayList.size);
        this.size = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public void addInt(int i9) {
        ensureIsMutable();
        int i10 = this.size;
        int[] iArr = this.array;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            java.lang.System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.array = iArr2;
        }
        int[] iArr3 = this.array;
        int i11 = this.size;
        this.size = i11 + 1;
        iArr3[i11] = i9;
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
        if (!(obj instanceof com.google.protobuf.IntArrayList)) {
            return super.equals(obj);
        }
        com.google.protobuf.IntArrayList intArrayList = (com.google.protobuf.IntArrayList) obj;
        if (this.size != intArrayList.size) {
            return false;
        }
        int[] iArr = intArrayList.array;
        for (int i9 = 0; i9 < this.size; i9++) {
            if (this.array[i9] != iArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int getInt(int i9) {
        ensureIndexInRange(i9);
        return this.array[i9];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.size; i10++) {
            i9 = (i9 * 31) + this.array[i10];
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Integer)) {
            return -1;
        }
        int intValue = ((java.lang.Integer) obj).intValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[i9] == intValue) {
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
        int[] iArr = this.array;
        java.lang.System.arraycopy(iArr, i10, iArr, i9, this.size - i10);
        this.size -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.IntList
    public int setInt(int i9, int i10) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        int[] iArr = this.array;
        int i11 = iArr[i9];
        iArr[i9] = i10;
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private IntArrayList(int[] iArr, int i9) {
        this.array = iArr;
        this.size = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Integer get(int i9) {
        return java.lang.Integer.valueOf(getInt(i9));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.protobuf.Internal.ProtobufList<java.lang.Integer> mutableCopyWithCapacity2(int i9) {
        if (i9 >= this.size) {
            return new com.google.protobuf.IntArrayList(java.util.Arrays.copyOf(this.array, i9), this.size);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Integer remove(int i9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        int[] iArr = this.array;
        int i10 = iArr[i9];
        if (i9 < this.size - 1) {
            java.lang.System.arraycopy(iArr, i9 + 1, iArr, i9, (r2 - i9) - 1);
        }
        this.size--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Integer.valueOf(i10);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Integer set(int i9, java.lang.Integer num) {
        return java.lang.Integer.valueOf(setInt(i9, num.intValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Integer num) {
        addInt(num.intValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Integer num) {
        addInt(i9, num.intValue());
    }

    private void addInt(int i9, int i10) {
        int i11;
        ensureIsMutable();
        if (i9 >= 0 && i9 <= (i11 = this.size)) {
            int[] iArr = this.array;
            if (i11 < iArr.length) {
                java.lang.System.arraycopy(iArr, i9, iArr, i9 + 1, i11 - i9);
            } else {
                int[] iArr2 = new int[((i11 * 3) / 2) + 1];
                java.lang.System.arraycopy(iArr, 0, iArr2, 0, i9);
                java.lang.System.arraycopy(this.array, i9, iArr2, i9 + 1, this.size - i9);
                this.array = iArr2;
            }
            this.array[i9] = i10;
            this.size++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
    }
}
