package co.datadome.sdk;

import androidx.annotation.Keep;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class DataDomeSDKListener implements q {
    @Override // co.datadome.sdk.q
    public void onCaptchaCancelled() {
    }

    @Override // co.datadome.sdk.q
    public void onCaptchaDismissed() {
    }

    @Override // co.datadome.sdk.q
    public void onCaptchaLoaded() {
    }

    @Override // co.datadome.sdk.q
    public void onCaptchaSuccess() {
    }

    public void onDataDomeResponse(int i5, String str) {
    }

    @Override // co.datadome.sdk.q
    public abstract /* synthetic */ void onError(int i5, String str);

    public void onHangOnRequest(int i5) {
    }

    public void willDisplayCaptcha() {
    }
}
