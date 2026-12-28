package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class K3 extends l4.AbstractC2800l4 {

    /* renamed from: a, reason: collision with root package name */
    java.lang.Object[] f27896a = new java.lang.Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f27897b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f27898c;

    K3(int i9) {
    }

    private final void b(int i9) {
        java.lang.Object[] objArr = this.f27896a;
        int length = objArr.length;
        if (length >= i9) {
            if (this.f27898c) {
                this.f27896a = (java.lang.Object[]) objArr.clone();
                this.f27898c = false;
                return;
            }
            return;
        }
        int i10 = length + (length >> 1) + 1;
        if (i10 < i9) {
            int highestOneBit = java.lang.Integer.highestOneBit(i9 - 1);
            i10 = highestOneBit + highestOneBit;
        }
        if (i10 < 0) {
            i10 = com.google.protobuf.Reader.READ_DONE;
        }
        this.f27896a = java.util.Arrays.copyOf(objArr, i10);
        this.f27898c = false;
    }

    public final l4.K3 a(java.lang.Object obj) {
        obj.getClass();
        b(this.f27897b + 1);
        java.lang.Object[] objArr = this.f27896a;
        int i9 = this.f27897b;
        this.f27897b = i9 + 1;
        objArr[i9] = obj;
        return this;
    }
}
