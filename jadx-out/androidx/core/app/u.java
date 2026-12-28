package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.String f9189d;

    /* renamed from: g, reason: collision with root package name */
    private static androidx.core.app.u.f f9192g;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f9193a;

    /* renamed from: b, reason: collision with root package name */
    private final android.app.NotificationManager f9194b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f9188c = new java.lang.Object();

    /* renamed from: e, reason: collision with root package name */
    private static java.util.Set f9190e = new java.util.HashSet();

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.Object f9191f = new java.lang.Object();

    static class a {
        static boolean a(android.app.NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    static class b {
        static void a(android.app.NotificationManager notificationManager, android.app.NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static java.lang.String b(android.app.NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static android.app.NotificationChannel c(android.app.NotificationManager notificationManager, java.lang.String str) {
            return notificationManager.getNotificationChannel(str);
        }

        static java.util.List d(android.app.NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }
    }

    static class c {
        static android.app.NotificationChannelGroup a(android.app.NotificationManager notificationManager, java.lang.String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    private static class d implements androidx.core.app.u.g {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.String f9195a;

        /* renamed from: b, reason: collision with root package name */
        final int f9196b;

        /* renamed from: c, reason: collision with root package name */
        final java.lang.String f9197c;

        /* renamed from: d, reason: collision with root package name */
        final android.app.Notification f9198d;

        d(java.lang.String str, int i9, java.lang.String str2, android.app.Notification notification) {
            this.f9195a = str;
            this.f9196b = i9;
            this.f9197c = str2;
            this.f9198d = notification;
        }

        @Override // androidx.core.app.u.g
        public void a(f.InterfaceC1941a interfaceC1941a) {
            interfaceC1941a.u1(this.f9195a, this.f9196b, this.f9197c, this.f9198d);
        }

        public java.lang.String toString() {
            return "NotifyTask[packageName:" + this.f9195a + ", id:" + this.f9196b + ", tag:" + this.f9197c + "]";
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        final android.content.ComponentName f9199a;

        /* renamed from: b, reason: collision with root package name */
        final android.os.IBinder f9200b;

        e(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            this.f9199a = componentName;
            this.f9200b = iBinder;
        }
    }

    private static class f implements android.content.ServiceConnection, android.os.Handler.Callback {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f9201a;

        /* renamed from: b, reason: collision with root package name */
        private final android.os.HandlerThread f9202b;

        /* renamed from: c, reason: collision with root package name */
        private final android.os.Handler f9203c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.Map f9204d = new java.util.HashMap();

        /* renamed from: e, reason: collision with root package name */
        private java.util.Set f9205e = new java.util.HashSet();

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            final android.content.ComponentName f9206a;

            /* renamed from: c, reason: collision with root package name */
            f.InterfaceC1941a f9208c;

            /* renamed from: b, reason: collision with root package name */
            boolean f9207b = false;

            /* renamed from: d, reason: collision with root package name */
            java.util.ArrayDeque f9209d = new java.util.ArrayDeque();

            /* renamed from: e, reason: collision with root package name */
            int f9210e = 0;

            a(android.content.ComponentName componentName) {
                this.f9206a = componentName;
            }
        }

        f(android.content.Context context) {
            this.f9201a = context;
            android.os.HandlerThread handlerThread = new android.os.HandlerThread("NotificationManagerCompat");
            this.f9202b = handlerThread;
            handlerThread.start();
            this.f9203c = new android.os.Handler(handlerThread.getLooper(), this);
        }

        private boolean a(androidx.core.app.u.f.a aVar) {
            if (aVar.f9207b) {
                return true;
            }
            boolean bindService = this.f9201a.bindService(new android.content.Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f9206a), this, 33);
            aVar.f9207b = bindService;
            if (bindService) {
                aVar.f9210e = 0;
            } else {
                android.util.Log.w("NotifManCompat", "Unable to bind to listener " + aVar.f9206a);
                this.f9201a.unbindService(this);
            }
            return aVar.f9207b;
        }

        private void b(androidx.core.app.u.f.a aVar) {
            if (aVar.f9207b) {
                this.f9201a.unbindService(this);
                aVar.f9207b = false;
            }
            aVar.f9208c = null;
        }

        private void c(androidx.core.app.u.g gVar) {
            j();
            for (androidx.core.app.u.f.a aVar : this.f9204d.values()) {
                aVar.f9209d.add(gVar);
                g(aVar);
            }
        }

        private void d(android.content.ComponentName componentName) {
            androidx.core.app.u.f.a aVar = (androidx.core.app.u.f.a) this.f9204d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            androidx.core.app.u.f.a aVar = (androidx.core.app.u.f.a) this.f9204d.get(componentName);
            if (aVar != null) {
                aVar.f9208c = f.InterfaceC1941a.AbstractBinderC0301a.f(iBinder);
                aVar.f9210e = 0;
                g(aVar);
            }
        }

        private void f(android.content.ComponentName componentName) {
            androidx.core.app.u.f.a aVar = (androidx.core.app.u.f.a) this.f9204d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(androidx.core.app.u.f.a aVar) {
            if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                android.util.Log.d("NotifManCompat", "Processing component " + aVar.f9206a + ", " + aVar.f9209d.size() + " queued tasks");
            }
            if (aVar.f9209d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f9208c == null) {
                i(aVar);
                return;
            }
            while (true) {
                androidx.core.app.u.g gVar = (androidx.core.app.u.g) aVar.f9209d.peek();
                if (gVar == null) {
                    break;
                }
                try {
                    if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                        android.util.Log.d("NotifManCompat", "Sending task " + gVar);
                    }
                    gVar.a(aVar.f9208c);
                    aVar.f9209d.remove();
                } catch (android.os.DeadObjectException unused) {
                    if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                        android.util.Log.d("NotifManCompat", "Remote service has died: " + aVar.f9206a);
                    }
                } catch (android.os.RemoteException e9) {
                    android.util.Log.w("NotifManCompat", "RemoteException communicating with " + aVar.f9206a, e9);
                }
            }
            if (aVar.f9209d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(androidx.core.app.u.f.a aVar) {
            if (this.f9203c.hasMessages(3, aVar.f9206a)) {
                return;
            }
            int i9 = aVar.f9210e;
            int i10 = i9 + 1;
            aVar.f9210e = i10;
            if (i10 <= 6) {
                int i11 = (1 << i9) * com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
                if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                    android.util.Log.d("NotifManCompat", "Scheduling retry for " + i11 + " ms");
                }
                this.f9203c.sendMessageDelayed(this.f9203c.obtainMessage(3, aVar.f9206a), i11);
                return;
            }
            android.util.Log.w("NotifManCompat", "Giving up on delivering " + aVar.f9209d.size() + " tasks to " + aVar.f9206a + " after " + aVar.f9210e + " retries");
            aVar.f9209d.clear();
        }

        private void j() {
            java.util.Set g9 = androidx.core.app.u.g(this.f9201a);
            if (g9.equals(this.f9205e)) {
                return;
            }
            this.f9205e = g9;
            java.util.List<android.content.pm.ResolveInfo> queryIntentServices = this.f9201a.getPackageManager().queryIntentServices(new android.content.Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            java.util.HashSet<android.content.ComponentName> hashSet = new java.util.HashSet();
            for (android.content.pm.ResolveInfo resolveInfo : queryIntentServices) {
                if (g9.contains(resolveInfo.serviceInfo.packageName)) {
                    android.content.pm.ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    android.content.ComponentName componentName = new android.content.ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        android.util.Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (android.content.ComponentName componentName2 : hashSet) {
                if (!this.f9204d.containsKey(componentName2)) {
                    if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                        android.util.Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                    }
                    this.f9204d.put(componentName2, new androidx.core.app.u.f.a(componentName2));
                }
            }
            java.util.Iterator it = this.f9204d.entrySet().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                        android.util.Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    b((androidx.core.app.u.f.a) entry.getValue());
                    it.remove();
                }
            }
        }

        public void h(androidx.core.app.u.g gVar) {
            this.f9203c.obtainMessage(0, gVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(android.os.Message message) {
            int i9 = message.what;
            if (i9 == 0) {
                c((androidx.core.app.u.g) message.obj);
                return true;
            }
            if (i9 == 1) {
                androidx.core.app.u.e eVar = (androidx.core.app.u.e) message.obj;
                e(eVar.f9199a, eVar.f9200b);
                return true;
            }
            if (i9 == 2) {
                f((android.content.ComponentName) message.obj);
                return true;
            }
            if (i9 != 3) {
                return false;
            }
            d((android.content.ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
            if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                android.util.Log.d("NotifManCompat", "Connected to service " + componentName);
            }
            this.f9203c.obtainMessage(1, new androidx.core.app.u.e(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName componentName) {
            if (android.util.Log.isLoggable("NotifManCompat", 3)) {
                android.util.Log.d("NotifManCompat", "Disconnected from service " + componentName);
            }
            this.f9203c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface g {
        void a(f.InterfaceC1941a interfaceC1941a);
    }

    private u(android.content.Context context) {
        this.f9193a = context;
        this.f9194b = (android.app.NotificationManager) context.getSystemService("notification");
    }

    public static androidx.core.app.u f(android.content.Context context) {
        return new androidx.core.app.u(context);
    }

    public static java.util.Set g(android.content.Context context) {
        java.util.Set set;
        java.lang.String string = android.provider.Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f9188c) {
            if (string != null) {
                try {
                    if (!string.equals(f9189d)) {
                        java.lang.String[] split = string.split(":", -1);
                        java.util.HashSet hashSet = new java.util.HashSet(split.length);
                        for (java.lang.String str : split) {
                            android.content.ComponentName unflattenFromString = android.content.ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet.add(unflattenFromString.getPackageName());
                            }
                        }
                        f9190e = hashSet;
                        f9189d = string;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            set = f9190e;
        }
        return set;
    }

    private void m(androidx.core.app.u.g gVar) {
        synchronized (f9191f) {
            try {
                if (f9192g == null) {
                    f9192g = new androidx.core.app.u.f(this.f9193a.getApplicationContext());
                }
                f9192g.h(gVar);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static boolean n(android.app.Notification notification) {
        android.os.Bundle a9 = androidx.core.app.q.a(notification);
        return a9 != null && a9.getBoolean("android.support.useSideChannel");
    }

    public boolean a() {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            return androidx.core.app.u.a.a(this.f9194b);
        }
        android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) this.f9193a.getSystemService("appops");
        android.content.pm.ApplicationInfo applicationInfo = this.f9193a.getApplicationInfo();
        java.lang.String packageName = this.f9193a.getApplicationContext().getPackageName();
        int i9 = applicationInfo.uid;
        try {
            java.lang.Class<?> cls = java.lang.Class.forName(android.app.AppOpsManager.class.getName());
            java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
            java.lang.reflect.Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, java.lang.String.class);
            java.lang.Integer num = (java.lang.Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(java.lang.Integer.class);
            num.intValue();
            return ((java.lang.Integer) method.invoke(appOpsManager, num, java.lang.Integer.valueOf(i9), packageName)).intValue() == 0;
        } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.NoSuchFieldException | java.lang.NoSuchMethodException | java.lang.RuntimeException | java.lang.reflect.InvocationTargetException unused) {
            return true;
        }
    }

    public void b(int i9) {
        c(null, i9);
    }

    public void c(java.lang.String str, int i9) {
        this.f9194b.cancel(str, i9);
    }

    public void d() {
        this.f9194b.cancelAll();
    }

    public void e(android.app.NotificationChannel notificationChannel) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            androidx.core.app.u.b.a(this.f9194b, notificationChannel);
        }
    }

    public android.app.NotificationChannel h(java.lang.String str) {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return androidx.core.app.u.b.c(this.f9194b, str);
        }
        return null;
    }

    public android.app.NotificationChannelGroup i(java.lang.String str) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            return androidx.core.app.u.c.a(this.f9194b, str);
        }
        if (i9 >= 26) {
            java.util.Iterator it = j().iterator();
            while (it.hasNext()) {
                android.app.NotificationChannelGroup a9 = androidx.core.app.t.a(it.next());
                if (androidx.core.app.u.b.b(a9).equals(str)) {
                    return a9;
                }
            }
        }
        return null;
    }

    public java.util.List j() {
        return android.os.Build.VERSION.SDK_INT >= 26 ? androidx.core.app.u.b.d(this.f9194b) : java.util.Collections.EMPTY_LIST;
    }

    public void k(int i9, android.app.Notification notification) {
        l(null, i9, notification);
    }

    public void l(java.lang.String str, int i9, android.app.Notification notification) {
        if (!n(notification)) {
            this.f9194b.notify(str, i9, notification);
        } else {
            m(new androidx.core.app.u.d(this.f9193a.getPackageName(), i9, str, notification));
            this.f9194b.cancel(str, i9);
        }
    }
}
