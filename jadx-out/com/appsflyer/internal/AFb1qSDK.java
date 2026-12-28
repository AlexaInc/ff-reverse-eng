package com.appsflyer.internal;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1qSDK {

    static final class AFa1tSDK implements android.content.ServiceConnection {
        final java.util.concurrent.LinkedBlockingQueue<android.os.IBinder> getRevenue = new java.util.concurrent.LinkedBlockingQueue<>(1);
        boolean getMediationNetwork = false;

        AFa1tSDK() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            try {
                this.getRevenue.put(iBinder);
            } catch (java.lang.InterruptedException e9) {
                com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("onServiceConnected Interrupted", e9);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName componentName) {
        }
    }

    public static final class AFa1uSDK {
        private final boolean AFAdRevenueData;
        public final java.lang.String getCurrencyIso4217Code;

        AFa1uSDK(java.lang.String str, boolean z9) {
            this.getCurrencyIso4217Code = str;
            this.AFAdRevenueData = z9;
        }

        public final boolean getRevenue() {
            return this.AFAdRevenueData;
        }
    }

    static final class AFa1zSDK implements android.os.IInterface {
        private final android.os.IBinder getMediationNetwork;

        AFa1zSDK(android.os.IBinder iBinder) {
            this.getMediationNetwork = iBinder;
        }

        final boolean AFAdRevenueData() throws android.os.RemoteException {
            android.os.Parcel obtain = android.os.Parcel.obtain();
            android.os.Parcel obtain2 = android.os.Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(1);
                this.getMediationNetwork.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readInt() != 0;
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
            return this.getMediationNetwork;
        }

        public final java.lang.String getMonetizationNetwork() throws android.os.RemoteException {
            android.os.Parcel obtain = android.os.Parcel.obtain();
            android.os.Parcel obtain2 = android.os.Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.getMediationNetwork.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                return obtain2.readString();
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    public static com.appsflyer.internal.AFb1qSDK.AFa1uSDK AFAdRevenueData(android.content.Context context) throws java.lang.Exception {
        if (android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
            throw new java.lang.IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo(com.google.android.gms.common.GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 0);
        com.appsflyer.internal.AFb1qSDK.AFa1tSDK aFa1tSDK = new com.appsflyer.internal.AFb1qSDK.AFa1tSDK();
        android.content.Intent intent = new android.content.Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        try {
            if (!context.bindService(intent, aFa1tSDK, 1)) {
                context.unbindService(aFa1tSDK);
                throw new java.io.IOException("Google Play connection failed");
            }
            if (aFa1tSDK.getMediationNetwork) {
                throw new java.lang.IllegalStateException("Cannot call get on this connection more than once");
            }
            aFa1tSDK.getMediationNetwork = true;
            android.os.IBinder poll = aFa1tSDK.getRevenue.poll(10L, java.util.concurrent.TimeUnit.SECONDS);
            if (poll == null) {
                throw new java.util.concurrent.TimeoutException("Timed out waiting for the service connection");
            }
            com.appsflyer.internal.AFb1qSDK.AFa1zSDK aFa1zSDK = new com.appsflyer.internal.AFb1qSDK.AFa1zSDK(poll);
            return new com.appsflyer.internal.AFb1qSDK.AFa1uSDK(aFa1zSDK.getMonetizationNetwork(), aFa1zSDK.AFAdRevenueData());
        } finally {
            context.unbindService(aFa1tSDK);
        }
    }
}
