package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class W implements java.util.concurrent.Executor {

    /* renamed from: a, reason: collision with root package name */
    public final O7.E f3112a;

    public W(O7.E e9) {
        this.f3112a = e9;
    }

    @Override // java.util.concurrent.Executor
    public void execute(java.lang.Runnable runnable) {
        O7.E e9 = this.f3112a;
        kotlin.coroutines.e eVar = kotlin.coroutines.e.f27367a;
        if (e9.t(eVar)) {
            this.f3112a.o(eVar, runnable);
        } else {
            runnable.run();
        }
    }

    public java.lang.String toString() {
        return this.f3112a.toString();
    }
}
