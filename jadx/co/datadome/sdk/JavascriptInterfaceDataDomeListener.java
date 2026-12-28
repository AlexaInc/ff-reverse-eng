package co.datadome.sdk;

import android.webkit.JavascriptInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class JavascriptInterfaceDataDomeListener {
    private DataDomeJavascriptInterfaceListener mListener;

    public interface DataDomeJavascriptInterfaceListener {
        void onCaptchaSuccess(String str);
    }

    JavascriptInterfaceDataDomeListener(DataDomeJavascriptInterfaceListener dataDomeJavascriptInterfaceListener) {
        this.mListener = dataDomeJavascriptInterfaceListener;
    }

    @JavascriptInterface
    public void onCaptchaSuccess(String str) {
        DataDomeJavascriptInterfaceListener dataDomeJavascriptInterfaceListener = this.mListener;
        if (dataDomeJavascriptInterfaceListener != null) {
            dataDomeJavascriptInterfaceListener.onCaptchaSuccess(str);
        }
    }
}
