package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O3 implements S3 {

    /* renamed from: h, reason: collision with root package name */
    private static final Map f14407h = new C2504a();

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f14408i = {"key", "value"};

    /* renamed from: a, reason: collision with root package name */
    private final ContentResolver f14409a;

    /* renamed from: b, reason: collision with root package name */
    private final Uri f14410b;

    /* renamed from: c, reason: collision with root package name */
    private final Runnable f14411c;

    /* renamed from: d, reason: collision with root package name */
    private final ContentObserver f14412d;

    /* renamed from: f, reason: collision with root package name */
    private volatile Map f14414f;

    /* renamed from: e, reason: collision with root package name */
    private final Object f14413e = new Object();

    /* renamed from: g, reason: collision with root package name */
    private final List f14415g = new ArrayList();

    private O3(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        X4.h.h(contentResolver);
        X4.h.h(uri);
        this.f14409a = contentResolver;
        this.f14410b = uri;
        this.f14411c = runnable;
        this.f14412d = new N3(this, null);
    }

    public static O3 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        O3 o32;
        synchronized (O3.class) {
            Map map = f14407h;
            o32 = (O3) map.get(uri);
            if (o32 == null) {
                try {
                    O3 o33 = new O3(contentResolver, uri, runnable);
                    try {
                        contentResolver.registerContentObserver(uri, false, o33.f14412d);
                        map.put(uri, o33);
                    } catch (SecurityException unused) {
                    }
                    o32 = o33;
                } catch (SecurityException unused2) {
                }
            }
        }
        return o32;
    }

    public static /* synthetic */ Map c(O3 o32) {
        ContentResolver contentResolver = o32.f14409a;
        Uri uri = o32.f14410b;
        ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (acquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            try {
                Cursor query = acquireUnstableContentProviderClient.query(uri, f14408i, null, null, null);
                try {
                    if (query == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        Map map = Collections.EMPTY_MAP;
                        acquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = query.getCount();
                    if (count == 0) {
                        Map map2 = Collections.EMPTY_MAP;
                        query.close();
                        acquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    Map c2504a = count <= 256 ? new C2504a(count) : new HashMap(count, 1.0f);
                    while (query.moveToNext()) {
                        c2504a.put(query.getString(0), query.getString(1));
                    }
                    if (query.isAfterLast()) {
                        query.close();
                        acquireUnstableContentProviderClient.release();
                        return c2504a;
                    }
                    Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                    Map map3 = Collections.EMPTY_MAP;
                    query.close();
                    acquireUnstableContentProviderClient.release();
                    return map3;
                } finally {
                }
            } catch (RemoteException e5) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e5);
                Map map4 = Collections.EMPTY_MAP;
                acquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (Throwable th) {
            acquireUnstableContentProviderClient.release();
            throw th;
        }
    }

    static synchronized void e() {
        synchronized (O3.class) {
            try {
                Map map = f14407h;
                for (O3 o32 : map.values()) {
                    o32.f14409a.unregisterContentObserver(o32.f14412d);
                }
                map.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) d().get(str);
    }

    public final Map d() {
        Map map;
        Map map2 = this.f14414f;
        if (map2 == null) {
            synchronized (this.f14413e) {
                map2 = this.f14414f;
                if (map2 == null) {
                    StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) Q3.a(new R3() { // from class: com.google.android.gms.internal.measurement.M3
                                @Override // com.google.android.gms.internal.measurement.R3
                                public final Object zza() {
                                    return O3.c(O3.this);
                                }
                            });
                        } finally {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException e5) {
                        Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e5);
                        map = Collections.EMPTY_MAP;
                    }
                    this.f14414f = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.EMPTY_MAP;
    }

    public final void f() {
        synchronized (this.f14413e) {
            this.f14414f = null;
            this.f14411c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f14415g.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
