package w5;

/* renamed from: w5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3371c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f31901a;

    /* renamed from: b, reason: collision with root package name */
    private final long f31902b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f31903c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3371c(java.lang.String sessionId, long j9) {
        this(sessionId, j9, null, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    public final java.util.Map a() {
        return this.f31903c;
    }

    public final java.lang.String b() {
        return this.f31901a;
    }

    public final long c() {
        return this.f31902b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5.C3371c)) {
            return false;
        }
        w5.C3371c c3371c = (w5.C3371c) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f31901a, c3371c.f31901a) && this.f31902b == c3371c.f31902b && kotlin.jvm.internal.Intrinsics.a(this.f31903c, c3371c.f31903c);
    }

    public int hashCode() {
        return (((this.f31901a.hashCode() * 31) + Y0.u.a(this.f31902b)) * 31) + this.f31903c.hashCode();
    }

    public java.lang.String toString() {
        return "EventMetadata(sessionId=" + this.f31901a + ", timestamp=" + this.f31902b + ", additionalCustomKeys=" + this.f31903c + ')';
    }

    public C3371c(java.lang.String sessionId, long j9, java.util.Map additionalCustomKeys) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(additionalCustomKeys, "additionalCustomKeys");
        this.f31901a = sessionId;
        this.f31902b = j9;
        this.f31903c = additionalCustomKeys;
    }

    public /* synthetic */ C3371c(java.lang.String str, long j9, java.util.Map map, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j9, (i9 & 4) != 0 ? kotlin.collections.F.i() : map);
    }
}
