package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class FloatArrayList extends com.google.protobuf.AbstractProtobufList<java.lang.Float> implements com.google.protobuf.Internal.FloatList, java.util.RandomAccess, com.google.protobuf.PrimitiveNonBoxingCollection {
    private static final com.google.protobuf.FloatArrayList EMPTY_LIST;
    private float[] array;
    private int size;

    static {
        com.google.protobuf.FloatArrayList floatArrayList = new com.google.protobuf.FloatArrayList(new float[0], 0);
        EMPTY_LIST = floatArrayList;
        floatArrayList.makeImmutable();
    }

    FloatArrayList() {
        this(new float[10], 0);
    }

    public static com.google.protobuf.FloatArrayList emptyList() {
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
    public boolean addAll(java.util.Collection<? extends java.lang.Float> collection) {
        ensureIsMutable();
        com.google.protobuf.Internal.checkNotNull(collection);
        if (!(collection instanceof com.google.protobuf.FloatArrayList)) {
            return super.addAll(collection);
        }
        com.google.protobuf.FloatArrayList floatArrayList = (com.google.protobuf.FloatArrayList) collection;
        int i9 = floatArrayList.size;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.size;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        float[] fArr = this.array;
        if (i11 > fArr.length) {
            this.array = java.util.Arrays.copyOf(fArr, i11);
        }
        java.lang.System.arraycopy(floatArrayList.array, 0, this.array, this.size, floatArrayList.size);
        this.size = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public void addFloat(float f9) {
        ensureIsMutable();
        int i9 = this.size;
        float[] fArr = this.array;
        if (i9 == fArr.length) {
            float[] fArr2 = new float[((i9 * 3) / 2) + 1];
            java.lang.System.arraycopy(fArr, 0, fArr2, 0, i9);
            this.array = fArr2;
        }
        float[] fArr3 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        fArr3[i10] = f9;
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
        if (!(obj instanceof com.google.protobuf.FloatArrayList)) {
            return super.equals(obj);
        }
        com.google.protobuf.FloatArrayList floatArrayList = (com.google.protobuf.FloatArrayList) obj;
        if (this.size != floatArrayList.size) {
            return false;
        }
        float[] fArr = floatArrayList.array;
        for (int i9 = 0; i9 < this.size; i9++) {
            if (java.lang.Float.floatToIntBits(this.array[i9]) != java.lang.Float.floatToIntBits(fArr[i9])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float getFloat(int i9) {
        ensureIndexInRange(i9);
        return this.array[i9];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.size; i10++) {
            i9 = (i9 * 31) + java.lang.Float.floatToIntBits(this.array[i10]);
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Float)) {
            return -1;
        }
        float floatValue = ((java.lang.Float) obj).floatValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.array[i9] == floatValue) {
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
        float[] fArr = this.array;
        java.lang.System.arraycopy(fArr, i10, fArr, i9, this.size - i10);
        this.size -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public float setFloat(int i9, float f9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        float[] fArr = this.array;
        float f10 = fArr[i9];
        fArr[i9] = f9;
        return f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private FloatArrayList(float[] fArr, int i9) {
        this.array = fArr;
        this.size = i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Float get(int i9) {
        return java.lang.Float.valueOf(getFloat(i9));
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.protobuf.Internal.ProtobufList<java.lang.Float> mutableCopyWithCapacity2(int i9) {
        if (i9 >= this.size) {
            return new com.google.protobuf.FloatArrayList(java.util.Arrays.copyOf(this.array, i9), this.size);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Float remove(int i9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        float[] fArr = this.array;
        float f9 = fArr[i9];
        if (i9 < this.size - 1) {
            java.lang.System.arraycopy(fArr, i9 + 1, fArr, i9, (r2 - i9) - 1);
        }
        this.size--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Float.valueOf(f9);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Float set(int i9, java.lang.Float f9) {
        return java.lang.Float.valueOf(setFloat(i9, f9.floatValue()));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Float f9) {
        addFloat(f9.floatValue());
        return true;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Float f9) {
        addFloat(i9, f9.floatValue());
    }

    private void addFloat(int i9, float f9) {
        int i10;
        ensureIsMutable();
        if (i9 >= 0 && i9 <= (i10 = this.size)) {
            float[] fArr = this.array;
            if (i10 < fArr.length) {
                java.lang.System.arraycopy(fArr, i9, fArr, i9 + 1, i10 - i9);
            } else {
                float[] fArr2 = new float[((i10 * 3) / 2) + 1];
                java.lang.System.arraycopy(fArr, 0, fArr2, 0, i9);
                java.lang.System.arraycopy(this.array, i9, fArr2, i9 + 1, this.size - i9);
                this.array = fArr2;
            }
            this.array[i9] = f9;
            this.size++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
    }
}
