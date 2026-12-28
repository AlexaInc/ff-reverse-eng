package com.google.android.gms.measurement.internal;

import j$.util.DesugarCollections;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC1260c {

    /* renamed from: a, reason: collision with root package name */
    final String f16134a;

    /* renamed from: b, reason: collision with root package name */
    final int f16135b;

    /* renamed from: c, reason: collision with root package name */
    Boolean f16136c;

    /* renamed from: d, reason: collision with root package name */
    Boolean f16137d;

    /* renamed from: e, reason: collision with root package name */
    Long f16138e;

    /* renamed from: f, reason: collision with root package name */
    Long f16139f;

    AbstractC1260c(String str, int i5) {
        this.f16134a = str;
        this.f16135b = i5;
    }

    private static Boolean d(String str, int i5, boolean z5, String str2, List list, String str3, C1381t2 c1381t2) {
        if (i5 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z5 && i5 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i5 - 1) {
            case 1:
                if (str3 != null) {
                    try {
                        break;
                    } catch (PatternSyntaxException unused) {
                        if (c1381t2 != null) {
                            c1381t2.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    static Boolean e(BigDecimal bigDecimal, com.google.android.gms.internal.measurement.M1 m12, double d5) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        AbstractC2546k.l(m12);
        if (m12.L()) {
            if (m12.Q() != 1) {
                if (m12.Q() == 5) {
                    if (!m12.P() || !m12.O()) {
                        return null;
                    }
                } else if (!m12.M()) {
                    return null;
                }
                int Q5 = m12.Q();
                if (m12.Q() == 5) {
                    if (b6.m(m12.J()) && b6.m(m12.I())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(m12.J());
                            bigDecimal4 = new BigDecimal(m12.I());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!b6.m(m12.H())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(m12.H());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (Q5 == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i5 = Q5 - 1;
                if (i5 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i5 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i5 != 3) {
                    if (i5 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d5 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d5).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d5).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    static Boolean f(String str, com.google.android.gms.internal.measurement.S1 s12, C1381t2 c1381t2) {
        List list;
        AbstractC2546k.l(s12);
        if (str == null || !s12.N() || s12.O() == 1 || (s12.O() != 7 ? !s12.M() : s12.F() == 0)) {
            return null;
        }
        int O5 = s12.O();
        boolean K5 = s12.K();
        String I5 = (K5 || O5 == 2 || O5 == 7) ? s12.I() : s12.I().toUpperCase(Locale.ENGLISH);
        if (s12.F() == 0) {
            list = null;
        } else {
            List J5 = s12.J();
            if (!K5) {
                ArrayList arrayList = new ArrayList(J5.size());
                Iterator it = J5.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                J5 = DesugarCollections.unmodifiableList(arrayList);
            }
            list = J5;
        }
        return d(str, O5, K5, I5, list, O5 == 2 ? I5 : null, c1381t2);
    }

    static Boolean g(double d5, com.google.android.gms.internal.measurement.M1 m12) {
        try {
            return e(new BigDecimal(d5), m12, Math.ulp(d5));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j5, com.google.android.gms.internal.measurement.M1 m12) {
        try {
            return e(new BigDecimal(j5), m12, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, com.google.android.gms.internal.measurement.M1 m12) {
        if (!b6.m(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), m12, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(Boolean bool, boolean z5) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z5);
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
