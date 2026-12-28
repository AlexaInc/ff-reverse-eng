package F;

/* loaded from: /home/user/ff_apk/classes.dex */
class g implements F.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object[] f667a;

    /* renamed from: b, reason: collision with root package name */
    private int f668b;

    g(int i9) {
        if (i9 <= 0) {
            throw new java.lang.IllegalArgumentException("The max pool size must be > 0");
        }
        this.f667a = new java.lang.Object[i9];
    }

    @Override // F.f
    public boolean a(java.lang.Object obj) {
        int i9 = this.f668b;
        java.lang.Object[] objArr = this.f667a;
        if (i9 >= objArr.length) {
            return false;
        }
        objArr[i9] = obj;
        this.f668b = i9 + 1;
        return true;
    }

    @Override // F.f
    public java.lang.Object b() {
        int i9 = this.f668b;
        if (i9 <= 0) {
            return null;
        }
        int i10 = i9 - 1;
        java.lang.Object[] objArr = this.f667a;
        java.lang.Object obj = objArr[i10];
        objArr[i10] = null;
        this.f668b = i9 - 1;
        return obj;
    }

    @Override // F.f
    public void c(java.lang.Object[] objArr, int i9) {
        if (i9 > objArr.length) {
            i9 = objArr.length;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            java.lang.Object obj = objArr[i10];
            int i11 = this.f668b;
            java.lang.Object[] objArr2 = this.f667a;
            if (i11 < objArr2.length) {
                objArr2[i11] = obj;
                this.f668b = i11 + 1;
            }
        }
    }
}
