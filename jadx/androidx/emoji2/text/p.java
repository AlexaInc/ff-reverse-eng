package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import l0.C1975a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class p {

    /* renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f6834d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final int f6835a;

    /* renamed from: b, reason: collision with root package name */
    private final n f6836b;

    /* renamed from: c, reason: collision with root package name */
    private volatile int f6837c = 0;

    p(n nVar, int i5) {
        this.f6836b = nVar;
        this.f6835a = i5;
    }

    private C1975a g() {
        ThreadLocal threadLocal = f6834d;
        C1975a c1975a = (C1975a) threadLocal.get();
        if (c1975a == null) {
            c1975a = new C1975a();
            threadLocal.set(c1975a);
        }
        this.f6836b.d().j(c1975a, this.f6835a);
        return c1975a;
    }

    public void a(Canvas canvas, float f5, float f6, Paint paint) {
        Typeface g5 = this.f6836b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g5);
        canvas.drawText(this.f6836b.c(), this.f6835a * 2, 2, f5, f6, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i5) {
        return g().h(i5);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f6837c & 3;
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
        return (this.f6837c & 4) > 0;
    }

    public void l(boolean z5) {
        int d5 = d();
        if (z5) {
            this.f6837c = d5 | 4;
        } else {
            this.f6837c = d5;
        }
    }

    public void m(boolean z5) {
        int i5 = this.f6837c & 4;
        this.f6837c = z5 ? i5 | 2 : i5 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int c5 = c();
        for (int i5 = 0; i5 < c5; i5++) {
            sb.append(Integer.toHexString(b(i5)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
