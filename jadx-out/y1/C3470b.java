package y1;

@kotlin.Metadata
/* renamed from: y1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3470b extends y1.C3469a {

    @com.google.gson.annotations.SerializedName("google_switch")
    private boolean googleSwitch;

    @com.google.gson.annotations.SerializedName("web_url")
    @com.google.gson.annotations.Expose(deserialize = false)
    @org.jetbrains.annotations.NotNull
    private java.lang.String webUrl = "";

    public final boolean i() {
        return this.googleSwitch;
    }

    public final java.lang.String j() {
        return this.webUrl;
    }
}
