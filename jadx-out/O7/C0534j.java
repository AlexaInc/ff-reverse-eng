package O7;

/* renamed from: O7.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C0534j implements O7.InterfaceC0536k {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Future f3140a;

    public C0534j(java.util.concurrent.Future future) {
        this.f3140a = future;
    }

    @Override // O7.InterfaceC0536k
    public void b(java.lang.Throwable th) {
        if (th != null) {
            this.f3140a.cancel(false);
        }
    }

    public java.lang.String toString() {
        return "CancelFutureOnCancel[" + this.f3140a + ']';
    }
}
