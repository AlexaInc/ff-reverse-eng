package g1;

import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.ULongJsonAdapter;
import com.beetalk.sdk.networking.model.CommonResponse;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import k1.C1678a;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: g1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1504a extends CommonResponse {

    @SerializedName("create_time")
    private long createTimestamp;

    @SerializedName("expiry_time")
    private long expiryTimesInSeconds;

    @SerializedName("platform")
    private int platform;

    @SerializedName("main_active_platform")
    private int primaryPlatform;

    @SerializedName("refresh_expiry_time")
    private long refreshExpiryTime;

    @SerializedName("refresh_token")
    private String refreshToken;

    @SerializedName("access_token")
    @NotNull
    private String accessToken = "";

    @SerializedName("scope")
    @NotNull
    private List<String> scope = CollectionsKt.k();

    @SerializedName("uid")
    @JsonAdapter(ULongJsonAdapter.class)
    @NotNull
    private String uid = "";

    @SerializedName("open_id")
    @NotNull
    private String openId = "";

    public final C1678a d(C0755s c0755s) {
        Intrinsics.checkNotNullParameter(c0755s, "session");
        C1678a c1678a = new C1678a(this.accessToken, c0755s.F().b(), this.platform);
        c1678a.w(this.refreshToken);
        c1678a.q((int) this.expiryTimesInSeconds);
        c1678a.w(this.refreshToken);
        c1678a.u(Integer.valueOf(this.primaryPlatform));
        c1678a.t(this.openId);
        c1678a.r(t.o());
        return c1678a;
    }
}
