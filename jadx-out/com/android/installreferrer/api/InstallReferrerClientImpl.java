package com.android.installreferrer.api;

/* loaded from: /home/user/ff_apk/classes.dex */
class InstallReferrerClientImpl extends com.android.installreferrer.api.InstallReferrerClient {

    /* renamed from: a, reason: collision with root package name */
    private int f12897a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.Context f12898b;

    /* renamed from: c, reason: collision with root package name */
    private n3.InterfaceC3013a f12899c;

    /* renamed from: d, reason: collision with root package name */
    private android.content.ServiceConnection f12900d;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ClientState {
        public static final int CLOSED = 3;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int DISCONNECTED = 0;
    }

    private final class b implements android.content.ServiceConnection {

        /* renamed from: a, reason: collision with root package name */
        private final com.android.installreferrer.api.InstallReferrerStateListener f12901a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            com.android.installreferrer.commons.InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
            com.android.installreferrer.api.InstallReferrerClientImpl.this.f12899c = n3.InterfaceC3013a.AbstractBinderC0361a.f(iBinder);
            com.android.installreferrer.api.InstallReferrerClientImpl.this.f12897a = 2;
            this.f12901a.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName componentName) {
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
            com.android.installreferrer.api.InstallReferrerClientImpl.this.f12899c = null;
            com.android.installreferrer.api.InstallReferrerClientImpl.this.f12897a = 0;
            this.f12901a.onInstallReferrerServiceDisconnected();
        }

        private b(com.android.installreferrer.api.InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new java.lang.RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f12901a = installReferrerStateListener;
        }
    }

    public InstallReferrerClientImpl(android.content.Context context) {
        this.f12898b = context.getApplicationContext();
    }

    private boolean c() {
        return this.f12898b.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 128).versionCode >= 80837300;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        this.f12897a = 3;
        if (this.f12900d != null) {
            com.android.installreferrer.commons.InstallReferrerCommons.logVerbose("InstallReferrerClient", "Unbinding from service.");
            this.f12898b.unbindService(this.f12900d);
            this.f12900d = null;
        }
        this.f12899c = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public com.android.installreferrer.api.ReferrerDetails getInstallReferrer() {
        if (!isReady()) {
            throw new java.lang.IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("package_name", this.f12898b.getPackageName());
        try {
            return new com.android.installreferrer.api.ReferrerDetails(this.f12899c.Z(bundle));
        } catch (android.os.RemoteException e9) {
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f12897a = 0;
            throw e9;
        }
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        return (this.f12897a != 2 || this.f12899c == null || this.f12900d == null) ? false : true;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void startConnection(com.android.installreferrer.api.InstallReferrerStateListener installReferrerStateListener) {
        android.content.pm.ServiceInfo serviceInfo;
        if (isReady()) {
            com.android.installreferrer.commons.InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            installReferrerStateListener.onInstallReferrerSetupFinished(0);
            return;
        }
        int i9 = this.f12897a;
        if (i9 == 1) {
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i9 == 3) {
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        com.android.installreferrer.commons.InstallReferrerCommons.logVerbose("InstallReferrerClient", "Starting install referrer service setup.");
        android.content.Intent intent = new android.content.Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new android.content.ComponentName(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        java.util.List<android.content.pm.ResolveInfo> queryIntentServices = this.f12898b.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty() || (serviceInfo = queryIntentServices.get(0).serviceInfo) == null) {
            this.f12897a = 0;
            com.android.installreferrer.commons.InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service unavailable on device.");
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        java.lang.String str = serviceInfo.packageName;
        java.lang.String str2 = serviceInfo.name;
        if (!com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE.equals(str) || str2 == null || !c()) {
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f12897a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        android.content.Intent intent2 = new android.content.Intent(intent);
        com.android.installreferrer.api.InstallReferrerClientImpl.b bVar = new com.android.installreferrer.api.InstallReferrerClientImpl.b(installReferrerStateListener);
        this.f12900d = bVar;
        try {
            if (this.f12898b.bindService(intent2, bVar, 1)) {
                com.android.installreferrer.commons.InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "Connection to service is blocked.");
            this.f12897a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(1);
        } catch (java.lang.SecurityException unused) {
            com.android.installreferrer.commons.InstallReferrerCommons.logWarn("InstallReferrerClient", "No permission to connect to service.");
            this.f12897a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(4);
        }
    }
}
