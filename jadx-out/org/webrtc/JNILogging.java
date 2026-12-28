package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class JNILogging {
    private final org.webrtc.Loggable loggable;

    public JNILogging(org.webrtc.Loggable loggable) {
        this.loggable = loggable;
    }

    @org.webrtc.CalledByNative
    public void logToInjectable(java.lang.String str, java.lang.Integer num, java.lang.String str2) {
        this.loggable.onLogMessage(str, org.webrtc.Logging.Severity.values()[num.intValue()], str2);
    }
}
