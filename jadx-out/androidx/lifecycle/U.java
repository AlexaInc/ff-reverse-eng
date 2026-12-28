package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class U {

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.C0866y f10270b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ v.InterfaceC3331a f10271c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.lifecycle.C0866y c0866y, v.InterfaceC3331a interfaceC3331a) {
            super(1);
            this.f10270b = c0866y;
            this.f10271c = interfaceC3331a;
        }

        public final void a(java.lang.Object obj) {
            this.f10270b.o(this.f10271c.apply(obj));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a(obj);
            return kotlin.Unit.f27331a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class b implements G7.h, androidx.lifecycle.B {

        /* renamed from: a, reason: collision with root package name */
        private final /* synthetic */ kotlin.jvm.functions.Function1 f10272a;

        b(kotlin.jvm.functions.Function1 function) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function, "function");
            this.f10272a = function;
        }

        @Override // G7.h
        public final s7.InterfaceC3230c a() {
            return this.f10272a;
        }

        @Override // androidx.lifecycle.B
        public final /* synthetic */ void d(java.lang.Object obj) {
            this.f10272a.invoke(obj);
        }

        public final boolean equals(java.lang.Object obj) {
            if ((obj instanceof androidx.lifecycle.B) && (obj instanceof G7.h)) {
                return kotlin.jvm.internal.Intrinsics.a(a(), ((G7.h) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    public static final /* synthetic */ androidx.lifecycle.AbstractC0865x a(androidx.lifecycle.AbstractC0865x abstractC0865x, v.InterfaceC3331a mapFunction) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(abstractC0865x, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        androidx.lifecycle.C0866y c0866y = new androidx.lifecycle.C0866y();
        c0866y.p(abstractC0865x, new androidx.lifecycle.U.b(new androidx.lifecycle.U.a(c0866y, mapFunction)));
        return c0866y;
    }
}
