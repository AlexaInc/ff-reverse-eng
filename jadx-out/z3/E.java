package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class E extends java.lang.Exception {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.ConnectionResult f33048a;

    public E(com.google.android.gms.common.ConnectionResult connectionResult) {
        z3.AbstractC3519k.b(connectionResult.M2(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f33048a = connectionResult;
    }
}
