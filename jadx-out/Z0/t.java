package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final Z0.t f5933a = new Z0.t();

    private t() {
    }

    public static final android.net.NetworkRequest a(int[] capabilities, int[] transports) {
        int[] iArr;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transports, "transports");
        android.net.NetworkRequest.Builder builder = new android.net.NetworkRequest.Builder();
        for (int i9 : capabilities) {
            try {
                builder.addCapability(i9);
            } catch (java.lang.IllegalArgumentException e9) {
                P0.AbstractC0581u.e().l(Z0.x.f5935b.a(), "Ignoring adding capability '" + i9 + '\'', e9);
            }
        }
        iArr = Z0.y.f5938a;
        for (int i10 : iArr) {
            if (!kotlin.collections.AbstractC2701j.v(capabilities, i10)) {
                try {
                    builder.removeCapability(i10);
                } catch (java.lang.IllegalArgumentException e10) {
                    P0.AbstractC0581u.e().l(Z0.x.f5935b.a(), "Ignoring removing default capability '" + i10 + '\'', e10);
                }
            }
        }
        for (int i11 : transports) {
            builder.addTransportType(i11);
        }
        android.net.NetworkRequest build = builder.build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(build, "networkRequest.build()");
        return build;
    }

    public final Z0.x b(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transports, "transports");
        return new Z0.x(a(capabilities, transports));
    }

    public final boolean c(android.net.NetworkRequest request, int i9) {
        boolean hasCapability;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        hasCapability = request.hasCapability(i9);
        return hasCapability;
    }

    public final boolean d(android.net.NetworkRequest request, int i9) {
        boolean hasTransport;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        hasTransport = request.hasTransport(i9);
        return hasTransport;
    }
}
