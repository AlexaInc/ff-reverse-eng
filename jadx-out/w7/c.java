package w7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class c {

    public static final class a extends x7.j {

        /* renamed from: a, reason: collision with root package name */
        private int f32010a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f32011b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f32012c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v7.InterfaceC3351c interfaceC3351c, kotlin.jvm.functions.Function2 function2, java.lang.Object obj) {
            super(interfaceC3351c);
            this.f32011b = function2;
            this.f32012c = obj;
            kotlin.jvm.internal.Intrinsics.d(interfaceC3351c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // x7.AbstractC3459a
        protected java.lang.Object invokeSuspend(java.lang.Object obj) {
            int i9 = this.f32010a;
            if (i9 == 0) {
                this.f32010a = 1;
                s7.AbstractC3244q.b(obj);
                kotlin.jvm.internal.Intrinsics.d(this.f32011b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((kotlin.jvm.functions.Function2) kotlin.jvm.internal.a.c(this.f32011b, 2)).invoke(this.f32012c, this);
            }
            if (i9 != 1) {
                throw new java.lang.IllegalStateException("This coroutine had already completed");
            }
            this.f32010a = 2;
            s7.AbstractC3244q.b(obj);
            return obj;
        }
    }

    public static final class b extends x7.AbstractC3462d {

        /* renamed from: a, reason: collision with root package name */
        private int f32013a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function2 f32014b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f32015c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(v7.InterfaceC3351c interfaceC3351c, kotlin.coroutines.CoroutineContext coroutineContext, kotlin.jvm.functions.Function2 function2, java.lang.Object obj) {
            super(interfaceC3351c, coroutineContext);
            this.f32014b = function2;
            this.f32015c = obj;
            kotlin.jvm.internal.Intrinsics.d(interfaceC3351c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // x7.AbstractC3459a
        protected java.lang.Object invokeSuspend(java.lang.Object obj) {
            int i9 = this.f32013a;
            if (i9 == 0) {
                this.f32013a = 1;
                s7.AbstractC3244q.b(obj);
                kotlin.jvm.internal.Intrinsics.d(this.f32014b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((kotlin.jvm.functions.Function2) kotlin.jvm.internal.a.c(this.f32014b, 2)).invoke(this.f32015c, this);
            }
            if (i9 != 1) {
                throw new java.lang.IllegalStateException("This coroutine had already completed");
            }
            this.f32013a = 2;
            s7.AbstractC3244q.b(obj);
            return obj;
        }
    }

    /* renamed from: w7.c$c, reason: collision with other inner class name */
    public static final class C0399c extends x7.j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0399c(v7.InterfaceC3351c interfaceC3351c) {
            super(interfaceC3351c);
            kotlin.jvm.internal.Intrinsics.d(interfaceC3351c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // x7.AbstractC3459a
        protected java.lang.Object invokeSuspend(java.lang.Object obj) {
            s7.AbstractC3244q.b(obj);
            return obj;
        }
    }

    public static final class d extends x7.AbstractC3462d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v7.InterfaceC3351c interfaceC3351c, kotlin.coroutines.CoroutineContext coroutineContext) {
            super(interfaceC3351c, coroutineContext);
            kotlin.jvm.internal.Intrinsics.d(interfaceC3351c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // x7.AbstractC3459a
        protected java.lang.Object invokeSuspend(java.lang.Object obj) {
            s7.AbstractC3244q.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static v7.InterfaceC3351c a(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, v7.InterfaceC3351c completion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(completion, "completion");
        v7.InterfaceC3351c<?> a9 = x7.h.a(completion);
        if (function2 instanceof x7.AbstractC3459a) {
            return ((x7.AbstractC3459a) function2).create(obj, a9);
        }
        kotlin.coroutines.CoroutineContext context = a9.getContext();
        return context == kotlin.coroutines.e.f27367a ? new w7.c.a(a9, function2, obj) : new w7.c.b(a9, context, function2, obj);
    }

    private static final v7.InterfaceC3351c b(v7.InterfaceC3351c interfaceC3351c) {
        kotlin.coroutines.CoroutineContext context = interfaceC3351c.getContext();
        return context == kotlin.coroutines.e.f27367a ? new w7.c.C0399c(interfaceC3351c) : new w7.c.d(interfaceC3351c, context);
    }

    public static v7.InterfaceC3351c c(v7.InterfaceC3351c interfaceC3351c) {
        v7.InterfaceC3351c<java.lang.Object> intercepted;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaceC3351c, "<this>");
        x7.AbstractC3462d abstractC3462d = interfaceC3351c instanceof x7.AbstractC3462d ? (x7.AbstractC3462d) interfaceC3351c : null;
        return (abstractC3462d == null || (intercepted = abstractC3462d.intercepted()) == null) ? interfaceC3351c : intercepted;
    }

    public static java.lang.Object d(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, v7.InterfaceC3351c completion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(completion, "completion");
        return ((kotlin.jvm.functions.Function2) kotlin.jvm.internal.a.c(function2, 2)).invoke(obj, b(x7.h.a(completion)));
    }
}
