package P1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c extends M1.b {

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f3310d;

    /* renamed from: e, reason: collision with root package name */
    public int f3311e;

    public c(android.os.Bundle bundle) {
        b(bundle);
    }

    @Override // M1.b
    public void b(android.os.Bundle bundle) {
        this.f2351a = bundle.getInt("_aweme_open_sdk_params_error_code");
        this.f2352b = bundle.getString("_aweme_open_sdk_params_error_msg");
        this.f2353c = bundle.getBundle("_bytedance_params_extra");
        this.f3310d = bundle.getString("_aweme_open_sdk_params_state");
        this.f3311e = bundle.getInt("_aweme_open_sdk_params_sub_error_code", com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_UNKNOWN);
    }

    @Override // M1.b
    public int c() {
        return 4;
    }

    @Override // M1.b
    public void e(android.os.Bundle bundle) {
        bundle.putInt("_aweme_open_sdk_params_error_code", this.f2351a);
        bundle.putString("_aweme_open_sdk_params_error_msg", this.f2352b);
        bundle.putInt("_aweme_open_sdk_params_type", c());
        bundle.putBundle("_bytedance_params_extra", this.f2353c);
        bundle.putString("_aweme_open_sdk_params_state", this.f3310d);
        bundle.putInt("_aweme_open_sdk_params_sub_error_code", this.f3311e);
    }
}
