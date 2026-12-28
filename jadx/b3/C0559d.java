package b3;

import b3.p;
import java.util.Arrays;

/* renamed from: b3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0559d extends p {

    /* renamed from: a, reason: collision with root package name */
    private final String f9020a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f9021b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.f f9022c;

    /* renamed from: b3.d$b */
    static final class b extends p.a {

        /* renamed from: a, reason: collision with root package name */
        private String f9023a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f9024b;

        /* renamed from: c, reason: collision with root package name */
        private Z2.f f9025c;

        b() {
        }

        @Override // b3.p.a
        public p a() {
            String str = "";
            if (this.f9023a == null) {
                str = " backendName";
            }
            if (this.f9025c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new C0559d(this.f9023a, this.f9024b, this.f9025c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b3.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f9023a = str;
            return this;
        }

        @Override // b3.p.a
        public p.a c(byte[] bArr) {
            this.f9024b = bArr;
            return this;
        }

        @Override // b3.p.a
        public p.a d(Z2.f fVar) {
            if (fVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f9025c = fVar;
            return this;
        }
    }

    @Override // b3.p
    public String b() {
        return this.f9020a;
    }

    @Override // b3.p
    public byte[] c() {
        return this.f9021b;
    }

    @Override // b3.p
    public Z2.f d() {
        return this.f9022c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f9020a.equals(pVar.b())) {
                if (Arrays.equals(this.f9021b, pVar instanceof C0559d ? ((C0559d) pVar).f9021b : pVar.c()) && this.f9022c.equals(pVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f9020a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9021b)) * 1000003) ^ this.f9022c.hashCode();
    }

    private C0559d(String str, byte[] bArr, Z2.f fVar) {
        this.f9020a = str;
        this.f9021b = bArr;
        this.f9022c = fVar;
    }
}
