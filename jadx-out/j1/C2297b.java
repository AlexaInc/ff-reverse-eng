package j1;

@kotlin.Metadata
/* renamed from: j1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C2297b {

    @com.google.gson.annotations.SerializedName("create_time")
    private long createTimestamp;

    @com.google.gson.annotations.SerializedName("expiry_time")
    private long expiryTimeInSeconds;

    @com.google.gson.annotations.SerializedName("platform")
    private int platform;

    @com.google.gson.annotations.SerializedName("main_active_platform")
    private int primaryPlatform;

    @com.google.gson.annotations.SerializedName("open_id")
    @org.jetbrains.annotations.NotNull
    private java.lang.String openId = "";

    @com.google.gson.annotations.SerializedName("access_token")
    @org.jetbrains.annotations.NotNull
    private java.lang.String accessToken = "";

    public final java.lang.String a() {
        return this.accessToken;
    }

    public final long b() {
        return this.expiryTimeInSeconds;
    }

    public final java.lang.String c() {
        return this.openId;
    }

    public final int d() {
        return this.platform;
    }

    public final int e() {
        return this.primaryPlatform;
    }
}
