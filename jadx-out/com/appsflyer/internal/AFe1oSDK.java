package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFe1oSDK extends java.util.TimerTask {
    private final java.lang.Thread getMediationNetwork;

    public AFe1oSDK(java.lang.Thread thread) {
        this.getMediationNetwork = thread;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.getMediationNetwork.interrupt();
    }
}
