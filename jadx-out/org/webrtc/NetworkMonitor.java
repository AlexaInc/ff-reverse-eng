package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class NetworkMonitor {
    private static final java.lang.String TAG = "NetworkMonitor";
    private volatile org.webrtc.NetworkChangeDetector.ConnectionType currentConnectionType;
    private final java.util.ArrayList<java.lang.Long> nativeNetworkObservers;
    private org.webrtc.NetworkChangeDetector networkChangeDetector;
    private org.webrtc.NetworkChangeDetectorFactory networkChangeDetectorFactory;
    private final java.lang.Object networkChangeDetectorLock;
    private final java.util.ArrayList<org.webrtc.NetworkMonitor.NetworkObserver> networkObservers;
    private int numObservers;

    private static class InstanceHolder {
        static final org.webrtc.NetworkMonitor instance = new org.webrtc.NetworkMonitor();

        private InstanceHolder() {
        }
    }

    public interface NetworkObserver {
        void onConnectionTypeChanged(org.webrtc.NetworkChangeDetector.ConnectionType connectionType);
    }

    @java.lang.Deprecated
    public static void addNetworkObserver(org.webrtc.NetworkMonitor.NetworkObserver networkObserver) {
        getInstance().addObserver(networkObserver);
    }

    @org.webrtc.CalledByNative
    private static int androidSdkInt() {
        return android.os.Build.VERSION.SDK_INT;
    }

    private static void assertIsTrue(boolean z9) {
        if (!z9) {
            throw new java.lang.AssertionError("Expected to be true");
        }
    }

    static org.webrtc.NetworkMonitorAutoDetect createAndSetAutoDetectForTest(android.content.Context context, java.lang.String str) {
        org.webrtc.NetworkMonitor networkMonitor = getInstance();
        org.webrtc.NetworkChangeDetector createNetworkChangeDetector = networkMonitor.createNetworkChangeDetector(context, str);
        networkMonitor.networkChangeDetector = createNetworkChangeDetector;
        return (org.webrtc.NetworkMonitorAutoDetect) createNetworkChangeDetector;
    }

    private org.webrtc.NetworkChangeDetector createNetworkChangeDetector(android.content.Context context, final java.lang.String str) {
        return this.networkChangeDetectorFactory.create(new org.webrtc.NetworkChangeDetector.Observer(this) { // from class: org.webrtc.NetworkMonitor.2
            final /* synthetic */ org.webrtc.NetworkMonitor this$0;

            {
                this.this$0 = this;
            }

            @Override // org.webrtc.NetworkChangeDetector.Observer
            public java.lang.String getFieldTrialsString() {
                return str;
            }

            @Override // org.webrtc.NetworkChangeDetector.Observer
            public void onConnectionTypeChanged(org.webrtc.NetworkChangeDetector.ConnectionType connectionType) {
                this.this$0.updateCurrentConnectionType(connectionType);
            }

            @Override // org.webrtc.NetworkChangeDetector.Observer
            public void onNetworkConnect(org.webrtc.NetworkChangeDetector.NetworkInformation networkInformation) {
                this.this$0.notifyObserversOfNetworkConnect(networkInformation);
            }

            @Override // org.webrtc.NetworkChangeDetector.Observer
            public void onNetworkDisconnect(long j9) {
                this.this$0.notifyObserversOfNetworkDisconnect(j9);
            }

            @Override // org.webrtc.NetworkChangeDetector.Observer
            public void onNetworkPreference(java.util.List<org.webrtc.NetworkChangeDetector.ConnectionType> list, int i9) {
                this.this$0.notifyObserversOfNetworkPreference(list, i9);
            }
        }, context);
    }

    private org.webrtc.NetworkChangeDetector.ConnectionType getCurrentConnectionType() {
        return this.currentConnectionType;
    }

    @org.webrtc.CalledByNative
    public static org.webrtc.NetworkMonitor getInstance() {
        return org.webrtc.NetworkMonitor.InstanceHolder.instance;
    }

    @java.lang.Deprecated
    public static void init(android.content.Context context) {
    }

    public static boolean isOnline() {
        return getInstance().getCurrentConnectionType() != org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_NONE;
    }

    private native void nativeNotifyConnectionTypeChanged(long j9);

    private native void nativeNotifyOfActiveNetworkList(long j9, org.webrtc.NetworkChangeDetector.NetworkInformation[] networkInformationArr);

    private native void nativeNotifyOfNetworkConnect(long j9, org.webrtc.NetworkChangeDetector.NetworkInformation networkInformation);

    private native void nativeNotifyOfNetworkDisconnect(long j9, long j10);

    private native void nativeNotifyOfNetworkPreference(long j9, org.webrtc.NetworkChangeDetector.ConnectionType connectionType, int i9);

    @org.webrtc.CalledByNative
    private boolean networkBindingSupported() {
        boolean z9;
        synchronized (this.networkChangeDetectorLock) {
            try {
                org.webrtc.NetworkChangeDetector networkChangeDetector = this.networkChangeDetector;
                z9 = networkChangeDetector != null && networkChangeDetector.supportNetworkCallback();
            } finally {
            }
        }
        return z9;
    }

    private void notifyObserversOfConnectionTypeChange(org.webrtc.NetworkChangeDetector.ConnectionType connectionType) {
        int i9;
        java.util.ArrayList arrayList;
        synchronized (this.nativeNetworkObservers) {
            try {
                java.util.ArrayList<java.lang.Long> arrayList2 = this.nativeNetworkObservers;
                int size = arrayList2.size();
                i9 = 0;
                int i10 = 0;
                while (i10 < size) {
                    java.lang.Long l9 = arrayList2.get(i10);
                    i10++;
                    nativeNotifyConnectionTypeChanged(l9.longValue());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        synchronized (this.networkObservers) {
            arrayList = new java.util.ArrayList(this.networkObservers);
        }
        int size2 = arrayList.size();
        while (i9 < size2) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            ((org.webrtc.NetworkMonitor.NetworkObserver) obj).onConnectionTypeChanged(connectionType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyObserversOfNetworkConnect(org.webrtc.NetworkChangeDetector.NetworkInformation networkInformation) {
        synchronized (this.nativeNetworkObservers) {
            try {
                java.util.ArrayList<java.lang.Long> arrayList = this.nativeNetworkObservers;
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    java.lang.Long l9 = arrayList.get(i9);
                    i9++;
                    nativeNotifyOfNetworkConnect(l9.longValue(), networkInformation);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyObserversOfNetworkDisconnect(long j9) {
        synchronized (this.nativeNetworkObservers) {
            try {
                java.util.ArrayList<java.lang.Long> arrayList = this.nativeNetworkObservers;
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    java.lang.Long l9 = arrayList.get(i9);
                    i9++;
                    nativeNotifyOfNetworkDisconnect(l9.longValue(), j9);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyObserversOfNetworkPreference(java.util.List<org.webrtc.NetworkChangeDetector.ConnectionType> list, int i9) {
        synchronized (this.nativeNetworkObservers) {
            try {
                for (org.webrtc.NetworkChangeDetector.ConnectionType connectionType : list) {
                    java.util.ArrayList<java.lang.Long> arrayList = this.nativeNetworkObservers;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        java.lang.Long l9 = arrayList.get(i10);
                        i10++;
                        nativeNotifyOfNetworkPreference(l9.longValue(), connectionType, i9);
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @java.lang.Deprecated
    public static void removeNetworkObserver(org.webrtc.NetworkMonitor.NetworkObserver networkObserver) {
        getInstance().removeObserver(networkObserver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCurrentConnectionType(org.webrtc.NetworkChangeDetector.ConnectionType connectionType) {
        this.currentConnectionType = connectionType;
        notifyObserversOfConnectionTypeChange(connectionType);
    }

    private void updateObserverActiveNetworkList(long j9) {
        java.util.List<org.webrtc.NetworkChangeDetector.NetworkInformation> activeNetworkList;
        synchronized (this.networkChangeDetectorLock) {
            org.webrtc.NetworkChangeDetector networkChangeDetector = this.networkChangeDetector;
            activeNetworkList = networkChangeDetector == null ? null : networkChangeDetector.getActiveNetworkList();
        }
        if (activeNetworkList == null) {
            return;
        }
        nativeNotifyOfActiveNetworkList(j9, (org.webrtc.NetworkChangeDetector.NetworkInformation[]) activeNetworkList.toArray(new org.webrtc.NetworkChangeDetector.NetworkInformation[activeNetworkList.size()]));
    }

    public void addObserver(org.webrtc.NetworkMonitor.NetworkObserver networkObserver) {
        synchronized (this.networkObservers) {
            this.networkObservers.add(networkObserver);
        }
    }

    org.webrtc.NetworkChangeDetector getNetworkChangeDetector() {
        org.webrtc.NetworkChangeDetector networkChangeDetector;
        synchronized (this.networkChangeDetectorLock) {
            networkChangeDetector = this.networkChangeDetector;
        }
        return networkChangeDetector;
    }

    public int getNumObservers() {
        int i9;
        synchronized (this.networkChangeDetectorLock) {
            i9 = this.numObservers;
        }
        return i9;
    }

    public void removeObserver(org.webrtc.NetworkMonitor.NetworkObserver networkObserver) {
        synchronized (this.networkObservers) {
            this.networkObservers.remove(networkObserver);
        }
    }

    public void setNetworkChangeDetectorFactory(org.webrtc.NetworkChangeDetectorFactory networkChangeDetectorFactory) {
        assertIsTrue(this.numObservers == 0);
        this.networkChangeDetectorFactory = networkChangeDetectorFactory;
    }

    public void startMonitoring(android.content.Context context, java.lang.String str) {
        synchronized (this.networkChangeDetectorLock) {
            try {
                this.numObservers++;
                if (this.networkChangeDetector == null) {
                    this.networkChangeDetector = createNetworkChangeDetector(context, str);
                }
                this.currentConnectionType = this.networkChangeDetector.getCurrentConnectionType();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void stopMonitoring() {
        synchronized (this.networkChangeDetectorLock) {
            try {
                int i9 = this.numObservers - 1;
                this.numObservers = i9;
                if (i9 == 0) {
                    this.networkChangeDetector.destroy();
                    this.networkChangeDetector = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private NetworkMonitor() {
        this.networkChangeDetectorFactory = new org.webrtc.NetworkChangeDetectorFactory() { // from class: org.webrtc.NetworkMonitor.1
            @Override // org.webrtc.NetworkChangeDetectorFactory
            public org.webrtc.NetworkChangeDetector create(org.webrtc.NetworkChangeDetector.Observer observer, android.content.Context context) {
                return new org.webrtc.NetworkMonitorAutoDetect(observer, context);
            }
        };
        this.networkChangeDetectorLock = new java.lang.Object();
        this.nativeNetworkObservers = new java.util.ArrayList<>();
        this.networkObservers = new java.util.ArrayList<>();
        this.numObservers = 0;
        this.currentConnectionType = org.webrtc.NetworkChangeDetector.ConnectionType.CONNECTION_UNKNOWN;
    }

    @org.webrtc.CalledByNative
    private void stopMonitoring(long j9) {
        org.webrtc.Logging.d(TAG, "Stop monitoring with native observer " + j9);
        stopMonitoring();
        synchronized (this.nativeNetworkObservers) {
            this.nativeNetworkObservers.remove(java.lang.Long.valueOf(j9));
        }
    }

    @java.lang.Deprecated
    public void startMonitoring(android.content.Context context) {
        startMonitoring(context, "");
    }

    @java.lang.Deprecated
    public void startMonitoring() {
        startMonitoring(org.webrtc.ContextUtils.getApplicationContext(), "");
    }

    @org.webrtc.CalledByNative
    private void startMonitoring(android.content.Context context, long j9, java.lang.String str) {
        org.webrtc.Logging.d(TAG, "Start monitoring with native observer " + j9 + " fieldTrialsString: " + str);
        if (context == null) {
            context = org.webrtc.ContextUtils.getApplicationContext();
        }
        startMonitoring(context, str);
        synchronized (this.nativeNetworkObservers) {
            this.nativeNetworkObservers.add(java.lang.Long.valueOf(j9));
        }
        updateObserverActiveNetworkList(j9);
        notifyObserversOfConnectionTypeChange(this.currentConnectionType);
    }
}
