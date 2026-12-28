package M6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface b {

    public static final class a implements M6.b {

        /* renamed from: a, reason: collision with root package name */
        private android.net.Uri f2630a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f2631b;

        public a(android.net.Uri fileUri, java.lang.String fileName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.f2630a = fileUri;
            this.f2631b = fileName;
        }

        public final java.lang.String a() {
            return this.f2631b;
        }

        public final android.net.Uri b() {
            return this.f2630a;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof M6.b.a) {
                return kotlin.jvm.internal.Intrinsics.a(this.f2630a, ((M6.b.a) obj).f2630a);
            }
            return false;
        }

        public int hashCode() {
            return this.f2630a.hashCode();
        }

        public java.lang.String toString() {
            return "File{fileUri='" + this.f2630a + "'}";
        }
    }
}
