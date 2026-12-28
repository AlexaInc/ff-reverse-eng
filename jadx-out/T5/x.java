package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4593a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4594b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4595c;

    /* renamed from: d, reason: collision with root package name */
    private final long f4596d;

    public x(java.lang.String sessionId, java.lang.String firstSessionId, int i9, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.f4593a = sessionId;
        this.f4594b = firstSessionId;
        this.f4595c = i9;
        this.f4596d = j9;
    }

    public final java.lang.String a() {
        return this.f4594b;
    }

    public final java.lang.String b() {
        return this.f4593a;
    }

    public final int c() {
        return this.f4595c;
    }

    public final long d() {
        return this.f4596d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.x)) {
            return false;
        }
        T5.x xVar = (T5.x) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f4593a, xVar.f4593a) && kotlin.jvm.internal.Intrinsics.a(this.f4594b, xVar.f4594b) && this.f4595c == xVar.f4595c && this.f4596d == xVar.f4596d;
    }

    public int hashCode() {
        return (((((this.f4593a.hashCode() * 31) + this.f4594b.hashCode()) * 31) + this.f4595c) * 31) + Y0.u.a(this.f4596d);
    }

    public java.lang.String toString() {
        return "SessionDetails(sessionId=" + this.f4593a + ", firstSessionId=" + this.f4594b + ", sessionIndex=" + this.f4595c + ", sessionStartTimestampUs=" + this.f4596d + ')';
    }
}
