package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class I3 implements E3 {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f14292a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    private HashMap f14293b = null;

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f14294c = new HashMap(16, 1.0f);

    /* renamed from: d, reason: collision with root package name */
    private final HashMap f14295d = new HashMap(16, 1.0f);

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f14296e = new HashMap(16, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f14297f = new HashMap(16, 1.0f);

    /* renamed from: g, reason: collision with root package name */
    private Object f14298g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14299h = false;

    /* renamed from: i, reason: collision with root package name */
    private final String[] f14300i = new String[0];

    @Override // com.google.android.gms.internal.measurement.E3
    public final String a(ContentResolver contentResolver, String str, String str2) {
        String str3;
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                String str4 = null;
                if (this.f14293b == null) {
                    this.f14292a.set(false);
                    this.f14293b = new HashMap(16, 1.0f);
                    this.f14298g = new Object();
                    contentResolver.registerContentObserver(D3.f14250a, true, new G3(this, null));
                } else if (this.f14292a.getAndSet(false)) {
                    this.f14293b.clear();
                    this.f14294c.clear();
                    this.f14295d.clear();
                    this.f14296e.clear();
                    this.f14297f.clear();
                    this.f14298g = new Object();
                    this.f14299h = false;
                }
                Object obj = this.f14298g;
                if (this.f14293b.containsKey(str)) {
                    String str5 = (String) this.f14293b.get(str);
                    if (str5 != null) {
                        str4 = str5;
                    }
                    return str4;
                }
                try {
                    Uri uri = D3.f14250a;
                    ContentProviderClient acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (acquireUnstableContentProviderClient == null) {
                            throw new H3("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor query = acquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (query == null) {
                                    throw new H3("ContentProvider query returned null cursor");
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
                                        if (obj == this.f14298g) {
                                            this.f14293b.put(str, str3);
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
                        } catch (RemoteException e5) {
                            throw new H3("ContentProvider query failed", e5);
                        }
                    } catch (Throwable th) {
                        acquireUnstableContentProviderClient.release();
                        throw th;
                    }
                } catch (H3 unused) {
                    return null;
                }
            } finally {
            }
        }
    }
}
