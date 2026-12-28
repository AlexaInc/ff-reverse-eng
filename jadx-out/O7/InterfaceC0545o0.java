package O7;

/* renamed from: O7.o0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InterfaceC0545o0 {

    /* renamed from: O7.o0$a */
    public static final class a implements O7.InterfaceC0545o0 {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.jvm.functions.Function1 f3151a;

        public a(kotlin.jvm.functions.Function1 function1) {
            this.f3151a = function1;
        }

        @Override // O7.InterfaceC0545o0
        public void b(java.lang.Throwable th) {
            this.f3151a.invoke(th);
        }

        public java.lang.String toString() {
            return "InternalCompletionHandler.UserSupplied[" + O7.L.a(this.f3151a) + '@' + O7.L.b(this) + ']';
        }
    }

    void b(java.lang.Throwable th);
}
