package g1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class b extends com.beetalk.sdk.networking.model.CommonResponse {

    @com.google.gson.annotations.SerializedName("request_exec_countdown")
    private final long remainingCoolDownTime;

    @com.google.gson.annotations.SerializedName("mobile")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String mobile = "";

    @com.google.gson.annotations.SerializedName("email")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String email = "";

    @com.google.gson.annotations.SerializedName("mobile_to_be")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String mobileToBe = "";

    @com.google.gson.annotations.SerializedName("email_to_be")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String emailToBe = "";

    public final java.lang.String d() {
        return this.email;
    }

    public final java.lang.String e() {
        return this.emailToBe;
    }

    public final java.lang.String f() {
        return this.mobile;
    }

    public final java.lang.String g() {
        return this.mobileToBe;
    }

    public final long h() {
        return this.remainingCoolDownTime;
    }
}
