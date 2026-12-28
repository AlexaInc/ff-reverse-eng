package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class C extends com.google.crypto.tink.shaded.protobuf.AbstractC1813c implements com.google.crypto.tink.shaded.protobuf.D, java.util.RandomAccess {

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.C f21517c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.D f21518d;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f21519b;

    static {
        com.google.crypto.tink.shaded.protobuf.C c9 = new com.google.crypto.tink.shaded.protobuf.C();
        f21517c = c9;
        c9.makeImmutable();
        f21518d = c9;
    }

    public C() {
        this(10);
    }

    private static java.lang.String d(java.lang.Object obj) {
        return obj instanceof java.lang.String ? (java.lang.String) obj : obj instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1818h ? ((com.google.crypto.tink.shaded.protobuf.AbstractC1818h) obj).x() : com.google.crypto.tink.shaded.protobuf.AbstractC1835z.i((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public void J1(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        b();
        this.f21519b.add(abstractC1818h);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i9, java.lang.String str) {
        b();
        this.f21519b.add(i9, str);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        b();
        this.f21519b.clear();
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.lang.String get(int i9) {
        java.lang.Object obj = this.f21519b.get(i9);
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        if (obj instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1818h) {
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h = (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) obj;
            java.lang.String x9 = abstractC1818h.x();
            if (abstractC1818h.l()) {
                this.f21519b.set(i9, x9);
            }
            return x9;
        }
        byte[] bArr = (byte[]) obj;
        java.lang.String i10 = com.google.crypto.tink.shaded.protobuf.AbstractC1835z.i(bArr);
        if (com.google.crypto.tink.shaded.protobuf.AbstractC1835z.g(bArr)) {
            this.f21519b.set(i9, i10);
        }
        return i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(java.lang.Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public com.google.crypto.tink.shaded.protobuf.C mutableCopyWithCapacity(int i9) {
        if (i9 < size()) {
            throw new java.lang.IllegalArgumentException();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i9);
        arrayList.addAll(this.f21519b);
        return new com.google.crypto.tink.shaded.protobuf.C(arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.List
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public java.lang.String remove(int i9) {
        b();
        java.lang.Object remove = this.f21519b.remove(i9);
        ((java.util.AbstractList) this).modCount++;
        return d(remove);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public java.lang.Object getRaw(int i9) {
        return this.f21519b.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public java.util.List getUnderlyingElements() {
        return j$.util.DesugarCollections.unmodifiableList(this.f21519b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public com.google.crypto.tink.shaded.protobuf.D getUnmodifiableView() {
        return isModifiable() ? new com.google.crypto.tink.shaded.protobuf.n0(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public java.lang.String set(int i9, java.lang.String str) {
        b();
        return d(this.f21519b.set(i9, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(java.util.Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(java.util.Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21519b.size();
    }

    public C(int i9) {
        this(new java.util.ArrayList(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.List
    public boolean addAll(int i9, java.util.Collection collection) {
        b();
        if (collection instanceof com.google.crypto.tink.shaded.protobuf.D) {
            collection = ((com.google.crypto.tink.shaded.protobuf.D) collection).getUnderlyingElements();
        }
        boolean addAll = this.f21519b.addAll(i9, collection);
        ((java.util.AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(java.lang.Object obj) {
        return super.remove(obj);
    }

    private C(java.util.ArrayList arrayList) {
        this.f21519b = arrayList;
    }
}
