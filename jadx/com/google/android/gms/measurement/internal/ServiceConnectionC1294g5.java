package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.AbstractC0816b;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.g5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ServiceConnectionC1294g5 implements ServiceConnection, AbstractC0816b.a, AbstractC0816b.InterfaceC0186b {

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f16198a;

    /* renamed from: b, reason: collision with root package name */
    private volatile C1340n2 f16199b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1301h5 f16200c;

    protected ServiceConnectionC1294g5(C1301h5 c1301h5) {
        this.f16200c = c1301h5;
    }

    public final void b(Intent intent) {
        ServiceConnectionC1294g5 serviceConnectionC1294g5;
        C1301h5 c1301h5 = this.f16200c;
        c1301h5.h();
        Context c5 = c1301h5.f16617a.c();
        G3.a b5 = G3.a.b();
        synchronized (this) {
            try {
                if (this.f16198a) {
                    this.f16200c.f16617a.b().v().a("Connection attempt already in progress");
                    return;
                }
                C1301h5 c1301h52 = this.f16200c;
                c1301h52.f16617a.b().v().a("Using local app measurement service");
                this.f16198a = true;
                serviceConnectionC1294g5 = c1301h52.f16330c;
                b5.a(c5, intent, serviceConnectionC1294g5, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        C1301h5 c1301h5 = this.f16200c;
        c1301h5.h();
        Context c5 = c1301h5.f16617a.c();
        synchronized (this) {
            try {
                if (this.f16198a) {
                    this.f16200c.f16617a.b().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.f16199b != null && (this.f16199b.d() || this.f16199b.i())) {
                    this.f16200c.f16617a.b().v().a("Already awaiting connection attempt");
                    return;
                }
                this.f16199b = new C1340n2(c5, Looper.getMainLooper(), this, this);
                this.f16200c.f16617a.b().v().a("Connecting to remote service");
                this.f16198a = true;
                AbstractC2546k.l(this.f16199b);
                this.f16199b.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.f16199b != null && (this.f16199b.i() || this.f16199b.d())) {
            this.f16199b.g();
        }
        this.f16199b = null;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b.a
    public final void f(int i5) {
        X2 x22 = this.f16200c.f16617a;
        x22.f().y();
        x22.b().q().a("Service connection suspended");
        x22.f().A(new RunnableC1266c5(this));
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b.InterfaceC0186b
    public final void g(ConnectionResult connectionResult) {
        C1301h5 c1301h5 = this.f16200c;
        c1301h5.f16617a.f().y();
        C1381t2 G5 = c1301h5.f16617a.G();
        if (G5 != null) {
            G5.w().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.f16198a = false;
            this.f16199b = null;
        }
        this.f16200c.f16617a.f().A(new RunnableC1287f5(this, connectionResult));
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b.a
    public final void k(Bundle bundle) {
        this.f16200c.f16617a.f().y();
        synchronized (this) {
            try {
                AbstractC2546k.l(this.f16199b);
                this.f16200c.f16617a.f().A(new RunnableC1259b5(this, (InterfaceC2331f) this.f16199b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f16199b = null;
                this.f16198a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ServiceConnectionC1294g5 serviceConnectionC1294g5;
        this.f16200c.f16617a.f().y();
        synchronized (this) {
            if (iBinder == null) {
                this.f16198a = false;
                this.f16200c.f16617a.b().r().a("Service connected with null binder");
                return;
            }
            InterfaceC2331f interfaceC2331f = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    interfaceC2331f = queryLocalInterface instanceof InterfaceC2331f ? (InterfaceC2331f) queryLocalInterface : new C1305i2(iBinder);
                    this.f16200c.f16617a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.f16200c.f16617a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f16200c.f16617a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (interfaceC2331f == null) {
                this.f16198a = false;
                try {
                    G3.a b5 = G3.a.b();
                    C1301h5 c1301h5 = this.f16200c;
                    Context c5 = c1301h5.f16617a.c();
                    serviceConnectionC1294g5 = c1301h5.f16330c;
                    b5.c(c5, serviceConnectionC1294g5);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f16200c.f16617a.f().A(new Z4(this, interfaceC2331f));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        X2 x22 = this.f16200c.f16617a;
        x22.f().y();
        x22.b().q().a("Service disconnected");
        x22.f().A(new RunnableC1252a5(this, componentName));
    }
}
