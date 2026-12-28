package b3;

import b3.i;
import java.util.Arrays;
import java.util.Map;

/* renamed from: b3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0557b extends i {

    /* renamed from: a, reason: collision with root package name */
    private final String f8990a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f8991b;

    /* renamed from: c, reason: collision with root package name */
    private final h f8992c;

    /* renamed from: d, reason: collision with root package name */
    private final long f8993d;

    /* renamed from: e, reason: collision with root package name */
    private final long f8994e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f8995f;

    /* renamed from: g, reason: collision with root package name */
    private final Integer f8996g;

    /* renamed from: h, reason: collision with root package name */
    private final String f8997h;

    /* renamed from: i, reason: collision with root package name */
    private final byte[] f8998i;

    /* renamed from: j, reason: collision with root package name */
    private final byte[] f8999j;

    /* renamed from: b3.b$b, reason: collision with other inner class name */
    static final class C0146b extends i.a {

        /* renamed from: a, reason: collision with root package name */
        private String f9000a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f9001b;

        /* renamed from: c, reason: collision with root package name */
        private h f9002c;

        /* renamed from: d, reason: collision with root package name */
        private Long f9003d;

        /* renamed from: e, reason: collision with root package name */
        private Long f9004e;

        /* renamed from: f, reason: collision with root package name */
        private Map f9005f;

        /* renamed from: g, reason: collision with root package name */
        private Integer f9006g;

        /* renamed from: h, reason: collision with root package name */
        private String f9007h;

        /* renamed from: i, reason: collision with root package name */
        private byte[] f9008i;

        /* renamed from: j, reason: collision with root package name */
        private byte[] f9009j;

        C0146b() {
        }

        @Override // b3.i.a
        public i d() {
            String str = "";
            if (this.f9000a == null) {
                str = " transportName";
            }
            if (this.f9002c == null) {
                str = str + " encodedPayload";
            }
            if (this.f9003d == null) {
                str = str + " eventMillis";
            }
            if (this.f9004e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f9005f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new C0557b(this.f9000a, this.f9001b, this.f9002c, this.f9003d.longValue(), this.f9004e.longValue(), this.f9005f, this.f9006g, this.f9007h, this.f9008i, this.f9009j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b3.i.a
        protected Map e() {
            Map map = this.f9005f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // b3.i.a
        protected i.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f9005f = map;
            return this;
        }

        @Override // b3.i.a
        public i.a g(Integer num) {
            this.f9001b = num;
            return this;
        }

        @Override // b3.i.a
        public i.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f9002c = hVar;
            return this;
        }

        @Override // b3.i.a
        public i.a i(long j5) {
            this.f9003d = Long.valueOf(j5);
            return this;
        }

        @Override // b3.i.a
        public i.a j(byte[] bArr) {
            this.f9008i = bArr;
            return this;
        }

        @Override // b3.i.a
        public i.a k(byte[] bArr) {
            this.f9009j = bArr;
            return this;
        }

        @Override // b3.i.a
        public i.a l(Integer num) {
            this.f9006g = num;
            return this;
        }

        @Override // b3.i.a
        public i.a m(String str) {
            this.f9007h = str;
            return this;
        }

        @Override // b3.i.a
        public i.a n(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f9000a = str;
            return this;
        }

        @Override // b3.i.a
        public i.a o(long j5) {
            this.f9004e = Long.valueOf(j5);
            return this;
        }
    }

    @Override // b3.i
    protected Map c() {
        return this.f8995f;
    }

    @Override // b3.i
    public Integer d() {
        return this.f8991b;
    }

    @Override // b3.i
    public h e() {
        return this.f8992c;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f8990a.equals(iVar.n()) && ((num = this.f8991b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f8992c.equals(iVar.e()) && this.f8993d == iVar.f() && this.f8994e == iVar.o() && this.f8995f.equals(iVar.c()) && ((num2 = this.f8996g) != null ? num2.equals(iVar.l()) : iVar.l() == null) && ((str = this.f8997h) != null ? str.equals(iVar.m()) : iVar.m() == null)) {
                boolean z5 = iVar instanceof C0557b;
                if (Arrays.equals(this.f8998i, z5 ? ((C0557b) iVar).f8998i : iVar.g())) {
                    if (Arrays.equals(this.f8999j, z5 ? ((C0557b) iVar).f8999j : iVar.h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // b3.i
    public long f() {
        return this.f8993d;
    }

    @Override // b3.i
    public byte[] g() {
        return this.f8998i;
    }

    @Override // b3.i
    public byte[] h() {
        return this.f8999j;
    }

    public int hashCode() {
        int hashCode = (this.f8990a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f8991b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f8992c.hashCode()) * 1000003;
        long j5 = this.f8993d;
        int i5 = (hashCode2 ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003;
        long j6 = this.f8994e;
        int hashCode3 = (((i5 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ this.f8995f.hashCode()) * 1000003;
        Integer num2 = this.f8996g;
        int hashCode4 = (hashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f8997h;
        return ((((hashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f8998i)) * 1000003) ^ Arrays.hashCode(this.f8999j);
    }

    @Override // b3.i
    public Integer l() {
        return this.f8996g;
    }

    @Override // b3.i
    public String m() {
        return this.f8997h;
    }

    @Override // b3.i
    public String n() {
        return this.f8990a;
    }

    @Override // b3.i
    public long o() {
        return this.f8994e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f8990a + ", code=" + this.f8991b + ", encodedPayload=" + this.f8992c + ", eventMillis=" + this.f8993d + ", uptimeMillis=" + this.f8994e + ", autoMetadata=" + this.f8995f + ", productId=" + this.f8996g + ", pseudonymousId=" + this.f8997h + ", experimentIdsClear=" + Arrays.toString(this.f8998i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f8999j) + "}";
    }

    private C0557b(String str, Integer num, h hVar, long j5, long j6, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f8990a = str;
        this.f8991b = num;
        this.f8992c = hVar;
        this.f8993d = j5;
        this.f8994e = j6;
        this.f8995f = map;
        this.f8996g = num2;
        this.f8997h = str2;
        this.f8998i = bArr;
        this.f8999j = bArr2;
    }
}
