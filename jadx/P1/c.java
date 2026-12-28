package P1;

import android.os.Bundle;
import com.FF.voiceengine.FFVoiceConst;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends M1.b {

    /* renamed from: d, reason: collision with root package name */
    public String f1922d;

    /* renamed from: e, reason: collision with root package name */
    public int f1923e;

    public c(Bundle bundle) {
        b(bundle);
    }

    @Override // M1.b
    public void b(Bundle bundle) {
        this.f1303a = bundle.getInt("_aweme_open_sdk_params_error_code");
        this.f1304b = bundle.getString("_aweme_open_sdk_params_error_msg");
        this.f1305c = bundle.getBundle("_bytedance_params_extra");
        this.f1922d = bundle.getString("_aweme_open_sdk_params_state");
        this.f1923e = bundle.getInt("_aweme_open_sdk_params_sub_error_code", FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_UNKNOWN);
    }

    @Override // M1.b
    public int c() {
        return 4;
    }

    @Override // M1.b
    public void e(Bundle bundle) {
        bundle.putInt("_aweme_open_sdk_params_error_code", this.f1303a);
        bundle.putString("_aweme_open_sdk_params_error_msg", this.f1304b);
        bundle.putInt("_aweme_open_sdk_params_type", c());
        bundle.putBundle("_bytedance_params_extra", this.f1305c);
        bundle.putString("_aweme_open_sdk_params_state", this.f1922d);
        bundle.putInt("_aweme_open_sdk_params_sub_error_code", this.f1923e);
    }
}
