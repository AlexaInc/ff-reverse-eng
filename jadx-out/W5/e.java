package W5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Boolean f5498a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Double f5499b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Integer f5500c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f5501d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Long f5502e;

    public e(java.lang.Boolean bool, java.lang.Double d9, java.lang.Integer num, java.lang.Integer num2, java.lang.Long l9) {
        this.f5498a = bool;
        this.f5499b = d9;
        this.f5500c = num;
        this.f5501d = num2;
        this.f5502e = l9;
    }

    public final java.lang.Integer a() {
        return this.f5501d;
    }

    public final java.lang.Long b() {
        return this.f5502e;
    }

    public final java.lang.Boolean c() {
        return this.f5498a;
    }

    public final java.lang.Integer d() {
        return this.f5500c;
    }

    public final java.lang.Double e() {
        return this.f5499b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W5.e)) {
            return false;
        }
        W5.e eVar = (W5.e) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f5498a, eVar.f5498a) && kotlin.jvm.internal.Intrinsics.a(this.f5499b, eVar.f5499b) && kotlin.jvm.internal.Intrinsics.a(this.f5500c, eVar.f5500c) && kotlin.jvm.internal.Intrinsics.a(this.f5501d, eVar.f5501d) && kotlin.jvm.internal.Intrinsics.a(this.f5502e, eVar.f5502e);
    }

    public int hashCode() {
        java.lang.Boolean bool = this.f5498a;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        java.lang.Double d9 = this.f5499b;
        int hashCode2 = (hashCode + (d9 == null ? 0 : d9.hashCode())) * 31;
        java.lang.Integer num = this.f5500c;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.Integer num2 = this.f5501d;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        java.lang.Long l9 = this.f5502e;
        return hashCode4 + (l9 != null ? l9.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f5498a + ", sessionSamplingRate=" + this.f5499b + ", sessionRestartTimeout=" + this.f5500c + ", cacheDuration=" + this.f5501d + ", cacheUpdatedTime=" + this.f5502e + ')';
    }
}
