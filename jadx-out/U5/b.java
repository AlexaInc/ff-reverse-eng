package U5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface b {

    public enum a {
        CRASHLYTICS,
        PERFORMANCE,
        MATT_SAYS_HI
    }

    /* renamed from: U5.b$b, reason: collision with other inner class name */
    public static final class C0107b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f4981a;

        public C0107b(java.lang.String sessionId) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.f4981a = sessionId;
        }

        public final java.lang.String a() {
            return this.f4981a;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof U5.b.C0107b) && kotlin.jvm.internal.Intrinsics.a(this.f4981a, ((U5.b.C0107b) obj).f4981a);
        }

        public int hashCode() {
            return this.f4981a.hashCode();
        }

        public java.lang.String toString() {
            return "SessionDetails(sessionId=" + this.f4981a + ')';
        }
    }

    boolean a();

    U5.b.a b();

    void c(U5.b.C0107b c0107b);
}
