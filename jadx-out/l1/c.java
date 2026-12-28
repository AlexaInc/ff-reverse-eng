package l1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    @com.google.gson.annotations.SerializedName("device_id")
    @org.jetbrains.annotations.NotNull
    private java.lang.String deviceId = "";

    @com.google.gson.annotations.SerializedName("next_refresh_time")
    private long nextRefreshTimeInSeconds;

    public final java.lang.String a() {
        return this.deviceId;
    }

    public final long b() {
        return this.nextRefreshTimeInSeconds;
    }
}
