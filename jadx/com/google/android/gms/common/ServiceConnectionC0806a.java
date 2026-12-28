package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.common.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ServiceConnectionC0806a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    boolean f12680a = false;

    /* renamed from: b, reason: collision with root package name */
    private final BlockingQueue f12681b = new LinkedBlockingQueue();

    public IBinder a(long j5, TimeUnit timeUnit) {
        AbstractC2546k.k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f12680a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f12680a = true;
        IBinder iBinder = (IBinder) this.f12681b.poll(j5, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f12681b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
