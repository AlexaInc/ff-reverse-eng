package z3;

import com.google.android.gms.common.ConnectionResult;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class E extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final ConnectionResult f24130a;

    public E(ConnectionResult connectionResult) {
        AbstractC2546k.b(connectionResult.M2(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f24130a = connectionResult;
    }
}
