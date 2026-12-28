package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DtmfSender {
    private long nativeDtmfSender;

    public DtmfSender(long j9) {
        this.nativeDtmfSender = j9;
    }

    private void checkDtmfSenderExists() {
        if (this.nativeDtmfSender == 0) {
            throw new java.lang.IllegalStateException("DtmfSender has been disposed.");
        }
    }

    private static native boolean nativeCanInsertDtmf(long j9);

    private static native int nativeDuration(long j9);

    private static native boolean nativeInsertDtmf(long j9, java.lang.String str, int i9, int i10);

    private static native int nativeInterToneGap(long j9);

    private static native java.lang.String nativeTones(long j9);

    public boolean canInsertDtmf() {
        checkDtmfSenderExists();
        return nativeCanInsertDtmf(this.nativeDtmfSender);
    }

    public void dispose() {
        checkDtmfSenderExists();
        org.webrtc.JniCommon.nativeReleaseRef(this.nativeDtmfSender);
        this.nativeDtmfSender = 0L;
    }

    public int duration() {
        checkDtmfSenderExists();
        return nativeDuration(this.nativeDtmfSender);
    }

    public boolean insertDtmf(java.lang.String str, int i9, int i10) {
        checkDtmfSenderExists();
        return nativeInsertDtmf(this.nativeDtmfSender, str, i9, i10);
    }

    public int interToneGap() {
        checkDtmfSenderExists();
        return nativeInterToneGap(this.nativeDtmfSender);
    }

    public java.lang.String tones() {
        checkDtmfSenderExists();
        return nativeTones(this.nativeDtmfSender);
    }
}
