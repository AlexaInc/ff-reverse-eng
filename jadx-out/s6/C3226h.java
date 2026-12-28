package s6;

/* renamed from: s6.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3226h {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30698a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f30699b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f30700c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f30701d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f30702e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f30703f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f30704g;

    /* renamed from: s6.h$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f30705a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f30706b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f30707c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f30708d;

        /* renamed from: e, reason: collision with root package name */
        private java.util.List f30709e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.List f30710f;

        /* renamed from: g, reason: collision with root package name */
        private java.util.List f30711g;

        public s6.C3226h.b h(java.lang.String str) {
            this.f30706b = str;
            return this;
        }

        public s6.C3226h i() {
            return new s6.C3226h(this);
        }

        public s6.C3226h.b j(java.util.List list) {
            this.f30711g = list;
            return this;
        }

        public s6.C3226h.b k(java.lang.String str) {
            this.f30705a = str;
            return this;
        }

        public s6.C3226h.b l(java.lang.String str) {
            this.f30708d = str;
            return this;
        }

        public s6.C3226h.b m(java.util.List list) {
            this.f30709e = list;
            return this;
        }

        public s6.C3226h.b n(java.util.List list) {
            this.f30710f = list;
            return this;
        }

        public s6.C3226h.b o(java.lang.String str) {
            this.f30707c = str;
            return this;
        }
    }

    public java.lang.String a() {
        return this.f30698a;
    }

    public java.lang.String b() {
        return this.f30701d;
    }

    public java.lang.String toString() {
        return "OpenIdDiscoveryDocument{issuer='" + this.f30698a + "', authorizationEndpoint='" + this.f30699b + "', tokenEndpoint='" + this.f30700c + "', jwksUri='" + this.f30701d + "', responseTypesSupported=" + this.f30702e + ", subjectTypesSupported=" + this.f30703f + ", idTokenSigningAlgValuesSupported=" + this.f30704g + '}';
    }

    private C3226h(s6.C3226h.b bVar) {
        this.f30698a = bVar.f30705a;
        this.f30699b = bVar.f30706b;
        this.f30700c = bVar.f30707c;
        this.f30701d = bVar.f30708d;
        this.f30702e = bVar.f30709e;
        this.f30703f = bVar.f30710f;
        this.f30704g = bVar.f30711g;
    }
}
