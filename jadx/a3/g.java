package a3;

import a3.q;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g extends q {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f3873a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f3874b;

    static final class b extends q.a {

        /* renamed from: a, reason: collision with root package name */
        private byte[] f3875a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f3876b;

        b() {
        }

        @Override // a3.q.a
        public q a() {
            return new g(this.f3875a, this.f3876b);
        }

        @Override // a3.q.a
        public q.a b(byte[] bArr) {
            this.f3875a = bArr;
            return this;
        }

        @Override // a3.q.a
        public q.a c(byte[] bArr) {
            this.f3876b = bArr;
            return this;
        }
    }

    @Override // a3.q
    public byte[] b() {
        return this.f3873a;
    }

    @Override // a3.q
    public byte[] c() {
        return this.f3874b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            boolean z5 = qVar instanceof g;
            if (Arrays.equals(this.f3873a, z5 ? ((g) qVar).f3873a : qVar.b())) {
                if (Arrays.equals(this.f3874b, z5 ? ((g) qVar).f3874b : qVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f3873a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3874b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f3873a) + ", encryptedBlob=" + Arrays.toString(this.f3874b) + "}";
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f3873a = bArr;
        this.f3874b = bArr2;
    }
}
