package j1;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: j1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1608b {

    @SerializedName("create_time")
    private long createTimestamp;

    @SerializedName("expiry_time")
    private long expiryTimeInSeconds;

    @SerializedName("platform")
    private int platform;

    @SerializedName("main_active_platform")
    private int primaryPlatform;

    @SerializedName("open_id")
    @NotNull
    private String openId = "";

    @SerializedName("access_token")
    @NotNull
    private String accessToken = "";

    public final String a() {
        return this.accessToken;
    }

    public final long b() {
        return this.expiryTimeInSeconds;
    }

    public final String c() {
        return this.openId;
    }

    public final int d() {
        return this.platform;
    }

    public final int e() {
        return this.primaryPlatform;
    }
}
