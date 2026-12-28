package a5;

/* renamed from: a5.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0766g extends a5.AbstractC0761b {

    /* renamed from: a, reason: collision with root package name */
    private final a5.C0768i f6835a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f6836b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f6837c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f6838d;

    /* renamed from: a5.g$b */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private a5.C0768i f6839a;

        /* renamed from: b, reason: collision with root package name */
        private n5.C3017b f6840b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f6841c;

        private n5.C3016a b() {
            if (this.f6839a.e() == a5.C0768i.c.f6853d) {
                return n5.C3016a.a(new byte[0]);
            }
            if (this.f6839a.e() == a5.C0768i.c.f6852c) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(this.f6841c.intValue()).array());
            }
            if (this.f6839a.e() == a5.C0768i.c.f6851b) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(this.f6841c.intValue()).array());
            }
            throw new java.lang.IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f6839a.e());
        }

        public a5.C0766g a() {
            a5.C0768i c0768i = this.f6839a;
            if (c0768i == null || this.f6840b == null) {
                throw new java.security.GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c0768i.c() != this.f6840b.b()) {
                throw new java.security.GeneralSecurityException("Key size mismatch");
            }
            if (this.f6839a.f() && this.f6841c == null) {
                throw new java.security.GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f6839a.f() && this.f6841c != null) {
                throw new java.security.GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a5.C0766g(this.f6839a, this.f6840b, b(), this.f6841c);
        }

        public a5.C0766g.b c(java.lang.Integer num) {
            this.f6841c = num;
            return this;
        }

        public a5.C0766g.b d(n5.C3017b c3017b) {
            this.f6840b = c3017b;
            return this;
        }

        public a5.C0766g.b e(a5.C0768i c0768i) {
            this.f6839a = c0768i;
            return this;
        }

        private b() {
            this.f6839a = null;
            this.f6840b = null;
            this.f6841c = null;
        }
    }

    public static a5.C0766g.b a() {
        return new a5.C0766g.b();
    }

    private C0766g(a5.C0768i c0768i, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f6835a = c0768i;
        this.f6836b = c3017b;
        this.f6837c = c3016a;
        this.f6838d = num;
    }
}
