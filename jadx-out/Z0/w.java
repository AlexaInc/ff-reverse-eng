package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final Z0.w f5934a = new Z0.w();

    private w() {
    }

    public final int[] a(android.net.NetworkRequest request) {
        int[] capabilities;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        capabilities = request.getCapabilities();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(capabilities, "request.capabilities");
        return capabilities;
    }

    public final int[] b(android.net.NetworkRequest request) {
        int[] transportTypes;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        transportTypes = request.getTransportTypes();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(transportTypes, "request.transportTypes");
        return transportTypes;
    }
}
