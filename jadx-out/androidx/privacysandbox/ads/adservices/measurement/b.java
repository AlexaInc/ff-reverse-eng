package androidx.privacysandbox.ads.adservices.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final androidx.privacysandbox.ads.adservices.measurement.b.a f10603a = new androidx.privacysandbox.ads.adservices.measurement.b.a(null);

    public static final class a {

        /* renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a$a, reason: collision with other inner class name */
        static final class C0176a extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ android.content.Context f10604b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0176a(android.content.Context context) {
                super(1);
                this.f10604b = context;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final androidx.privacysandbox.ads.adservices.measurement.d invoke(android.content.Context it) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
                return new androidx.privacysandbox.ads.adservices.measurement.d(this.f10604b);
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.privacysandbox.ads.adservices.measurement.b a(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("AdServicesInfo.version=");
            y0.C3467b c3467b = y0.C3467b.f32859a;
            sb.append(c3467b.a());
            android.util.Log.d("MeasurementManager", sb.toString());
            if (c3467b.a() >= 5) {
                return new androidx.privacysandbox.ads.adservices.measurement.h(context);
            }
            if (c3467b.b() >= 9) {
                return (androidx.privacysandbox.ads.adservices.measurement.b) y0.C3468c.f32862a.a(context, "MeasurementManager", new androidx.privacysandbox.ads.adservices.measurement.b.a.C0176a(context));
            }
            return null;
        }

        private a() {
        }
    }

    public abstract java.lang.Object a(androidx.privacysandbox.ads.adservices.measurement.a aVar, v7.InterfaceC3351c interfaceC3351c);

    public abstract java.lang.Object b(v7.InterfaceC3351c interfaceC3351c);

    public abstract java.lang.Object c(android.net.Uri uri, android.view.InputEvent inputEvent, v7.InterfaceC3351c interfaceC3351c);

    public abstract java.lang.Object d(androidx.privacysandbox.ads.adservices.measurement.n nVar, v7.InterfaceC3351c interfaceC3351c);

    public abstract java.lang.Object e(android.net.Uri uri, v7.InterfaceC3351c interfaceC3351c);

    public abstract java.lang.Object f(androidx.privacysandbox.ads.adservices.measurement.o oVar, v7.InterfaceC3351c interfaceC3351c);

    public abstract java.lang.Object g(androidx.privacysandbox.ads.adservices.measurement.p pVar, v7.InterfaceC3351c interfaceC3351c);
}
