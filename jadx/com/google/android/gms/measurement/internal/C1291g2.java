package com.google.android.gms.measurement.internal;

import java.util.List;
import r4.AbstractC2329d;

/* renamed from: com.google.android.gms.measurement.internal.g2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1291g2 {

    /* renamed from: g, reason: collision with root package name */
    private static final Object f16185g = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final String f16186a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1277e2 f16187b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f16188c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f16189d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f16190e = null;

    /* renamed from: f, reason: collision with root package name */
    private volatile Object f16191f = null;

    /* synthetic */ C1291g2(String str, Object obj, Object obj2, InterfaceC1277e2 interfaceC1277e2, AbstractC2329d abstractC2329d) {
        this.f16186a = str;
        this.f16188c = obj;
        this.f16187b = interfaceC1277e2;
    }

    public final Object a(Object obj) {
        List<C1291g2> list;
        synchronized (this.f16189d) {
        }
        if (obj != null) {
            return obj;
        }
        if (AbstractC1284f2.f16167a == null) {
            return this.f16188c;
        }
        synchronized (f16185g) {
            try {
                if (C1281f.a()) {
                    return this.f16191f == null ? this.f16188c : this.f16191f;
                }
                try {
                    list = AbstractC1298h2.f16253a;
                    for (C1291g2 c1291g2 : list) {
                        if (C1281f.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            InterfaceC1277e2 interfaceC1277e2 = c1291g2.f16187b;
                            if (interfaceC1277e2 != null) {
                                obj2 = interfaceC1277e2.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f16185g) {
                            c1291g2.f16191f = obj2;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC1277e2 interfaceC1277e22 = this.f16187b;
                if (interfaceC1277e22 != null) {
                    try {
                        return interfaceC1277e22.zza();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f16188c;
            } finally {
            }
        }
    }

    public final String b() {
        return this.f16186a;
    }
}
