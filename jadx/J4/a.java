package J4;

import android.graphics.Typeface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Typeface f1106a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0027a f1107b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1108c;

    /* renamed from: J4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0027a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0027a interfaceC0027a, Typeface typeface) {
        this.f1106a = typeface;
        this.f1107b = interfaceC0027a;
    }

    private void d(Typeface typeface) {
        if (this.f1108c) {
            return;
        }
        this.f1107b.a(typeface);
    }

    @Override // J4.f
    public void a(int i5) {
        d(this.f1106a);
    }

    @Override // J4.f
    public void b(Typeface typeface, boolean z5) {
        d(typeface);
    }

    public void c() {
        this.f1108c = true;
    }
}
