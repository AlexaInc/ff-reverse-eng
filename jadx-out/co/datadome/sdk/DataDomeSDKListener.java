package co.datadome.sdk;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class DataDomeSDKListener implements co.datadome.sdk.q {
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

    public void onDataDomeResponse(int i9, java.lang.String str) {
    }

    @Override // co.datadome.sdk.q
    public abstract /* synthetic */ void onError(int i9, java.lang.String str);

    public void onHangOnRequest(int i9) {
    }

    public void willDisplayCaptcha() {
    }
}
