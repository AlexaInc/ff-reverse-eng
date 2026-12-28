package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class O3 implements com.google.android.gms.internal.measurement.S3 {

    /* renamed from: h, reason: collision with root package name */
    private static final java.util.Map f17490h = new y.C3465a();

    /* renamed from: i, reason: collision with root package name */
    public static final java.lang.String[] f17491i = {"key", "value"};

    /* renamed from: a, reason: collision with root package name */
    private final android.content.ContentResolver f17492a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f17493b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Runnable f17494c;

    /* renamed from: d, reason: collision with root package name */
    private final android.database.ContentObserver f17495d;

    /* renamed from: f, reason: collision with root package name */
    private volatile java.util.Map f17497f;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Object f17496e = new java.lang.Object();

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f17498g = new java.util.ArrayList();

    private O3(android.content.ContentResolver contentResolver, android.net.Uri uri, java.lang.Runnable runnable) {
        X4.h.h(contentResolver);
        X4.h.h(uri);
        this.f17492a = contentResolver;
        this.f17493b = uri;
        this.f17494c = runnable;
        this.f17495d = new com.google.android.gms.internal.measurement.N3(this, null);
    }

    public static com.google.android.gms.internal.measurement.O3 b(android.content.ContentResolver contentResolver, android.net.Uri uri, java.lang.Runnable runnable) {
        com.google.android.gms.internal.measurement.O3 o32;
        synchronized (com.google.android.gms.internal.measurement.O3.class) {
            java.util.Map map = f17490h;
            o32 = (com.google.android.gms.internal.measurement.O3) map.get(uri);
            if (o32 == null) {
                try {
                    com.google.android.gms.internal.measurement.O3 o33 = new com.google.android.gms.internal.measurement.O3(contentResolver, uri, runnable);
                    try {
                        contentResolver.registerContentObserver(uri, false, o33.f17495d);
                        map.put(uri, o33);
                    } catch (java.lang.SecurityException unused) {
                    }
                    o32 = o33;
                } catch (java.lang.SecurityException unused2) {
                }
            }
        }
        return o32;
    }

    public static /* synthetic */ java.util.Map c(com.google.android.gms.internal.measurement.O3 o32) {
        android.content.ContentResolver contentResolver = o32.f17492a;
        android.net.Uri uri = o32.f17493b;
        android.content.ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (acquireUnstableContentProviderClient == null) {
                android.util.Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return java.util.Collections.EMPTY_MAP;
            }
            try {
                android.database.Cursor query = acquireUnstableContentProviderClient.query(uri, f17491i, null, null, null);
                try {
                    if (query == null) {
                        android.util.Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        java.util.Map map = java.util.Collections.EMPTY_MAP;
                        acquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = query.getCount();
                    if (count == 0) {
                        java.util.Map map2 = java.util.Collections.EMPTY_MAP;
                        query.close();
                        acquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    java.util.Map c3465a = count <= 256 ? new y.C3465a(count) : new java.util.HashMap(count, 1.0f);
                    while (query.moveToNext()) {
                        c3465a.put(query.getString(0), query.getString(1));
                    }
                    if (query.isAfterLast()) {
                        query.close();
                        acquireUnstableContentProviderClient.release();
                        return c3465a;
                    }
                    android.util.Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                    java.util.Map map3 = java.util.Collections.EMPTY_MAP;
                    query.close();
                    acquireUnstableContentProviderClient.release();
                    return map3;
                } finally {
                }
            } catch (android.os.RemoteException e9) {
                android.util.Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e9);
                java.util.Map map4 = java.util.Collections.EMPTY_MAP;
                acquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (java.lang.Throwable th) {
            acquireUnstableContentProviderClient.release();
            throw th;
        }
    }

    static synchronized void e() {
        synchronized (com.google.android.gms.internal.measurement.O3.class) {
            try {
                java.util.Map map = f17490h;
                for (com.google.android.gms.internal.measurement.O3 o32 : map.values()) {
                    o32.f17492a.unregisterContentObserver(o32.f17495d);
                }
                map.clear();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final /* bridge */ /* synthetic */ java.lang.Object a(java.lang.String str) {
        return (java.lang.String) d().get(str);
    }

    public final java.util.Map d() {
        java.util.Map map;
        java.util.Map map2 = this.f17497f;
        if (map2 == null) {
            synchronized (this.f17496e) {
                map2 = this.f17497f;
                if (map2 == null) {
                    android.os.StrictMode.ThreadPolicy allowThreadDiskReads = android.os.StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (java.util.Map) com.google.android.gms.internal.measurement.Q3.a(new com.google.android.gms.internal.measurement.R3() { // from class: com.google.android.gms.internal.measurement.M3
                                @Override // com.google.android.gms.internal.measurement.R3
                                public final java.lang.Object zza() {
                                    return com.google.android.gms.internal.measurement.O3.c(com.google.android.gms.internal.measurement.O3.this);
                                }
                            });
                        } finally {
                            android.os.StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    } catch (android.database.sqlite.SQLiteException | java.lang.IllegalStateException | java.lang.SecurityException e9) {
                        android.util.Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e9);
                        map = java.util.Collections.EMPTY_MAP;
                    }
                    this.f17497f = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : java.util.Collections.EMPTY_MAP;
    }

    public final void f() {
        synchronized (this.f17496e) {
            this.f17497f = null;
            this.f17494c.run();
        }
        synchronized (this) {
            try {
                java.util.Iterator it = this.f17498g.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
