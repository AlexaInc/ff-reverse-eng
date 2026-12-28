package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1379m5 extends com.google.android.gms.internal.measurement.AbstractC1419r4 implements com.google.android.gms.internal.measurement.E5, com.google.android.gms.internal.measurement.InterfaceC1307e5, java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final long[] f17811d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.internal.measurement.C1379m5 f17812e;

    /* renamed from: b, reason: collision with root package name */
    private long[] f17813b;

    /* renamed from: c, reason: collision with root package name */
    private int f17814c;

    static {
        long[] jArr = new long[0];
        f17811d = jArr;
        f17812e = new com.google.android.gms.internal.measurement.C1379m5(jArr, 0, false);
    }

    private C1379m5(long[] jArr, int i9, boolean z9) {
        super(z9);
        this.f17813b = jArr;
        this.f17814c = i9;
    }

    public static com.google.android.gms.internal.measurement.C1379m5 c() {
        return f17812e;
    }

    private static int f(int i9) {
        return java.lang.Math.max(((i9 * 3) / 2) + 1, 10);
    }

    private final java.lang.String g(int i9) {
        return "Index:" + i9 + ", Size:" + this.f17814c;
    }

    private final void h(int i9) {
        if (i9 < 0 || i9 >= this.f17814c) {
            throw new java.lang.IndexOutOfBoundsException(g(i9));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1316f5
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final com.google.android.gms.internal.measurement.InterfaceC1307e5 o(int i9) {
        if (i9 >= this.f17814c) {
            return new com.google.android.gms.internal.measurement.C1379m5(i9 == 0 ? f17811d : java.util.Arrays.copyOf(this.f17813b, i9), this.f17814c, true);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i9, java.lang.Object obj) {
        int i10;
        long longValue = ((java.lang.Long) obj).longValue();
        b();
        if (i9 < 0 || i9 > (i10 = this.f17814c)) {
            throw new java.lang.IndexOutOfBoundsException(g(i9));
        }
        int i11 = i9 + 1;
        long[] jArr = this.f17813b;
        int length = jArr.length;
        if (i10 < length) {
            java.lang.System.arraycopy(jArr, i9, jArr, i11, i10 - i9);
        } else {
            long[] jArr2 = new long[f(length)];
            java.lang.System.arraycopy(this.f17813b, 0, jArr2, 0, i9);
            java.lang.System.arraycopy(this.f17813b, i9, jArr2, i11, this.f17814c - i9);
            this.f17813b = jArr2;
        }
        this.f17813b[i9] = longValue;
        this.f17814c++;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1419r4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection collection) {
        b();
        byte[] bArr = com.google.android.gms.internal.measurement.AbstractC1325g5.f17717b;
        collection.getClass();
        if (!(collection instanceof com.google.android.gms.internal.measurement.C1379m5)) {
            return super.addAll(collection);
        }
        com.google.android.gms.internal.measurement.C1379m5 c1379m5 = (com.google.android.gms.internal.measurement.C1379m5) collection;
        int i9 = c1379m5.f17814c;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f17814c;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        long[] jArr = this.f17813b;
        if (i11 > jArr.length) {
            this.f17813b = java.util.Arrays.copyOf(jArr, i11);
        }
        java.lang.System.arraycopy(c1379m5.f17813b, 0, this.f17813b, this.f17814c, c1379m5.f17814c);
        this.f17814c = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(long j9) {
        b();
        int i9 = this.f17814c;
        int length = this.f17813b.length;
        if (i9 == length) {
            long[] jArr = new long[f(length)];
            java.lang.System.arraycopy(this.f17813b, 0, jArr, 0, this.f17814c);
            this.f17813b = jArr;
        }
        long[] jArr2 = this.f17813b;
        int i10 = this.f17814c;
        this.f17814c = i10 + 1;
        jArr2[i10] = j9;
    }

    final void e(int i9) {
        int length = this.f17813b.length;
        if (i9 <= length) {
            return;
        }
        if (length == 0) {
            this.f17813b = new long[java.lang.Math.max(i9, 10)];
            return;
        }
        while (length < i9) {
            length = f(length);
        }
        this.f17813b = java.util.Arrays.copyOf(this.f17813b, length);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1419r4, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.measurement.C1379m5)) {
            return super.equals(obj);
        }
        com.google.android.gms.internal.measurement.C1379m5 c1379m5 = (com.google.android.gms.internal.measurement.C1379m5) obj;
        if (this.f17814c != c1379m5.f17814c) {
            return false;
        }
        long[] jArr = c1379m5.f17813b;
        for (int i9 = 0; i9 < this.f17814c; i9++) {
            if (this.f17813b[i9] != jArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object get(int i9) {
        h(i9);
        return java.lang.Long.valueOf(this.f17813b[i9]);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1419r4, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.f17814c; i10++) {
            long j9 = this.f17813b[i10];
            byte[] bArr = com.google.android.gms.internal.measurement.AbstractC1325g5.f17717b;
            i9 = (i9 * 31) + ((int) (j9 ^ (j9 >>> 32)));
        }
        return i9;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1307e5
    public final long i(int i9) {
        h(i9);
        return this.f17813b[i9];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Long)) {
            return -1;
        }
        long longValue = ((java.lang.Long) obj).longValue();
        int i9 = this.f17814c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f17813b[i10] == longValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1419r4, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int i9) {
        b();
        h(i9);
        long[] jArr = this.f17813b;
        long j9 = jArr[i9];
        if (i9 < this.f17814c - 1) {
            java.lang.System.arraycopy(jArr, i9 + 1, jArr, i9, (r3 - i9) - 1);
        }
        this.f17814c--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Long.valueOf(j9);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i9, int i10) {
        b();
        if (i10 < i9) {
            throw new java.lang.IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f17813b;
        java.lang.System.arraycopy(jArr, i10, jArr, i9, this.f17814c - i10);
        this.f17814c -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object set(int i9, java.lang.Object obj) {
        long longValue = ((java.lang.Long) obj).longValue();
        b();
        h(i9);
        long[] jArr = this.f17813b;
        long j9 = jArr[i9];
        jArr[i9] = longValue;
        return java.lang.Long.valueOf(j9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17814c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object obj) {
        d(((java.lang.Long) obj).longValue());
        return true;
    }
}
