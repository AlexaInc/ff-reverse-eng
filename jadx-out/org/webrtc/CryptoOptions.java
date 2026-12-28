package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class CryptoOptions {
    private final org.webrtc.CryptoOptions.SFrame sframe;
    private final org.webrtc.CryptoOptions.Srtp srtp;

    public static class Builder {
        private boolean enableAes128Sha1_32CryptoCipher;
        private boolean enableEncryptedRtpHeaderExtensions;
        private boolean enableGcmCryptoSuites;
        private boolean requireFrameEncryption;

        public org.webrtc.CryptoOptions createCryptoOptions() {
            return new org.webrtc.CryptoOptions(this.enableGcmCryptoSuites, this.enableAes128Sha1_32CryptoCipher, this.enableEncryptedRtpHeaderExtensions, this.requireFrameEncryption);
        }

        public org.webrtc.CryptoOptions.Builder setEnableAes128Sha1_32CryptoCipher(boolean z9) {
            this.enableAes128Sha1_32CryptoCipher = z9;
            return this;
        }

        public org.webrtc.CryptoOptions.Builder setEnableEncryptedRtpHeaderExtensions(boolean z9) {
            this.enableEncryptedRtpHeaderExtensions = z9;
            return this;
        }

        public org.webrtc.CryptoOptions.Builder setEnableGcmCryptoSuites(boolean z9) {
            this.enableGcmCryptoSuites = z9;
            return this;
        }

        public org.webrtc.CryptoOptions.Builder setRequireFrameEncryption(boolean z9) {
            this.requireFrameEncryption = z9;
            return this;
        }

        private Builder() {
        }
    }

    public final class SFrame {
        private final boolean requireFrameEncryption;

        @org.webrtc.CalledByNative("SFrame")
        public boolean getRequireFrameEncryption() {
            return this.requireFrameEncryption;
        }

        private SFrame(boolean z9) {
            this.requireFrameEncryption = z9;
        }
    }

    public final class Srtp {
        private final boolean enableAes128Sha1_32CryptoCipher;
        private final boolean enableEncryptedRtpHeaderExtensions;
        private final boolean enableGcmCryptoSuites;

        @org.webrtc.CalledByNative("Srtp")
        public boolean getEnableAes128Sha1_32CryptoCipher() {
            return this.enableAes128Sha1_32CryptoCipher;
        }

        @org.webrtc.CalledByNative("Srtp")
        public boolean getEnableEncryptedRtpHeaderExtensions() {
            return this.enableEncryptedRtpHeaderExtensions;
        }

        @org.webrtc.CalledByNative("Srtp")
        public boolean getEnableGcmCryptoSuites() {
            return this.enableGcmCryptoSuites;
        }

        private Srtp(boolean z9, boolean z10, boolean z11) {
            this.enableGcmCryptoSuites = z9;
            this.enableAes128Sha1_32CryptoCipher = z10;
            this.enableEncryptedRtpHeaderExtensions = z11;
        }
    }

    public static org.webrtc.CryptoOptions.Builder builder() {
        return new org.webrtc.CryptoOptions.Builder();
    }

    @org.webrtc.CalledByNative
    public org.webrtc.CryptoOptions.SFrame getSFrame() {
        return this.sframe;
    }

    @org.webrtc.CalledByNative
    public org.webrtc.CryptoOptions.Srtp getSrtp() {
        return this.srtp;
    }

    private CryptoOptions(boolean z9, boolean z10, boolean z11, boolean z12) {
        this.srtp = new org.webrtc.CryptoOptions.Srtp(z9, z10, z11);
        this.sframe = new org.webrtc.CryptoOptions.SFrame(z12);
    }
}
