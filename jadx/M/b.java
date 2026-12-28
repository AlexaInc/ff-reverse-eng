package M;

import android.graphics.Insets;
import android.graphics.Rect;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f1268e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f1269a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1270b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1271c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1272d;

    static class a {
        static Insets a(int i5, int i6, int i7, int i8) {
            return Insets.of(i5, i6, i7, i8);
        }
    }

    private b(int i5, int i6, int i7, int i8) {
        this.f1269a = i5;
        this.f1270b = i6;
        this.f1271c = i7;
        this.f1272d = i8;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f1269a, bVar2.f1269a), Math.max(bVar.f1270b, bVar2.f1270b), Math.max(bVar.f1271c, bVar2.f1271c), Math.max(bVar.f1272d, bVar2.f1272d));
    }

    public static b b(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f1268e : new b(i5, i6, i7, i8);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        int i5;
        int i6;
        int i7;
        int i8;
        i5 = insets.left;
        i6 = insets.top;
        i7 = insets.right;
        i8 = insets.bottom;
        return b(i5, i6, i7, i8);
    }

    public Insets e() {
        return a.a(this.f1269a, this.f1270b, this.f1271c, this.f1272d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1272d == bVar.f1272d && this.f1269a == bVar.f1269a && this.f1271c == bVar.f1271c && this.f1270b == bVar.f1270b;
    }

    public int hashCode() {
        return (((((this.f1269a * 31) + this.f1270b) * 31) + this.f1271c) * 31) + this.f1272d;
    }

    public String toString() {
        return "Insets{left=" + this.f1269a + ", top=" + this.f1270b + ", right=" + this.f1271c + ", bottom=" + this.f1272d + '}';
    }
}
