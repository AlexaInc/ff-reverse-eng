package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v.InterfaceC2419a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class U {

    static final class a extends G7.n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0528y f7304b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC2419a f7305c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0528y c0528y, InterfaceC2419a interfaceC2419a) {
            super(1);
            this.f7304b = c0528y;
            this.f7305c = interfaceC2419a;
        }

        public final void a(Object obj) {
            this.f7304b.o(this.f7305c.apply(obj));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.a;
        }
    }

    static final class b implements G7.h, B {

        /* renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function1 f7306a;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f7306a = function1;
        }

        public final s7.c a() {
            return this.f7306a;
        }

        @Override // androidx.lifecycle.B
        public final /* synthetic */ void d(Object obj) {
            this.f7306a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof B) && (obj instanceof G7.h)) {
                return Intrinsics.a(a(), ((G7.h) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    public static final /* synthetic */ AbstractC0527x a(AbstractC0527x abstractC0527x, InterfaceC2419a interfaceC2419a) {
        Intrinsics.checkNotNullParameter(abstractC0527x, "<this>");
        Intrinsics.checkNotNullParameter(interfaceC2419a, "mapFunction");
        C0528y c0528y = new C0528y();
        c0528y.p(abstractC0527x, new b(new a(c0528y, interfaceC2419a)));
        return c0528y;
    }
}
