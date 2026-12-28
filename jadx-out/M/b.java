package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final M.b f2316e = new M.b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f2317a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2318b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2319c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2320d;

    static class a {
        static android.graphics.Insets a(int i9, int i10, int i11, int i12) {
            return android.graphics.Insets.of(i9, i10, i11, i12);
        }
    }

    private b(int i9, int i10, int i11, int i12) {
        this.f2317a = i9;
        this.f2318b = i10;
        this.f2319c = i11;
        this.f2320d = i12;
    }

    public static M.b a(M.b bVar, M.b bVar2) {
        return b(java.lang.Math.max(bVar.f2317a, bVar2.f2317a), java.lang.Math.max(bVar.f2318b, bVar2.f2318b), java.lang.Math.max(bVar.f2319c, bVar2.f2319c), java.lang.Math.max(bVar.f2320d, bVar2.f2320d));
    }

    public static M.b b(int i9, int i10, int i11, int i12) {
        return (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) ? f2316e : new M.b(i9, i10, i11, i12);
    }

    public static M.b c(android.graphics.Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static M.b d(android.graphics.Insets insets) {
        int i9;
        int i10;
        int i11;
        int i12;
        i9 = insets.left;
        i10 = insets.top;
        i11 = insets.right;
        i12 = insets.bottom;
        return b(i9, i10, i11, i12);
    }

    public android.graphics.Insets e() {
        return M.b.a.a(this.f2317a, this.f2318b, this.f2319c, this.f2320d);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M.b.class != obj.getClass()) {
            return false;
        }
        M.b bVar = (M.b) obj;
        return this.f2320d == bVar.f2320d && this.f2317a == bVar.f2317a && this.f2319c == bVar.f2319c && this.f2318b == bVar.f2318b;
    }

    public int hashCode() {
        return (((((this.f2317a * 31) + this.f2318b) * 31) + this.f2319c) * 31) + this.f2320d;
    }

    public java.lang.String toString() {
        return "Insets{left=" + this.f2317a + ", top=" + this.f2318b + ", right=" + this.f2319c + ", bottom=" + this.f2320d + '}';
    }
}
