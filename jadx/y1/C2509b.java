package y1;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: y1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2509b extends C2508a {

    @SerializedName("google_switch")
    private boolean googleSwitch;

    @SerializedName("web_url")
    @Expose(deserialize = false)
    @NotNull
    private String webUrl = "";

    public final boolean i() {
        return this.googleSwitch;
    }

    public final String j() {
        return this.webUrl;
    }
}
