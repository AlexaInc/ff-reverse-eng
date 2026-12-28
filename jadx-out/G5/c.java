package G5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f1101a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f1102b;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f1103a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.Map f1104b = null;

        b(java.lang.String str) {
            this.f1103a = str;
        }

        public G5.c a() {
            return new G5.c(this.f1103a, this.f1104b == null ? java.util.Collections.EMPTY_MAP : j$.util.DesugarCollections.unmodifiableMap(new java.util.HashMap(this.f1104b)));
        }

        public G5.c.b b(java.lang.annotation.Annotation annotation) {
            if (this.f1104b == null) {
                this.f1104b = new java.util.HashMap();
            }
            this.f1104b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static G5.c.b a(java.lang.String str) {
        return new G5.c.b(str);
    }

    public static G5.c d(java.lang.String str) {
        return new G5.c(str, java.util.Collections.EMPTY_MAP);
    }

    public java.lang.String b() {
        return this.f1101a;
    }

    public java.lang.annotation.Annotation c(java.lang.Class cls) {
        return (java.lang.annotation.Annotation) this.f1102b.get(cls);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G5.c)) {
            return false;
        }
        G5.c cVar = (G5.c) obj;
        return this.f1101a.equals(cVar.f1101a) && this.f1102b.equals(cVar.f1102b);
    }

    public int hashCode() {
        return (this.f1101a.hashCode() * 31) + this.f1102b.hashCode();
    }

    public java.lang.String toString() {
        return "FieldDescriptor{name=" + this.f1101a + ", properties=" + this.f1102b.values() + "}";
    }

    private c(java.lang.String str, java.util.Map map) {
        this.f1101a = str;
        this.f1102b = map;
    }
}
