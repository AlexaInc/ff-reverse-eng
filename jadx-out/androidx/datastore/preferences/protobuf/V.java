package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V extends androidx.datastore.preferences.protobuf.AbstractC0812c implements java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final androidx.datastore.preferences.protobuf.V f9431d = new androidx.datastore.preferences.protobuf.V(new java.lang.Object[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f9432b;

    /* renamed from: c, reason: collision with root package name */
    private int f9433c;

    private V(java.lang.Object[] objArr, int i9, boolean z9) {
        super(z9);
        this.f9432b = objArr;
        this.f9433c = i9;
    }

    private static java.lang.Object[] c(int i9) {
        return new java.lang.Object[i9];
    }

    public static androidx.datastore.preferences.protobuf.V d() {
        return f9431d;
    }

    private void e(int i9) {
        if (i9 < 0 || i9 >= this.f9433c) {
            throw new java.lang.IndexOutOfBoundsException(f(i9));
        }
    }

    private java.lang.String f(int i9) {
        return "Index:" + i9 + ", Size:" + this.f9433c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Object obj) {
        b();
        int i9 = this.f9433c;
        java.lang.Object[] objArr = this.f9432b;
        if (i9 == objArr.length) {
            this.f9432b = java.util.Arrays.copyOf(objArr, ((i9 * 3) / 2) + 1);
        }
        java.lang.Object[] objArr2 = this.f9432b;
        int i10 = this.f9433c;
        this.f9433c = i10 + 1;
        objArr2[i10] = obj;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0829u.b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public androidx.datastore.preferences.protobuf.V mutableCopyWithCapacity(int i9) {
        if (i9 >= this.f9433c) {
            return new androidx.datastore.preferences.protobuf.V(java.util.Arrays.copyOf(this.f9432b, i9), this.f9433c, true);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Object get(int i9) {
        e(i9);
        return this.f9432b[i9];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0812c, java.util.AbstractList, java.util.List
    public java.lang.Object remove(int i9) {
        b();
        e(i9);
        java.lang.Object[] objArr = this.f9432b;
        java.lang.Object obj = objArr[i9];
        if (i9 < this.f9433c - 1) {
            java.lang.System.arraycopy(objArr, i9 + 1, objArr, i9, (r2 - i9) - 1);
        }
        this.f9433c--;
        ((java.util.AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Object set(int i9, java.lang.Object obj) {
        b();
        e(i9);
        java.lang.Object[] objArr = this.f9432b;
        java.lang.Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((java.util.AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f9433c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Object obj) {
        int i10;
        b();
        if (i9 >= 0 && i9 <= (i10 = this.f9433c)) {
            java.lang.Object[] objArr = this.f9432b;
            if (i10 < objArr.length) {
                java.lang.System.arraycopy(objArr, i9, objArr, i9 + 1, i10 - i9);
            } else {
                java.lang.Object[] c9 = c(((i10 * 3) / 2) + 1);
                java.lang.System.arraycopy(this.f9432b, 0, c9, 0, i9);
                java.lang.System.arraycopy(this.f9432b, i9, c9, i9 + 1, this.f9433c - i9);
                this.f9432b = c9;
            }
            this.f9432b[i9] = obj;
            this.f9433c++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(f(i9));
    }
}
