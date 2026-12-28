package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class G5 extends com.google.android.gms.internal.measurement.AbstractC1419r4 implements java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.Object[] f17359d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.internal.measurement.G5 f17360e;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object[] f17361b;

    /* renamed from: c, reason: collision with root package name */
    private int f17362c;

    static {
        java.lang.Object[] objArr = new java.lang.Object[0];
        f17359d = objArr;
        f17360e = new com.google.android.gms.internal.measurement.G5(objArr, 0, false);
    }

    private G5(java.lang.Object[] objArr, int i9, boolean z9) {
        super(z9);
        this.f17361b = objArr;
        this.f17362c = i9;
    }

    public static com.google.android.gms.internal.measurement.G5 c() {
        return f17360e;
    }

    private static int e(int i9) {
        return java.lang.Math.max(((i9 * 3) / 2) + 1, 10);
    }

    private final java.lang.String f(int i9) {
        return "Index:" + i9 + ", Size:" + this.f17362c;
    }

    private final void g(int i9) {
        if (i9 < 0 || i9 >= this.f17362c) {
            throw new java.lang.IndexOutOfBoundsException(f(i9));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i9, java.lang.Object obj) {
        int i10;
        b();
        if (i9 < 0 || i9 > (i10 = this.f17362c)) {
            throw new java.lang.IndexOutOfBoundsException(f(i9));
        }
        int i11 = i9 + 1;
        java.lang.Object[] objArr = this.f17361b;
        int length = objArr.length;
        if (i10 < length) {
            java.lang.System.arraycopy(objArr, i9, objArr, i11, i10 - i9);
        } else {
            java.lang.Object[] objArr2 = new java.lang.Object[e(length)];
            java.lang.System.arraycopy(this.f17361b, 0, objArr2, 0, i9);
            java.lang.System.arraycopy(this.f17361b, i9, objArr2, i11, this.f17362c - i9);
            this.f17361b = objArr2;
        }
        this.f17361b[i9] = obj;
        this.f17362c++;
        ((java.util.AbstractList) this).modCount++;
    }

    final void d(int i9) {
        int length = this.f17361b.length;
        if (i9 <= length) {
            return;
        }
        if (length == 0) {
            this.f17361b = new java.lang.Object[java.lang.Math.max(i9, 10)];
            return;
        }
        while (length < i9) {
            length = e(length);
        }
        this.f17361b = java.util.Arrays.copyOf(this.f17361b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object get(int i9) {
        g(i9);
        return this.f17361b[i9];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1316f5
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC1316f5 o(int i9) {
        if (i9 >= this.f17362c) {
            return new com.google.android.gms.internal.measurement.G5(i9 == 0 ? f17359d : java.util.Arrays.copyOf(this.f17361b, i9), this.f17362c, true);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1419r4, java.util.AbstractList, java.util.List
    public final java.lang.Object remove(int i9) {
        b();
        g(i9);
        java.lang.Object[] objArr = this.f17361b;
        java.lang.Object obj = objArr[i9];
        if (i9 < this.f17362c - 1) {
            java.lang.System.arraycopy(objArr, i9 + 1, objArr, i9, (r2 - i9) - 1);
        }
        this.f17362c--;
        ((java.util.AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        b();
        g(i9);
        java.lang.Object[] objArr = this.f17361b;
        java.lang.Object obj2 = objArr[i9];
        objArr[i9] = obj;
        ((java.util.AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17362c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(java.lang.Object obj) {
        b();
        int i9 = this.f17362c;
        int length = this.f17361b.length;
        if (i9 == length) {
            this.f17361b = java.util.Arrays.copyOf(this.f17361b, e(length));
        }
        java.lang.Object[] objArr = this.f17361b;
        int i10 = this.f17362c;
        this.f17362c = i10 + 1;
        objArr[i10] = obj;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }
}
