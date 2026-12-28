package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4535a;

    public m(java.lang.String str) {
        this.f4535a = str;
    }

    public final java.lang.String a() {
        return this.f4535a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof T5.m) && kotlin.jvm.internal.Intrinsics.a(this.f4535a, ((T5.m) obj).f4535a);
    }

    public int hashCode() {
        java.lang.String str = this.f4535a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public java.lang.String toString() {
        return "FirebaseSessionsData(sessionId=" + this.f4535a + ')';
    }
}
