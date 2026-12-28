package g1;

import com.beetalk.sdk.networking.model.CommonResponse;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b extends CommonResponse {

    @SerializedName("request_exec_countdown")
    private final long remainingCoolDownTime;

    @SerializedName("mobile")
    @NotNull
    private final String mobile = "";

    @SerializedName("email")
    @NotNull
    private final String email = "";

    @SerializedName("mobile_to_be")
    @NotNull
    private final String mobileToBe = "";

    @SerializedName("email_to_be")
    @NotNull
    private final String emailToBe = "";

    public final String d() {
        return this.email;
    }

    public final String e() {
        return this.emailToBe;
    }

    public final String f() {
        return this.mobile;
    }

    public final String g() {
        return this.mobileToBe;
    }

    public final long h() {
        return this.remainingCoolDownTime;
    }
}
