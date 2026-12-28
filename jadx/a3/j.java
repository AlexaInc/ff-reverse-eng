package a3;

import a3.t;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j extends t {

    /* renamed from: a, reason: collision with root package name */
    private final long f3881a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f3882b;

    /* renamed from: c, reason: collision with root package name */
    private final p f3883c;

    /* renamed from: d, reason: collision with root package name */
    private final long f3884d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f3885e;

    /* renamed from: f, reason: collision with root package name */
    private final String f3886f;

    /* renamed from: g, reason: collision with root package name */
    private final long f3887g;

    /* renamed from: h, reason: collision with root package name */
    private final w f3888h;

    /* renamed from: i, reason: collision with root package name */
    private final q f3889i;

    static final class b extends t.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f3890a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f3891b;

        /* renamed from: c, reason: collision with root package name */
        private p f3892c;

        /* renamed from: d, reason: collision with root package name */
        private Long f3893d;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f3894e;

        /* renamed from: f, reason: collision with root package name */
        private String f3895f;

        /* renamed from: g, reason: collision with root package name */
        private Long f3896g;

        /* renamed from: h, reason: collision with root package name */
        private w f3897h;

        /* renamed from: i, reason: collision with root package name */
        private q f3898i;

        b() {
        }

        @Override // a3.t.a
        public t a() {
            String str = "";
            if (this.f3890a == null) {
                str = " eventTimeMs";
            }
            if (this.f3893d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f3896g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new j(this.f3890a.longValue(), this.f3891b, this.f3892c, this.f3893d.longValue(), this.f3894e, this.f3895f, this.f3896g.longValue(), this.f3897h, this.f3898i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // a3.t.a
        public t.a b(p pVar) {
            this.f3892c = pVar;
            return this;
        }

        @Override // a3.t.a
        public t.a c(Integer num) {
            this.f3891b = num;
            return this;
        }

        @Override // a3.t.a
        public t.a d(long j5) {
            this.f3890a = Long.valueOf(j5);
            return this;
        }

        @Override // a3.t.a
        public t.a e(long j5) {
            this.f3893d = Long.valueOf(j5);
            return this;
        }

        @Override // a3.t.a
        public t.a f(q qVar) {
            this.f3898i = qVar;
            return this;
        }

        @Override // a3.t.a
        public t.a g(w wVar) {
            this.f3897h = wVar;
            return this;
        }

        @Override // a3.t.a
        t.a h(byte[] bArr) {
            this.f3894e = bArr;
            return this;
        }

        @Override // a3.t.a
        t.a i(String str) {
            this.f3895f = str;
            return this;
        }

        @Override // a3.t.a
        public t.a j(long j5) {
            this.f3896g = Long.valueOf(j5);
            return this;
        }
    }

    @Override // a3.t
    public p b() {
        return this.f3883c;
    }

    @Override // a3.t
    public Integer c() {
        return this.f3882b;
    }

    @Override // a3.t
    public long d() {
        return this.f3881a;
    }

    @Override // a3.t
    public long e() {
        return this.f3884d;
    }

    public boolean equals(Object obj) {
        Integer num;
        p pVar;
        String str;
        w wVar;
        q qVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f3881a == tVar.d() && ((num = this.f3882b) != null ? num.equals(tVar.c()) : tVar.c() == null) && ((pVar = this.f3883c) != null ? pVar.equals(tVar.b()) : tVar.b() == null) && this.f3884d == tVar.e()) {
                if (Arrays.equals(this.f3885e, tVar instanceof j ? ((j) tVar).f3885e : tVar.h()) && ((str = this.f3886f) != null ? str.equals(tVar.i()) : tVar.i() == null) && this.f3887g == tVar.j() && ((wVar = this.f3888h) != null ? wVar.equals(tVar.g()) : tVar.g() == null) && ((qVar = this.f3889i) != null ? qVar.equals(tVar.f()) : tVar.f() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // a3.t
    public q f() {
        return this.f3889i;
    }

    @Override // a3.t
    public w g() {
        return this.f3888h;
    }

    @Override // a3.t
    public byte[] h() {
        return this.f3885e;
    }

    public int hashCode() {
        long j5 = this.f3881a;
        int i5 = (((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f3882b;
        int hashCode = (i5 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        p pVar = this.f3883c;
        int hashCode2 = pVar == null ? 0 : pVar.hashCode();
        long j6 = this.f3884d;
        int hashCode3 = (((((hashCode ^ hashCode2) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3885e)) * 1000003;
        String str = this.f3886f;
        int hashCode4 = str == null ? 0 : str.hashCode();
        long j7 = this.f3887g;
        int i6 = (((hashCode3 ^ hashCode4) * 1000003) ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003;
        w wVar = this.f3888h;
        int hashCode5 = (i6 ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        q qVar = this.f3889i;
        return hashCode5 ^ (qVar != null ? qVar.hashCode() : 0);
    }

    @Override // a3.t
    public String i() {
        return this.f3886f;
    }

    @Override // a3.t
    public long j() {
        return this.f3887g;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f3881a + ", eventCode=" + this.f3882b + ", complianceData=" + this.f3883c + ", eventUptimeMs=" + this.f3884d + ", sourceExtension=" + Arrays.toString(this.f3885e) + ", sourceExtensionJsonProto3=" + this.f3886f + ", timezoneOffsetSeconds=" + this.f3887g + ", networkConnectionInfo=" + this.f3888h + ", experimentIds=" + this.f3889i + "}";
    }

    private j(long j5, Integer num, p pVar, long j6, byte[] bArr, String str, long j7, w wVar, q qVar) {
        this.f3881a = j5;
        this.f3882b = num;
        this.f3883c = pVar;
        this.f3884d = j6;
        this.f3885e = bArr;
        this.f3886f = str;
        this.f3887g = j7;
        this.f3888h = wVar;
        this.f3889i = qVar;
    }
}
