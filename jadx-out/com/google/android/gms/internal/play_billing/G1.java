package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class G1 extends com.google.android.gms.internal.play_billing.X0 implements com.google.android.gms.internal.play_billing.J1, java.util.RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f18290d;

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.G1 f18291e;

    /* renamed from: b, reason: collision with root package name */
    private int[] f18292b;

    /* renamed from: c, reason: collision with root package name */
    private int f18293c;

    static {
        int[] iArr = new int[0];
        f18290d = iArr;
        f18291e = new com.google.android.gms.internal.play_billing.G1(iArr, 0, false);
    }

    private G1(int[] iArr, int i9, boolean z9) {
        super(z9);
        this.f18292b = iArr;
        this.f18293c = i9;
    }

    public static com.google.android.gms.internal.play_billing.G1 d() {
        return f18291e;
    }

    private static int g(int i9) {
        return java.lang.Math.max(((i9 * 3) / 2) + 1, 10);
    }

    private final java.lang.String h(int i9) {
        return "Index:" + i9 + ", Size:" + this.f18293c;
    }

    private final void j(int i9) {
        if (i9 < 0 || i9 >= this.f18293c) {
            throw new java.lang.IndexOutOfBoundsException(h(i9));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i9, java.lang.Object obj) {
        int i10;
        int intValue = ((java.lang.Integer) obj).intValue();
        b();
        if (i9 < 0 || i9 > (i10 = this.f18293c)) {
            throw new java.lang.IndexOutOfBoundsException(h(i9));
        }
        int i11 = i9 + 1;
        int[] iArr = this.f18292b;
        int length = iArr.length;
        if (i10 < length) {
            java.lang.System.arraycopy(iArr, i9, iArr, i11, i10 - i9);
        } else {
            int[] iArr2 = new int[g(length)];
            java.lang.System.arraycopy(this.f18292b, 0, iArr2, 0, i9);
            java.lang.System.arraycopy(this.f18292b, i9, iArr2, i11, this.f18293c - i9);
            this.f18292b = iArr2;
        }
        this.f18292b[i9] = intValue;
        this.f18293c++;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection collection) {
        b();
        byte[] bArr = com.google.android.gms.internal.play_billing.L1.f18324b;
        collection.getClass();
        if (!(collection instanceof com.google.android.gms.internal.play_billing.G1)) {
            return super.addAll(collection);
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) collection;
        int i9 = g12.f18293c;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f18293c;
        if (com.google.protobuf.Reader.READ_DONE - i10 < i9) {
            throw new java.lang.OutOfMemoryError();
        }
        int i11 = i10 + i9;
        int[] iArr = this.f18292b;
        if (i11 > iArr.length) {
            this.f18292b = java.util.Arrays.copyOf(iArr, i11);
        }
        java.lang.System.arraycopy(g12.f18292b, 0, this.f18292b, this.f18293c, g12.f18293c);
        this.f18293c = i11;
        ((java.util.AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i9) {
        j(i9);
        return this.f18292b[i9];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i9) {
        b();
        int i10 = this.f18293c;
        int length = this.f18292b.length;
        if (i10 == length) {
            int[] iArr = new int[g(length)];
            java.lang.System.arraycopy(this.f18292b, 0, iArr, 0, this.f18293c);
            this.f18292b = iArr;
        }
        int[] iArr2 = this.f18292b;
        int i11 = this.f18293c;
        this.f18293c = i11 + 1;
        iArr2[i11] = i9;
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.play_billing.G1)) {
            return super.equals(obj);
        }
        com.google.android.gms.internal.play_billing.G1 g12 = (com.google.android.gms.internal.play_billing.G1) obj;
        if (this.f18293c != g12.f18293c) {
            return false;
        }
        int[] iArr = g12.f18292b;
        for (int i9 = 0; i9 < this.f18293c; i9++) {
            if (this.f18292b[i9] != iArr[i9]) {
                return false;
            }
        }
        return true;
    }

    final void f(int i9) {
        int length = this.f18292b.length;
        if (i9 <= length) {
            return;
        }
        if (length == 0) {
            this.f18292b = new int[java.lang.Math.max(i9, 10)];
            return;
        }
        while (length < i9) {
            length = g(length);
        }
        this.f18292b = java.util.Arrays.copyOf(this.f18292b, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ java.lang.Object get(int i9) {
        j(i9);
        return java.lang.Integer.valueOf(this.f18292b[i9]);
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.f18293c; i10++) {
            i9 = (i9 * 31) + this.f18292b[i10];
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(java.lang.Object obj) {
        if (!(obj instanceof java.lang.Integer)) {
            return -1;
        }
        int intValue = ((java.lang.Integer) obj).intValue();
        int i9 = this.f18293c;
        for (int i10 = 0; i10 < i9; i10++) {
            if (this.f18292b[i10] == intValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.play_billing.K1
    public final /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.K1 o(int i9) {
        if (i9 >= this.f18293c) {
            return new com.google.android.gms.internal.play_billing.G1(i9 == 0 ? f18290d : java.util.Arrays.copyOf(this.f18292b, i9), this.f18293c, true);
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.play_billing.X0, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object remove(int i9) {
        b();
        j(i9);
        int[] iArr = this.f18292b;
        int i10 = iArr[i9];
        if (i9 < this.f18293c - 1) {
            java.lang.System.arraycopy(iArr, i9 + 1, iArr, i9, (r2 - i9) - 1);
        }
        this.f18293c--;
        ((java.util.AbstractList) this).modCount++;
        return java.lang.Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i9, int i10) {
        b();
        if (i10 < i9) {
            throw new java.lang.IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f18292b;
        java.lang.System.arraycopy(iArr, i10, iArr, i9, this.f18293c - i10);
        this.f18293c -= i10 - i9;
        ((java.util.AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ java.lang.Object set(int i9, java.lang.Object obj) {
        int intValue = ((java.lang.Integer) obj).intValue();
        b();
        j(i9);
        int[] iArr = this.f18292b;
        int i10 = iArr[i9];
        iArr[i9] = intValue;
        return java.lang.Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18293c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(java.lang.Object obj) {
        e(((java.lang.Integer) obj).intValue());
        return true;
    }
}
