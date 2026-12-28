package androidx.emoji2.text;

/* loaded from: /home/user/ff_apk/classes.dex */
public class p {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.ThreadLocal f9800d = new java.lang.ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final int f9801a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.emoji2.text.n f9802b;

    /* renamed from: c, reason: collision with root package name */
    private volatile int f9803c = 0;

    p(androidx.emoji2.text.n nVar, int i9) {
        this.f9802b = nVar;
        this.f9801a = i9;
    }

    private l0.C2708a g() {
        java.lang.ThreadLocal threadLocal = f9800d;
        l0.C2708a c2708a = (l0.C2708a) threadLocal.get();
        if (c2708a == null) {
            c2708a = new l0.C2708a();
            threadLocal.set(c2708a);
        }
        this.f9802b.d().j(c2708a, this.f9801a);
        return c2708a;
    }

    public void a(android.graphics.Canvas canvas, float f9, float f10, android.graphics.Paint paint) {
        android.graphics.Typeface g9 = this.f9802b.g();
        android.graphics.Typeface typeface = paint.getTypeface();
        paint.setTypeface(g9);
        canvas.drawText(this.f9802b.c(), this.f9801a * 2, 2, f9, f10, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i9) {
        return g().h(i9);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f9803c & 3;
    }

    public int e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public int i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public boolean k() {
        return (this.f9803c & 4) > 0;
    }

    public void l(boolean z9) {
        int d9 = d();
        if (z9) {
            this.f9803c = d9 | 4;
        } else {
            this.f9803c = d9;
        }
    }

    public void m(boolean z9) {
        int i9 = this.f9803c & 4;
        this.f9803c = z9 ? i9 | 2 : i9 | 1;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(java.lang.Integer.toHexString(f()));
        sb.append(", codepoints:");
        int c9 = c();
        for (int i9 = 0; i9 < c9; i9++) {
            sb.append(java.lang.Integer.toHexString(b(i9)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
