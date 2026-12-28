package s7;

/* renamed from: s7.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3234g implements java.lang.Comparable {

    /* renamed from: e, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final s7.C3234g.a f30717e = new s7.C3234g.a(null);

    /* renamed from: f, reason: collision with root package name */
    public static final s7.C3234g f30718f = s7.C3235h.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f30719a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30720b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30721c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30722d;

    /* renamed from: s7.g$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3234g(int i9, int i10, int i11) {
        this.f30719a = i9;
        this.f30720b = i10;
        this.f30721c = i11;
        this.f30722d = b(i9, i10, i11);
    }

    private final int b(int i9, int i10, int i11) {
        if (i9 >= 0 && i9 < 256 && i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256) {
            return (i9 << 16) + (i10 << 8) + i11;
        }
        throw new java.lang.IllegalArgumentException(("Version components are out of range: " + i9 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + i10 + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR + i11).toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(s7.C3234g other) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
        return this.f30722d - other.f30722d;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        s7.C3234g c3234g = obj instanceof s7.C3234g ? (s7.C3234g) obj : null;
        return c3234g != null && this.f30722d == c3234g.f30722d;
    }

    public int hashCode() {
        return this.f30722d;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.f30719a);
        sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
        sb.append(this.f30720b);
        sb.append(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
        sb.append(this.f30721c);
        return sb.toString();
    }
}
