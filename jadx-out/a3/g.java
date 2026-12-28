package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g extends a3.q {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f6672a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6673b;

    static final class b extends a3.q.a {

        /* renamed from: a, reason: collision with root package name */
        private byte[] f6674a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f6675b;

        b() {
        }

        @Override // a3.q.a
        public a3.q a() {
            return new a3.g(this.f6674a, this.f6675b);
        }

        @Override // a3.q.a
        public a3.q.a b(byte[] bArr) {
            this.f6674a = bArr;
            return this;
        }

        @Override // a3.q.a
        public a3.q.a c(byte[] bArr) {
            this.f6675b = bArr;
            return this;
        }
    }

    @Override // a3.q
    public byte[] b() {
        return this.f6672a;
    }

    @Override // a3.q
    public byte[] c() {
        return this.f6673b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.q) {
            a3.q qVar = (a3.q) obj;
            boolean z9 = qVar instanceof a3.g;
            if (java.util.Arrays.equals(this.f6672a, z9 ? ((a3.g) qVar).f6672a : qVar.b())) {
                if (java.util.Arrays.equals(this.f6673b, z9 ? ((a3.g) qVar).f6673b : qVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((java.util.Arrays.hashCode(this.f6672a) ^ 1000003) * 1000003) ^ java.util.Arrays.hashCode(this.f6673b);
    }

    public java.lang.String toString() {
        return "ExperimentIds{clearBlob=" + java.util.Arrays.toString(this.f6672a) + ", encryptedBlob=" + java.util.Arrays.toString(this.f6673b) + "}";
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f6672a = bArr;
        this.f6673b = bArr2;
    }
}
