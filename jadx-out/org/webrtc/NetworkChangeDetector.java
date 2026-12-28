package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface NetworkChangeDetector {

    public enum ConnectionType {
        CONNECTION_UNKNOWN,
        CONNECTION_ETHERNET,
        CONNECTION_WIFI,
        CONNECTION_5G,
        CONNECTION_4G,
        CONNECTION_3G,
        CONNECTION_2G,
        CONNECTION_UNKNOWN_CELLULAR,
        CONNECTION_BLUETOOTH,
        CONNECTION_VPN,
        CONNECTION_NONE
    }

    public static class IPAddress {
        public final byte[] address;

        public IPAddress(byte[] bArr) {
            this.address = bArr;
        }

        @org.webrtc.CalledByNative("IPAddress")
        private byte[] getAddress() {
            return this.address;
        }
    }

    public static class NetworkInformation {
        public final long handle;
        public final org.webrtc.NetworkChangeDetector.IPAddress[] ipAddresses;
        public final java.lang.String name;
        public final org.webrtc.NetworkChangeDetector.ConnectionType type;
        public final org.webrtc.NetworkChangeDetector.ConnectionType underlyingTypeForVpn;

        public NetworkInformation(java.lang.String str, org.webrtc.NetworkChangeDetector.ConnectionType connectionType, org.webrtc.NetworkChangeDetector.ConnectionType connectionType2, long j9, org.webrtc.NetworkChangeDetector.IPAddress[] iPAddressArr) {
            this.name = str;
            this.type = connectionType;
            this.underlyingTypeForVpn = connectionType2;
            this.handle = j9;
            this.ipAddresses = iPAddressArr;
        }

        @org.webrtc.CalledByNative("NetworkInformation")
        private org.webrtc.NetworkChangeDetector.ConnectionType getConnectionType() {
            return this.type;
        }

        @org.webrtc.CalledByNative("NetworkInformation")
        private long getHandle() {
            return this.handle;
        }

        @org.webrtc.CalledByNative("NetworkInformation")
        private org.webrtc.NetworkChangeDetector.IPAddress[] getIpAddresses() {
            return this.ipAddresses;
        }

        @org.webrtc.CalledByNative("NetworkInformation")
        private java.lang.String getName() {
            return this.name;
        }

        @org.webrtc.CalledByNative("NetworkInformation")
        private org.webrtc.NetworkChangeDetector.ConnectionType getUnderlyingConnectionTypeForVpn() {
            return this.underlyingTypeForVpn;
        }
    }

    public static abstract class Observer {
        public java.lang.String getFieldTrialsString() {
            return "";
        }

        public abstract void onConnectionTypeChanged(org.webrtc.NetworkChangeDetector.ConnectionType connectionType);

        public abstract void onNetworkConnect(org.webrtc.NetworkChangeDetector.NetworkInformation networkInformation);

        public abstract void onNetworkDisconnect(long j9);

        public abstract void onNetworkPreference(java.util.List<org.webrtc.NetworkChangeDetector.ConnectionType> list, int i9);
    }

    void destroy();

    java.util.List<org.webrtc.NetworkChangeDetector.NetworkInformation> getActiveNetworkList();

    org.webrtc.NetworkChangeDetector.ConnectionType getCurrentConnectionType();

    boolean supportNetworkCallback();
}
