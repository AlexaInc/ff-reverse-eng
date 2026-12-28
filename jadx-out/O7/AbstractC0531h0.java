package O7;

/* renamed from: O7.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0531h0 extends O7.E implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: c, reason: collision with root package name */
    public static final O7.AbstractC0531h0.a f3137c = new O7.AbstractC0531h0.a(null);

    /* renamed from: O7.h0$a */
    public static final class a extends kotlin.coroutines.b {

        /* renamed from: O7.h0$a$a, reason: collision with other inner class name */
        static final class C0057a extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final O7.AbstractC0531h0.a.C0057a f3138b = new O7.AbstractC0531h0.a.C0057a();

            C0057a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final O7.AbstractC0531h0 invoke(kotlin.coroutines.CoroutineContext.Element element) {
                if (element instanceof O7.AbstractC0531h0) {
                    return (O7.AbstractC0531h0) element;
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(O7.E.f3084b, O7.AbstractC0531h0.a.C0057a.f3138b);
        }
    }

    public abstract java.util.concurrent.Executor Q();
}
