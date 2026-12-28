package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class DoubleArrayList extends com.google.protobuf.AbstractProtobufList<java.lang.Double> implements com.google.protobuf.Internal.DoubleList, java.util.RandomAccess, com.google.protobuf.PrimitiveNonBoxingCollection {
    private static final com.google.protobuf.DoubleArrayList EMPTY_LIST;
    private double[] array;
    private int size;

    static {
        com.google.protobuf.DoubleArrayList doubleArrayList = new com.google.protobuf.DoubleArrayList(new double[0], 0);
        EMPTY_LIST = doubleArrayList;
        doubleArrayList.makeImmutable();
    }

    DoubleArrayList() {
        this(new double[10], 0);
    }

    public static com.google.protobuf.DoubleArrayList emptyList() {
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
    public boolean addAll(java.util.Collection<? extends java.lang.Double> collection) {
        ensureIsMutable();
        com.google.protobuf.Internal.checkNotNull(collection);
        if (!(collection instanceof com.google.protobuf.DoubleArrayList)) {
            return super.addAll(collection);
        }
        com.google.protobuf.DoubleArrayList doubleArrayList = (com.google.protobuf.DoubleArrayList) collection;
        int i9 = doubleArrayList.size;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.size;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        double[] dArr = this.array;
        if (i11 > dArr.length) {
            this.array = java.util.Arrays.copyOf(dArr, i11);
        }
        java.lang.System.arraycopy(doubleArrayList.array, 0, this.array, this.size, doubleArrayList.size);
        this.size = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public void addDouble(double d9) {
        ensureIsMutable();
        int i9 = this.size;
        double[] dArr = this.array;
        if (i9 == dArr.length) {
            double[] dArr2 = new double[((i9 * 3) / 2) + 1];
            java.lang.System.arraycopy(dArr, 0, dArr2, 0, i9);
            this.array = dArr2;
        }
        double[] dArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        dArr3[i10] = d9;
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
        if (!(obj instanceof com.google.protobuf.DoubleArrayList)) {
            return super.equals(obj);
        }
        com.google.protobuf.DoubleArrayList doubleArrayList = (com.google.protobuf.DoubleArrayList) obj;
        if (this.size != doubleArrayList.size) {
            return false;
        }
        double[] dArr = doubleArrayList.array;
        for (int i9 = 0; i9 < this.size; i9++) {
            if (java.lang.Double.doubleToLongBits(this.array[i9]) != java.lang.Double.doubleToLongBits(dArr[i9])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double getDouble(int i9) {
        ensureIndexInRange(i9);
        return this.array[i9];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.size; i10++) {
            i9 = (i9 * 31) + com.google.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(this.array[i10]));
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Double)) {
            return -1;
        }
        double doubleValue = ((java.lang.Double) obj).doubleValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[i9] == doubleValue) {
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
        double[] dArr = this.array;
        java.lang.System.arraycopy(dArr, i10, dArr, i9, this.size - i10);
        this.size -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.DoubleList
    public double setDouble(int i9, double d9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        double[] dArr = this.array;
        double d10 = dArr[i9];
        dArr[i9] = d9;
        return d10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private DoubleArrayList(double[] dArr, int i9) {
        this.array = dArr;
        this.size = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Double get(int i9) {
        return java.lang.Double.valueOf(getDouble(i9));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.protobuf.Internal.ProtobufList<java.lang.Double> mutableCopyWithCapacity2(int i9) {
        if (i9 >= this.size) {
            return new com.google.protobuf.DoubleArrayList(java.util.Arrays.copyOf(this.array, i9), this.size);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Double remove(int i9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        double[] dArr = this.array;
        double d9 = dArr[i9];
        if (i9 < this.size - 1) {
            java.lang.System.arraycopy(dArr, i9 + 1, dArr, i9, (r3 - i9) - 1);
        }
        this.size--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Double.valueOf(d9);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Double set(int i9, java.lang.Double d9) {
        return java.lang.Double.valueOf(setDouble(i9, d9.doubleValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Double d9) {
        addDouble(d9.doubleValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Double d9) {
        addDouble(i9, d9.doubleValue());
    }

    private void addDouble(int i9, double d9) {
        int i10;
        ensureIsMutable();
        if (i9 >= 0 && i9 <= (i10 = this.size)) {
            double[] dArr = this.array;
            if (i10 < dArr.length) {
                java.lang.System.arraycopy(dArr, i9, dArr, i9 + 1, i10 - i9);
            } else {
                double[] dArr2 = new double[((i10 * 3) / 2) + 1];
                java.lang.System.arraycopy(dArr, 0, dArr2, 0, i9);
                java.lang.System.arraycopy(this.array, i9, dArr2, i9 + 1, this.size - i9);
                this.array = dArr2;
            }
            this.array[i9] = d9;
            this.size++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
    }
}
