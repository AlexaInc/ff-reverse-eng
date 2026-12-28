package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class NetworkMonitorAutoDetect extends android.content.BroadcastReceiver implements org.webrtc.NetworkChangeDetector {
    private static final long INVALID_NET_ID = -1;
    private static final java.lang.String TAG = "NetworkMonitorAutoDetect";
    private static boolean includeWifiDirect;
    private final android.net.ConnectivityManager.NetworkCallback allNetworkCallback;
    final java.util.Set<android.net.Network> availableNetworks;
    private org.webrtc.NetworkChangeDetector.ConnectionType connectionType;
    private org.webrtc.NetworkMonitorAutoDetect.ConnectivityManagerDelegate connectivityManagerDelegate;
    private final android.content.Context context;
    private final android.content.IntentFilter intentFilter;
    private boolean isRegistered;
    private final android.net.ConnectivityManager.NetworkCallback mobileNetworkCallback;
    private final org.webrtc.NetworkChangeDetector.Observer observer;
    private org.webrtc.NetworkMonitorAutoDetect.WifiDirectManagerDelegate wifiDirectManagerDelegate;
    private org.webrtc.NetworkMonitorAutoDetect.WifiManagerDelegate wifiManagerDelegate;
    private java.lang.String wifiSSID;

    static class ConnectivityManagerDelegate {

        @androidx.annotation.NonNull
        private final java.util.Set<android.net.Network> availableNetworks;
        private final android.net.ConnectivityManager connectivityManager;
        private final boolean getAllNetworksFromCache;
        private final boolean includeOtherUidNetworks;
        private final boolean requestVPN;

        ConnectivityManagerDelegate(android.content.Context context, java.util.Set<android.net.Network> set, java.lang.String str) {
            this((android.net.ConnectivityManager) context.getSystemService("connectivity"), set, str);
        }

        private static boolean checkFieldTrial(java.lang.String str, java.lang.String str2, boolean z9) {
            if (str.contains(str2 + ":true")) {
                return true;
            }
            if (str.contains(str2 + ":false")) {
                return false;
            }
            return z9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @android.annotation.SuppressLint({"NewApi"})
        public org.webrtc.NetworkChangeDetector.NetworkInformation networkToInfo(android.net.Network network) {
            android.net.ConnectivityManager connectivityManager;
            if (network == null || (connectivityManager = this.connectivityManager) == null) {
                return null;
            }
            android.net.LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
            if (linkProperties == null) {
                org.webrtc.Logging.w(org.webrtc.NetworkMonitorAutoDetect.TAG, "Detected unknown network: " + network.toString());
                return null;
            }
            if (linkProperties.getInterfaceName() == null) {
                org.webrtc.Logging.w(org.webrtc.NetworkMonitorAutoDetect.TAG, "Null interface name for network " + network.toString());
                return null;
            }
            org.webrtc.NetworkMonitorAutoDetect.NetworkState networkState = getNetworkState(network);
            org.webrtc.NetworkChangeDetector.ConnectionType connectionType = org.webrtc.NetworkMonitorAutoDetect.getConnectionType(networkState);
            if (connectionType == org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_NONE) {
                org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "Network " + network.toString() + " is disconnected");
                return null;
            }
            if (connectionType == org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN || connectionType == org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR) {
                org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "Network " + network.toString() + " connection type is " + java.lang.String.valueOf(connectionType) + " because it has type " + networkState.getNetworkType() + " and subtype " + networkState.getNetworkSubType());
            }
            return new org.webrtc.NetworkChangeDetector.NetworkInformation(linkProperties.getInterfaceName(), connectionType, org.webrtc.NetworkMonitorAutoDetect.getUnderlyingConnectionTypeForVpn(networkState), org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network), getIPAddresses(linkProperties));
        }

        @android.annotation.SuppressLint({"NewApi"})
        android.net.NetworkRequest createNetworkRequest() {
            android.net.NetworkRequest.Builder addCapability = new android.net.NetworkRequest.Builder().addCapability(12);
            if (this.requestVPN) {
                addCapability.removeCapability(15);
            }
            if (android.os.Build.VERSION.SDK_INT >= 31 && this.includeOtherUidNetworks) {
                addCapability.setIncludeOtherUidNetworks(true);
            }
            return addCapability.build();
        }

        java.util.List<org.webrtc.NetworkChangeDetector.NetworkInformation> getActiveNetworkList() {
            if (!supportNetworkCallback()) {
                return null;
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (android.net.Network network : getAllNetworks()) {
                org.webrtc.NetworkChangeDetector.NetworkInformation networkToInfo = networkToInfo(network);
                if (networkToInfo != null) {
                    arrayList.add(networkToInfo);
                }
            }
            return arrayList;
        }

        @android.annotation.SuppressLint({"NewApi"})
        android.net.Network[] getAllNetworks() {
            android.net.Network[] networkArr;
            if (this.connectivityManager == null) {
                return new android.net.Network[0];
            }
            if (!supportNetworkCallback() || !this.getAllNetworksFromCache) {
                return this.connectivityManager.getAllNetworks();
            }
            synchronized (this.availableNetworks) {
                networkArr = (android.net.Network[]) this.availableNetworks.toArray(new android.net.Network[0]);
            }
            return networkArr;
        }

        @android.annotation.SuppressLint({"NewApi"})
        long getDefaultNetId() {
            android.net.NetworkInfo activeNetworkInfo;
            android.net.NetworkInfo networkInfo;
            if (!supportNetworkCallback() || (activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo()) == null) {
                return -1L;
            }
            long j9 = -1;
            for (android.net.Network network : getAllNetworks()) {
                if (hasInternetCapability(network) && (networkInfo = this.connectivityManager.getNetworkInfo(network)) != null && networkInfo.getType() == activeNetworkInfo.getType()) {
                    if (j9 != -1) {
                        throw new java.lang.RuntimeException("Multiple connected networks of same type are not supported.");
                    }
                    j9 = org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network);
                }
            }
            return j9;
        }

        @android.annotation.SuppressLint({"NewApi"})
        org.webrtc.NetworkChangeDetector.IPAddress[] getIPAddresses(android.net.LinkProperties linkProperties) {
            org.webrtc.NetworkChangeDetector.IPAddress[] iPAddressArr = new org.webrtc.NetworkChangeDetector.IPAddress[linkProperties.getLinkAddresses().size()];
            java.util.Iterator<android.net.LinkAddress> it = linkProperties.getLinkAddresses().iterator();
            int i9 = 0;
            while (it.hasNext()) {
                iPAddressArr[i9] = new org.webrtc.NetworkChangeDetector.IPAddress(it.next().getAddress().getAddress());
                i9++;
            }
            return iPAddressArr;
        }

        org.webrtc.NetworkMonitorAutoDetect.NetworkState getNetworkState() {
            android.net.ConnectivityManager connectivityManager = this.connectivityManager;
            return connectivityManager == null ? new org.webrtc.NetworkMonitorAutoDetect.NetworkState(false, -1, -1, -1, -1) : getNetworkState(connectivityManager.getActiveNetworkInfo());
        }

        @android.annotation.SuppressLint({"NewApi"})
        boolean hasInternetCapability(android.net.Network network) {
            android.net.NetworkCapabilities networkCapabilities;
            android.net.ConnectivityManager connectivityManager = this.connectivityManager;
            return (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null || !networkCapabilities.hasCapability(12)) ? false : true;
        }

        @android.annotation.SuppressLint({"NewApi"})
        public void registerNetworkCallback(android.net.ConnectivityManager.NetworkCallback networkCallback) {
            this.connectivityManager.registerNetworkCallback(createNetworkRequest(), networkCallback);
        }

        @android.annotation.SuppressLint({"NewApi"})
        public void releaseCallback(android.net.ConnectivityManager.NetworkCallback networkCallback) {
            if (supportNetworkCallback()) {
                org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "Unregister network callback");
                this.connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        }

        @android.annotation.SuppressLint({"NewApi"})
        public void requestMobileNetwork(android.net.ConnectivityManager.NetworkCallback networkCallback) {
            android.net.NetworkRequest.Builder builder = new android.net.NetworkRequest.Builder();
            builder.addCapability(12).addTransportType(0);
            this.connectivityManager.requestNetwork(builder.build(), networkCallback);
        }

        public boolean supportNetworkCallback() {
            return this.connectivityManager != null;
        }

        ConnectivityManagerDelegate(android.net.ConnectivityManager connectivityManager, java.util.Set<android.net.Network> set, java.lang.String str) {
            this.connectivityManager = connectivityManager;
            this.availableNetworks = set;
            this.getAllNetworksFromCache = checkFieldTrial(str, "getAllNetworksFromCache", true);
            this.requestVPN = checkFieldTrial(str, "requestVPN", true);
            this.includeOtherUidNetworks = checkFieldTrial(str, "includeOtherUidNetworks", false);
        }

        @android.annotation.SuppressLint({"NewApi"})
        org.webrtc.NetworkMonitorAutoDetect.NetworkState getNetworkState(android.net.Network network) {
            android.net.ConnectivityManager connectivityManager;
            android.net.Network activeNetwork;
            android.net.NetworkInfo activeNetworkInfo;
            if (network != null && (connectivityManager = this.connectivityManager) != null) {
                android.net.NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo == null) {
                    org.webrtc.Logging.w(org.webrtc.NetworkMonitorAutoDetect.TAG, "Couldn't retrieve information from network " + network.toString());
                    return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(false, -1, -1, -1, -1);
                }
                if (networkInfo.getType() != 17) {
                    android.net.NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(network);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                        return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(networkInfo.isConnected(), 17, -1, networkInfo.getType(), networkInfo.getSubtype());
                    }
                    return getNetworkState(networkInfo);
                }
                if (networkInfo.getType() == 17) {
                    if (android.os.Build.VERSION.SDK_INT >= 23) {
                        activeNetwork = this.connectivityManager.getActiveNetwork();
                        if (network.equals(activeNetwork) && (activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() != 17) {
                            return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(networkInfo.isConnected(), 17, -1, activeNetworkInfo.getType(), activeNetworkInfo.getSubtype());
                        }
                    }
                    return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(networkInfo.isConnected(), 17, -1, -1, -1);
                }
                return getNetworkState(networkInfo);
            }
            return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(false, -1, -1, -1, -1);
        }

        private org.webrtc.NetworkMonitorAutoDetect.NetworkState getNetworkState(android.net.NetworkInfo networkInfo) {
            if (networkInfo != null && networkInfo.isConnected()) {
                return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(true, networkInfo.getType(), networkInfo.getSubtype(), -1, -1);
            }
            return new org.webrtc.NetworkMonitorAutoDetect.NetworkState(false, -1, -1, -1, -1);
        }
    }

    static class NetworkState {
        private final boolean connected;
        private final int subtype;
        private final int type;
        private final int underlyingNetworkSubtypeForVpn;
        private final int underlyingNetworkTypeForVpn;

        public NetworkState(boolean z9, int i9, int i10, int i11, int i12) {
            this.connected = z9;
            this.type = i9;
            this.subtype = i10;
            this.underlyingNetworkTypeForVpn = i11;
            this.underlyingNetworkSubtypeForVpn = i12;
        }

        public int getNetworkSubType() {
            return this.subtype;
        }

        public int getNetworkType() {
            return this.type;
        }

        public int getUnderlyingNetworkSubtypeForVpn() {
            return this.underlyingNetworkSubtypeForVpn;
        }

        public int getUnderlyingNetworkTypeForVpn() {
            return this.underlyingNetworkTypeForVpn;
        }

        public boolean isConnected() {
            return this.connected;
        }
    }

    @android.annotation.SuppressLint({"NewApi"})
    class SimpleNetworkCallback extends android.net.ConnectivityManager.NetworkCallback {
        final java.util.Set<android.net.Network> availableNetworks;

        SimpleNetworkCallback(java.util.Set<android.net.Network> set) {
            this.availableNetworks = set;
        }

        private void onNetworkChanged(android.net.Network network) {
            org.webrtc.NetworkChangeDetector.NetworkInformation networkToInfo = org.webrtc.NetworkMonitorAutoDetect.this.connectivityManagerDelegate.networkToInfo(network);
            if (networkToInfo != null) {
                org.webrtc.NetworkMonitorAutoDetect.this.observer.onNetworkConnect(networkToInfo);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(android.net.Network network) {
            org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "Network handle: " + org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network) + " becomes available: " + network.toString());
            synchronized (this.availableNetworks) {
                this.availableNetworks.add(network);
            }
            onNetworkChanged(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
            org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "handle: " + org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network) + " capabilities changed: " + networkCapabilities.toString());
            onNetworkChanged(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(android.net.Network network, android.net.LinkProperties linkProperties) {
            org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "handle: " + org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network) + " link properties changed");
            onNetworkChanged(network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(android.net.Network network, int i9) {
            org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "Network handle: " + org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network) + ", " + network.toString() + " is about to lose in " + i9 + "ms");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(android.net.Network network) {
            org.webrtc.Logging.d(org.webrtc.NetworkMonitorAutoDetect.TAG, "Network handle: " + org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network) + ", " + network.toString() + " is disconnected");
            synchronized (this.availableNetworks) {
                this.availableNetworks.remove(network);
            }
            org.webrtc.NetworkMonitorAutoDetect.this.observer.onNetworkDisconnect(org.webrtc.NetworkMonitorAutoDetect.networkToNetId(network));
        }
    }

    static class WifiDirectManagerDelegate extends android.content.BroadcastReceiver {
        private static final int WIFI_P2P_NETWORK_HANDLE = 0;
        private final android.content.Context context;
        private final org.webrtc.NetworkChangeDetector.Observer observer;
        private org.webrtc.NetworkChangeDetector.NetworkInformation wifiP2pNetworkInfo;

        WifiDirectManagerDelegate(org.webrtc.NetworkChangeDetector.Observer observer, android.content.Context context) {
            this.context = context;
            this.observer = observer;
            android.content.IntentFilter intentFilter = new android.content.IntentFilter();
            intentFilter.addAction("android.net.wifi.p2p.STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            context.registerReceiver(this, intentFilter);
            if (android.os.Build.VERSION.SDK_INT > 28) {
                android.net.wifi.p2p.WifiP2pManager wifiP2pManager = (android.net.wifi.p2p.WifiP2pManager) context.getSystemService("wifip2p");
                wifiP2pManager.requestGroupInfo(wifiP2pManager.initialize(context, context.getMainLooper(), null), new android.net.wifi.p2p.WifiP2pManager.GroupInfoListener() { // from class: org.webrtc.g
                    @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
                    public final void onGroupInfoAvailable(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
                        org.webrtc.NetworkMonitorAutoDetect.WifiDirectManagerDelegate.this.lambda$new$0(wifiP2pGroup);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: onWifiP2pGroupChange, reason: merged with bridge method [inline-methods] */
        public void lambda$new$0(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) {
            if (wifiP2pGroup == null || wifiP2pGroup.getInterface() == null) {
                return;
            }
            try {
                java.util.ArrayList list = java.util.Collections.list(java.net.NetworkInterface.getByName(wifiP2pGroup.getInterface()).getInetAddresses());
                org.webrtc.NetworkChangeDetector.IPAddress[] iPAddressArr = new org.webrtc.NetworkChangeDetector.IPAddress[list.size()];
                for (int i9 = 0; i9 < list.size(); i9++) {
                    iPAddressArr[i9] = new org.webrtc.NetworkChangeDetector.IPAddress(((java.net.InetAddress) list.get(i9)).getAddress());
                }
                org.webrtc.NetworkChangeDetector.NetworkInformation networkInformation = new org.webrtc.NetworkChangeDetector.NetworkInformation(wifiP2pGroup.getInterface(), org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_WIFI, org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_NONE, 0L, iPAddressArr);
                this.wifiP2pNetworkInfo = networkInformation;
                this.observer.onNetworkConnect(networkInformation);
            } catch (java.net.SocketException e9) {
                org.webrtc.Logging.e(org.webrtc.NetworkMonitorAutoDetect.TAG, "Unable to get WifiP2p network interface", e9);
            }
        }

        private void onWifiP2pStateChange(int i9) {
            if (i9 == 1) {
                this.wifiP2pNetworkInfo = null;
                this.observer.onNetworkDisconnect(0L);
            }
        }

        public java.util.List<org.webrtc.NetworkChangeDetector.NetworkInformation> getActiveNetworkList() {
            org.webrtc.NetworkChangeDetector.NetworkInformation networkInformation = this.wifiP2pNetworkInfo;
            return networkInformation != null ? java.util.Collections.singletonList(networkInformation) : java.util.Collections.EMPTY_LIST;
        }

        @Override // android.content.BroadcastReceiver
        @android.annotation.SuppressLint({"InlinedApi"})
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            if ("android.net.wifi.p2p.CONNECTION_STATE_CHANGE".equals(intent.getAction())) {
                lambda$new$0((android.net.wifi.p2p.WifiP2pGroup) intent.getParcelableExtra("p2pGroupInfo"));
            } else if ("android.net.wifi.p2p.STATE_CHANGED".equals(intent.getAction())) {
                onWifiP2pStateChange(intent.getIntExtra("wifi_p2p_state", 0));
            }
        }

        public void release() {
            this.context.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:6|(2:7|8)|9|10|11|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        org.webrtc.Logging.w(org.webrtc.NetworkMonitorAutoDetect.TAG, "Failed to register the all-network callback.", r5);
     */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkMonitorAutoDetect(org.webrtc.NetworkChangeDetector.Observer r5, android.content.Context r6) {
        /*
            r4 = this;
            java.lang.String r0 = "NetworkMonitorAutoDetect"
            r4.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r4.availableNetworks = r1
            r4.observer = r5
            r4.context = r6
            java.lang.String r2 = r5.getFieldTrialsString()
            org.webrtc.NetworkMonitorAutoDetect$ConnectivityManagerDelegate r3 = new org.webrtc.NetworkMonitorAutoDetect$ConnectivityManagerDelegate
            r3.<init>(r6, r1, r2)
            r4.connectivityManagerDelegate = r3
            org.webrtc.NetworkMonitorAutoDetect$WifiManagerDelegate r1 = new org.webrtc.NetworkMonitorAutoDetect$WifiManagerDelegate
            r1.<init>(r6)
            r4.wifiManagerDelegate = r1
            org.webrtc.NetworkMonitorAutoDetect$ConnectivityManagerDelegate r1 = r4.connectivityManagerDelegate
            org.webrtc.NetworkMonitorAutoDetect$NetworkState r1 = r1.getNetworkState()
            org.webrtc.NetworkChangeDetector$ConnectionType r2 = getConnectionType(r1)
            r4.connectionType = r2
            java.lang.String r1 = r4.getWifiSSID(r1)
            r4.wifiSSID = r1
            android.content.IntentFilter r1 = new android.content.IntentFilter
            java.lang.String r2 = "android.net.conn.CONNECTIVITY_CHANGE"
            r1.<init>(r2)
            r4.intentFilter = r1
            boolean r1 = org.webrtc.NetworkMonitorAutoDetect.includeWifiDirect
            if (r1 == 0) goto L48
            org.webrtc.NetworkMonitorAutoDetect$WifiDirectManagerDelegate r1 = new org.webrtc.NetworkMonitorAutoDetect$WifiDirectManagerDelegate
            r1.<init>(r5, r6)
            r4.wifiDirectManagerDelegate = r1
        L48:
            r4.registerReceiver()
            org.webrtc.NetworkMonitorAutoDetect$ConnectivityManagerDelegate r5 = r4.connectivityManagerDelegate
            boolean r5 = r5.supportNetworkCallback()
            r6 = 0
            if (r5 == 0) goto L86
            android.net.ConnectivityManager$NetworkCallback r5 = new android.net.ConnectivityManager$NetworkCallback
            r5.<init>()
            org.webrtc.NetworkMonitorAutoDetect$ConnectivityManagerDelegate r1 = r4.connectivityManagerDelegate     // Catch: java.lang.RuntimeException -> L5f java.lang.SecurityException -> L67
            r1.requestMobileNetwork(r5)     // Catch: java.lang.RuntimeException -> L5f java.lang.SecurityException -> L67
            goto L6d
        L5f:
            r5 = move-exception
            java.lang.String r1 = "Failed to request a cellular network."
            org.webrtc.Logging.w(r0, r1, r5)
        L65:
            r5 = r6
            goto L6d
        L67:
            java.lang.String r5 = "Unable to obtain permission to request a cellular network."
            org.webrtc.Logging.w(r0, r5)
            goto L65
        L6d:
            r4.mobileNetworkCallback = r5
            org.webrtc.NetworkMonitorAutoDetect$SimpleNetworkCallback r5 = new org.webrtc.NetworkMonitorAutoDetect$SimpleNetworkCallback
            java.util.Set<android.net.Network> r1 = r4.availableNetworks
            r5.<init>(r1)
            org.webrtc.NetworkMonitorAutoDetect$ConnectivityManagerDelegate r1 = r4.connectivityManagerDelegate     // Catch: java.lang.RuntimeException -> L7d
            r1.registerNetworkCallback(r5)     // Catch: java.lang.RuntimeException -> L7d
            r6 = r5
            goto L83
        L7d:
            r5 = move-exception
            java.lang.String r1 = "Failed to register the all-network callback."
            org.webrtc.Logging.w(r0, r1, r5)
        L83:
            r4.allNetworkCallback = r6
            return
        L86:
            r4.mobileNetworkCallback = r6
            r4.allNetworkCallback = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.webrtc.NetworkMonitorAutoDetect.<init>(org.webrtc.NetworkChangeDetector$Observer, android.content.Context):void");
    }

    private void connectionTypeChanged(org.webrtc.NetworkMonitorAutoDetect.NetworkState networkState) {
        org.webrtc.NetworkChangeDetector.ConnectionType connectionType = getConnectionType(networkState);
        java.lang.String wifiSSID = getWifiSSID(networkState);
        if (connectionType == this.connectionType && wifiSSID.equals(this.wifiSSID)) {
            return;
        }
        this.connectionType = connectionType;
        this.wifiSSID = wifiSSID;
        org.webrtc.Logging.d(TAG, "Network connectivity changed, type is: " + java.lang.String.valueOf(connectionType));
        this.observer.onConnectionTypeChanged(connectionType);
    }

    private static org.webrtc.NetworkChangeDetector.ConnectionType getConnectionType(boolean z9, int i9, int i10) {
        if (!z9) {
            return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_NONE;
        }
        if (i9 != 0) {
            if (i9 == 1) {
                return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_WIFI;
            }
            if (i9 != 4 && i9 != 5) {
                return i9 != 6 ? i9 != 7 ? i9 != 9 ? i9 != 17 ? org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN : org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_VPN : org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_ETHERNET : org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_BLUETOOTH : org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_4G;
            }
        }
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_3G;
            case 13:
            case 18:
                return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_4G;
            case 19:
            default:
                return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN_CELLULAR;
            case 20:
                return org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_5G;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static org.webrtc.NetworkChangeDetector.ConnectionType getUnderlyingConnectionTypeForVpn(org.webrtc.NetworkMonitorAutoDetect.NetworkState networkState) {
        return networkState.getNetworkType() != 17 ? org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_NONE : getConnectionType(networkState.isConnected(), networkState.getUnderlyingNetworkTypeForVpn(), networkState.getUnderlyingNetworkSubtypeForVpn());
    }

    private java.lang.String getWifiSSID(org.webrtc.NetworkMonitorAutoDetect.NetworkState networkState) {
        return getConnectionType(networkState) != org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_WIFI ? "" : this.wifiManagerDelegate.getWifiSSID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @android.annotation.SuppressLint({"NewApi"})
    public static long networkToNetId(android.net.Network network) {
        long networkHandle;
        if (android.os.Build.VERSION.SDK_INT < 23) {
            return java.lang.Integer.parseInt(network.toString());
        }
        networkHandle = network.getNetworkHandle();
        return networkHandle;
    }

    private void registerReceiver() {
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        this.context.registerReceiver(this, this.intentFilter);
    }

    public static void setIncludeWifiDirect(boolean z9) {
        includeWifiDirect = z9;
    }

    private void unregisterReceiver() {
        if (this.isRegistered) {
            this.isRegistered = false;
            this.context.unregisterReceiver(this);
        }
    }

    @Override // org.webrtc.NetworkChangeDetector
    public void destroy() {
        android.net.ConnectivityManager.NetworkCallback networkCallback = this.allNetworkCallback;
        if (networkCallback != null) {
            this.connectivityManagerDelegate.releaseCallback(networkCallback);
        }
        android.net.ConnectivityManager.NetworkCallback networkCallback2 = this.mobileNetworkCallback;
        if (networkCallback2 != null) {
            this.connectivityManagerDelegate.releaseCallback(networkCallback2);
        }
        org.webrtc.NetworkMonitorAutoDetect.WifiDirectManagerDelegate wifiDirectManagerDelegate = this.wifiDirectManagerDelegate;
        if (wifiDirectManagerDelegate != null) {
            wifiDirectManagerDelegate.release();
        }
        unregisterReceiver();
    }

    @Override // org.webrtc.NetworkChangeDetector
    public java.util.List<org.webrtc.NetworkChangeDetector.NetworkInformation> getActiveNetworkList() {
        java.util.List<org.webrtc.NetworkChangeDetector.NetworkInformation> activeNetworkList = this.connectivityManagerDelegate.getActiveNetworkList();
        if (activeNetworkList == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(activeNetworkList);
        org.webrtc.NetworkMonitorAutoDetect.WifiDirectManagerDelegate wifiDirectManagerDelegate = this.wifiDirectManagerDelegate;
        if (wifiDirectManagerDelegate != null) {
            arrayList.addAll(wifiDirectManagerDelegate.getActiveNetworkList());
        }
        return arrayList;
    }

    @Override // org.webrtc.NetworkChangeDetector
    public org.webrtc.NetworkChangeDetector.ConnectionType getCurrentConnectionType() {
        return getConnectionType(getCurrentNetworkState());
    }

    public org.webrtc.NetworkMonitorAutoDetect.NetworkState getCurrentNetworkState() {
        return this.connectivityManagerDelegate.getNetworkState();
    }

    public long getDefaultNetId() {
        return this.connectivityManagerDelegate.getDefaultNetId();
    }

    boolean isReceiverRegisteredForTesting() {
        return this.isRegistered;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        org.webrtc.NetworkMonitorAutoDetect.NetworkState currentNetworkState = getCurrentNetworkState();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            connectionTypeChanged(currentNetworkState);
        }
    }

    void setConnectivityManagerDelegateForTests(org.webrtc.NetworkMonitorAutoDetect.ConnectivityManagerDelegate connectivityManagerDelegate) {
        this.connectivityManagerDelegate = connectivityManagerDelegate;
    }

    void setWifiManagerDelegateForTests(org.webrtc.NetworkMonitorAutoDetect.WifiManagerDelegate wifiManagerDelegate) {
        this.wifiManagerDelegate = wifiManagerDelegate;
    }

    @Override // org.webrtc.NetworkChangeDetector
    public boolean supportNetworkCallback() {
        return this.connectivityManagerDelegate.supportNetworkCallback();
    }

    static class WifiManagerDelegate {
        private final android.content.Context context;

        WifiManagerDelegate(android.content.Context context) {
            this.context = context;
        }

        java.lang.String getWifiSSID() {
            android.net.wifi.WifiInfo wifiInfo;
            java.lang.String ssid;
            android.content.Intent registerReceiver = this.context.registerReceiver(null, new android.content.IntentFilter("android.net.wifi.STATE_CHANGE"));
            return (registerReceiver == null || (wifiInfo = (android.net.wifi.WifiInfo) registerReceiver.getParcelableExtra("wifiInfo")) == null || (ssid = wifiInfo.getSSID()) == null) ? "" : ssid;
        }

        WifiManagerDelegate() {
            this.context = null;
        }
    }

    public static org.webrtc.NetworkChangeDetector.ConnectionType getConnectionType(org.webrtc.NetworkMonitorAutoDetect.NetworkState networkState) {
        return getConnectionType(networkState.isConnected(), networkState.getNetworkType(), networkState.getNetworkSubType());
    }
}
