package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class b extends f4.c {

    /* renamed from: a, reason: collision with root package name */
    java.lang.Object[] f23876a = new java.lang.Object[4];

    /* renamed from: b, reason: collision with root package name */
    int f23877b = 0;

    /* renamed from: c, reason: collision with root package name */
    boolean f23878c;

    b(int i9) {
    }

    public final f4.b a(java.lang.Object obj) {
        int i9;
        obj.getClass();
        int length = this.f23876a.length;
        int i10 = this.f23877b;
        int i11 = i10 + 1;
        if (i11 < 0) {
            throw new java.lang.IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i11 <= length) {
            i9 = length;
        } else {
            i9 = (length >> 1) + length + 1;
            if (i9 < i11) {
                int highestOneBit = java.lang.Integer.highestOneBit(i10);
                i9 = highestOneBit + highestOneBit;
            }
            if (i9 < 0) {
                i9 = com.google.protobuf.Reader.READ_DONE;
            }
        }
        if (i9 > length || this.f23878c) {
            this.f23876a = java.util.Arrays.copyOf(this.f23876a, i9);
            this.f23878c = false;
        }
        java.lang.Object[] objArr = this.f23876a;
        int i12 = this.f23877b;
        this.f23877b = i12 + 1;
        objArr[i12] = obj;
        return this;
    }
}
