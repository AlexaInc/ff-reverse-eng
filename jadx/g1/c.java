package g1;

import com.beetalk.sdk.networking.model.CommonResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends CommonResponse {

    @SerializedName("identity_token")
    @NotNull
    private final String identityToken = "";

    public final String d() {
        return this.identityToken;
    }
}
