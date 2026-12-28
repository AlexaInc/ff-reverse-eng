package j1;

import com.beetalk.sdk.helper.t;
import com.google.gson.annotations.SerializedName;
import k1.C1678a;
import kotlin.Metadata;

@Metadata
/* renamed from: j1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1607a extends C1608b {

    @SerializedName("error")
    private String error;

    @SerializedName("refresh_expiry_time")
    private long refreshExpiryTimeInSeconds;

    @SerializedName("refresh_token")
    private String refreshToken;

    public final C1678a f(int i5) {
        C1678a c1678a = new C1678a(a(), i5, d());
        c1678a.t(c());
        c1678a.w(this.refreshToken);
        c1678a.q((int) b());
        c1678a.u(Integer.valueOf(e()));
        c1678a.v(this.refreshExpiryTimeInSeconds);
        c1678a.r(t.o());
        return c1678a;
    }
}
