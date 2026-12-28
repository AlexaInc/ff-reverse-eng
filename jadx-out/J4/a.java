package J4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a extends J4.f {

    /* renamed from: a, reason: collision with root package name */
    private final android.graphics.Typeface f1813a;

    /* renamed from: b, reason: collision with root package name */
    private final J4.a.InterfaceC0035a f1814b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1815c;

    /* renamed from: J4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0035a {
        void a(android.graphics.Typeface typeface);
    }

    public a(J4.a.InterfaceC0035a interfaceC0035a, android.graphics.Typeface typeface) {
        this.f1813a = typeface;
        this.f1814b = interfaceC0035a;
    }

    private void d(android.graphics.Typeface typeface) {
        if (this.f1815c) {
            return;
        }
        this.f1814b.a(typeface);
    }

    @Override // J4.f
    public void a(int i9) {
        d(this.f1813a);
    }

    @Override // J4.f
    public void b(android.graphics.Typeface typeface, boolean z9) {
        d(typeface);
    }

    public void c() {
        this.f1815c = true;
    }
}
