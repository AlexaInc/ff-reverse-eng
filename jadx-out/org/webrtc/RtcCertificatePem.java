package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RtcCertificatePem {
    private static final long DEFAULT_EXPIRY = 2592000;
    public final java.lang.String certificate;
    public final java.lang.String privateKey;

    @org.webrtc.CalledByNative
    public RtcCertificatePem(java.lang.String str, java.lang.String str2) {
        this.privateKey = str;
        this.certificate = str2;
    }

    public static org.webrtc.RtcCertificatePem generateCertificate() {
        return nativeGenerateCertificate(org.webrtc.PeerConnection.KeyType.ECDSA, DEFAULT_EXPIRY);
    }

    private static native org.webrtc.RtcCertificatePem nativeGenerateCertificate(org.webrtc.PeerConnection.KeyType keyType, long j9);

    @org.webrtc.CalledByNative
    java.lang.String getCertificate() {
        return this.certificate;
    }

    @org.webrtc.CalledByNative
    java.lang.String getPrivateKey() {
        return this.privateKey;
    }

    public static org.webrtc.RtcCertificatePem generateCertificate(org.webrtc.PeerConnection.KeyType keyType) {
        return nativeGenerateCertificate(keyType, DEFAULT_EXPIRY);
    }

    public static org.webrtc.RtcCertificatePem generateCertificate(long j9) {
        return nativeGenerateCertificate(org.webrtc.PeerConnection.KeyType.ECDSA, j9);
    }

    public static org.webrtc.RtcCertificatePem generateCertificate(org.webrtc.PeerConnection.KeyType keyType, long j9) {
        return nativeGenerateCertificate(keyType, j9);
    }
}
