package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class PeerConnection {
    public static final int PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS = 32768;
    private final java.util.List<org.webrtc.MediaStream> localStreams;
    private volatile boolean nativeDisposed;
    private final long nativePeerConnection;
    private java.util.List<org.webrtc.RtpReceiver> receivers;
    private java.util.List<org.webrtc.RtpSender> senders;
    private java.util.List<org.webrtc.RtpTransceiver> transceivers;

    public enum AdapterType {
        UNKNOWN(0),
        ETHERNET(1),
        WIFI(2),
        CELLULAR(4),
        VPN(8),
        LOOPBACK(16),
        ADAPTER_TYPE_ANY(32),
        CELLULAR_2G(64),
        CELLULAR_3G(128),
        CELLULAR_4G(256),
        CELLULAR_5G(512);

        private static final java.util.Map<java.lang.Integer, org.webrtc.PeerConnection.AdapterType> BY_BITMASK = new java.util.HashMap();
        public final java.lang.Integer bitMask;

        static {
            for (org.webrtc.PeerConnection.AdapterType adapterType : values()) {
                BY_BITMASK.put(adapterType.bitMask, adapterType);
            }
        }

        AdapterType(java.lang.Integer num) {
            this.bitMask = num;
        }

        @org.webrtc.CalledByNative("AdapterType")
        static org.webrtc.PeerConnection.AdapterType fromNativeIndex(int i9) {
            return BY_BITMASK.get(java.lang.Integer.valueOf(i9));
        }
    }

    public enum BundlePolicy {
        BALANCED,
        MAXBUNDLE,
        MAXCOMPAT
    }

    public enum CandidateNetworkPolicy {
        ALL,
        LOW_COST
    }

    public enum ContinualGatheringPolicy {
        GATHER_ONCE,
        GATHER_CONTINUALLY
    }

    public enum IceConnectionState {
        NEW,
        CHECKING,
        CONNECTED,
        COMPLETED,
        FAILED,
        DISCONNECTED,
        CLOSED;

        @org.webrtc.CalledByNative("IceConnectionState")
        static org.webrtc.PeerConnection.IceConnectionState fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    public enum IceGatheringState {
        NEW,
        GATHERING,
        COMPLETE;

        @org.webrtc.CalledByNative("IceGatheringState")
        static org.webrtc.PeerConnection.IceGatheringState fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    public static class IceServer {
        public final java.lang.String hostname;
        public final java.lang.String password;
        public final java.util.List<java.lang.String> tlsAlpnProtocols;
        public final org.webrtc.PeerConnection.TlsCertPolicy tlsCertPolicy;
        public final java.util.List<java.lang.String> tlsEllipticCurves;

        @java.lang.Deprecated
        public final java.lang.String uri;
        public final java.util.List<java.lang.String> urls;
        public final java.lang.String username;

        public static class Builder {
            private java.lang.String hostname;
            private java.lang.String password;
            private java.util.List<java.lang.String> tlsAlpnProtocols;
            private org.webrtc.PeerConnection.TlsCertPolicy tlsCertPolicy;
            private java.util.List<java.lang.String> tlsEllipticCurves;
            private final java.util.List<java.lang.String> urls;
            private java.lang.String username;

            public org.webrtc.PeerConnection.IceServer createIceServer() {
                return new org.webrtc.PeerConnection.IceServer(this.urls.get(0), this.urls, this.username, this.password, this.tlsCertPolicy, this.hostname, this.tlsAlpnProtocols, this.tlsEllipticCurves);
            }

            public org.webrtc.PeerConnection.IceServer.Builder setHostname(java.lang.String str) {
                this.hostname = str;
                return this;
            }

            public org.webrtc.PeerConnection.IceServer.Builder setPassword(java.lang.String str) {
                this.password = str;
                return this;
            }

            public org.webrtc.PeerConnection.IceServer.Builder setTlsAlpnProtocols(java.util.List<java.lang.String> list) {
                this.tlsAlpnProtocols = list;
                return this;
            }

            public org.webrtc.PeerConnection.IceServer.Builder setTlsCertPolicy(org.webrtc.PeerConnection.TlsCertPolicy tlsCertPolicy) {
                this.tlsCertPolicy = tlsCertPolicy;
                return this;
            }

            public org.webrtc.PeerConnection.IceServer.Builder setTlsEllipticCurves(java.util.List<java.lang.String> list) {
                this.tlsEllipticCurves = list;
                return this;
            }

            public org.webrtc.PeerConnection.IceServer.Builder setUsername(java.lang.String str) {
                this.username = str;
                return this;
            }

            private Builder(java.util.List<java.lang.String> list) {
                this.username = "";
                this.password = "";
                this.tlsCertPolicy = org.webrtc.PeerConnection.TlsCertPolicy.TLS_CERT_POLICY_SECURE;
                this.hostname = "";
                if (list != null && !list.isEmpty()) {
                    this.urls = list;
                    return;
                }
                throw new java.lang.IllegalArgumentException("urls == null || urls.isEmpty(): " + java.lang.String.valueOf(list));
            }
        }

        public static org.webrtc.PeerConnection.IceServer.Builder builder(java.lang.String str) {
            return new org.webrtc.PeerConnection.IceServer.Builder(java.util.Collections.singletonList(str));
        }

        public boolean equals(java.lang.Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof org.webrtc.PeerConnection.IceServer)) {
                return false;
            }
            org.webrtc.PeerConnection.IceServer iceServer = (org.webrtc.PeerConnection.IceServer) obj;
            return this.uri.equals(iceServer.uri) && this.urls.equals(iceServer.urls) && this.username.equals(iceServer.username) && this.password.equals(iceServer.password) && this.tlsCertPolicy.equals(iceServer.tlsCertPolicy) && this.hostname.equals(iceServer.hostname) && this.tlsAlpnProtocols.equals(iceServer.tlsAlpnProtocols) && this.tlsEllipticCurves.equals(iceServer.tlsEllipticCurves);
        }

        @org.webrtc.CalledByNative("IceServer")
        java.lang.String getHostname() {
            return this.hostname;
        }

        @org.webrtc.CalledByNative("IceServer")
        java.lang.String getPassword() {
            return this.password;
        }

        @org.webrtc.CalledByNative("IceServer")
        java.util.List<java.lang.String> getTlsAlpnProtocols() {
            return this.tlsAlpnProtocols;
        }

        @org.webrtc.CalledByNative("IceServer")
        org.webrtc.PeerConnection.TlsCertPolicy getTlsCertPolicy() {
            return this.tlsCertPolicy;
        }

        @org.webrtc.CalledByNative("IceServer")
        java.util.List<java.lang.String> getTlsEllipticCurves() {
            return this.tlsEllipticCurves;
        }

        @org.webrtc.CalledByNative("IceServer")
        java.util.List<java.lang.String> getUrls() {
            return this.urls;
        }

        @org.webrtc.CalledByNative("IceServer")
        java.lang.String getUsername() {
            return this.username;
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(new java.lang.Object[]{this.uri, this.urls, this.username, this.password, this.tlsCertPolicy, this.hostname, this.tlsAlpnProtocols, this.tlsEllipticCurves});
        }

        public java.lang.String toString() {
            return java.lang.String.valueOf(this.urls) + " [" + this.username + ":" + this.password + "] [" + java.lang.String.valueOf(this.tlsCertPolicy) + "] [" + this.hostname + "] [" + java.lang.String.valueOf(this.tlsAlpnProtocols) + "] [" + java.lang.String.valueOf(this.tlsEllipticCurves) + "]";
        }

        @java.lang.Deprecated
        public IceServer(java.lang.String str) {
            this(str, "", "");
        }

        public static org.webrtc.PeerConnection.IceServer.Builder builder(java.util.List<java.lang.String> list) {
            return new org.webrtc.PeerConnection.IceServer.Builder(list);
        }

        @java.lang.Deprecated
        public IceServer(java.lang.String str, java.lang.String str2, java.lang.String str3) {
            this(str, str2, str3, org.webrtc.PeerConnection.TlsCertPolicy.TLS_CERT_POLICY_SECURE);
        }

        @java.lang.Deprecated
        public IceServer(java.lang.String str, java.lang.String str2, java.lang.String str3, org.webrtc.PeerConnection.TlsCertPolicy tlsCertPolicy) {
            this(str, str2, str3, tlsCertPolicy, "");
        }

        @java.lang.Deprecated
        public IceServer(java.lang.String str, java.lang.String str2, java.lang.String str3, org.webrtc.PeerConnection.TlsCertPolicy tlsCertPolicy, java.lang.String str4) {
            this(str, java.util.Collections.singletonList(str), str2, str3, tlsCertPolicy, str4, null, null);
        }

        private IceServer(java.lang.String str, java.util.List<java.lang.String> list, java.lang.String str2, java.lang.String str3, org.webrtc.PeerConnection.TlsCertPolicy tlsCertPolicy, java.lang.String str4, java.util.List<java.lang.String> list2, java.util.List<java.lang.String> list3) {
            if (str != null && list != null && !list.isEmpty()) {
                java.util.Iterator<java.lang.String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        throw new java.lang.IllegalArgumentException("urls element is null: " + java.lang.String.valueOf(list));
                    }
                }
                if (str2 == null) {
                    throw new java.lang.IllegalArgumentException("username == null");
                }
                if (str3 == null) {
                    throw new java.lang.IllegalArgumentException("password == null");
                }
                if (str4 != null) {
                    this.uri = str;
                    this.urls = list;
                    this.username = str2;
                    this.password = str3;
                    this.tlsCertPolicy = tlsCertPolicy;
                    this.hostname = str4;
                    this.tlsAlpnProtocols = list2;
                    this.tlsEllipticCurves = list3;
                    return;
                }
                throw new java.lang.IllegalArgumentException("hostname == null");
            }
            throw new java.lang.IllegalArgumentException("uri == null || urls == null || urls.isEmpty()");
        }
    }

    public enum IceTransportsType {
        NONE,
        RELAY,
        NOHOST,
        ALL
    }

    public enum KeyType {
        RSA,
        ECDSA
    }

    public interface Observer {
        @org.webrtc.CalledByNative("Observer")
        void onAddStream(org.webrtc.MediaStream mediaStream);

        @org.webrtc.CalledByNative("Observer")
        void onAddTrack(org.webrtc.RtpReceiver rtpReceiver, org.webrtc.MediaStream[] mediaStreamArr);

        @org.webrtc.CalledByNative("Observer")
        void onConnectionChange(org.webrtc.PeerConnection.PeerConnectionState peerConnectionState);

        @org.webrtc.CalledByNative("Observer")
        void onDataChannel(org.webrtc.DataChannel dataChannel);

        @org.webrtc.CalledByNative("Observer")
        void onIceCandidate(org.webrtc.IceCandidate iceCandidate);

        @org.webrtc.CalledByNative("Observer")
        void onIceCandidateError(org.webrtc.IceCandidateErrorEvent iceCandidateErrorEvent);

        @org.webrtc.CalledByNative("Observer")
        void onIceCandidatesRemoved(org.webrtc.IceCandidate[] iceCandidateArr);

        @org.webrtc.CalledByNative("Observer")
        void onIceConnectionChange(org.webrtc.PeerConnection.IceConnectionState iceConnectionState);

        @org.webrtc.CalledByNative("Observer")
        void onIceConnectionReceivingChange(boolean z9);

        @org.webrtc.CalledByNative("Observer")
        void onIceGatheringChange(org.webrtc.PeerConnection.IceGatheringState iceGatheringState);

        @org.webrtc.CalledByNative("Observer")
        void onRemoveStream(org.webrtc.MediaStream mediaStream);

        @org.webrtc.CalledByNative("Observer")
        void onRemoveTrack(org.webrtc.RtpReceiver rtpReceiver);

        @org.webrtc.CalledByNative("Observer")
        void onRenegotiationNeeded();

        @org.webrtc.CalledByNative("Observer")
        void onSelectedCandidatePairChanged(org.webrtc.CandidatePairChangeEvent candidatePairChangeEvent);

        @org.webrtc.CalledByNative("Observer")
        void onSignalingChange(org.webrtc.PeerConnection.SignalingState signalingState);

        @org.webrtc.CalledByNative("Observer")
        void onStandardizedIceConnectionChange(org.webrtc.PeerConnection.IceConnectionState iceConnectionState);

        @org.webrtc.CalledByNative("Observer")
        void onTrack(org.webrtc.RtpTransceiver rtpTransceiver);
    }

    public enum PeerConnectionState {
        NEW,
        CONNECTING,
        CONNECTED,
        DISCONNECTED,
        FAILED,
        CLOSED;

        @org.webrtc.CalledByNative("PeerConnectionState")
        static org.webrtc.PeerConnection.PeerConnectionState fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface PortAllocatorFlags {
    }

    public enum PortPrunePolicy {
        NO_PRUNE,
        PRUNE_BASED_ON_PRIORITY,
        KEEP_FIRST_READY
    }

    public static class RTCConfiguration {
        public org.webrtc.RtcCertificatePem certificate;
        public java.util.List<org.webrtc.PeerConnection.IceServer> iceServers;
        public org.webrtc.TurnCustomizer turnCustomizer;
        public org.webrtc.PeerConnection.IceTransportsType iceTransportsType = org.webrtc.PeerConnection.IceTransportsType.ALL;
        public org.webrtc.PeerConnection.BundlePolicy bundlePolicy = org.webrtc.PeerConnection.BundlePolicy.BALANCED;
        public org.webrtc.PeerConnection.RtcpMuxPolicy rtcpMuxPolicy = org.webrtc.PeerConnection.RtcpMuxPolicy.REQUIRE;
        public org.webrtc.PeerConnection.TcpCandidatePolicy tcpCandidatePolicy = org.webrtc.PeerConnection.TcpCandidatePolicy.ENABLED;
        public org.webrtc.PeerConnection.CandidateNetworkPolicy candidateNetworkPolicy = org.webrtc.PeerConnection.CandidateNetworkPolicy.ALL;
        public int audioJitterBufferMaxPackets = 200;
        public boolean audioJitterBufferFastAccelerate = false;
        public int audioJitterBufferMinDelayMs = 0;
        public int audioJitterBufferMaxDelayMs = 0;
        public int iceConnectionReceivingTimeout = -1;
        public int iceBackupCandidatePairPingInterval = -1;
        public org.webrtc.PeerConnection.KeyType keyType = org.webrtc.PeerConnection.KeyType.ECDSA;
        public org.webrtc.PeerConnection.ContinualGatheringPolicy continualGatheringPolicy = org.webrtc.PeerConnection.ContinualGatheringPolicy.GATHER_ONCE;
        public int iceCandidatePoolSize = 0;

        @java.lang.Deprecated
        public boolean pruneTurnPorts = false;
        public org.webrtc.PeerConnection.PortPrunePolicy turnPortPrunePolicy = org.webrtc.PeerConnection.PortPrunePolicy.NO_PRUNE;
        public boolean presumeWritableWhenFullyRelayed = false;
        public boolean surfaceIceCandidatesOnIceTransportTypeChanged = false;
        public java.lang.Integer iceCheckIntervalStrongConnectivityMs = null;
        public java.lang.Integer iceCheckIntervalWeakConnectivityMs = null;
        public java.lang.Integer iceCheckMinInterval = null;
        public java.lang.Integer iceUnwritableTimeMs = null;
        public java.lang.Integer iceUnwritableMinChecks = null;
        public java.lang.Integer stunCandidateKeepaliveIntervalMs = null;
        public java.lang.Integer stableWritableConnectionPingIntervalMs = null;
        public boolean disableIPv6OnWifi = false;
        public int maxIPv6Networks = 5;
        public boolean enableDscp = false;
        public boolean enableCpuOveruseDetection = true;
        public boolean suspendBelowMinBitrate = false;
        public java.lang.Integer screencastMinBitrate = null;
        public org.webrtc.PeerConnection.AdapterType networkPreference = org.webrtc.PeerConnection.AdapterType.UNKNOWN;
        public org.webrtc.PeerConnection.SdpSemantics sdpSemantics = org.webrtc.PeerConnection.SdpSemantics.UNIFIED_PLAN;
        public boolean activeResetSrtpParams = false;
        public org.webrtc.CryptoOptions cryptoOptions = null;
        public java.lang.String turnLoggingId = null;
        public boolean enableImplicitRollback = false;
        public boolean offerExtmapAllowMixed = true;
        public int portAllocatorMinPort = 0;
        public int portAllocatorMaxPort = 0;
        public int portAllocatorFlags = 0;

        public RTCConfiguration(java.util.List<org.webrtc.PeerConnection.IceServer> list) {
            this.iceServers = list;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getActiveResetSrtpParams() {
            return this.activeResetSrtpParams;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getAudioJitterBufferFastAccelerate() {
            return this.audioJitterBufferFastAccelerate;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getAudioJitterBufferMaxDelayMs() {
            return this.audioJitterBufferMaxDelayMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getAudioJitterBufferMaxPackets() {
            return this.audioJitterBufferMaxPackets;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getAudioJitterBufferMinDelayMs() {
            return this.audioJitterBufferMinDelayMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.BundlePolicy getBundlePolicy() {
            return this.bundlePolicy;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.CandidateNetworkPolicy getCandidateNetworkPolicy() {
            return this.candidateNetworkPolicy;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.RtcCertificatePem getCertificate() {
            return this.certificate;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.ContinualGatheringPolicy getContinualGatheringPolicy() {
            return this.continualGatheringPolicy;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.CryptoOptions getCryptoOptions() {
            return this.cryptoOptions;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getDisableIPv6OnWifi() {
            return this.disableIPv6OnWifi;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getEnableCpuOveruseDetection() {
            return this.enableCpuOveruseDetection;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getEnableDscp() {
            return this.enableDscp;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getEnableImplicitRollback() {
            return this.enableImplicitRollback;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getIceBackupCandidatePairPingInterval() {
            return this.iceBackupCandidatePairPingInterval;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getIceCandidatePoolSize() {
            return this.iceCandidatePoolSize;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getIceCheckIntervalStrongConnectivity() {
            return this.iceCheckIntervalStrongConnectivityMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getIceCheckIntervalWeakConnectivity() {
            return this.iceCheckIntervalWeakConnectivityMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getIceCheckMinInterval() {
            return this.iceCheckMinInterval;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getIceConnectionReceivingTimeout() {
            return this.iceConnectionReceivingTimeout;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.util.List<org.webrtc.PeerConnection.IceServer> getIceServers() {
            return this.iceServers;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.IceTransportsType getIceTransportsType() {
            return this.iceTransportsType;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getIceUnwritableMinChecks() {
            return this.iceUnwritableMinChecks;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getIceUnwritableTimeout() {
            return this.iceUnwritableTimeMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.KeyType getKeyType() {
            return this.keyType;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getMaxIPv6Networks() {
            return this.maxIPv6Networks;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.AdapterType getNetworkPreference() {
            return this.networkPreference;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getOfferExtmapAllowMixed() {
            return this.offerExtmapAllowMixed;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getPortAllocatorFlags() {
            return this.portAllocatorFlags;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getPortAllocatorMaxPort() {
            return this.portAllocatorMaxPort;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        int getPortAllocatorMinPort() {
            return this.portAllocatorMinPort;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getPresumeWritableWhenFullyRelayed() {
            return this.presumeWritableWhenFullyRelayed;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getPruneTurnPorts() {
            return this.pruneTurnPorts;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.RtcpMuxPolicy getRtcpMuxPolicy() {
            return this.rtcpMuxPolicy;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getScreencastMinBitrate() {
            return this.screencastMinBitrate;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.SdpSemantics getSdpSemantics() {
            return this.sdpSemantics;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getStableWritableConnectionPingIntervalMs() {
            return this.stableWritableConnectionPingIntervalMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.Integer getStunCandidateKeepaliveInterval() {
            return this.stunCandidateKeepaliveIntervalMs;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getSurfaceIceCandidatesOnIceTransportTypeChanged() {
            return this.surfaceIceCandidatesOnIceTransportTypeChanged;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        boolean getSuspendBelowMinBitrate() {
            return this.suspendBelowMinBitrate;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.TcpCandidatePolicy getTcpCandidatePolicy() {
            return this.tcpCandidatePolicy;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.TurnCustomizer getTurnCustomizer() {
            return this.turnCustomizer;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        java.lang.String getTurnLoggingId() {
            return this.turnLoggingId;
        }

        @org.webrtc.CalledByNative("RTCConfiguration")
        org.webrtc.PeerConnection.PortPrunePolicy getTurnPortPrunePolicy() {
            return this.turnPortPrunePolicy;
        }
    }

    public enum RtcpMuxPolicy {
        NEGOTIATE,
        REQUIRE
    }

    public enum SdpSemantics {
        PLAN_B,
        UNIFIED_PLAN
    }

    public enum SignalingState {
        STABLE,
        HAVE_LOCAL_OFFER,
        HAVE_LOCAL_PRANSWER,
        HAVE_REMOTE_OFFER,
        HAVE_REMOTE_PRANSWER,
        CLOSED;

        @org.webrtc.CalledByNative("SignalingState")
        static org.webrtc.PeerConnection.SignalingState fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    public enum TcpCandidatePolicy {
        ENABLED,
        DISABLED
    }

    public enum TlsCertPolicy {
        TLS_CERT_POLICY_SECURE,
        TLS_CERT_POLICY_INSECURE_NO_CHECK
    }

    public PeerConnection(org.webrtc.NativePeerConnectionFactory nativePeerConnectionFactory) {
        this(nativePeerConnectionFactory.createNativePeerConnection());
    }

    public static long createNativePeerConnectionObserver(org.webrtc.PeerConnection.Observer observer) {
        return nativeCreatePeerConnectionObserver(observer);
    }

    private native boolean nativeAddIceCandidate(java.lang.String str, int i9, java.lang.String str2);

    private native void nativeAddIceCandidateWithObserver(java.lang.String str, int i9, java.lang.String str2, org.webrtc.AddIceObserver addIceObserver);

    private native boolean nativeAddLocalStream(long j9);

    private native org.webrtc.RtpSender nativeAddTrack(long j9, java.util.List<java.lang.String> list);

    private native org.webrtc.RtpTransceiver nativeAddTransceiverOfType(org.webrtc.MediaStreamTrack.MediaType mediaType, org.webrtc.RtpTransceiver.RtpTransceiverInit rtpTransceiverInit);

    private native org.webrtc.RtpTransceiver nativeAddTransceiverWithTrack(long j9, org.webrtc.RtpTransceiver.RtpTransceiverInit rtpTransceiverInit);

    private native void nativeClose();

    private native org.webrtc.PeerConnection.PeerConnectionState nativeConnectionState();

    private native void nativeCreateAnswer(org.webrtc.SdpObserver sdpObserver, org.webrtc.MediaConstraints mediaConstraints);

    private native org.webrtc.DataChannel nativeCreateDataChannel(java.lang.String str, org.webrtc.DataChannel.Init init);

    private native void nativeCreateOffer(org.webrtc.SdpObserver sdpObserver, org.webrtc.MediaConstraints mediaConstraints);

    private static native long nativeCreatePeerConnectionObserver(org.webrtc.PeerConnection.Observer observer);

    private native org.webrtc.RtpSender nativeCreateSender(java.lang.String str, java.lang.String str2);

    private static native void nativeFreeOwnedPeerConnection(long j9);

    private native org.webrtc.RtcCertificatePem nativeGetCertificate();

    private native org.webrtc.SessionDescription nativeGetLocalDescription();

    private native long nativeGetNativePeerConnection();

    private native java.util.List<org.webrtc.RtpReceiver> nativeGetReceivers();

    private native org.webrtc.SessionDescription nativeGetRemoteDescription();

    private native java.util.List<org.webrtc.RtpSender> nativeGetSenders();

    private native java.util.List<org.webrtc.RtpTransceiver> nativeGetTransceivers();

    private native org.webrtc.PeerConnection.IceConnectionState nativeIceConnectionState();

    private native org.webrtc.PeerConnection.IceGatheringState nativeIceGatheringState();

    private native void nativeNewGetStats(org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback);

    private native void nativeNewGetStatsReceiver(long j9, org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback);

    private native void nativeNewGetStatsSender(long j9, org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback);

    private native boolean nativeOldGetStats(org.webrtc.StatsObserver statsObserver, long j9);

    private native boolean nativeRemoveIceCandidates(org.webrtc.IceCandidate[] iceCandidateArr);

    private native void nativeRemoveLocalStream(long j9);

    private native boolean nativeRemoveTrack(long j9);

    private native void nativeRestartIce();

    private native void nativeSetAudioPlayout(boolean z9);

    private native void nativeSetAudioRecording(boolean z9);

    private native boolean nativeSetBitrate(java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3);

    private native boolean nativeSetConfiguration(org.webrtc.PeerConnection.RTCConfiguration rTCConfiguration);

    private native void nativeSetLocalDescription(org.webrtc.SdpObserver sdpObserver, org.webrtc.SessionDescription sessionDescription);

    private native void nativeSetLocalDescriptionAutomatically(org.webrtc.SdpObserver sdpObserver);

    private native void nativeSetRemoteDescription(org.webrtc.SdpObserver sdpObserver, org.webrtc.SessionDescription sessionDescription);

    private native org.webrtc.PeerConnection.SignalingState nativeSignalingState();

    private native boolean nativeStartRtcEventLog(int i9, int i10);

    private native void nativeStopRtcEventLog();

    public boolean addIceCandidate(org.webrtc.IceCandidate iceCandidate) {
        return nativeAddIceCandidate(iceCandidate.sdpMid, iceCandidate.sdpMLineIndex, iceCandidate.sdp);
    }

    public boolean addStream(org.webrtc.MediaStream mediaStream) {
        if (!nativeAddLocalStream(mediaStream.getNativeMediaStream())) {
            return false;
        }
        this.localStreams.add(mediaStream);
        return true;
    }

    public org.webrtc.RtpSender addTrack(org.webrtc.MediaStreamTrack mediaStreamTrack) {
        return addTrack(mediaStreamTrack, java.util.Collections.EMPTY_LIST);
    }

    public org.webrtc.RtpTransceiver addTransceiver(org.webrtc.MediaStreamTrack mediaStreamTrack) {
        return addTransceiver(mediaStreamTrack, new org.webrtc.RtpTransceiver.RtpTransceiverInit());
    }

    public void close() {
        nativeClose();
    }

    public org.webrtc.PeerConnection.PeerConnectionState connectionState() {
        return nativeConnectionState();
    }

    public void createAnswer(org.webrtc.SdpObserver sdpObserver, org.webrtc.MediaConstraints mediaConstraints) {
        nativeCreateAnswer(sdpObserver, mediaConstraints);
    }

    public org.webrtc.DataChannel createDataChannel(java.lang.String str, org.webrtc.DataChannel.Init init) {
        return nativeCreateDataChannel(str, init);
    }

    public void createOffer(org.webrtc.SdpObserver sdpObserver, org.webrtc.MediaConstraints mediaConstraints) {
        nativeCreateOffer(sdpObserver, mediaConstraints);
    }

    public org.webrtc.RtpSender createSender(java.lang.String str, java.lang.String str2) {
        org.webrtc.RtpSender nativeCreateSender = nativeCreateSender(str, str2);
        if (nativeCreateSender != null) {
            this.senders.add(nativeCreateSender);
        }
        return nativeCreateSender;
    }

    public synchronized void dispose() {
        try {
            if (this.nativeDisposed) {
                return;
            }
            this.nativeDisposed = true;
            close();
            for (org.webrtc.MediaStream mediaStream : this.localStreams) {
                nativeRemoveLocalStream(mediaStream.getNativeMediaStream());
                mediaStream.dispose();
            }
            this.localStreams.clear();
            java.util.Iterator<org.webrtc.RtpSender> it = this.senders.iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            this.senders.clear();
            java.util.Iterator<org.webrtc.RtpReceiver> it2 = this.receivers.iterator();
            while (it2.hasNext()) {
                it2.next().dispose();
            }
            java.util.Iterator<org.webrtc.RtpTransceiver> it3 = this.transceivers.iterator();
            while (it3.hasNext()) {
                it3.next().dispose();
            }
            this.transceivers.clear();
            this.receivers.clear();
            nativeFreeOwnedPeerConnection(this.nativePeerConnection);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public org.webrtc.RtcCertificatePem getCertificate() {
        return nativeGetCertificate();
    }

    public org.webrtc.SessionDescription getLocalDescription() {
        return nativeGetLocalDescription();
    }

    @org.webrtc.CalledByNative
    synchronized long getNativeOwnedPeerConnection() {
        return this.nativeDisposed ? 0L : this.nativePeerConnection;
    }

    public long getNativePeerConnection() {
        return nativeGetNativePeerConnection();
    }

    public java.util.List<org.webrtc.RtpReceiver> getReceivers() {
        java.util.Iterator<org.webrtc.RtpReceiver> it = this.receivers.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        java.util.List<org.webrtc.RtpReceiver> nativeGetReceivers = nativeGetReceivers();
        this.receivers = nativeGetReceivers;
        return j$.util.DesugarCollections.unmodifiableList(nativeGetReceivers);
    }

    public org.webrtc.SessionDescription getRemoteDescription() {
        return nativeGetRemoteDescription();
    }

    public java.util.List<org.webrtc.RtpSender> getSenders() {
        java.util.Iterator<org.webrtc.RtpSender> it = this.senders.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        java.util.List<org.webrtc.RtpSender> nativeGetSenders = nativeGetSenders();
        this.senders = nativeGetSenders;
        return j$.util.DesugarCollections.unmodifiableList(nativeGetSenders);
    }

    @java.lang.Deprecated
    public boolean getStats(org.webrtc.StatsObserver statsObserver, org.webrtc.MediaStreamTrack mediaStreamTrack) {
        return nativeOldGetStats(statsObserver, mediaStreamTrack == null ? 0L : mediaStreamTrack.getNativeMediaStreamTrack());
    }

    public java.util.List<org.webrtc.RtpTransceiver> getTransceivers() {
        java.util.Iterator<org.webrtc.RtpTransceiver> it = this.transceivers.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        java.util.List<org.webrtc.RtpTransceiver> nativeGetTransceivers = nativeGetTransceivers();
        this.transceivers = nativeGetTransceivers;
        return j$.util.DesugarCollections.unmodifiableList(nativeGetTransceivers);
    }

    public org.webrtc.PeerConnection.IceConnectionState iceConnectionState() {
        return nativeIceConnectionState();
    }

    public org.webrtc.PeerConnection.IceGatheringState iceGatheringState() {
        return nativeIceGatheringState();
    }

    public boolean removeIceCandidates(org.webrtc.IceCandidate[] iceCandidateArr) {
        return nativeRemoveIceCandidates(iceCandidateArr);
    }

    public void removeStream(org.webrtc.MediaStream mediaStream) {
        nativeRemoveLocalStream(mediaStream.getNativeMediaStream());
        this.localStreams.remove(mediaStream);
    }

    public boolean removeTrack(org.webrtc.RtpSender rtpSender) {
        if (rtpSender != null) {
            return nativeRemoveTrack(rtpSender.getNativeRtpSender());
        }
        throw new java.lang.NullPointerException("No RtpSender specified for removeTrack.");
    }

    public void restartIce() {
        nativeRestartIce();
    }

    public void setAudioPlayout(boolean z9) {
        nativeSetAudioPlayout(z9);
    }

    public void setAudioRecording(boolean z9) {
        nativeSetAudioRecording(z9);
    }

    public boolean setBitrate(java.lang.Integer num, java.lang.Integer num2, java.lang.Integer num3) {
        return nativeSetBitrate(num, num2, num3);
    }

    public boolean setConfiguration(org.webrtc.PeerConnection.RTCConfiguration rTCConfiguration) {
        return nativeSetConfiguration(rTCConfiguration);
    }

    public void setLocalDescription(org.webrtc.SdpObserver sdpObserver) {
        nativeSetLocalDescriptionAutomatically(sdpObserver);
    }

    public void setRemoteDescription(org.webrtc.SdpObserver sdpObserver, org.webrtc.SessionDescription sessionDescription) {
        nativeSetRemoteDescription(sdpObserver, sessionDescription);
    }

    public org.webrtc.PeerConnection.SignalingState signalingState() {
        return nativeSignalingState();
    }

    public boolean startRtcEventLog(int i9, int i10) {
        return nativeStartRtcEventLog(i9, i10);
    }

    public void stopRtcEventLog() {
        nativeStopRtcEventLog();
    }

    PeerConnection(long j9) {
        this.localStreams = new java.util.ArrayList();
        this.senders = new java.util.ArrayList();
        this.receivers = new java.util.ArrayList();
        this.transceivers = new java.util.ArrayList();
        this.nativePeerConnection = j9;
    }

    public void addIceCandidate(org.webrtc.IceCandidate iceCandidate, org.webrtc.AddIceObserver addIceObserver) {
        nativeAddIceCandidateWithObserver(iceCandidate.sdpMid, iceCandidate.sdpMLineIndex, iceCandidate.sdp, addIceObserver);
    }

    public org.webrtc.RtpSender addTrack(org.webrtc.MediaStreamTrack mediaStreamTrack, java.util.List<java.lang.String> list) {
        if (mediaStreamTrack == null || list == null) {
            throw new java.lang.NullPointerException("No MediaStreamTrack specified in addTrack.");
        }
        org.webrtc.RtpSender nativeAddTrack = nativeAddTrack(mediaStreamTrack.getNativeMediaStreamTrack(), list);
        if (nativeAddTrack == null) {
            throw new java.lang.IllegalStateException("C++ addTrack failed.");
        }
        this.senders.add(nativeAddTrack);
        return nativeAddTrack;
    }

    public org.webrtc.RtpTransceiver addTransceiver(org.webrtc.MediaStreamTrack mediaStreamTrack, org.webrtc.RtpTransceiver.RtpTransceiverInit rtpTransceiverInit) {
        if (mediaStreamTrack == null) {
            throw new java.lang.NullPointerException("No MediaStreamTrack specified for addTransceiver.");
        }
        if (rtpTransceiverInit == null) {
            rtpTransceiverInit = new org.webrtc.RtpTransceiver.RtpTransceiverInit();
        }
        org.webrtc.RtpTransceiver nativeAddTransceiverWithTrack = nativeAddTransceiverWithTrack(mediaStreamTrack.getNativeMediaStreamTrack(), rtpTransceiverInit);
        if (nativeAddTransceiverWithTrack == null) {
            throw new java.lang.IllegalStateException("C++ addTransceiver failed.");
        }
        this.transceivers.add(nativeAddTransceiverWithTrack);
        return nativeAddTransceiverWithTrack;
    }

    public void getStats(org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback) {
        nativeNewGetStats(rTCStatsCollectorCallback);
    }

    public void setLocalDescription(org.webrtc.SdpObserver sdpObserver, org.webrtc.SessionDescription sessionDescription) {
        nativeSetLocalDescription(sdpObserver, sessionDescription);
    }

    public void getStats(org.webrtc.RtpSender rtpSender, org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback) {
        nativeNewGetStatsSender(rtpSender.getNativeRtpSender(), rTCStatsCollectorCallback);
    }

    public void getStats(org.webrtc.RtpReceiver rtpReceiver, org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback) {
        nativeNewGetStatsReceiver(rtpReceiver.getNativeRtpReceiver(), rTCStatsCollectorCallback);
    }

    public org.webrtc.RtpTransceiver addTransceiver(org.webrtc.MediaStreamTrack.MediaType mediaType) {
        return addTransceiver(mediaType, new org.webrtc.RtpTransceiver.RtpTransceiverInit());
    }

    public org.webrtc.RtpTransceiver addTransceiver(org.webrtc.MediaStreamTrack.MediaType mediaType, org.webrtc.RtpTransceiver.RtpTransceiverInit rtpTransceiverInit) {
        if (mediaType != null) {
            if (rtpTransceiverInit == null) {
                rtpTransceiverInit = new org.webrtc.RtpTransceiver.RtpTransceiverInit();
            }
            org.webrtc.RtpTransceiver nativeAddTransceiverOfType = nativeAddTransceiverOfType(mediaType, rtpTransceiverInit);
            if (nativeAddTransceiverOfType != null) {
                this.transceivers.add(nativeAddTransceiverOfType);
                return nativeAddTransceiverOfType;
            }
            throw new java.lang.IllegalStateException("C++ addTransceiver failed.");
        }
        throw new java.lang.NullPointerException("No MediaType specified for addTransceiver.");
    }
}
