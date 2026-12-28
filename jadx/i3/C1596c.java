package i3;

import i3.f;
import java.util.Set;

/* renamed from: i3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1596c extends f.b {

    /* renamed from: a, reason: collision with root package name */
    private final long f19292a;

    /* renamed from: b, reason: collision with root package name */
    private final long f19293b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f19294c;

    /* renamed from: i3.c$b */
    static final class b extends f.b.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f19295a;

        /* renamed from: b, reason: collision with root package name */
        private Long f19296b;

        /* renamed from: c, reason: collision with root package name */
        private Set f19297c;

        b() {
        }

        @Override // i3.f.b.a
        public f.b a() {
            String str = "";
            if (this.f19295a == null) {
                str = " delta";
            }
            if (this.f19296b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f19297c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C1596c(this.f19295a.longValue(), this.f19296b.longValue(), this.f19297c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // i3.f.b.a
        public f.b.a b(long j5) {
            this.f19295a = Long.valueOf(j5);
            return this;
        }

        @Override // i3.f.b.a
        public f.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f19297c = set;
            return this;
        }

        @Override // i3.f.b.a
        public f.b.a d(long j5) {
            this.f19296b = Long.valueOf(j5);
            return this;
        }
    }

    @Override // i3.f.b
    long b() {
        return this.f19292a;
    }

    @Override // i3.f.b
    Set c() {
        return this.f19294c;
    }

    @Override // i3.f.b
    long d() {
        return this.f19293b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f19292a == bVar.b() && this.f19293b == bVar.d() && this.f19294c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j5 = this.f19292a;
        int i5 = (((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003;
        long j6 = this.f19293b;
        return this.f19294c.hashCode() ^ ((i5 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f19292a + ", maxAllowedDelay=" + this.f19293b + ", flags=" + this.f19294c + "}";
    }

    private C1596c(long j5, long j6, Set set) {
        this.f19292a = j5;
        this.f19293b = j6;
        this.f19294c = set;
    }
}
