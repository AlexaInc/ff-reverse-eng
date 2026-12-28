package co.datadome.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
class JavascriptInterfaceDataDomeListener {
    private co.datadome.sdk.JavascriptInterfaceDataDomeListener.DataDomeJavascriptInterfaceListener mListener;

    public interface DataDomeJavascriptInterfaceListener {
        void onCaptchaSuccess(java.lang.String str);
    }

    JavascriptInterfaceDataDomeListener(co.datadome.sdk.JavascriptInterfaceDataDomeListener.DataDomeJavascriptInterfaceListener dataDomeJavascriptInterfaceListener) {
        this.mListener = dataDomeJavascriptInterfaceListener;
    }

    @android.webkit.JavascriptInterface
    public void onCaptchaSuccess(java.lang.String str) {
        co.datadome.sdk.JavascriptInterfaceDataDomeListener.DataDomeJavascriptInterfaceListener dataDomeJavascriptInterfaceListener = this.mListener;
        if (dataDomeJavascriptInterfaceListener != null) {
            dataDomeJavascriptInterfaceListener.onCaptchaSuccess(str);
        }
    }
}
