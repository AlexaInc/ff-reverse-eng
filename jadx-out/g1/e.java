package g1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class e extends com.beetalk.sdk.networking.model.CommonResponse {

    @com.google.gson.annotations.SerializedName("swap_token")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String token = "";

    @com.google.gson.annotations.SerializedName("open_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String openId = "";

    public final java.lang.String d() {
        return this.openId;
    }

    public final java.lang.String e() {
        return this.token;
    }
}
