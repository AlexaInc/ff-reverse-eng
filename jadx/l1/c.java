package l1;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    @SerializedName("device_id")
    @NotNull
    private String deviceId = "";

    @SerializedName("next_refresh_time")
    private long nextRefreshTimeInSeconds;

    public final String a() {
        return this.deviceId;
    }

    public final long b() {
        return this.nextRefreshTimeInSeconds;
    }
}
