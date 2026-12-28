package J5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private int f1840a;

    /* renamed from: b, reason: collision with root package name */
    private J5.d.a f1841b = J5.d.a.DEFAULT;

    /* renamed from: J5.a$a, reason: collision with other inner class name */
    private static final class C0036a implements J5.d {

        /* renamed from: a, reason: collision with root package name */
        private final int f1842a;

        /* renamed from: b, reason: collision with root package name */
        private final J5.d.a f1843b;

        C0036a(int i9, J5.d.a aVar) {
            this.f1842a = i9;
            this.f1843b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public java.lang.Class annotationType() {
            return J5.d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof J5.d)) {
                return false;
            }
            J5.d dVar = (J5.d) obj;
            return this.f1842a == dVar.tag() && this.f1843b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f1842a) + (this.f1843b.hashCode() ^ 2041407134);
        }

        @Override // J5.d
        public J5.d.a intEncoding() {
            return this.f1843b;
        }

        @Override // J5.d
        public int tag() {
            return this.f1842a;
        }

        @Override // java.lang.annotation.Annotation
        public java.lang.String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f1842a + "intEncoding=" + this.f1843b + ')';
        }
    }

    public static J5.a b() {
        return new J5.a();
    }

    public J5.d a() {
        return new J5.a.C0036a(this.f1840a, this.f1841b);
    }

    public J5.a c(int i9) {
        this.f1840a = i9;
        return this;
    }
}
