package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RtpParameters {
    public final java.util.List<org.webrtc.RtpParameters.Codec> codecs;
    public org.webrtc.RtpParameters.DegradationPreference degradationPreference;
    public final java.util.List<org.webrtc.RtpParameters.Encoding> encodings;
    private final java.util.List<org.webrtc.RtpParameters.HeaderExtension> headerExtensions;
    private final org.webrtc.RtpParameters.Rtcp rtcp;
    public final java.lang.String transactionId;

    public static class Codec {
        public java.lang.Integer clockRate;
        org.webrtc.MediaStreamTrack.MediaType kind;
        public java.lang.String name;
        public java.lang.Integer numChannels;
        public java.util.Map<java.lang.String, java.lang.String> parameters;
        public int payloadType;

        @org.webrtc.CalledByNative("Codec")
        Codec(int i9, java.lang.String str, org.webrtc.MediaStreamTrack.MediaType mediaType, java.lang.Integer num, java.lang.Integer num2, java.util.Map<java.lang.String, java.lang.String> map) {
            this.payloadType = i9;
            this.name = str;
            this.kind = mediaType;
            this.clockRate = num;
            this.numChannels = num2;
            this.parameters = map;
        }

        @org.webrtc.CalledByNative("Codec")
        java.lang.Integer getClockRate() {
            return this.clockRate;
        }

        @org.webrtc.CalledByNative("Codec")
        org.webrtc.MediaStreamTrack.MediaType getKind() {
            return this.kind;
        }

        @org.webrtc.CalledByNative("Codec")
        java.lang.String getName() {
            return this.name;
        }

        @org.webrtc.CalledByNative("Codec")
        java.lang.Integer getNumChannels() {
            return this.numChannels;
        }

        @org.webrtc.CalledByNative("Codec")
        java.util.Map getParameters() {
            return this.parameters;
        }

        @org.webrtc.CalledByNative("Codec")
        int getPayloadType() {
            return this.payloadType;
        }
    }

    public enum DegradationPreference {
        DISABLED,
        MAINTAIN_FRAMERATE,
        MAINTAIN_RESOLUTION,
        BALANCED;

        @org.webrtc.CalledByNative("DegradationPreference")
        static org.webrtc.RtpParameters.DegradationPreference fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    public static class HeaderExtension {
        private final boolean encrypted;
        private final int id;
        private final java.lang.String uri;

        @org.webrtc.CalledByNative("HeaderExtension")
        HeaderExtension(java.lang.String str, int i9, boolean z9) {
            this.uri = str;
            this.id = i9;
            this.encrypted = z9;
        }

        @org.webrtc.CalledByNative("HeaderExtension")
        public boolean getEncrypted() {
            return this.encrypted;
        }

        @org.webrtc.CalledByNative("HeaderExtension")
        public int getId() {
            return this.id;
        }

        @org.webrtc.CalledByNative("HeaderExtension")
        public java.lang.String getUri() {
            return this.uri;
        }
    }

    public static class Rtcp {
        private final java.lang.String cname;
        private final boolean reducedSize;

        @org.webrtc.CalledByNative("Rtcp")
        Rtcp(java.lang.String str, boolean z9) {
            this.cname = str;
            this.reducedSize = z9;
        }

        @org.webrtc.CalledByNative("Rtcp")
        public java.lang.String getCname() {
            return this.cname;
        }

        @org.webrtc.CalledByNative("Rtcp")
        public boolean getReducedSize() {
            return this.reducedSize;
        }
    }

    @org.webrtc.CalledByNative
    RtpParameters(java.lang.String str, org.webrtc.RtpParameters.DegradationPreference degradationPreference, org.webrtc.RtpParameters.Rtcp rtcp, java.util.List<org.webrtc.RtpParameters.HeaderExtension> list, java.util.List<org.webrtc.RtpParameters.Encoding> list2, java.util.List<org.webrtc.RtpParameters.Codec> list3) {
        this.transactionId = str;
        this.degradationPreference = degradationPreference;
        this.rtcp = rtcp;
        this.headerExtensions = list;
        this.encodings = list2;
        this.codecs = list3;
    }

    @org.webrtc.CalledByNative
    java.util.List<org.webrtc.RtpParameters.Codec> getCodecs() {
        return this.codecs;
    }

    @org.webrtc.CalledByNative
    org.webrtc.RtpParameters.DegradationPreference getDegradationPreference() {
        return this.degradationPreference;
    }

    @org.webrtc.CalledByNative
    java.util.List<org.webrtc.RtpParameters.Encoding> getEncodings() {
        return this.encodings;
    }

    @org.webrtc.CalledByNative
    public java.util.List<org.webrtc.RtpParameters.HeaderExtension> getHeaderExtensions() {
        return this.headerExtensions;
    }

    @org.webrtc.CalledByNative
    public org.webrtc.RtpParameters.Rtcp getRtcp() {
        return this.rtcp;
    }

    @org.webrtc.CalledByNative
    java.lang.String getTransactionId() {
        return this.transactionId;
    }

    public static class Encoding {
        public boolean active;
        public boolean adaptiveAudioPacketTime;
        public double bitratePriority;
        public java.lang.Integer maxBitrateBps;
        public java.lang.Integer maxFramerate;
        public java.lang.Integer minBitrateBps;
        public int networkPriority;
        public java.lang.Integer numTemporalLayers;
        public java.lang.String rid;
        public java.lang.Double scaleResolutionDownBy;
        public java.lang.Long ssrc;

        public Encoding(java.lang.String str, boolean z9, java.lang.Double d9) {
            this.bitratePriority = 1.0d;
            this.networkPriority = 1;
            this.rid = str;
            this.active = z9;
            this.scaleResolutionDownBy = d9;
        }

        @org.webrtc.CalledByNative("Encoding")
        boolean getActive() {
            return this.active;
        }

        @org.webrtc.CalledByNative("Encoding")
        boolean getAdaptivePTime() {
            return this.adaptiveAudioPacketTime;
        }

        @org.webrtc.CalledByNative("Encoding")
        double getBitratePriority() {
            return this.bitratePriority;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.Integer getMaxBitrateBps() {
            return this.maxBitrateBps;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.Integer getMaxFramerate() {
            return this.maxFramerate;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.Integer getMinBitrateBps() {
            return this.minBitrateBps;
        }

        @org.webrtc.CalledByNative("Encoding")
        int getNetworkPriority() {
            return this.networkPriority;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.Integer getNumTemporalLayers() {
            return this.numTemporalLayers;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.String getRid() {
            return this.rid;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.Double getScaleResolutionDownBy() {
            return this.scaleResolutionDownBy;
        }

        @org.webrtc.CalledByNative("Encoding")
        java.lang.Long getSsrc() {
            return this.ssrc;
        }

        @org.webrtc.CalledByNative("Encoding")
        Encoding(java.lang.String str, boolean z9, double d9, int i9, java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3, java.lang.Integer num4, java.lang.Double d10, java.lang.Long l9, boolean z10) {
            this.rid = str;
            this.active = z9;
            this.bitratePriority = d9;
            this.networkPriority = i9;
            this.maxBitrateBps = num;
            this.minBitrateBps = num2;
            this.maxFramerate = num3;
            this.numTemporalLayers = num4;
            this.scaleResolutionDownBy = d10;
            this.ssrc = l9;
            this.adaptiveAudioPacketTime = z10;
        }
    }
}
