package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.t2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1741t2 extends com.google.android.gms.measurement.internal.AbstractC1756v3 {

    /* renamed from: c, reason: collision with root package name */
    private char f19675c;

    /* renamed from: d, reason: collision with root package name */
    private long f19676d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.String f19677e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19678f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19679g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19680h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19681i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19682j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19683k;

    /* renamed from: l, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19684l;

    /* renamed from: m, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19685m;

    /* renamed from: n, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.C1727r2 f19686n;

    C1741t2(com.google.android.gms.measurement.internal.X2 x22) {
        super(x22);
        this.f19675c = (char) 0;
        this.f19676d = -1L;
        this.f19678f = new com.google.android.gms.measurement.internal.C1727r2(this, 6, false, false);
        this.f19679g = new com.google.android.gms.measurement.internal.C1727r2(this, 6, true, false);
        this.f19680h = new com.google.android.gms.measurement.internal.C1727r2(this, 6, false, true);
        this.f19681i = new com.google.android.gms.measurement.internal.C1727r2(this, 5, false, false);
        this.f19682j = new com.google.android.gms.measurement.internal.C1727r2(this, 5, true, false);
        this.f19683k = new com.google.android.gms.measurement.internal.C1727r2(this, 5, false, true);
        this.f19684l = new com.google.android.gms.measurement.internal.C1727r2(this, 4, false, false);
        this.f19685m = new com.google.android.gms.measurement.internal.C1727r2(this, 3, false, false);
        this.f19686n = new com.google.android.gms.measurement.internal.C1727r2(this, 2, false, false);
    }

    static java.lang.String A(boolean z9, java.lang.String str, java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        java.lang.String B9 = B(z9, obj);
        java.lang.String B10 = B(z9, obj2);
        java.lang.String B11 = B(z9, obj3);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!android.text.TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        java.lang.String str3 = ", ";
        if (!android.text.TextUtils.isEmpty(B9)) {
            sb.append(str2);
            sb.append(B9);
            str2 = ", ";
        }
        if (android.text.TextUtils.isEmpty(B10)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(B10);
        }
        if (!android.text.TextUtils.isEmpty(B11)) {
            sb.append(str3);
            sb.append(B11);
        }
        return sb.toString();
    }

    static java.lang.String B(boolean z9, java.lang.Object obj) {
        java.lang.String str;
        java.lang.String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof java.lang.Integer) {
            obj = java.lang.Long.valueOf(((java.lang.Integer) obj).intValue());
        }
        int i9 = 0;
        if (obj instanceof java.lang.Long) {
            if (!z9) {
                return obj.toString();
            }
            java.lang.Long l9 = (java.lang.Long) obj;
            if (java.lang.Math.abs(l9.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            java.lang.String valueOf = java.lang.String.valueOf(java.lang.Math.abs(l9.longValue()));
            long round = java.lang.Math.round(java.lang.Math.pow(10.0d, valueOf.length() - 1));
            long round2 = java.lang.Math.round(java.lang.Math.pow(10.0d, valueOf.length()) - 1.0d);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            java.lang.String str2 = charAt == '-' ? "-" : "";
            sb.append(str2);
            sb.append(round);
            sb.append("...");
            sb.append(str2);
            sb.append(round2);
            return sb.toString();
        }
        if (obj instanceof java.lang.Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof java.lang.Throwable)) {
            if (!(obj instanceof com.google.android.gms.measurement.internal.C1734s2)) {
                return z9 ? "-" : obj.toString();
            }
            str = ((com.google.android.gms.measurement.internal.C1734s2) obj).f19670a;
            return str;
        }
        java.lang.Throwable th = (java.lang.Throwable) obj;
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder(z9 ? th.getClass().getName() : th.toString());
        java.lang.String C9 = C(com.google.android.gms.measurement.internal.X2.class.getCanonicalName());
        java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            java.lang.StackTraceElement stackTraceElement = stackTrace[i9];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && C(className).equals(C9)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
            i9++;
        }
        return sb2.toString();
    }

    static java.lang.String C(java.lang.String str) {
        int lastIndexOf;
        return (android.text.TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(46)) == -1) ? "" : str.substring(0, lastIndexOf);
    }

    protected static java.lang.Object z(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return new com.google.android.gms.measurement.internal.C1734s2(str);
    }

    protected final java.lang.String D() {
        java.lang.String str;
        synchronized (this) {
            try {
                if (this.f19677e == null) {
                    com.google.android.gms.measurement.internal.X2 x22 = this.f19700a;
                    if (x22.T() != null) {
                        this.f19677e = x22.T();
                    } else {
                        this.f19677e = this.f19700a.B().I();
                    }
                }
                z3.AbstractC3519k.l(this.f19677e);
                str = this.f19677e;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return str;
    }

    protected final void G(int i9, boolean z9, boolean z10, java.lang.String str, java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        if (!z9 && android.util.Log.isLoggable(D(), i9)) {
            android.util.Log.println(i9, D(), A(false, str, obj, obj2, obj3));
        }
        if (z10 || i9 < 5) {
            return;
        }
        z3.AbstractC3519k.l(str);
        com.google.android.gms.measurement.internal.U2 I9 = this.f19700a.I();
        if (I9 == null) {
            android.util.Log.println(6, D(), "Scheduler not set. Not logging error/warn");
        } else if (I9.n()) {
            I9.A(new com.google.android.gms.measurement.internal.RunnableC1721q2(this, i9 >= 9 ? 8 : i9, str, obj, obj2, obj3));
        } else {
            android.util.Log.println(6, D(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1756v3
    protected final boolean j() {
        return false;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 q() {
        return this.f19685m;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 r() {
        return this.f19678f;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 s() {
        return this.f19680h;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 t() {
        return this.f19679g;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 u() {
        return this.f19684l;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 v() {
        return this.f19686n;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 w() {
        return this.f19681i;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 x() {
        return this.f19683k;
    }

    public final com.google.android.gms.measurement.internal.C1727r2 y() {
        return this.f19682j;
    }
}
