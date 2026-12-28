package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LazyStringArrayList extends com.google.protobuf.AbstractProtobufList<java.lang.String> implements com.google.protobuf.LazyStringList, java.util.RandomAccess {
    public static final com.google.protobuf.LazyStringList EMPTY;
    private static final com.google.protobuf.LazyStringArrayList EMPTY_LIST;
    private final java.util.List<java.lang.Object> list;

    private static class ByteArrayListView extends java.util.AbstractList<byte[]> implements java.util.RandomAccess {
        private final com.google.protobuf.LazyStringArrayList list;

        ByteArrayListView(com.google.protobuf.LazyStringArrayList lazyStringArrayList) {
            this.list = lazyStringArrayList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i9, byte[] bArr) {
            this.list.add(i9, bArr);
            ((java.util.AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int i9) {
            return this.list.getByteArray(i9);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int i9) {
            java.lang.String remove = this.list.remove(i9);
            ((java.util.AbstractList) this).modCount++;
            return com.google.protobuf.LazyStringArrayList.asByteArray(remove);
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] set(int i9, byte[] bArr) {
            java.lang.Object andReturn = this.list.setAndReturn(i9, bArr);
            ((java.util.AbstractList) this).modCount++;
            return com.google.protobuf.LazyStringArrayList.asByteArray(andReturn);
        }
    }

    private static class ByteStringListView extends java.util.AbstractList<com.google.protobuf.ByteString> implements java.util.RandomAccess {
        private final com.google.protobuf.LazyStringArrayList list;

        ByteStringListView(com.google.protobuf.LazyStringArrayList lazyStringArrayList) {
            this.list = lazyStringArrayList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i9, com.google.protobuf.ByteString byteString) {
            this.list.add(i9, byteString);
            ((java.util.AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public com.google.protobuf.ByteString get(int i9) {
            return this.list.getByteString(i9);
        }

        @Override // java.util.AbstractList, java.util.List
        public com.google.protobuf.ByteString remove(int i9) {
            java.lang.String remove = this.list.remove(i9);
            ((java.util.AbstractList) this).modCount++;
            return com.google.protobuf.LazyStringArrayList.asByteString(remove);
        }

        @Override // java.util.AbstractList, java.util.List
        public com.google.protobuf.ByteString set(int i9, com.google.protobuf.ByteString byteString) {
            java.lang.Object andReturn = this.list.setAndReturn(i9, byteString);
            ((java.util.AbstractList) this).modCount++;
            return com.google.protobuf.LazyStringArrayList.asByteString(andReturn);
        }
    }

    static {
        com.google.protobuf.LazyStringArrayList lazyStringArrayList = new com.google.protobuf.LazyStringArrayList();
        EMPTY_LIST = lazyStringArrayList;
        lazyStringArrayList.makeImmutable();
        EMPTY = lazyStringArrayList;
    }

    public LazyStringArrayList() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] asByteArray(java.lang.Object obj) {
        return obj instanceof byte[] ? (byte[]) obj : obj instanceof java.lang.String ? com.google.protobuf.Internal.toByteArray((java.lang.String) obj) : ((com.google.protobuf.ByteString) obj).toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.protobuf.ByteString asByteString(java.lang.Object obj) {
        return obj instanceof com.google.protobuf.ByteString ? (com.google.protobuf.ByteString) obj : obj instanceof java.lang.String ? com.google.protobuf.ByteString.copyFromUtf8((java.lang.String) obj) : com.google.protobuf.ByteString.copyFrom((byte[]) obj);
    }

    private static java.lang.String asString(java.lang.Object obj) {
        return obj instanceof java.lang.String ? (java.lang.String) obj : obj instanceof com.google.protobuf.ByteString ? ((com.google.protobuf.ByteString) obj).toStringUtf8() : com.google.protobuf.Internal.toStringUtf8((byte[]) obj);
    }

    static com.google.protobuf.LazyStringArrayList emptyList() {
        return EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.Object setAndReturn(int i9, com.google.protobuf.ByteString byteString) {
        ensureIsMutable();
        return this.list.set(i9, byteString);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends java.lang.String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.LazyStringList
    public boolean addAllByteArray(java.util.Collection<byte[]> collection) {
        ensureIsMutable();
        boolean addAll = this.list.addAll(collection);
        ((java.util.AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.protobuf.LazyStringList
    public boolean addAllByteString(java.util.Collection<? extends com.google.protobuf.ByteString> collection) {
        ensureIsMutable();
        boolean addAll = this.list.addAll(collection);
        ((java.util.AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.protobuf.LazyStringList
    public java.util.List<byte[]> asByteArrayList() {
        return new com.google.protobuf.LazyStringArrayList.ByteArrayListView(this);
    }

    @Override // com.google.protobuf.ProtocolStringList
    public java.util.List<com.google.protobuf.ByteString> asByteStringList() {
        return new com.google.protobuf.LazyStringArrayList.ByteStringListView(this);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ensureIsMutable();
        this.list.clear();
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(java.lang.Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.LazyStringList
    public byte[] getByteArray(int i9) {
        java.lang.Object obj = this.list.get(i9);
        byte[] asByteArray = asByteArray(obj);
        if (asByteArray != obj) {
            this.list.set(i9, asByteArray);
        }
        return asByteArray;
    }

    @Override // com.google.protobuf.LazyStringList
    public com.google.protobuf.ByteString getByteString(int i9) {
        java.lang.Object obj = this.list.get(i9);
        com.google.protobuf.ByteString asByteString = asByteString(obj);
        if (asByteString != obj) {
            this.list.set(i9, asByteString);
        }
        return asByteString;
    }

    @Override // com.google.protobuf.LazyStringList
    public java.lang.Object getRaw(int i9) {
        return this.list.get(i9);
    }

    @Override // com.google.protobuf.LazyStringList
    public java.util.List<?> getUnderlyingElements() {
        return j$.util.DesugarCollections.unmodifiableList(this.list);
    }

    @Override // com.google.protobuf.LazyStringList
    public com.google.protobuf.LazyStringList getUnmodifiableView() {
        return isModifiable() ? new com.google.protobuf.UnmodifiableLazyStringList(this) : this;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.AbstractProtobufList, com.google.protobuf.Internal.ProtobufList
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.protobuf.LazyStringList
    public void mergeFrom(com.google.protobuf.LazyStringList lazyStringList) {
        ensureIsMutable();
        for (java.lang.Object obj : lazyStringList.getUnderlyingElements()) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                this.list.add(java.util.Arrays.copyOf(bArr, bArr.length));
            } else {
                this.list.add(obj);
            }
        }
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(java.util.Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(java.util.Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    public LazyStringArrayList(int i9) {
        this((java.util.ArrayList<java.lang.Object>) new java.util.ArrayList(i9));
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.String str) {
        ensureIsMutable();
        this.list.add(i9, str);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int i9, java.util.Collection<? extends java.lang.String> collection) {
        ensureIsMutable();
        if (collection instanceof com.google.protobuf.LazyStringList) {
            collection = ((com.google.protobuf.LazyStringList) collection).getUnderlyingElements();
        }
        boolean addAll = this.list.addAll(i9, collection);
        ((java.util.AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.String get(int i9) {
        java.lang.Object obj = this.list.get(i9);
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        if (obj instanceof com.google.protobuf.ByteString) {
            com.google.protobuf.ByteString byteString = (com.google.protobuf.ByteString) obj;
            java.lang.String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                this.list.set(i9, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        java.lang.String stringUtf82 = com.google.protobuf.Internal.toStringUtf8(bArr);
        if (com.google.protobuf.Internal.isValidUtf8(bArr)) {
            this.list.set(i9, stringUtf82);
        }
        return stringUtf82;
    }

    @Override // com.google.protobuf.Internal.ProtobufList, com.google.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.protobuf.LazyStringArrayList mutableCopyWithCapacity2(int i9) {
        if (i9 < size()) {
            throw new java.lang.IllegalArgumentException();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i9);
        arrayList.addAll(this.list);
        return new com.google.protobuf.LazyStringArrayList((java.util.ArrayList<java.lang.Object>) arrayList);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(java.lang.Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.String set(int i9, java.lang.String str) {
        ensureIsMutable();
        return asString(this.list.set(i9, str));
    }

    public LazyStringArrayList(com.google.protobuf.LazyStringList lazyStringList) {
        this.list = new java.util.ArrayList(lazyStringList.size());
        addAll(lazyStringList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.Object setAndReturn(int i9, byte[] bArr) {
        ensureIsMutable();
        return this.list.set(i9, bArr);
    }

    @Override // com.google.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.String remove(int i9) {
        ensureIsMutable();
        java.lang.Object remove = this.list.remove(i9);
        ((java.util.AbstractList) this).modCount++;
        return asString(remove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int i9, com.google.protobuf.ByteString byteString) {
        ensureIsMutable();
        this.list.add(i9, byteString);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.LazyStringList
    public void set(int i9, com.google.protobuf.ByteString byteString) {
        setAndReturn(i9, byteString);
    }

    public LazyStringArrayList(java.util.List<java.lang.String> list) {
        this((java.util.ArrayList<java.lang.Object>) new java.util.ArrayList(list));
    }

    @Override // com.google.protobuf.LazyStringList
    public void set(int i9, byte[] bArr) {
        setAndReturn(i9, bArr);
    }

    private LazyStringArrayList(java.util.ArrayList<java.lang.Object> arrayList) {
        this.list = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int i9, byte[] bArr) {
        ensureIsMutable();
        this.list.add(i9, bArr);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.LazyStringList
    public void add(com.google.protobuf.ByteString byteString) {
        ensureIsMutable();
        this.list.add(byteString);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.LazyStringList
    public void add(byte[] bArr) {
        ensureIsMutable();
        this.list.add(bArr);
        ((java.util.AbstractList) this).modCount++;
    }
}
