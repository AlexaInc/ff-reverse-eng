package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4434a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f4435b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4436c;

    /* renamed from: d, reason: collision with root package name */
    private final long f4437d;

    /* renamed from: e, reason: collision with root package name */
    private final T5.C0629e f4438e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f4439f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f4440g;

    public C(java.lang.String sessionId, java.lang.String firstSessionId, int i9, long j9, T5.C0629e dataCollectionStatus, java.lang.String firebaseInstallationId, java.lang.String firebaseAuthenticationToken) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f4434a = sessionId;
        this.f4435b = firstSessionId;
        this.f4436c = i9;
        this.f4437d = j9;
        this.f4438e = dataCollectionStatus;
        this.f4439f = firebaseInstallationId;
        this.f4440g = firebaseAuthenticationToken;
    }

    public final T5.C0629e a() {
        return this.f4438e;
    }

    public final long b() {
        return this.f4437d;
    }

    public final java.lang.String c() {
        return this.f4440g;
    }

    public final java.lang.String d() {
        return this.f4439f;
    }

    public final java.lang.String e() {
        return this.f4435b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.C)) {
            return false;
        }
        T5.C c9 = (T5.C) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f4434a, c9.f4434a) && kotlin.jvm.internal.Intrinsics.a(this.f4435b, c9.f4435b) && this.f4436c == c9.f4436c && this.f4437d == c9.f4437d && kotlin.jvm.internal.Intrinsics.a(this.f4438e, c9.f4438e) && kotlin.jvm.internal.Intrinsics.a(this.f4439f, c9.f4439f) && kotlin.jvm.internal.Intrinsics.a(this.f4440g, c9.f4440g);
    }

    public final java.lang.String f() {
        return this.f4434a;
    }

    public final int g() {
        return this.f4436c;
    }

    public int hashCode() {
        return (((((((((((this.f4434a.hashCode() * 31) + this.f4435b.hashCode()) * 31) + this.f4436c) * 31) + Y0.u.a(this.f4437d)) * 31) + this.f4438e.hashCode()) * 31) + this.f4439f.hashCode()) * 31) + this.f4440g.hashCode();
    }

    public java.lang.String toString() {
        return "SessionInfo(sessionId=" + this.f4434a + ", firstSessionId=" + this.f4435b + ", sessionIndex=" + this.f4436c + ", eventTimestampUs=" + this.f4437d + ", dataCollectionStatus=" + this.f4438e + ", firebaseInstallationId=" + this.f4439f + ", firebaseAuthenticationToken=" + this.f4440g + ')';
    }
}
