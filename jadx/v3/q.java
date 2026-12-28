package v3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class q implements ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    r f23228c;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ w f23231f;

    /* renamed from: a, reason: collision with root package name */
    int f23226a = 0;

    /* renamed from: b, reason: collision with root package name */
    final Messenger f23227b = new Messenger(new e4.f(Looper.getMainLooper(), new Handler.Callback() { // from class: v3.n
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i5 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i5);
            }
            q qVar = q.this;
            synchronized (qVar) {
                try {
                    t tVar = (t) qVar.f23230e.get(i5);
                    if (tVar == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i5);
                        return true;
                    }
                    qVar.f23230e.remove(i5);
                    qVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        tVar.c(new u(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    tVar.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));

    /* renamed from: d, reason: collision with root package name */
    final Queue f23229d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    final SparseArray f23230e = new SparseArray();

    /* synthetic */ q(w wVar, p pVar) {
        this.f23231f = wVar;
    }

    final synchronized void a(int i5, String str) {
        b(i5, str, null);
    }

    final synchronized void b(int i5, String str, Throwable th) {
        Context context;
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i6 = this.f23226a;
            if (i6 == 0) {
                throw new IllegalStateException();
            }
            if (i6 != 1 && i6 != 2) {
                if (i6 != 3) {
                    return;
                }
                this.f23226a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f23226a = 4;
            w wVar = this.f23231f;
            G3.a b5 = G3.a.b();
            context = wVar.f23239a;
            b5.c(context, this);
            u uVar = new u(i5, str, th);
            Iterator it = this.f23229d.iterator();
            while (it.hasNext()) {
                ((t) it.next()).c(uVar);
            }
            this.f23229d.clear();
            for (int i7 = 0; i7 < this.f23230e.size(); i7++) {
                ((t) this.f23230e.valueAt(i7)).c(uVar);
            }
            this.f23230e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.f23231f.f23240b;
        scheduledExecutorService.execute(new Runnable() { // from class: v3.k
            @Override // java.lang.Runnable
            public final void run() {
                final t tVar;
                ScheduledExecutorService scheduledExecutorService2;
                Context context;
                while (true) {
                    final q qVar = q.this;
                    synchronized (qVar) {
                        try {
                            if (qVar.f23226a != 2) {
                                return;
                            }
                            if (qVar.f23229d.isEmpty()) {
                                qVar.f();
                                return;
                            }
                            tVar = (t) qVar.f23229d.poll();
                            qVar.f23230e.put(tVar.f23234a, tVar);
                            scheduledExecutorService2 = qVar.f23231f.f23240b;
                            scheduledExecutorService2.schedule(new Runnable() { // from class: v3.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    q.this.e(tVar.f23234a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(tVar)));
                    }
                    w wVar = qVar.f23231f;
                    Messenger messenger = qVar.f23227b;
                    int i5 = tVar.f23236c;
                    context = wVar.f23239a;
                    Message obtain = Message.obtain();
                    obtain.what = i5;
                    obtain.arg1 = tVar.f23234a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", tVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", tVar.f23237d);
                    obtain.setData(bundle);
                    try {
                        qVar.f23228c.a(obtain);
                    } catch (RemoteException e5) {
                        qVar.a(2, e5.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f23226a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i5) {
        t tVar = (t) this.f23230e.get(i5);
        if (tVar != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i5);
            this.f23230e.remove(i5);
            tVar.c(new u(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        Context context;
        try {
            if (this.f23226a == 2 && this.f23229d.isEmpty() && this.f23230e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f23226a = 3;
                w wVar = this.f23231f;
                G3.a b5 = G3.a.b();
                context = wVar.f23239a;
                b5.c(context, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(t tVar) {
        Context context;
        ScheduledExecutorService scheduledExecutorService;
        int i5 = this.f23226a;
        if (i5 != 0) {
            if (i5 == 1) {
                this.f23229d.add(tVar);
                return true;
            }
            if (i5 != 2) {
                return false;
            }
            this.f23229d.add(tVar);
            c();
            return true;
        }
        this.f23229d.add(tVar);
        AbstractC2546k.p(this.f23226a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f23226a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            G3.a b5 = G3.a.b();
            context = this.f23231f.f23239a;
            if (b5.a(context, intent, this, 1)) {
                scheduledExecutorService = this.f23231f.f23240b;
                scheduledExecutorService.schedule(new Runnable() { // from class: v3.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        q.this.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e5) {
            b(0, "Unable to bind to service", e5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        ScheduledExecutorService scheduledExecutorService;
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        scheduledExecutorService = this.f23231f.f23240b;
        scheduledExecutorService.execute(new Runnable() { // from class: v3.j
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = q.this;
                IBinder iBinder2 = iBinder;
                synchronized (qVar) {
                    if (iBinder2 == null) {
                        qVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        qVar.f23228c = new r(iBinder2);
                        qVar.f23226a = 2;
                        qVar.c();
                    } catch (RemoteException e5) {
                        qVar.a(0, e5.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ScheduledExecutorService scheduledExecutorService;
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        scheduledExecutorService = this.f23231f.f23240b;
        scheduledExecutorService.execute(new Runnable() { // from class: v3.m
            @Override // java.lang.Runnable
            public final void run() {
                q.this.a(2, "Service disconnected");
            }
        });
    }
}
