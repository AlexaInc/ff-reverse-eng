package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class J0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final O7.E f3097a;

    /* renamed from: b, reason: collision with root package name */
    private final O7.InterfaceC0538l f3098b;

    public J0(O7.E e9, O7.InterfaceC0538l interfaceC0538l) {
        this.f3097a = e9;
        this.f3098b = interfaceC0538l;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3098b.l(this.f3097a, kotlin.Unit.f27331a);
    }
}
