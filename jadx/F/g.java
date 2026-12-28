package F;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class g implements f {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f445a;

    /* renamed from: b, reason: collision with root package name */
    private int f446b;

    g(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f445a = new Object[i5];
    }

    @Override // F.f
    public boolean a(Object obj) {
        int i5 = this.f446b;
        Object[] objArr = this.f445a;
        if (i5 >= objArr.length) {
            return false;
        }
        objArr[i5] = obj;
        this.f446b = i5 + 1;
        return true;
    }

    @Override // F.f
    public Object b() {
        int i5 = this.f446b;
        if (i5 <= 0) {
            return null;
        }
        int i6 = i5 - 1;
        Object[] objArr = this.f445a;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f446b = i5 - 1;
        return obj;
    }

    @Override // F.f
    public void c(Object[] objArr, int i5) {
        if (i5 > objArr.length) {
            i5 = objArr.length;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            Object obj = objArr[i6];
            int i7 = this.f446b;
            Object[] objArr2 = this.f445a;
            if (i7 < objArr2.length) {
                objArr2[i7] = obj;
                this.f446b = i7 + 1;
            }
        }
    }
}
