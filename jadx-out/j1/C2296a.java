package j1;

@kotlin.Metadata
/* renamed from: j1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2296a extends j1.C2297b {

    @com.google.gson.annotations.SerializedName("error")
    private java.lang.String error;

    @com.google.gson.annotations.SerializedName("refresh_expiry_time")
    private long refreshExpiryTimeInSeconds;

    @com.google.gson.annotations.SerializedName("refresh_token")
    private java.lang.String refreshToken;

    public final k1.C2378a f(int i9) {
        k1.C2378a c2378a = new k1.C2378a(a(), i9, d());
        c2378a.t(c());
        c2378a.w(this.refreshToken);
        c2378a.q((int) b());
        c2378a.u(java.lang.Integer.valueOf(e()));
        c2378a.v(this.refreshExpiryTimeInSeconds);
        c2378a.r(com.beetalk.sdk.helper.t.o());
        return c2378a;
    }
}
