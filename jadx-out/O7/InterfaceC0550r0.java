package O7;

/* renamed from: O7.r0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InterfaceC0550r0 extends kotlin.coroutines.CoroutineContext.Element {

    /* renamed from: o, reason: collision with root package name */
    public static final O7.InterfaceC0550r0.b f3157o = O7.InterfaceC0550r0.b.f3158a;

    /* renamed from: O7.r0$a */
    public static final class a {
        public static /* synthetic */ void a(O7.InterfaceC0550r0 interfaceC0550r0, java.util.concurrent.CancellationException cancellationException, int i9, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i9 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC0550r0.c(cancellationException);
        }

        public static java.lang.Object b(O7.InterfaceC0550r0 interfaceC0550r0, java.lang.Object obj, kotlin.jvm.functions.Function2 function2) {
            return kotlin.coroutines.CoroutineContext.Element.a.a(interfaceC0550r0, obj, function2);
        }

        public static kotlin.coroutines.CoroutineContext.Element c(O7.InterfaceC0550r0 interfaceC0550r0, kotlin.coroutines.CoroutineContext.b bVar) {
            return kotlin.coroutines.CoroutineContext.Element.a.b(interfaceC0550r0, bVar);
        }

        public static kotlin.coroutines.CoroutineContext d(O7.InterfaceC0550r0 interfaceC0550r0, kotlin.coroutines.CoroutineContext.b bVar) {
            return kotlin.coroutines.CoroutineContext.Element.a.c(interfaceC0550r0, bVar);
        }

        public static kotlin.coroutines.CoroutineContext e(O7.InterfaceC0550r0 interfaceC0550r0, kotlin.coroutines.CoroutineContext coroutineContext) {
            return kotlin.coroutines.CoroutineContext.Element.a.d(interfaceC0550r0, coroutineContext);
        }
    }

    /* renamed from: O7.r0$b */
    public static final class b implements kotlin.coroutines.CoroutineContext.b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ O7.InterfaceC0550r0.b f3158a = new O7.InterfaceC0550r0.b();

        private b() {
        }
    }

    boolean H();

    boolean a();

    void c(java.util.concurrent.CancellationException cancellationException);

    O7.InterfaceC0550r0 getParent();

    O7.r i(O7.InterfaceC0553t interfaceC0553t);

    boolean isCancelled();

    O7.Y j(boolean z9, boolean z10, kotlin.jvm.functions.Function1 function1);

    java.util.concurrent.CancellationException k();

    boolean start();

    O7.Y u(kotlin.jvm.functions.Function1 function1);
}
