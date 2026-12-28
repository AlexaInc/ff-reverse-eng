package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y.C2504a;

/* renamed from: com.google.android.gms.internal.measurement.m4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1018m4 implements S3 {

    /* renamed from: g, reason: collision with root package name */
    private static final Map f14721g = new C2504a();

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f14722a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f14723b;

    /* renamed from: c, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f14724c;

    /* renamed from: e, reason: collision with root package name */
    private volatile Map f14726e;

    /* renamed from: d, reason: collision with root package name */
    private final Object f14725d = new Object();

    /* renamed from: f, reason: collision with root package name */
    private final List f14727f = new ArrayList();

    private C1018m4(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f14722a = sharedPreferences;
        this.f14723b = runnable;
    }

    static C1018m4 b(Context context, String str, Runnable runnable) {
        final C1018m4 c1018m4;
        SharedPreferences a5;
        if (K3.c() && !str.startsWith("direct_boot:") && !K3.b(context)) {
            return null;
        }
        synchronized (C1018m4.class) {
            Map map = f14721g;
            c1018m4 = (C1018m4) map.get(str);
            if (c1018m4 == null) {
                StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (K3.c()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        a5 = AbstractC1014m0.a(context, str.substring(12), 0, AbstractC0969h0.f14640a);
                    } else {
                        a5 = AbstractC1014m0.a(context, str, 0, AbstractC0969h0.f14640a);
                    }
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    c1018m4 = new C1018m4(a5, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.l4
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            C1018m4.c(C1018m4.this, sharedPreferences, str2);
                        }
                    };
                    c1018m4.f14724c = onSharedPreferenceChangeListener;
                    c1018m4.f14722a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, c1018m4);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    throw th;
                }
            }
        }
        return c1018m4;
    }

    public static /* synthetic */ void c(C1018m4 c1018m4, SharedPreferences sharedPreferences, String str) {
        synchronized (c1018m4.f14725d) {
            c1018m4.f14726e = null;
            AbstractC1000k4.c();
        }
        synchronized (c1018m4) {
            try {
                Iterator it = c1018m4.f14727f.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static synchronized void d() {
        synchronized (C1018m4.class) {
            try {
                Map map = f14721g;
                for (C1018m4 c1018m4 : map.values()) {
                    c1018m4.f14722a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) X4.h.h(c1018m4.f14724c));
                }
                map.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S3
    public final Object a(String str) {
        Map<String, ?> map = this.f14726e;
        if (map == null) {
            synchronized (this.f14725d) {
                try {
                    map = this.f14726e;
                    if (map == null) {
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f14722a.getAll();
                            this.f14726e = all;
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            map = all;
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            throw th;
                        }
                    }
                } finally {
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }
}
