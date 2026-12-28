package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class ProtobufArrayList<E> extends com.google.protobuf.AbstractProtobufList<E> implements java.util.RandomAccess {
    private static final com.google.protobuf.ProtobufArrayList<java.lang.Object> EMPTY_LIST;
    private E[] array;
    private int size;

    static {
        com.google.protobuf.ProtobufArrayList<java.lang.Object> protobufArrayList = new com.google.protobuf.ProtobufArrayList<>(new java.lang.Object[0], 0);
        EMPTY_LIST = protobufArrayList;
        protobufArrayList.makeImmutable();
    }

    ProtobufArrayList() {
        this(new java.lang.Object[10], 0);
    }

    private static <E> E[] createArray(int i9) {
        return (E[]) new java.lang.Object[i9];
    }

    public static <E> com.google.protobuf.ProtobufArrayList<E> emptyList() {
        return (com.google.protobuf.ProtobufArrayList<E>) EMPTY_LIST;
    }

    private void ensureIndexInRange(int i9) {
        if (i9 < 0 || i9 >= this.size) {
            throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
        }
    }

    private java.lang.String makeOutOfBoundsExceptionMessage(int i9) {
        return "Index:" + i9 + ", Size:" + this.size;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e9) {
        ensureIsMutable();
        int i9 = this.size;
        E[] eArr = this.array;
        if (i9 == eArr.length) {
            this.array = (E[]) java.util.Arrays.copyOf(eArr, ((i9 * 3) / 2) + 1);
        }
        E[] eArr2 = this.array;
        int i10 = this.size;
        this.size = i10 + 1;
        eArr2[i10] = e9;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i9) {
        ensureIndexInRange(i9);
        return this.array[i9];
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E remove(int i9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        E[] eArr = this.array;
        E e9 = eArr[i9];
        if (i9 < this.size - 1) {
            java.lang.System.arraycopy(eArr, i9 + 1, eArr, i9, (r2 - i9) - 1);
        }
        this.size--;
        ((java.util.AbstractList) this).modCount++;
        return e9;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E set(int i9, E e9) {
        ensureIsMutable();
        ensureIndexInRange(i9);
        E[] eArr = this.array;
        E e10 = eArr[i9];
        eArr[i9] = e9;
        ((java.util.AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    private ProtobufArrayList(E[] eArr, int i9) {
        this.array = eArr;
        this.size = i9;
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    public com.google.protobuf.ProtobufArrayList<E> mutableCopyWithCapacity(int i9) {
        if (i9 >= this.size) {
            return new com.google.protobuf.ProtobufArrayList<>(java.util.Arrays.copyOf(this.array, i9), this.size);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, E e9) {
        int i10;
        ensureIsMutable();
        if (i9 >= 0 && i9 <= (i10 = this.size)) {
            E[] eArr = this.array;
            if (i10 < eArr.length) {
                java.lang.System.arraycopy(eArr, i9, eArr, i9 + 1, i10 - i9);
            } else {
                E[] eArr2 = (E[]) createArray(((i10 * 3) / 2) + 1);
                java.lang.System.arraycopy(this.array, 0, eArr2, 0, i9);
                java.lang.System.arraycopy(this.array, i9, eArr2, i9 + 1, this.size - i9);
                this.array = eArr2;
            }
            this.array[i9] = e9;
            this.size++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(i9));
    }
}
