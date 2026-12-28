package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.a1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1190a1 extends com.google.android.gms.internal.drive.AbstractC1225m0 implements com.google.android.gms.internal.drive.InterfaceC1193b1, java.util.RandomAccess {

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.C1190a1 f17034c;

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.InterfaceC1193b1 f17035d;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f17036b;

    static {
        com.google.android.gms.internal.drive.C1190a1 c1190a1 = new com.google.android.gms.internal.drive.C1190a1();
        f17034c = c1190a1;
        c1190a1.A1();
        f17035d = c1190a1;
    }

    public C1190a1() {
        this(10);
    }

    private static java.lang.String c(java.lang.Object obj) {
        return obj instanceof java.lang.String ? (java.lang.String) obj : obj instanceof com.google.android.gms.internal.drive.AbstractC1234p0 ? ((com.google.android.gms.internal.drive.AbstractC1234p0) obj).j() : com.google.android.gms.internal.drive.U0.g((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1193b1
    public final java.lang.Object V1(int i9) {
        return this.f17036b.get(i9);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1193b1
    public final com.google.android.gms.internal.drive.InterfaceC1193b1 Y1() {
        return g1() ? new com.google.android.gms.internal.drive.X1(this) : this;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1193b1
    public final java.util.List Z() {
        return j$.util.DesugarCollections.unmodifiableList(this.f17036b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i9, java.lang.Object obj) {
        b();
        this.f17036b.add(i9, (java.lang.String) obj);
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.f17036b.clear();
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(java.lang.Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, com.google.android.gms.internal.drive.V0
    public final /* bridge */ /* synthetic */ boolean g1() {
        return super.g1();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object get(int i9) {
        java.lang.Object obj = this.f17036b.get(i9);
        if (obj instanceof java.lang.String) {
            return (java.lang.String) obj;
        }
        if (obj instanceof com.google.android.gms.internal.drive.AbstractC1234p0) {
            com.google.android.gms.internal.drive.AbstractC1234p0 abstractC1234p0 = (com.google.android.gms.internal.drive.AbstractC1234p0) obj;
            java.lang.String j9 = abstractC1234p0.j();
            if (abstractC1234p0.k()) {
                this.f17036b.set(i9, j9);
            }
            return j9;
        }
        byte[] bArr = (byte[]) obj;
        java.lang.String g9 = com.google.android.gms.internal.drive.U0.g(bArr);
        if (com.google.android.gms.internal.drive.U0.e(bArr)) {
            this.f17036b.set(i9, g9);
        }
        return g9;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(java.lang.Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(java.util.Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(java.util.Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object set(int i9, java.lang.Object obj) {
        b();
        return c(this.f17036b.set(i9, (java.lang.String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17036b.size();
    }

    @Override // com.google.android.gms.internal.drive.V0
    public final /* synthetic */ com.google.android.gms.internal.drive.V0 w1(int i9) {
        if (i9 < size()) {
            throw new java.lang.IllegalArgumentException();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(i9);
        arrayList.addAll(this.f17036b);
        return new com.google.android.gms.internal.drive.C1190a1(arrayList);
    }

    public C1190a1(int i9) {
        this(new java.util.ArrayList(i9));
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1225m0, java.util.AbstractList, java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        b();
        if (collection instanceof com.google.android.gms.internal.drive.InterfaceC1193b1) {
            collection = ((com.google.android.gms.internal.drive.InterfaceC1193b1) collection).Z();
        }
        boolean addAll = this.f17036b.addAll(i9, collection);
        ((java.util.AbstractList) this).modCount++;
        return addAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object remove(int i9) {
        b();
        java.lang.Object remove = this.f17036b.remove(i9);
        ((java.util.AbstractList) this).modCount++;
        return c(remove);
    }

    private C1190a1(java.util.ArrayList arrayList) {
        this.f17036b = arrayList;
    }
}
