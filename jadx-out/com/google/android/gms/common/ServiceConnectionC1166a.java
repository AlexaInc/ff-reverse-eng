package com.google.android.gms.common;

/* renamed from: com.google.android.gms.common.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class ServiceConnectionC1166a implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    boolean f15763a = false;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.BlockingQueue f15764b = new java.util.concurrent.LinkedBlockingQueue();

    public android.os.IBinder a(long j9, java.util.concurrent.TimeUnit timeUnit) {
        z3.AbstractC3519k.k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f15763a) {
            throw new java.lang.IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f15763a = true;
        android.os.IBinder iBinder = (android.os.IBinder) this.f15764b.poll(j9, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new java.util.concurrent.TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        this.f15764b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
    }
}
