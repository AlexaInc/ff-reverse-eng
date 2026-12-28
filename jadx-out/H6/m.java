package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f1463a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f1464b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1465c;

    /* renamed from: d, reason: collision with root package name */
    private final long f1466d;

    /* renamed from: e, reason: collision with root package name */
    private final com.vk.dto.common.id.UserId f1467e;

    public m(java.lang.String accessToken, java.lang.String str, int i9, long j9, com.vk.dto.common.id.UserId userId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "userId");
        this.f1463a = accessToken;
        this.f1464b = str;
        this.f1465c = i9;
        this.f1466d = j9;
        this.f1467e = userId;
    }

    public final java.lang.String a() {
        return this.f1463a;
    }

    public final java.lang.String b() {
        return this.f1464b;
    }

    public final com.vk.dto.common.id.UserId c() {
        return this.f1467e;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H6.m)) {
            return false;
        }
        H6.m mVar = (H6.m) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f1463a, mVar.f1463a) && kotlin.jvm.internal.Intrinsics.a(this.f1464b, mVar.f1464b) && this.f1465c == mVar.f1465c && this.f1466d == mVar.f1466d && kotlin.jvm.internal.Intrinsics.a(this.f1467e, mVar.f1467e);
    }

    public int hashCode() {
        int hashCode = this.f1463a.hashCode() * 31;
        java.lang.String str = this.f1464b;
        return ((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f1465c) * 31) + Y0.u.a(this.f1466d)) * 31) + this.f1467e.hashCode();
    }

    public java.lang.String toString() {
        return "VKApiCredentials(accessToken=" + this.f1463a + ", secret=" + this.f1464b + ", expiresInSec=" + this.f1465c + ", createdMs=" + this.f1466d + ", userId=" + this.f1467e + ')';
    }
}
