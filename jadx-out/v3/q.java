package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class q implements android.content.ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    v3.r f31126c;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ v3.w f31129f;

    /* renamed from: a, reason: collision with root package name */
    int f31124a = 0;

    /* renamed from: b, reason: collision with root package name */
    final android.os.Messenger f31125b = new android.os.Messenger(new e4.f(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: v3.n
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message message) {
            int i9 = message.arg1;
            if (android.util.Log.isLoggable("MessengerIpcClient", 3)) {
                android.util.Log.d("MessengerIpcClient", "Received response to request: " + i9);
            }
            v3.q qVar = v3.q.this;
            synchronized (qVar) {
                try {
                    v3.t tVar = (v3.t) qVar.f31128e.get(i9);
                    if (tVar == null) {
                        android.util.Log.w("MessengerIpcClient", "Received response for unknown request: " + i9);
                        return true;
                    }
                    qVar.f31128e.remove(i9);
                    qVar.f();
                    android.os.Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        tVar.c(new v3.u(4, "Not supported by GmsCore", null));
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
    final java.util.Queue f31127d = new java.util.ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    final android.util.SparseArray f31128e = new android.util.SparseArray();

    /* synthetic */ q(v3.w wVar, v3.p pVar) {
        this.f31129f = wVar;
    }

    final synchronized void a(int i9, java.lang.String str) {
        b(i9, str, null);
    }

    final synchronized void b(int i9, java.lang.String str, java.lang.Throwable th) {
        android.content.Context context;
        try {
            if (android.util.Log.isLoggable("MessengerIpcClient", 3)) {
                android.util.Log.d("MessengerIpcClient", "Disconnected: ".concat(java.lang.String.valueOf(str)));
            }
            int i10 = this.f31124a;
            if (i10 == 0) {
                throw new java.lang.IllegalStateException();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f31124a = 4;
                return;
            }
            if (android.util.Log.isLoggable("MessengerIpcClient", 2)) {
                android.util.Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f31124a = 4;
            v3.w wVar = this.f31129f;
            G3.a b9 = G3.a.b();
            context = wVar.f31137a;
            b9.c(context, this);
            v3.u uVar = new v3.u(i9, str, th);
            java.util.Iterator it = this.f31127d.iterator();
            while (it.hasNext()) {
                ((v3.t) it.next()).c(uVar);
            }
            this.f31127d.clear();
            for (int i11 = 0; i11 < this.f31128e.size(); i11++) {
                ((v3.t) this.f31128e.valueAt(i11)).c(uVar);
            }
            this.f31128e.clear();
        } catch (java.lang.Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService;
        scheduledExecutorService = this.f31129f.f31138b;
        scheduledExecutorService.execute(new java.lang.Runnable() { // from class: v3.k
            @Override // java.lang.Runnable
            public final void run() {
                final v3.t tVar;
                java.util.concurrent.ScheduledExecutorService scheduledExecutorService2;
                android.content.Context context;
                while (true) {
                    final v3.q qVar = v3.q.this;
                    synchronized (qVar) {
                        try {
                            if (qVar.f31124a != 2) {
                                return;
                            }
                            if (qVar.f31127d.isEmpty()) {
                                qVar.f();
                                return;
                            }
                            tVar = (v3.t) qVar.f31127d.poll();
                            qVar.f31128e.put(tVar.f31132a, tVar);
                            scheduledExecutorService2 = qVar.f31129f.f31138b;
                            scheduledExecutorService2.schedule(new java.lang.Runnable() { // from class: v3.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    v3.q.this.e(tVar.f31132a);
                                }
                            }, 30L, java.util.concurrent.TimeUnit.SECONDS);
                        } finally {
                        }
                    }
                    if (android.util.Log.isLoggable("MessengerIpcClient", 3)) {
                        android.util.Log.d("MessengerIpcClient", "Sending ".concat(java.lang.String.valueOf(tVar)));
                    }
                    v3.w wVar = qVar.f31129f;
                    android.os.Messenger messenger = qVar.f31125b;
                    int i9 = tVar.f31134c;
                    context = wVar.f31137a;
                    android.os.Message obtain = android.os.Message.obtain();
                    obtain.what = i9;
                    obtain.arg1 = tVar.f31132a;
                    obtain.replyTo = messenger;
                    android.os.Bundle bundle = new android.os.Bundle();
                    bundle.putBoolean("oneWay", tVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", tVar.f31135d);
                    obtain.setData(bundle);
                    try {
                        qVar.f31126c.a(obtain);
                    } catch (android.os.RemoteException e9) {
                        qVar.a(2, e9.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f31124a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i9) {
        v3.t tVar = (v3.t) this.f31128e.get(i9);
        if (tVar != null) {
            android.util.Log.w("MessengerIpcClient", "Timing out request: " + i9);
            this.f31128e.remove(i9);
            tVar.c(new v3.u(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        android.content.Context context;
        try {
            if (this.f31124a == 2 && this.f31127d.isEmpty() && this.f31128e.size() == 0) {
                if (android.util.Log.isLoggable("MessengerIpcClient", 2)) {
                    android.util.Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f31124a = 3;
                v3.w wVar = this.f31129f;
                G3.a b9 = G3.a.b();
                context = wVar.f31137a;
                b9.c(context, this);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(v3.t tVar) {
        android.content.Context context;
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService;
        int i9 = this.f31124a;
        if (i9 != 0) {
            if (i9 == 1) {
                this.f31127d.add(tVar);
                return true;
            }
            if (i9 != 2) {
                return false;
            }
            this.f31127d.add(tVar);
            c();
            return true;
        }
        this.f31127d.add(tVar);
        z3.AbstractC3519k.p(this.f31124a == 0);
        if (android.util.Log.isLoggable("MessengerIpcClient", 2)) {
            android.util.Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f31124a = 1;
        android.content.Intent intent = new android.content.Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            G3.a b9 = G3.a.b();
            context = this.f31129f.f31137a;
            if (b9.a(context, intent, this, 1)) {
                scheduledExecutorService = this.f31129f.f31138b;
                scheduledExecutorService.schedule(new java.lang.Runnable() { // from class: v3.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        v3.q.this.d();
                    }
                }, 30L, java.util.concurrent.TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (java.lang.SecurityException e9) {
            b(0, "Unable to bind to service", e9);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, final android.os.IBinder iBinder) {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService;
        if (android.util.Log.isLoggable("MessengerIpcClient", 2)) {
            android.util.Log.v("MessengerIpcClient", "Service connected");
        }
        scheduledExecutorService = this.f31129f.f31138b;
        scheduledExecutorService.execute(new java.lang.Runnable() { // from class: v3.j
            @Override // java.lang.Runnable
            public final void run() {
                v3.q qVar = v3.q.this;
                android.os.IBinder iBinder2 = iBinder;
                synchronized (qVar) {
                    if (iBinder2 == null) {
                        qVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        qVar.f31126c = new v3.r(iBinder2);
                        qVar.f31124a = 2;
                        qVar.c();
                    } catch (android.os.RemoteException e9) {
                        qVar.a(0, e9.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorService;
        if (android.util.Log.isLoggable("MessengerIpcClient", 2)) {
            android.util.Log.v("MessengerIpcClient", "Service disconnected");
        }
        scheduledExecutorService = this.f31129f.f31138b;
        scheduledExecutorService.execute(new java.lang.Runnable() { // from class: v3.m
            @Override // java.lang.Runnable
            public final void run() {
                v3.q.this.a(2, "Service disconnected");
            }
        });
    }
}
