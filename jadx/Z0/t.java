package Z0;

import P0.AbstractC0299u;
import android.net.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f3649a = new t();

    private t() {
    }

    public static final NetworkRequest a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        Intrinsics.checkNotNullParameter(iArr, "capabilities");
        Intrinsics.checkNotNullParameter(iArr2, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i5 : iArr) {
            try {
                builder.addCapability(i5);
            } catch (IllegalArgumentException e5) {
                AbstractC0299u.e().l(x.f3651b.a(), "Ignoring adding capability '" + i5 + '\'', e5);
            }
        }
        iArr3 = y.f3654a;
        for (int i6 : iArr3) {
            if (!kotlin.collections.j.v(iArr, i6)) {
                try {
                    builder.removeCapability(i6);
                } catch (IllegalArgumentException e6) {
                    AbstractC0299u.e().l(x.f3651b.a(), "Ignoring removing default capability '" + i6 + '\'', e6);
                }
            }
        }
        for (int i7 : iArr2) {
            builder.addTransportType(i7);
        }
        NetworkRequest build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "networkRequest.build()");
        return build;
    }

    public final x b(int[] iArr, int[] iArr2) {
        Intrinsics.checkNotNullParameter(iArr, "capabilities");
        Intrinsics.checkNotNullParameter(iArr2, "transports");
        return new x(a(iArr, iArr2));
    }

    public final boolean c(NetworkRequest networkRequest, int i5) {
        boolean hasCapability;
        Intrinsics.checkNotNullParameter(networkRequest, "request");
        hasCapability = networkRequest.hasCapability(i5);
        return hasCapability;
    }

    public final boolean d(NetworkRequest networkRequest, int i5) {
        boolean hasTransport;
        Intrinsics.checkNotNullParameter(networkRequest, "request");
        hasTransport = networkRequest.hasTransport(i5);
        return hasTransport;
    }
}
