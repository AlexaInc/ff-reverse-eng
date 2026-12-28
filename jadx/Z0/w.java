package Z0;

import android.net.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f3650a = new w();

    private w() {
    }

    public final int[] a(NetworkRequest networkRequest) {
        int[] capabilities;
        Intrinsics.checkNotNullParameter(networkRequest, "request");
        capabilities = networkRequest.getCapabilities();
        Intrinsics.checkNotNullExpressionValue(capabilities, "request.capabilities");
        return capabilities;
    }

    public final int[] b(NetworkRequest networkRequest) {
        int[] transportTypes;
        Intrinsics.checkNotNullParameter(networkRequest, "request");
        transportTypes = networkRequest.getTransportTypes();
        Intrinsics.checkNotNullExpressionValue(transportTypes, "request.transportTypes");
        return transportTypes;
    }
}
