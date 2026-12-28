package a3;

import a3.u;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class k extends u {

    /* renamed from: a, reason: collision with root package name */
    private final long f3899a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3900b;

    /* renamed from: c, reason: collision with root package name */
    private final o f3901c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f3902d;

    /* renamed from: e, reason: collision with root package name */
    private final String f3903e;

    /* renamed from: f, reason: collision with root package name */
    private final List f3904f;

    /* renamed from: g, reason: collision with root package name */
    private final x f3905g;

    static final class b extends u.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f3906a;

        /* renamed from: b, reason: collision with root package name */
        private Long f3907b;

        /* renamed from: c, reason: collision with root package name */
        private o f3908c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f3909d;

        /* renamed from: e, reason: collision with root package name */
        private String f3910e;

        /* renamed from: f, reason: collision with root package name */
        private List f3911f;

        /* renamed from: g, reason: collision with root package name */
        private x f3912g;

        b() {
        }

        @Override // a3.u.a
        public u a() {
            String str = "";
            if (this.f3906a == null) {
                str = " requestTimeMs";
            }
            if (this.f3907b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new k(this.f3906a.longValue(), this.f3907b.longValue(), this.f3908c, this.f3909d, this.f3910e, this.f3911f, this.f3912g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // a3.u.a
        public u.a b(o oVar) {
            this.f3908c = oVar;
            return this;
        }

        @Override // a3.u.a
        public u.a c(List list) {
            this.f3911f = list;
            return this;
        }

        @Override // a3.u.a
        u.a d(Integer num) {
            this.f3909d = num;
            return this;
        }

        @Override // a3.u.a
        u.a e(String str) {
            this.f3910e = str;
            return this;
        }

        @Override // a3.u.a
        public u.a f(x xVar) {
            this.f3912g = xVar;
            return this;
        }

        @Override // a3.u.a
        public u.a g(long j5) {
            this.f3906a = Long.valueOf(j5);
            return this;
        }

        @Override // a3.u.a
        public u.a h(long j5) {
            this.f3907b = Long.valueOf(j5);
            return this;
        }
    }

    @Override // a3.u
    public o b() {
        return this.f3901c;
    }

    @Override // a3.u
    public List c() {
        return this.f3904f;
    }

    @Override // a3.u
    public Integer d() {
        return this.f3902d;
    }

    @Override // a3.u
    public String e() {
        return this.f3903e;
    }

    public boolean equals(Object obj) {
        o oVar;
        Integer num;
        String str;
        List list;
        x xVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f3899a == uVar.g() && this.f3900b == uVar.h() && ((oVar = this.f3901c) != null ? oVar.equals(uVar.b()) : uVar.b() == null) && ((num = this.f3902d) != null ? num.equals(uVar.d()) : uVar.d() == null) && ((str = this.f3903e) != null ? str.equals(uVar.e()) : uVar.e() == null) && ((list = this.f3904f) != null ? list.equals(uVar.c()) : uVar.c() == null) && ((xVar = this.f3905g) != null ? xVar.equals(uVar.f()) : uVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // a3.u
    public x f() {
        return this.f3905g;
    }

    @Override // a3.u
    public long g() {
        return this.f3899a;
    }

    @Override // a3.u
    public long h() {
        return this.f3900b;
    }

    public int hashCode() {
        long j5 = this.f3899a;
        long j6 = this.f3900b;
        int i5 = (((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        o oVar = this.f3901c;
        int hashCode = (i5 ^ (oVar == null ? 0 : oVar.hashCode())) * 1000003;
        Integer num = this.f3902d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3903e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f3904f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        x xVar = this.f3905g;
        return hashCode4 ^ (xVar != null ? xVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f3899a + ", requestUptimeMs=" + this.f3900b + ", clientInfo=" + this.f3901c + ", logSource=" + this.f3902d + ", logSourceName=" + this.f3903e + ", logEvents=" + this.f3904f + ", qosTier=" + this.f3905g + "}";
    }

    private k(long j5, long j6, o oVar, Integer num, String str, List list, x xVar) {
        this.f3899a = j5;
        this.f3900b = j6;
        this.f3901c = oVar;
        this.f3902d = num;
        this.f3903e = str;
        this.f3904f = list;
        this.f3905g = xVar;
    }
}
