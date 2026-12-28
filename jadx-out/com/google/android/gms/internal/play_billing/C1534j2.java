package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.j2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1534j2 extends com.google.android.gms.internal.play_billing.X0 implements java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.Object[] f18582d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.C1534j2 f18583e;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f18584b;

    /* renamed from: c, reason: collision with root package name */
    private int f18585c;

    static {
        java.lang.Object[] objArr = new java.lang.Object[0];
        f18582d = objArr;
        f18583e = new com.google.android.gms.internal.play_billing.C1534j2(objArr, 0, false);
    }

    private C1534j2(java.lang.Object[] objArr, int i9, boolean z9) {
        super(z9);
        this.f18584b = objArr;
        this.f18585c = i9;
    }

    public static com.google.android.gms.internal.play_billing.C1534j2 c() {
        return f18583e;
    }

    private static int e(int i9) {
        return java.lang.Math.max(((i9 * 3) / 2) + 1, 10);
    }

    private final java.lang.String f(int i9) {
        return "Index:" + i9 + ", Size:" + this.f18585c;
    }

    private final void g(int i9) {
        if (i9 < 0 || i9 >= this.f18585c) {
            throw new java.lang.IndexOutOfBoundsException(f(i9));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, java.lang.Object obj) {
        int i10;
        b();
        if (i9 < 0 || i9 > (i10 = this.f18585c)) {
            throw new java.lang.IndexOutOfBoundsException(f(i9));
        }
        int i11 = i9 + 1;
        java.lang.Object[] objArr = this.f18584b;
        int length = objArr.length;
        if (i10 < length) {
            java.lang.System.arraycopy(objArr, i9, objArr, i11, i10 - i9);
        } else {
            java.lang.Object[] objArr2 = new java.lang.Object[e(length)];
            java.lang.System.arraycopy(this.f18584b, 0, objArr2, 0, i9);
            java.lang.System.arraycopy(this.f18584b, i9, objArr2, i11, this.f18585c - i9);
            this.f18584b = objArr2;
        }
        this.f18584b[i9] = obj;
        this.f18585c++;
        ((java.util.AbstractList) this).modCount++;
    }

    final void d(int i9) {
        int length = this.f18584b.length;
        if (i9 <= length) {
            return;
        }
        if (length == 0) {
            this.f18584b = new java.lang.Object[java.lang.Math.max(i9, 10)];
            return;
        }
        while (length < i9) {
            length = e(length);
        }
        this.f18584b = java.util.Arrays.copyOf(this.f18584b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int i9) {
        g(i9);
        return this.f18584b[i9];
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.K1 o(int i9) {
        if (i9 >= this.f18585c) {
            return new com.google.android.gms.internal.play_billing.C1534j2(i9 == 0 ? f18582d : java.util.Arrays.copyOf(this.f18584b, i9), this.f18585c, true);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int i9) {
        b();
        g(i9);
        java.lang.Object[] objArr = this.f18584b;
        java.lang.Object obj = objArr[i9];
        if (i9 < this.f18585c - 1) {
            java.lang.System.arraycopy(objArr, i9 + 1, objArr, i9, (r2 - i9) - 1);
        }
        this.f18585c--;
        ((java.util.AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        b();
        g(i9);
        java.lang.Object[] objArr = this.f18584b;
        java.lang.Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((java.util.AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18585c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object obj) {
        b();
        int i9 = this.f18585c;
        int length = this.f18584b.length;
        if (i9 == length) {
            this.f18584b = java.util.Arrays.copyOf(this.f18584b, e(length));
        }
        java.lang.Object[] objArr = this.f18584b;
        int i10 = this.f18585c;
        this.f18585c = i10 + 1;
        objArr[i10] = obj;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }
}
