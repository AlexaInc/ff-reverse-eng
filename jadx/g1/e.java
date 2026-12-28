package g1;

import com.beetalk.sdk.networking.model.CommonResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e extends CommonResponse {

    @SerializedName("swap_token")
    @NotNull
    private final String token = "";

    @SerializedName("open_id")
    @NotNull
    private final String openId = "";

    public final String d() {
        return this.openId;
    }

    public final String e() {
        return this.token;
    }
}
