package H8;

/* loaded from: /home/user/ff_apk/classes3.dex */
class c implements H8.e {

    /* renamed from: a, reason: collision with root package name */
    protected final int[] f1545a;

    c(int[] iArr) {
        this.f1545a = J8.a.d(iArr);
    }

    @Override // H8.e
    public int[] a() {
        return J8.a.d(this.f1545a);
    }

    @Override // H8.e
    public int b() {
        return this.f1545a[r0.length - 1];
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H8.c) {
            return J8.a.b(this.f1545a, ((H8.c) obj).f1545a);
        }
        return false;
    }

    public int hashCode() {
        return J8.a.i(this.f1545a);
    }
}
