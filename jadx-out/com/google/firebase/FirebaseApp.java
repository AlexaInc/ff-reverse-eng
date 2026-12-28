package com.google.firebase;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FirebaseApp {

    @androidx.annotation.NonNull
    public static final java.lang.String DEFAULT_APP_NAME = "[DEFAULT]";
    private static final java.lang.String LOG_TAG = "FirebaseApp";
    private final android.content.Context applicationContext;
    private final com.google.firebase.components.ComponentRuntime componentRuntime;
    private final com.google.firebase.components.Lazy dataCollectionConfigStorage;
    private final com.google.firebase.inject.Provider defaultHeartBeatController;
    private final java.lang.String name;
    private final com.google.firebase.FirebaseOptions options;
    private static final java.lang.Object LOCK = new java.lang.Object();
    static final java.util.Map<java.lang.String, com.google.firebase.FirebaseApp> INSTANCES = new y.C3465a();
    private final java.util.concurrent.atomic.AtomicBoolean automaticResourceManagementEnabled = new java.util.concurrent.atomic.AtomicBoolean(false);
    private final java.util.concurrent.atomic.AtomicBoolean deleted = new java.util.concurrent.atomic.AtomicBoolean();
    private final java.util.List<com.google.firebase.FirebaseApp.BackgroundStateChangeListener> backgroundStateChangeListeners = new java.util.concurrent.CopyOnWriteArrayList();
    private final java.util.List<com.google.firebase.FirebaseAppLifecycleListener> lifecycleListeners = new java.util.concurrent.CopyOnWriteArrayList();

    public interface BackgroundStateChangeListener {
        void a(boolean z9);
    }

    private static class a implements x3.ComponentCallbacks2C3420c.a {

        /* renamed from: a, reason: collision with root package name */
        private static java.util.concurrent.atomic.AtomicReference f21803a = new java.util.concurrent.atomic.AtomicReference();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(android.content.Context context) {
            if (com.google.android.gms.common.util.o.a() && (context.getApplicationContext() instanceof android.app.Application)) {
                android.app.Application application = (android.app.Application) context.getApplicationContext();
                if (f21803a.get() == null) {
                    com.google.firebase.FirebaseApp.a aVar = new com.google.firebase.FirebaseApp.a();
                    if (k.b.a(f21803a, null, aVar)) {
                        x3.ComponentCallbacks2C3420c.c(application);
                        x3.ComponentCallbacks2C3420c.b().a(aVar);
                    }
                }
            }
        }

        @Override // x3.ComponentCallbacks2C3420c.a
        public void a(boolean z9) {
            synchronized (com.google.firebase.FirebaseApp.LOCK) {
                try {
                    java.util.ArrayList arrayList = new java.util.ArrayList(com.google.firebase.FirebaseApp.INSTANCES.values());
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        java.lang.Object obj = arrayList.get(i9);
                        i9++;
                        com.google.firebase.FirebaseApp firebaseApp = (com.google.firebase.FirebaseApp) obj;
                        if (firebaseApp.automaticResourceManagementEnabled.get()) {
                            firebaseApp.notifyBackgroundStateChangeListeners(z9);
                        }
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static class b extends android.content.BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        private static java.util.concurrent.atomic.AtomicReference f21804b = new java.util.concurrent.atomic.AtomicReference();

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f21805a;

        public b(android.content.Context context) {
            this.f21805a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(android.content.Context context) {
            if (f21804b.get() == null) {
                com.google.firebase.FirebaseApp.b bVar = new com.google.firebase.FirebaseApp.b(context);
                if (k.b.a(f21804b, null, bVar)) {
                    context.registerReceiver(bVar, new android.content.IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f21805a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            synchronized (com.google.firebase.FirebaseApp.LOCK) {
                try {
                    java.util.Iterator<com.google.firebase.FirebaseApp> it = com.google.firebase.FirebaseApp.INSTANCES.values().iterator();
                    while (it.hasNext()) {
                        it.next().initializeAllApis();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected FirebaseApp(final android.content.Context context, java.lang.String str, com.google.firebase.FirebaseOptions firebaseOptions) {
        this.applicationContext = (android.content.Context) z3.AbstractC3519k.l(context);
        this.name = z3.AbstractC3519k.f(str);
        this.options = (com.google.firebase.FirebaseOptions) z3.AbstractC3519k.l(firebaseOptions);
        com.google.firebase.m b9 = com.google.firebase.provider.FirebaseInitProvider.b();
        X5.c.b("Firebase");
        X5.c.b("ComponentDiscovery");
        java.util.List b10 = q5.g.c(context, com.google.firebase.components.ComponentDiscoveryService.class).b();
        X5.c.a();
        X5.c.b("Runtime");
        com.google.firebase.components.ComponentRuntime.b f9 = com.google.firebase.components.ComponentRuntime.m(r5.m.INSTANCE).d(b10).c(new com.google.firebase.FirebaseCommonRegistrar()).c(new com.google.firebase.concurrent.ExecutorsRegistrar()).b(q5.c.q(context, android.content.Context.class, new java.lang.Class[0])).b(q5.c.q(this, com.google.firebase.FirebaseApp.class, new java.lang.Class[0])).b(q5.c.q(firebaseOptions, com.google.firebase.FirebaseOptions.class, new java.lang.Class[0])).f(new X5.b());
        if (R.v.a(context) && com.google.firebase.provider.FirebaseInitProvider.c()) {
            f9.b(q5.c.q(b9, com.google.firebase.m.class, new java.lang.Class[0]));
        }
        com.google.firebase.components.ComponentRuntime e9 = f9.e();
        this.componentRuntime = e9;
        X5.c.a();
        this.dataCollectionConfigStorage = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: com.google.firebase.d
            @Override // com.google.firebase.inject.Provider
            public final java.lang.Object get() {
                return com.google.firebase.FirebaseApp.b(com.google.firebase.FirebaseApp.this, context);
            }
        });
        this.defaultHeartBeatController = e9.d(L5.f.class);
        addBackgroundStateChangeListener(new com.google.firebase.FirebaseApp.BackgroundStateChangeListener() { // from class: com.google.firebase.e
            @Override // com.google.firebase.FirebaseApp.BackgroundStateChangeListener
            public final void a(boolean z9) {
                com.google.firebase.FirebaseApp.a(com.google.firebase.FirebaseApp.this, z9);
            }
        });
        X5.c.a();
    }

    public static /* synthetic */ void a(com.google.firebase.FirebaseApp firebaseApp, boolean z9) {
        if (z9) {
            firebaseApp.getClass();
        } else {
            ((L5.f) firebaseApp.defaultHeartBeatController.get()).h();
        }
    }

    public static /* synthetic */ com.google.firebase.internal.DataCollectionConfigStorage b(com.google.firebase.FirebaseApp firebaseApp, android.content.Context context) {
        return new com.google.firebase.internal.DataCollectionConfigStorage(context, firebaseApp.getPersistenceKey(), (K5.c) firebaseApp.componentRuntime.a(K5.c.class));
    }

    private void checkNotDeleted() {
        z3.AbstractC3519k.q(!this.deleted.get(), "FirebaseApp was deleted");
    }

    public static void clearInstancesForTest() {
        synchronized (LOCK) {
            INSTANCES.clear();
        }
    }

    private static java.util.List<java.lang.String> getAllAppNames() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        synchronized (LOCK) {
            try {
                java.util.Iterator<com.google.firebase.FirebaseApp> it = INSTANCES.values().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getName());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        java.util.Collections.sort(arrayList);
        return arrayList;
    }

    @androidx.annotation.NonNull
    public static java.util.List<com.google.firebase.FirebaseApp> getApps(@androidx.annotation.NonNull android.content.Context context) {
        java.util.ArrayList arrayList;
        synchronized (LOCK) {
            arrayList = new java.util.ArrayList(INSTANCES.values());
        }
        return arrayList;
    }

    @androidx.annotation.NonNull
    public static com.google.firebase.FirebaseApp getInstance() {
        com.google.firebase.FirebaseApp firebaseApp;
        synchronized (LOCK) {
            try {
                firebaseApp = INSTANCES.get(DEFAULT_APP_NAME);
                if (firebaseApp == null) {
                    throw new java.lang.IllegalStateException("Default FirebaseApp is not initialized in this process " + com.google.android.gms.common.util.q.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((L5.f) firebaseApp.defaultHeartBeatController.get()).h();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return firebaseApp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeAllApis() {
        if (!R.v.a(this.applicationContext)) {
            android.util.Log.i(LOG_TAG, "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + getName());
            com.google.firebase.FirebaseApp.b.b(this.applicationContext);
            return;
        }
        android.util.Log.i(LOG_TAG, "Device unlocked: initializing all Firebase APIs for app " + getName());
        this.componentRuntime.q(isDefaultApp());
        ((L5.f) this.defaultHeartBeatController.get()).h();
    }

    public static com.google.firebase.FirebaseApp initializeApp(@androidx.annotation.NonNull android.content.Context context) {
        synchronized (LOCK) {
            try {
                if (INSTANCES.containsKey(DEFAULT_APP_NAME)) {
                    return getInstance();
                }
                com.google.firebase.FirebaseOptions fromResource = com.google.firebase.FirebaseOptions.fromResource(context);
                if (fromResource == null) {
                    android.util.Log.w(LOG_TAG, "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return initializeApp(context, fromResource);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static java.lang.String normalize(@androidx.annotation.NonNull java.lang.String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBackgroundStateChangeListeners(boolean z9) {
        android.util.Log.d(LOG_TAG, "Notifying background state change listeners.");
        java.util.Iterator<com.google.firebase.FirebaseApp.BackgroundStateChangeListener> it = this.backgroundStateChangeListeners.iterator();
        while (it.hasNext()) {
            it.next().a(z9);
        }
    }

    private void notifyOnAppDeleted() {
        java.util.Iterator<com.google.firebase.FirebaseAppLifecycleListener> it = this.lifecycleListeners.iterator();
        while (it.hasNext()) {
            it.next().a(this.name, this.options);
        }
    }

    public void addBackgroundStateChangeListener(com.google.firebase.FirebaseApp.BackgroundStateChangeListener backgroundStateChangeListener) {
        checkNotDeleted();
        if (this.automaticResourceManagementEnabled.get() && x3.ComponentCallbacks2C3420c.b().d()) {
            backgroundStateChangeListener.a(true);
        }
        this.backgroundStateChangeListeners.add(backgroundStateChangeListener);
    }

    public void addLifecycleEventListener(@androidx.annotation.NonNull com.google.firebase.FirebaseAppLifecycleListener firebaseAppLifecycleListener) {
        checkNotDeleted();
        z3.AbstractC3519k.l(firebaseAppLifecycleListener);
        this.lifecycleListeners.add(firebaseAppLifecycleListener);
    }

    public void delete() {
        if (this.deleted.compareAndSet(false, true)) {
            synchronized (LOCK) {
                INSTANCES.remove(this.name);
            }
            notifyOnAppDeleted();
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.firebase.FirebaseApp) {
            return this.name.equals(((com.google.firebase.FirebaseApp) obj).getName());
        }
        return false;
    }

    public <T> T get(java.lang.Class<T> cls) {
        checkNotDeleted();
        return (T) this.componentRuntime.a(cls);
    }

    @androidx.annotation.NonNull
    public android.content.Context getApplicationContext() {
        checkNotDeleted();
        return this.applicationContext;
    }

    @androidx.annotation.NonNull
    public java.lang.String getName() {
        checkNotDeleted();
        return this.name;
    }

    @androidx.annotation.NonNull
    public com.google.firebase.FirebaseOptions getOptions() {
        checkNotDeleted();
        return this.options;
    }

    public java.lang.String getPersistenceKey() {
        return com.google.android.gms.common.util.c.c(getName().getBytes(java.nio.charset.Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.c(getOptions().getApplicationId().getBytes(java.nio.charset.Charset.defaultCharset()));
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    void initializeAllComponents() {
        this.componentRuntime.p();
    }

    public boolean isDataCollectionDefaultEnabled() {
        checkNotDeleted();
        return ((com.google.firebase.internal.DataCollectionConfigStorage) this.dataCollectionConfigStorage.get()).b();
    }

    public boolean isDefaultApp() {
        return DEFAULT_APP_NAME.equals(getName());
    }

    public void removeBackgroundStateChangeListener(com.google.firebase.FirebaseApp.BackgroundStateChangeListener backgroundStateChangeListener) {
        checkNotDeleted();
        this.backgroundStateChangeListeners.remove(backgroundStateChangeListener);
    }

    public void removeLifecycleEventListener(@androidx.annotation.NonNull com.google.firebase.FirebaseAppLifecycleListener firebaseAppLifecycleListener) {
        checkNotDeleted();
        z3.AbstractC3519k.l(firebaseAppLifecycleListener);
        this.lifecycleListeners.remove(firebaseAppLifecycleListener);
    }

    public void setAutomaticResourceManagementEnabled(boolean z9) {
        checkNotDeleted();
        if (this.automaticResourceManagementEnabled.compareAndSet(!z9, z9)) {
            boolean d9 = x3.ComponentCallbacks2C3420c.b().d();
            if (z9 && d9) {
                notifyBackgroundStateChangeListeners(true);
            } else {
                if (z9 || !d9) {
                    return;
                }
                notifyBackgroundStateChangeListeners(false);
            }
        }
    }

    public void setDataCollectionDefaultEnabled(java.lang.Boolean bool) {
        checkNotDeleted();
        ((com.google.firebase.internal.DataCollectionConfigStorage) this.dataCollectionConfigStorage.get()).e(bool);
    }

    public java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("name", this.name).a("options", this.options).toString();
    }

    @java.lang.Deprecated
    public void setDataCollectionDefaultEnabled(boolean z9) {
        setDataCollectionDefaultEnabled(java.lang.Boolean.valueOf(z9));
    }

    public static java.lang.String getPersistenceKey(java.lang.String str, com.google.firebase.FirebaseOptions firebaseOptions) {
        return com.google.android.gms.common.util.c.c(str.getBytes(java.nio.charset.Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.c(firebaseOptions.getApplicationId().getBytes(java.nio.charset.Charset.defaultCharset()));
    }

    @androidx.annotation.NonNull
    public static com.google.firebase.FirebaseApp getInstance(@androidx.annotation.NonNull java.lang.String str) {
        com.google.firebase.FirebaseApp firebaseApp;
        java.lang.String str2;
        synchronized (LOCK) {
            try {
                firebaseApp = INSTANCES.get(normalize(str));
                if (firebaseApp != null) {
                    ((L5.f) firebaseApp.defaultHeartBeatController.get()).h();
                } else {
                    java.util.List<java.lang.String> allAppNames = getAllAppNames();
                    if (allAppNames.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + android.text.TextUtils.join(", ", allAppNames);
                    }
                    throw new java.lang.IllegalStateException(java.lang.String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
                }
            } finally {
            }
        }
        return firebaseApp;
    }

    @androidx.annotation.NonNull
    public static com.google.firebase.FirebaseApp initializeApp(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull com.google.firebase.FirebaseOptions firebaseOptions) {
        return initializeApp(context, firebaseOptions, DEFAULT_APP_NAME);
    }

    @androidx.annotation.NonNull
    public static com.google.firebase.FirebaseApp initializeApp(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull com.google.firebase.FirebaseOptions firebaseOptions, @androidx.annotation.NonNull java.lang.String str) {
        com.google.firebase.FirebaseApp firebaseApp;
        com.google.firebase.FirebaseApp.a.c(context);
        java.lang.String normalize = normalize(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (LOCK) {
            java.util.Map<java.lang.String, com.google.firebase.FirebaseApp> map = INSTANCES;
            z3.AbstractC3519k.q(!map.containsKey(normalize), "FirebaseApp name " + normalize + " already exists!");
            z3.AbstractC3519k.m(context, "Application context cannot be null.");
            firebaseApp = new com.google.firebase.FirebaseApp(context, normalize, firebaseOptions);
            map.put(normalize, firebaseApp);
        }
        firebaseApp.initializeAllApis();
        return firebaseApp;
    }
}
