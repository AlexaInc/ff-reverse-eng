package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.m2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1693m2 {

    /* renamed from: b, reason: collision with root package name */
    protected static final java.util.concurrent.atomic.AtomicReference f19512b = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: c, reason: collision with root package name */
    protected static final java.util.concurrent.atomic.AtomicReference f19513c = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    protected static final java.util.concurrent.atomic.AtomicReference f19514d = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    private final r4.InterfaceC3187n f19515a;

    public C1693m2(r4.InterfaceC3187n interfaceC3187n) {
        this.f19515a = interfaceC3187n;
    }

    private static final java.lang.String g(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2, java.util.concurrent.atomic.AtomicReference atomicReference) {
        java.lang.String str2;
        z3.AbstractC3519k.l(strArr);
        z3.AbstractC3519k.l(strArr2);
        z3.AbstractC3519k.l(atomicReference);
        z3.AbstractC3519k.a(strArr.length == strArr2.length);
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if (j$.util.Objects.equals(str, strArr[i9])) {
                synchronized (atomicReference) {
                    try {
                        java.lang.String[] strArr3 = (java.lang.String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new java.lang.String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i9];
                        if (str2 == null) {
                            str2 = strArr2[i9] + "(" + strArr[i9] + ")";
                            strArr3[i9] = str2;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final java.lang.String a(java.lang.Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("[");
        for (java.lang.Object obj : objArr) {
            java.lang.String b9 = obj instanceof android.os.Bundle ? b((android.os.Bundle) obj) : java.lang.String.valueOf(obj);
            if (b9 != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(b9);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected final java.lang.String b(android.os.Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f19515a.zza()) {
            return bundle.toString();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Bundle[{");
        for (java.lang.String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(e(str));
            sb.append("=");
            java.lang.Object obj = bundle.get(str);
            sb.append(obj instanceof android.os.Bundle ? a(new java.lang.Object[]{obj}) : obj instanceof java.lang.Object[] ? a((java.lang.Object[]) obj) : obj instanceof java.util.ArrayList ? a(((java.util.ArrayList) obj).toArray()) : java.lang.String.valueOf(obj));
        }
        sb.append("}]");
        return sb.toString();
    }

    protected final java.lang.String c(com.google.android.gms.measurement.internal.zzbh zzbhVar) {
        r4.InterfaceC3187n interfaceC3187n = this.f19515a;
        if (!interfaceC3187n.zza()) {
            return zzbhVar.toString();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("origin=");
        sb.append(zzbhVar.f19804c);
        sb.append(",name=");
        sb.append(d(zzbhVar.f19802a));
        sb.append(",params=");
        com.google.android.gms.measurement.internal.zzbf zzbfVar = zzbhVar.f19803b;
        sb.append(zzbfVar == null ? null : !interfaceC3187n.zza() ? zzbfVar.toString() : b(zzbfVar.J2()));
        return sb.toString();
    }

    protected final java.lang.String d(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return !this.f19515a.zza() ? str : g(str, r4.J.f30484c, r4.J.f30482a, f19512b);
    }

    protected final java.lang.String e(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return !this.f19515a.zza() ? str : g(str, r4.K.f30487b, r4.K.f30486a, f19513c);
    }

    protected final java.lang.String f(java.lang.String str) {
        if (str == null) {
            return null;
        }
        if (!this.f19515a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, r4.L.f30491b, r4.L.f30490a, f19514d);
        }
        return "experiment_id(" + str + ")";
    }
}
