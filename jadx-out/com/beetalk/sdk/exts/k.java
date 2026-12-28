package com.beetalk.sdk.exts;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class k<R> {

    /* renamed from: a, reason: collision with root package name */
    private final int f13317a;

    /* renamed from: b, reason: collision with root package name */
    private kotlin.jvm.functions.Function0 f13318b;

    /* renamed from: c, reason: collision with root package name */
    private kotlin.jvm.functions.Function1 f13319c;

    @kotlin.Metadata
    static final class a extends G7.n implements kotlin.jvm.functions.Function0<c1.i> {

        /* renamed from: b, reason: collision with root package name */
        public static final com.beetalk.sdk.exts.k.a f13320b = new com.beetalk.sdk.exts.k.a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c1.i invoke() {
            c1.i h9 = c1.i.h();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(h9, "cancelled(...)");
            return h9;
        }
    }

    @kotlin.Metadata
    static final class b extends G7.n implements kotlin.jvm.functions.Function1<c1.i, java.lang.Boolean> {

        /* renamed from: b, reason: collision with root package name */
        public static final com.beetalk.sdk.exts.k.b f13321b = new com.beetalk.sdk.exts.k.b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Boolean invoke(c1.i it) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
            return java.lang.Boolean.FALSE;
        }
    }

    public k(int i9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<? extends c1.i> task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        this.f13317a = i9;
        this.f13318b = task;
        this.f13319c = com.beetalk.sdk.exts.k.b.f13321b;
    }

    private final c1.i c(final int i9) {
        c1.i n9 = ((c1.i) this.f13318b.invoke()).n(new c1.g() { // from class: com.beetalk.sdk.exts.j
            @Override // c1.g
            public final java.lang.Object a(c1.i iVar) {
                c1.i d9;
                d9 = com.beetalk.sdk.exts.k.d(com.beetalk.sdk.exts.k.this, i9, iVar);
                return d9;
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(n9, "continueWithTask(...)");
        return n9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1.i d(com.beetalk.sdk.exts.k this$0, int i9, c1.i iVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.functions.Function1 function1 = this$0.f13319c;
        kotlin.jvm.internal.Intrinsics.c(iVar);
        return (!((java.lang.Boolean) function1.invoke(iVar)).booleanValue() || i9 <= 0) ? iVar : this$0.c(i9 - 1);
    }

    public final c1.i b(c1.g continuation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(continuation, "continuation");
        c1.i n9 = c(this.f13317a).n(continuation);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(n9, "continueWithTask(...)");
        return n9;
    }

    public final void e(kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.f13319c = function1;
    }

    public /* synthetic */ k(int i9, kotlin.jvm.functions.Function0 function0, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, (i10 & 2) != 0 ? com.beetalk.sdk.exts.k.a.f13320b : function0);
    }
}
