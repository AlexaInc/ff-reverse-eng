package O7;

/* renamed from: O7.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InterfaceC0536k extends O7.G0 {

    /* renamed from: O7.k$a */
    public static final class a implements O7.InterfaceC0536k {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.jvm.functions.Function1 f3141a;

        public a(kotlin.jvm.functions.Function1 function1) {
            this.f3141a = function1;
        }

        @Override // O7.InterfaceC0536k
        public void b(java.lang.Throwable th) {
            this.f3141a.invoke(th);
        }

        public java.lang.String toString() {
            return "CancelHandler.UserSupplied[" + O7.L.a(this.f3141a) + '@' + O7.L.b(this) + ']';
        }
    }

    void b(java.lang.Throwable th);
}
