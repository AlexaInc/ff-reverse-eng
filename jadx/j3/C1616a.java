package j3;

import j3.AbstractC1620e;

/* renamed from: j3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1616a extends AbstractC1620e {

    /* renamed from: b, reason: collision with root package name */
    private final long f19450b;

    /* renamed from: c, reason: collision with root package name */
    private final int f19451c;

    /* renamed from: d, reason: collision with root package name */
    private final int f19452d;

    /* renamed from: e, reason: collision with root package name */
    private final long f19453e;

    /* renamed from: f, reason: collision with root package name */
    private final int f19454f;

    /* renamed from: j3.a$b */
    static final class b extends AbstractC1620e.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f19455a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f19456b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f19457c;

        /* renamed from: d, reason: collision with root package name */
        private Long f19458d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f19459e;

        b() {
        }

        @Override // j3.AbstractC1620e.a
        AbstractC1620e a() {
            String str = "";
            if (this.f19455a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f19456b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f19457c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f19458d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f19459e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C1616a(this.f19455a.longValue(), this.f19456b.intValue(), this.f19457c.intValue(), this.f19458d.longValue(), this.f19459e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // j3.AbstractC1620e.a
        AbstractC1620e.a b(int i5) {
            this.f19457c = Integer.valueOf(i5);
            return this;
        }

        @Override // j3.AbstractC1620e.a
        AbstractC1620e.a c(long j5) {
            this.f19458d = Long.valueOf(j5);
            return this;
        }

        @Override // j3.AbstractC1620e.a
        AbstractC1620e.a d(int i5) {
            this.f19456b = Integer.valueOf(i5);
            return this;
        }

        @Override // j3.AbstractC1620e.a
        AbstractC1620e.a e(int i5) {
            this.f19459e = Integer.valueOf(i5);
            return this;
        }

        @Override // j3.AbstractC1620e.a
        AbstractC1620e.a f(long j5) {
            this.f19455a = Long.valueOf(j5);
            return this;
        }
    }

    @Override // j3.AbstractC1620e
    int b() {
        return this.f19452d;
    }

    @Override // j3.AbstractC1620e
    long c() {
        return this.f19453e;
    }

    @Override // j3.AbstractC1620e
    int d() {
        return this.f19451c;
    }

    @Override // j3.AbstractC1620e
    int e() {
        return this.f19454f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1620e) {
            AbstractC1620e abstractC1620e = (AbstractC1620e) obj;
            if (this.f19450b == abstractC1620e.f() && this.f19451c == abstractC1620e.d() && this.f19452d == abstractC1620e.b() && this.f19453e == abstractC1620e.c() && this.f19454f == abstractC1620e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // j3.AbstractC1620e
    long f() {
        return this.f19450b;
    }

    public int hashCode() {
        long j5 = this.f19450b;
        int i5 = (((((((int) (j5 ^ (j5 >>> 32))) ^ 1000003) * 1000003) ^ this.f19451c) * 1000003) ^ this.f19452d) * 1000003;
        long j6 = this.f19453e;
        return this.f19454f ^ ((i5 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f19450b + ", loadBatchSize=" + this.f19451c + ", criticalSectionEnterTimeoutMs=" + this.f19452d + ", eventCleanUpAge=" + this.f19453e + ", maxBlobByteSizePerRow=" + this.f19454f + "}";
    }

    private C1616a(long j5, int i5, int i6, long j6, int i7) {
        this.f19450b = j5;
        this.f19451c = i5;
        this.f19452d = i6;
        this.f19453e = j6;
        this.f19454f = i7;
    }
}
