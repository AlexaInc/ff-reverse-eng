package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import r4.InterfaceC2339n;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.m2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1333m2 {

    /* renamed from: b, reason: collision with root package name */
    protected static final AtomicReference f16429b = new AtomicReference();

    /* renamed from: c, reason: collision with root package name */
    protected static final AtomicReference f16430c = new AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    protected static final AtomicReference f16431d = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2339n f16432a;

    public C1333m2(InterfaceC2339n interfaceC2339n) {
        this.f16432a = interfaceC2339n;
    }

    private static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        AbstractC2546k.l(strArr);
        AbstractC2546k.l(strArr2);
        AbstractC2546k.l(atomicReference);
        AbstractC2546k.a(strArr.length == strArr2.length);
        for (int i5 = 0; i5 < strArr.length; i5++) {
            if (Objects.equals(str, strArr[i5])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i5];
                        if (str2 == null) {
                            str2 = strArr2[i5] + "(" + strArr[i5] + ")";
                            strArr3[i5] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String b5 = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (b5 != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(b5);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected final String b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f16432a.zza()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(e(str));
            sb.append("=");
            Object obj = bundle.get(str);
            sb.append(obj instanceof Bundle ? a(new Object[]{obj}) : obj instanceof Object[] ? a((Object[]) obj) : obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb.append("}]");
        return sb.toString();
    }

    protected final String c(zzbh zzbhVar) {
        InterfaceC2339n interfaceC2339n = this.f16432a;
        if (!interfaceC2339n.zza()) {
            return zzbhVar.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(zzbhVar.f16721c);
        sb.append(",name=");
        sb.append(d(zzbhVar.f16719a));
        sb.append(",params=");
        zzbf zzbfVar = zzbhVar.f16720b;
        sb.append(zzbfVar == null ? null : !interfaceC2339n.zza() ? zzbfVar.toString() : b(zzbfVar.J2()));
        return sb.toString();
    }

    protected final String d(String str) {
        if (str == null) {
            return null;
        }
        return !this.f16432a.zza() ? str : g(str, r4.J.f22936c, r4.J.f22934a, f16429b);
    }

    protected final String e(String str) {
        if (str == null) {
            return null;
        }
        return !this.f16432a.zza() ? str : g(str, r4.K.f22939b, r4.K.f22938a, f16430c);
    }

    protected final String f(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f16432a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, r4.L.f22943b, r4.L.f22942a, f16431d);
        }
        return "experiment_id(" + str + ")";
    }
}
