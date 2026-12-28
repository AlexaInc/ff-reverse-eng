package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b0 extends com.google.crypto.tink.shaded.protobuf.AbstractC1813c implements java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.b0 f21563d;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f21564b;

    /* renamed from: c, reason: collision with root package name */
    private int f21565c;

    static {
        com.google.crypto.tink.shaded.protobuf.b0 b0Var = new com.google.crypto.tink.shaded.protobuf.b0(new java.lang.Object[0], 0);
        f21563d = b0Var;
        b0Var.makeImmutable();
    }

    private b0(java.lang.Object[] objArr, int i9) {
        this.f21564b = objArr;
        this.f21565c = i9;
    }

    private static java.lang.Object[] c(int i9) {
        return new java.lang.Object[i9];
    }

    public static com.google.crypto.tink.shaded.protobuf.b0 d() {
        return f21563d;
    }

    private void e(int i9) {
        if (i9 < 0 || i9 >= this.f21565c) {
            throw new java.lang.IndexOutOfBoundsException(f(i9));
        }
    }

    private java.lang.String f(int i9) {
        return "Index:" + i9 + ", Size:" + this.f21565c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Object obj) {
        b();
        int i9 = this.f21565c;
        java.lang.Object[] objArr = this.f21564b;
        if (i9 == objArr.length) {
            this.f21564b = java.util.Arrays.copyOf(objArr, ((i9 * 3) / 2) + 1);
        }
        java.lang.Object[] objArr2 = this.f21564b;
        int i10 = this.f21565c;
        this.f21565c = i10 + 1;
        objArr2[i10] = obj;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1835z.d
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public com.google.crypto.tink.shaded.protobuf.b0 mutableCopyWithCapacity(int i9) {
        if (i9 >= this.f21565c) {
            return new com.google.crypto.tink.shaded.protobuf.b0(java.util.Arrays.copyOf(this.f21564b, i9), this.f21565c);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Object get(int i9) {
        e(i9);
        return this.f21564b[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC1813c, java.util.AbstractList, java.util.List
    public java.lang.Object remove(int i9) {
        b();
        e(i9);
        java.lang.Object[] objArr = this.f21564b;
        java.lang.Object obj = objArr[i9];
        if (i9 < this.f21565c - 1) {
            java.lang.System.arraycopy(objArr, i9 + 1, objArr, i9, (r2 - i9) - 1);
        }
        this.f21565c--;
        ((java.util.AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Object set(int i9, java.lang.Object obj) {
        b();
        e(i9);
        java.lang.Object[] objArr = this.f21564b;
        java.lang.Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((java.util.AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21565c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i9, java.lang.Object obj) {
        int i10;
        b();
        if (i9 >= 0 && i9 <= (i10 = this.f21565c)) {
            java.lang.Object[] objArr = this.f21564b;
            if (i10 < objArr.length) {
                java.lang.System.arraycopy(objArr, i9, objArr, i9 + 1, i10 - i9);
            } else {
                java.lang.Object[] c9 = c(((i10 * 3) / 2) + 1);
                java.lang.System.arraycopy(this.f21564b, 0, c9, 0, i9);
                java.lang.System.arraycopy(this.f21564b, i9, c9, i9 + 1, this.f21565c - i9);
                this.f21564b = c9;
            }
            this.f21564b[i9] = obj;
            this.f21565c++;
            ((java.util.AbstractList) this).modCount++;
            return;
        }
        throw new java.lang.IndexOutOfBoundsException(f(i9));
    }
}
