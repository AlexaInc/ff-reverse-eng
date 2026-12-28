package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class I3 implements com.google.android.gms.internal.measurement.E3 {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f17375a = new java.util.concurrent.atomic.AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    private java.util.HashMap f17376b = null;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.HashMap f17377c = new java.util.HashMap(16, 1.0f);

    /* renamed from: d, reason: collision with root package name */
    private final java.util.HashMap f17378d = new java.util.HashMap(16, 1.0f);

    /* renamed from: e, reason: collision with root package name */
    private final java.util.HashMap f17379e = new java.util.HashMap(16, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    private final java.util.HashMap f17380f = new java.util.HashMap(16, 1.0f);

    /* renamed from: g, reason: collision with root package name */
    private java.lang.Object f17381g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17382h = false;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String[] f17383i = new java.lang.String[0];

    @Override // com.google.android.gms.internal.measurement.E3
    public final java.lang.String a(android.content.ContentResolver contentResolver, java.lang.String str, java.lang.String str2) {
        java.lang.String str3;
        if (contentResolver == null) {
            throw new java.lang.IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                java.lang.String str4 = null;
                if (this.f17376b == null) {
                    this.f17375a.set(false);
                    this.f17376b = new java.util.HashMap(16, 1.0f);
                    this.f17381g = new java.lang.Object();
                    contentResolver.registerContentObserver(com.google.android.gms.internal.measurement.D3.f17333a, true, new com.google.android.gms.internal.measurement.G3(this, null));
                } else if (this.f17375a.getAndSet(false)) {
                    this.f17376b.clear();
                    this.f17377c.clear();
                    this.f17378d.clear();
                    this.f17379e.clear();
                    this.f17380f.clear();
                    this.f17381g = new java.lang.Object();
                    this.f17382h = false;
                }
                java.lang.Object obj = this.f17381g;
                if (this.f17376b.containsKey(str)) {
                    java.lang.String str5 = (java.lang.String) this.f17376b.get(str);
                    if (str5 != null) {
                        str4 = str5;
                    }
                    return str4;
                }
                try {
                    android.net.Uri uri = com.google.android.gms.internal.measurement.D3.f17333a;
                    android.content.ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (acquireUnstableContentProviderClient == null) {
                            throw new com.google.android.gms.internal.measurement.H3("Unable to acquire ContentProviderClient");
                        }
                        try {
                            android.database.Cursor query = acquireUnstableContentProviderClient.query(uri, null, null, new java.lang.String[]{str}, null);
                            try {
                                if (query == null) {
                                    throw new com.google.android.gms.internal.measurement.H3("ContentProvider query returned null cursor");
                                }
                                if (query.moveToFirst()) {
                                    str3 = query.getString(1);
                                    query.close();
                                    acquireUnstableContentProviderClient.release();
                                } else {
                                    query.close();
                                    acquireUnstableContentProviderClient.release();
                                    str3 = null;
                                }
                                if (str3 != null && str3.equals(null)) {
                                    str3 = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f17381g) {
                                            this.f17376b.put(str, str3);
                                        }
                                    } finally {
                                    }
                                }
                                if (str3 != null) {
                                    return str3;
                                }
                                return null;
                            } finally {
                            }
                        } catch (android.os.RemoteException e9) {
                            throw new com.google.android.gms.internal.measurement.H3("ContentProvider query failed", e9);
                        }
                    } catch (java.lang.Throwable th) {
                        acquireUnstableContentProviderClient.release();
                        throw th;
                    }
                } catch (com.google.android.gms.internal.measurement.H3 unused) {
                    return null;
                }
            } finally {
            }
        }
    }
}
