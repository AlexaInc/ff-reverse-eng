package z0;

/* renamed from: z0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3495b {

    /* renamed from: z0.b$a */
    static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f32997b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ O7.O f32998c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.concurrent.futures.c.a aVar, O7.O o9) {
            super(1);
            this.f32997b = aVar;
            this.f32998c = o9;
        }

        public final void a(java.lang.Throwable th) {
            if (th == null) {
                this.f32997b.c(this.f32998c.f());
            } else if (th instanceof java.util.concurrent.CancellationException) {
                this.f32997b.d();
            } else {
                this.f32997b.f(th);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.lang.Throwable) obj);
            return kotlin.Unit.f27331a;
        }
    }

    public static final Y4.d b(final O7.O o9, final java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(o9, "<this>");
        Y4.d a9 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0153c() { // from class: z0.a
            @Override // androidx.concurrent.futures.c.InterfaceC0153c
            public final java.lang.Object a(androidx.concurrent.futures.c.a aVar) {
                java.lang.Object d9;
                d9 = z0.AbstractC3495b.d(O7.O.this, obj, aVar);
                return d9;
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "getFuture { completer ->…      }\n        tag\n    }");
        return a9;
    }

    public static /* synthetic */ Y4.d c(O7.O o9, java.lang.Object obj, int i9, java.lang.Object obj2) {
        if ((i9 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(o9, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object d(O7.O this_asListenableFuture, java.lang.Object obj, androidx.concurrent.futures.c.a completer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(completer, "completer");
        this_asListenableFuture.u(new z0.AbstractC3495b.a(completer, this_asListenableFuture));
        return obj;
    }
}
