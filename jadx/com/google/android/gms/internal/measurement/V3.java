package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V3 implements S3 {

    /* renamed from: d, reason: collision with root package name */
    private static V3 f14516d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f14517a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentObserver f14518b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14519c;

    private V3() {
        this.f14519c = false;
        this.f14517a = null;
        this.f14518b = null;
    }

    static V3 b(Context context) {
        V3 v32;
        synchronized (V3.class) {
            try {
                if (f14516d == null) {
                    f14516d = androidx.core.content.g.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new V3(context) : new V3();
                }
                V3 v33 = f14516d;
                if (v33 != null && v33.f14518b != null && !v33.f14519c) {
                    try {
                        context.getContentResolver().registerContentObserver(D3.f14250a, true, f14516d.f14518b);
                        ((V3) X4.h.h(f14516d)).f14519c = true;
                    } catch (SecurityException e5) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e5);
                    }
                }
                v32 = (V3) X4.h.h(f14516d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return v32;
    }

    static synchronized void e() {
        Context context;
        synchronized (V3.class) {
            try {
                V3 v32 = f14516d;
                if (v32 != null && (context = v32.f14517a) != null && v32.f14518b != null && v32.f14519c) {
                    context.getContentResolver().unregisterContentObserver(f14516d.f14518b);
                }
                f14516d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f14517a;
        if (context != null && !K3.a(context)) {
            try {
                return (String) Q3.a(new R3() { // from class: com.google.android.gms.internal.measurement.T3
                    @Override // com.google.android.gms.internal.measurement.R3
                    public final Object zza() {
                        String a5;
                        a5 = C3.a(((Context) X4.h.h(V3.this.f14517a)).getContentResolver(), str, null);
                        return a5;
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e5) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e5);
            }
        }
        return null;
    }

    private V3(Context context) {
        this.f14519c = false;
        this.f14517a = context;
        this.f14518b = new U3(this, null);
    }
}
