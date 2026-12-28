package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ApplicationContextProvider {
    @org.webrtc.CalledByNative
    public static android.content.Context getApplicationContext() {
        return org.webrtc.ContextUtils.getApplicationContext();
    }
}
