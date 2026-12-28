package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.t2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1381t2 extends AbstractC1396v3 {

    /* renamed from: c, reason: collision with root package name */
    private char f16592c;

    /* renamed from: d, reason: collision with root package name */
    private long f16593d;

    /* renamed from: e, reason: collision with root package name */
    private String f16594e;

    /* renamed from: f, reason: collision with root package name */
    private final C1367r2 f16595f;

    /* renamed from: g, reason: collision with root package name */
    private final C1367r2 f16596g;

    /* renamed from: h, reason: collision with root package name */
    private final C1367r2 f16597h;

    /* renamed from: i, reason: collision with root package name */
    private final C1367r2 f16598i;

    /* renamed from: j, reason: collision with root package name */
    private final C1367r2 f16599j;

    /* renamed from: k, reason: collision with root package name */
    private final C1367r2 f16600k;

    /* renamed from: l, reason: collision with root package name */
    private final C1367r2 f16601l;

    /* renamed from: m, reason: collision with root package name */
    private final C1367r2 f16602m;

    /* renamed from: n, reason: collision with root package name */
    private final C1367r2 f16603n;

    C1381t2(X2 x22) {
        super(x22);
        this.f16592c = (char) 0;
        this.f16593d = -1L;
        this.f16595f = new C1367r2(this, 6, false, false);
        this.f16596g = new C1367r2(this, 6, true, false);
        this.f16597h = new C1367r2(this, 6, false, true);
        this.f16598i = new C1367r2(this, 5, false, false);
        this.f16599j = new C1367r2(this, 5, true, false);
        this.f16600k = new C1367r2(this, 5, false, true);
        this.f16601l = new C1367r2(this, 4, false, false);
        this.f16602m = new C1367r2(this, 3, false, false);
        this.f16603n = new C1367r2(this, 2, false, false);
    }

    static String A(boolean z5, String str, Object obj, Object obj2, Object obj3) {
        String B5 = B(z5, obj);
        String B6 = B(z5, obj2);
        String B7 = B(z5, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(B5)) {
            sb.append(str2);
            sb.append(B5);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(B6)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(B6);
        }
        if (!TextUtils.isEmpty(B7)) {
            sb.append(str3);
            sb.append(B7);
        }
        return sb.toString();
    }

    static String B(boolean z5, Object obj) {
        String str;
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i5 = 0;
        if (obj instanceof Long) {
            if (!z5) {
                return obj.toString();
            }
            Long l5 = (Long) obj;
            if (Math.abs(l5.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            String valueOf = String.valueOf(Math.abs(l5.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder();
            String str2 = charAt == '-' ? "-" : "";
            sb.append(str2);
            sb.append(round);
            sb.append("...");
            sb.append(str2);
            sb.append(round2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (!(obj instanceof C1374s2)) {
                return z5 ? "-" : obj.toString();
            }
            str = ((C1374s2) obj).f16587a;
            return str;
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z5 ? th.getClass().getName() : th.toString());
        String C5 = C(X2.class.getCanonicalName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        while (true) {
            if (i5 >= length) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i5];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && C(className).equals(C5)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
            i5++;
        }
        return sb2.toString();
    }

    static String C(String str) {
        int lastIndexOf;
        return (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(46)) == -1) ? "" : str.substring(0, lastIndexOf);
    }

    protected static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new C1374s2(str);
    }

    protected final String D() {
        String str;
        synchronized (this) {
            try {
                if (this.f16594e == null) {
                    X2 x22 = this.f16617a;
                    if (x22.T() != null) {
                        this.f16594e = x22.T();
                    } else {
                        this.f16594e = this.f16617a.B().I();
                    }
                }
                AbstractC2546k.l(this.f16594e);
                str = this.f16594e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    protected final void G(int i5, boolean z5, boolean z6, String str, Object obj, Object obj2, Object obj3) {
        if (!z5 && Log.isLoggable(D(), i5)) {
            Log.println(i5, D(), A(false, str, obj, obj2, obj3));
        }
        if (z6 || i5 < 5) {
            return;
        }
        AbstractC2546k.l(str);
        U2 I5 = this.f16617a.I();
        if (I5 == null) {
            Log.println(6, D(), "Scheduler not set. Not logging error/warn");
        } else if (I5.n()) {
            I5.A(new RunnableC1361q2(this, i5 >= 9 ? 8 : i5, str, obj, obj2, obj3));
        } else {
            Log.println(6, D(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final boolean j() {
        return false;
    }

    public final C1367r2 q() {
        return this.f16602m;
    }

    public final C1367r2 r() {
        return this.f16595f;
    }

    public final C1367r2 s() {
        return this.f16597h;
    }

    public final C1367r2 t() {
        return this.f16596g;
    }

    public final C1367r2 u() {
        return this.f16601l;
    }

    public final C1367r2 v() {
        return this.f16603n;
    }

    public final C1367r2 w() {
        return this.f16598i;
    }

    public final C1367r2 x() {
        return this.f16600k;
    }

    public final C1367r2 y() {
        return this.f16599j;
    }
}
