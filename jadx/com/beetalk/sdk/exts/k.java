package com.beetalk.sdk.exts;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k<R> {

    /* renamed from: a, reason: collision with root package name */
    private final int f10234a;

    /* renamed from: b, reason: collision with root package name */
    private Function0 f10235b;

    /* renamed from: c, reason: collision with root package name */
    private Function1 f10236c;

    @Metadata
    static final class a extends G7.n implements Function0<c1.i> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f10237b = new a();

        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c1.i invoke() {
            c1.i h5 = c1.i.h();
            Intrinsics.checkNotNullExpressionValue(h5, "cancelled(...)");
            return h5;
        }
    }

    @Metadata
    static final class b extends G7.n implements Function1<c1.i, Boolean> {

        /* renamed from: b, reason: collision with root package name */
        public static final b f10238b = new b();

        b() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(c1.i iVar) {
            Intrinsics.checkNotNullParameter(iVar, "it");
            return Boolean.FALSE;
        }
    }

    public k(int i5, @NotNull Function0<? extends c1.i> function0) {
        Intrinsics.checkNotNullParameter(function0, "task");
        this.f10234a = i5;
        this.f10235b = function0;
        this.f10236c = b.f10238b;
    }

    private final c1.i c(final int i5) {
        c1.i n5 = ((c1.i) this.f10235b.invoke()).n(new c1.g() { // from class: com.beetalk.sdk.exts.j
            @Override // c1.g
            public final Object a(c1.i iVar) {
                c1.i d5;
                d5 = k.d(k.this, i5, iVar);
                return d5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(n5, "continueWithTask(...)");
        return n5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1.i d(k kVar, int i5, c1.i iVar) {
        Intrinsics.checkNotNullParameter(kVar, "this$0");
        Function1 function1 = kVar.f10236c;
        Intrinsics.c(iVar);
        return (!((Boolean) function1.invoke(iVar)).booleanValue() || i5 <= 0) ? iVar : kVar.c(i5 - 1);
    }

    public final c1.i b(c1.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "continuation");
        c1.i n5 = c(this.f10234a).n(gVar);
        Intrinsics.checkNotNullExpressionValue(n5, "continueWithTask(...)");
        return n5;
    }

    public final void e(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.f10236c = function1;
    }

    public /* synthetic */ k(int i5, Function0 function0, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i5, (i6 & 2) != 0 ? a.f10237b : function0);
    }
}
