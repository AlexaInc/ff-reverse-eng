package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RtpCapabilities {
    public java.util.List<org.webrtc.RtpCapabilities.CodecCapability> codecs;
    public java.util.List<org.webrtc.RtpCapabilities.HeaderExtensionCapability> headerExtensions;

    public static class CodecCapability {
        public java.lang.Integer clockRate;
        public org.webrtc.MediaStreamTrack.MediaType kind;
        public java.lang.String mimeType;
        public java.lang.String name;
        public java.lang.Integer numChannels;
        public java.util.Map<java.lang.String, java.lang.String> parameters;
        public int preferredPayloadType;

        public CodecCapability() {
        }

        @org.webrtc.CalledByNative("CodecCapability")
        java.lang.Integer getClockRate() {
            return this.clockRate;
        }

        @org.webrtc.CalledByNative("CodecCapability")
        org.webrtc.MediaStreamTrack.MediaType getKind() {
            return this.kind;
        }

        @org.webrtc.CalledByNative("CodecCapability")
        java.lang.String getName() {
            return this.name;
        }

        @org.webrtc.CalledByNative("CodecCapability")
        java.lang.Integer getNumChannels() {
            return this.numChannels;
        }

        @org.webrtc.CalledByNative("CodecCapability")
        java.util.Map getParameters() {
            return this.parameters;
        }

        @org.webrtc.CalledByNative("CodecCapability")
        int getPreferredPayloadType() {
            return this.preferredPayloadType;
        }

        @org.webrtc.CalledByNative("CodecCapability")
        CodecCapability(int i9, java.lang.String str, org.webrtc.MediaStreamTrack.MediaType mediaType, java.lang.Integer num, java.lang.Integer num2, java.lang.String str2, java.util.Map<java.lang.String, java.lang.String> map) {
            this.preferredPayloadType = i9;
            this.name = str;
            this.kind = mediaType;
            this.clockRate = num;
            this.numChannels = num2;
            this.parameters = map;
            this.mimeType = str2;
        }
    }

    public static class HeaderExtensionCapability {
        private final boolean preferredEncrypted;
        private final int preferredId;
        private final java.lang.String uri;

        @org.webrtc.CalledByNative("HeaderExtensionCapability")
        HeaderExtensionCapability(java.lang.String str, int i9, boolean z9) {
            this.uri = str;
            this.preferredId = i9;
            this.preferredEncrypted = z9;
        }

        @org.webrtc.CalledByNative("HeaderExtensionCapability")
        public boolean getPreferredEncrypted() {
            return this.preferredEncrypted;
        }

        @org.webrtc.CalledByNative("HeaderExtensionCapability")
        public int getPreferredId() {
            return this.preferredId;
        }

        @org.webrtc.CalledByNative("HeaderExtensionCapability")
        public java.lang.String getUri() {
            return this.uri;
        }
    }

    @org.webrtc.CalledByNative
    RtpCapabilities(java.util.List<org.webrtc.RtpCapabilities.CodecCapability> list, java.util.List<org.webrtc.RtpCapabilities.HeaderExtensionCapability> list2) {
        this.headerExtensions = list2;
        this.codecs = list;
    }

    @org.webrtc.CalledByNative
    java.util.List<org.webrtc.RtpCapabilities.CodecCapability> getCodecs() {
        return this.codecs;
    }

    @org.webrtc.CalledByNative
    public java.util.List<org.webrtc.RtpCapabilities.HeaderExtensionCapability> getHeaderExtensions() {
        return this.headerExtensions;
    }
}
