package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class D {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static InterfaceC1047q a(String str, C0950f c0950f, X1 x12, List list) {
        char c5;
        double d5;
        String str2;
        double d6;
        double d7;
        C0950f c0950f2;
        C0950f c0950f3;
        switch (str.hashCode()) {
            case -1776922004:
                if (str.equals("toString")) {
                    c5 = 18;
                    break;
                }
                c5 = 65535;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case -934873754:
                if (str.equals("reduce")) {
                    c5 = '\n';
                    break;
                }
                c5 = 65535;
                break;
            case -895859076:
                if (str.equals("splice")) {
                    c5 = 17;
                    break;
                }
                c5 = 65535;
                break;
            case -678635926:
                if (str.equals("forEach")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c5 = 6;
                    break;
                }
                c5 = 65535;
                break;
            case -277637751:
                if (str.equals("unshift")) {
                    c5 = 19;
                    break;
                }
                c5 = 65535;
                break;
            case 107868:
                if (str.equals("map")) {
                    c5 = 7;
                    break;
                }
                c5 = 65535;
                break;
            case 111185:
                if (str.equals("pop")) {
                    c5 = '\b';
                    break;
                }
                c5 = 65535;
                break;
            case 3267882:
                if (str.equals("join")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            case 3452698:
                if (str.equals("push")) {
                    c5 = '\t';
                    break;
                }
                c5 = 65535;
                break;
            case 3536116:
                if (str.equals("some")) {
                    c5 = 15;
                    break;
                }
                c5 = 65535;
                break;
            case 3536286:
                if (str.equals("sort")) {
                    c5 = 16;
                    break;
                }
                c5 = 65535;
                break;
            case 96891675:
                if (str.equals("every")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case 109407362:
                if (str.equals("shift")) {
                    c5 = '\r';
                    break;
                }
                c5 = 65535;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c5 = 14;
                    break;
                }
                c5 = 65535;
                break;
            case 965561430:
                if (str.equals("reduceRight")) {
                    c5 = 11;
                    break;
                }
                c5 = 65535;
                break;
            case 1099846370:
                if (str.equals("reverse")) {
                    c5 = '\f';
                    break;
                }
                c5 = 65535;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        AbstractC0986j abstractC0986j = null;
        switch (c5) {
            case 0:
                C0950f c0950f4 = (C0950f) c0950f.c();
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        InterfaceC1047q b5 = x12.b((InterfaceC1047q) it.next());
                        if (b5 instanceof C0968h) {
                            throw new IllegalStateException("Failed evaluation of arguments");
                        }
                        int m5 = c0950f4.m();
                        if (b5 instanceof C0950f) {
                            C0950f c0950f5 = (C0950f) b5;
                            Iterator q5 = c0950f5.q();
                            while (q5.hasNext()) {
                                Integer num = (Integer) q5.next();
                                c0950f4.v(num.intValue() + m5, c0950f5.n(num.intValue()));
                            }
                        } else {
                            c0950f4.v(m5, b5);
                        }
                    }
                }
                return c0950f4;
            case 1:
                AbstractC1113y2.h("every", 1, list);
                InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(0));
                if (b6 instanceof C1039p) {
                    return c0950f.m() == 0 ? InterfaceC1047q.f14849A : b(c0950f, x12, (C1039p) b6, Boolean.FALSE, Boolean.TRUE).m() != c0950f.m() ? InterfaceC1047q.f14850B : InterfaceC1047q.f14849A;
                }
                throw new IllegalArgumentException("Callback should be a method");
            case 2:
                AbstractC1113y2.h("filter", 1, list);
                InterfaceC1047q b7 = x12.b((InterfaceC1047q) list.get(0));
                if (!(b7 instanceof C1039p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0950f.k() == 0) {
                    return new C0950f();
                }
                C0950f c0950f6 = (C0950f) c0950f.c();
                C0950f b8 = b(c0950f, x12, (C1039p) b7, null, Boolean.TRUE);
                C0950f c0950f7 = new C0950f();
                Iterator q6 = b8.q();
                while (q6.hasNext()) {
                    c0950f7.v(c0950f7.m(), c0950f6.n(((Integer) q6.next()).intValue()));
                }
                return c0950f7;
            case 3:
                AbstractC1113y2.h("forEach", 1, list);
                InterfaceC1047q b9 = x12.b((InterfaceC1047q) list.get(0));
                if (!(b9 instanceof C1039p)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0950f.k() == 0) {
                    return InterfaceC1047q.f14852r;
                }
                b(c0950f, x12, (C1039p) b9, null, null);
                return InterfaceC1047q.f14852r;
            case 4:
                AbstractC1113y2.j("indexOf", 2, list);
                InterfaceC1047q interfaceC1047q = InterfaceC1047q.f14852r;
                if (!list.isEmpty()) {
                    interfaceC1047q = x12.b((InterfaceC1047q) list.get(0));
                }
                if (list.size() > 1) {
                    d5 = AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue());
                    if (d5 >= c0950f.m()) {
                        return new C0977i(Double.valueOf(-1.0d));
                    }
                    if (d5 < 0.0d) {
                        d5 += c0950f.m();
                    }
                } else {
                    d5 = 0.0d;
                }
                Iterator q7 = c0950f.q();
                while (q7.hasNext()) {
                    int intValue = ((Integer) q7.next()).intValue();
                    double d8 = intValue;
                    if (d8 >= d5 && AbstractC1113y2.l(c0950f.n(intValue), interfaceC1047q)) {
                        return new C0977i(Double.valueOf(d8));
                    }
                }
                return new C0977i(Double.valueOf(-1.0d));
            case 5:
                AbstractC1113y2.j("join", 1, list);
                if (c0950f.m() == 0) {
                    return InterfaceC1047q.f14851C;
                }
                if (list.isEmpty()) {
                    str2 = ",";
                } else {
                    InterfaceC1047q b10 = x12.b((InterfaceC1047q) list.get(0));
                    str2 = ((b10 instanceof C1031o) || (b10 instanceof C1086v)) ? "" : b10.g();
                }
                return new C1078u(c0950f.p(str2));
            case 6:
                AbstractC1113y2.j("lastIndexOf", 2, list);
                InterfaceC1047q interfaceC1047q2 = InterfaceC1047q.f14852r;
                if (!list.isEmpty()) {
                    interfaceC1047q2 = x12.b((InterfaceC1047q) list.get(0));
                }
                int m6 = c0950f.m() - 1;
                if (list.size() > 1) {
                    InterfaceC1047q b11 = x12.b((InterfaceC1047q) list.get(1));
                    d7 = Double.isNaN(b11.d().doubleValue()) ? c0950f.m() - 1 : AbstractC1113y2.a(b11.d().doubleValue());
                    d6 = 0.0d;
                    if (d7 < 0.0d) {
                        d7 += c0950f.m();
                    }
                } else {
                    d6 = 0.0d;
                    d7 = m6;
                }
                if (d7 < d6) {
                    return new C0977i(Double.valueOf(-1.0d));
                }
                for (int min = (int) Math.min(c0950f.m(), d7); min >= 0; min--) {
                    if (c0950f.w(min) && AbstractC1113y2.l(c0950f.n(min), interfaceC1047q2)) {
                        return new C0977i(Double.valueOf(min));
                    }
                }
                return new C0977i(Double.valueOf(-1.0d));
            case 7:
                AbstractC1113y2.h("map", 1, list);
                InterfaceC1047q b12 = x12.b((InterfaceC1047q) list.get(0));
                if (b12 instanceof C1039p) {
                    return c0950f.m() == 0 ? new C0950f() : b(c0950f, x12, (C1039p) b12, null, null);
                }
                throw new IllegalArgumentException("Callback should be a method");
            case '\b':
                AbstractC1113y2.h("pop", 0, list);
                int m7 = c0950f.m();
                if (m7 == 0) {
                    return InterfaceC1047q.f14852r;
                }
                int i5 = m7 - 1;
                InterfaceC1047q n5 = c0950f.n(i5);
                c0950f.u(i5);
                return n5;
            case '\t':
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c0950f.v(c0950f.m(), x12.b((InterfaceC1047q) it2.next()));
                    }
                }
                return new C0977i(Double.valueOf(c0950f.m()));
            case '\n':
                return c(c0950f, x12, list, true);
            case 11:
                return c(c0950f, x12, list, false);
            case '\f':
                c0950f2 = c0950f;
                AbstractC1113y2.h("reverse", 0, list);
                int m8 = c0950f2.m();
                if (m8 != 0) {
                    for (int i6 = 0; i6 < m8 / 2; i6++) {
                        if (c0950f2.w(i6)) {
                            InterfaceC1047q n6 = c0950f2.n(i6);
                            c0950f2.v(i6, null);
                            int i7 = (m8 - 1) - i6;
                            if (c0950f2.w(i7)) {
                                c0950f2.v(i6, c0950f2.n(i7));
                            }
                            c0950f2.v(i7, n6);
                        }
                    }
                }
                return c0950f2;
            case '\r':
                AbstractC1113y2.h("shift", 0, list);
                if (c0950f.m() == 0) {
                    return InterfaceC1047q.f14852r;
                }
                InterfaceC1047q n7 = c0950f.n(0);
                c0950f.u(0);
                return n7;
            case 14:
                AbstractC1113y2.j("slice", 2, list);
                if (list.isEmpty()) {
                    return c0950f.c();
                }
                double m9 = c0950f.m();
                double a5 = AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue());
                double max = a5 < 0.0d ? Math.max(a5 + m9, 0.0d) : Math.min(a5, m9);
                if (list.size() == 2) {
                    double a6 = AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue());
                    m9 = a6 < 0.0d ? Math.max(m9 + a6, 0.0d) : Math.min(m9, a6);
                }
                C0950f c0950f8 = new C0950f();
                for (int i8 = (int) max; i8 < m9; i8++) {
                    c0950f8.v(c0950f8.m(), c0950f.n(i8));
                }
                return c0950f8;
            case 15:
                AbstractC1113y2.h("some", 1, list);
                InterfaceC1047q b13 = x12.b((InterfaceC1047q) list.get(0));
                if (!(b13 instanceof AbstractC0986j)) {
                    throw new IllegalArgumentException("Callback should be a method");
                }
                if (c0950f.m() == 0) {
                    return InterfaceC1047q.f14850B;
                }
                AbstractC0986j abstractC0986j2 = (AbstractC0986j) b13;
                Iterator q8 = c0950f.q();
                while (q8.hasNext()) {
                    int intValue2 = ((Integer) q8.next()).intValue();
                    if (c0950f.w(intValue2) && abstractC0986j2.a(x12, Arrays.asList(c0950f.n(intValue2), new C0977i(Double.valueOf(intValue2)), c0950f)).e().booleanValue()) {
                        return InterfaceC1047q.f14849A;
                    }
                }
                return InterfaceC1047q.f14850B;
            case 16:
                c0950f2 = c0950f;
                AbstractC1113y2.j("sort", 1, list);
                if (c0950f2.m() >= 2) {
                    List r5 = c0950f2.r();
                    if (!list.isEmpty()) {
                        InterfaceC1047q b14 = x12.b((InterfaceC1047q) list.get(0));
                        if (!(b14 instanceof AbstractC0986j)) {
                            throw new IllegalArgumentException("Comparator should be a method");
                        }
                        abstractC0986j = (AbstractC0986j) b14;
                    }
                    Collections.sort(r5, new C(abstractC0986j, x12));
                    c0950f2.s();
                    Iterator it3 = r5.iterator();
                    int i9 = 0;
                    while (it3.hasNext()) {
                        c0950f2.v(i9, (InterfaceC1047q) it3.next());
                        i9++;
                    }
                }
                return c0950f2;
            case 17:
                if (list.isEmpty()) {
                    return new C0950f();
                }
                int a7 = (int) AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue());
                if (a7 < 0) {
                    a7 = Math.max(0, a7 + c0950f.m());
                } else if (a7 > c0950f.m()) {
                    a7 = c0950f.m();
                }
                int m10 = c0950f.m();
                C0950f c0950f9 = new C0950f();
                if (list.size() > 1) {
                    int max2 = Math.max(0, (int) AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()));
                    if (max2 > 0) {
                        for (int i10 = a7; i10 < Math.min(m10, a7 + max2); i10++) {
                            c0950f9.v(c0950f9.m(), c0950f.n(a7));
                            c0950f.u(a7);
                        }
                    }
                    if (list.size() > 2) {
                        for (int i11 = 2; i11 < list.size(); i11++) {
                            InterfaceC1047q b15 = x12.b((InterfaceC1047q) list.get(i11));
                            if (b15 instanceof C0968h) {
                                throw new IllegalArgumentException("Failed to parse elements to add");
                            }
                            c0950f.t((a7 + i11) - 2, b15);
                        }
                    }
                } else {
                    while (a7 < m10) {
                        c0950f9.v(c0950f9.m(), c0950f.n(a7));
                        c0950f.v(a7, null);
                        a7++;
                    }
                }
                return c0950f9;
            case 18:
                AbstractC1113y2.h("toString", 0, list);
                return new C1078u(c0950f.p(","));
            case 19:
                if (list.isEmpty()) {
                    c0950f3 = c0950f;
                } else {
                    C0950f c0950f10 = new C0950f();
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        InterfaceC1047q b16 = x12.b((InterfaceC1047q) it4.next());
                        if (b16 instanceof C0968h) {
                            throw new IllegalStateException("Argument evaluation failed");
                        }
                        c0950f10.v(c0950f10.m(), b16);
                    }
                    int m11 = c0950f10.m();
                    Iterator q9 = c0950f.q();
                    while (q9.hasNext()) {
                        Integer num2 = (Integer) q9.next();
                        c0950f10.v(num2.intValue() + m11, c0950f.n(num2.intValue()));
                    }
                    c0950f3 = c0950f;
                    c0950f3.s();
                    Iterator q10 = c0950f10.q();
                    while (q10.hasNext()) {
                        Integer num3 = (Integer) q10.next();
                        c0950f3.v(num3.intValue(), c0950f10.n(num3.intValue()));
                    }
                }
                return new C0977i(Double.valueOf(c0950f3.m()));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    private static C0950f b(C0950f c0950f, X1 x12, AbstractC0986j abstractC0986j, Boolean bool, Boolean bool2) {
        C0950f c0950f2 = new C0950f();
        Iterator q5 = c0950f.q();
        while (q5.hasNext()) {
            int intValue = ((Integer) q5.next()).intValue();
            if (c0950f.w(intValue)) {
                InterfaceC1047q a5 = abstractC0986j.a(x12, Arrays.asList(c0950f.n(intValue), new C0977i(Double.valueOf(intValue)), c0950f));
                if (a5.e().equals(bool)) {
                    break;
                }
                if (bool2 == null || a5.e().equals(bool2)) {
                    c0950f2.v(intValue, a5);
                }
            }
        }
        return c0950f2;
    }

    private static InterfaceC1047q c(C0950f c0950f, X1 x12, List list, boolean z5) {
        InterfaceC1047q interfaceC1047q;
        AbstractC1113y2.i("reduce", 1, list);
        AbstractC1113y2.j("reduce", 2, list);
        InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
        if (!(b5 instanceof AbstractC0986j)) {
            throw new IllegalArgumentException("Callback should be a method");
        }
        if (list.size() == 2) {
            interfaceC1047q = x12.b((InterfaceC1047q) list.get(1));
            if (interfaceC1047q instanceof C0968h) {
                throw new IllegalArgumentException("Failed to parse initial value");
            }
        } else {
            if (c0950f.m() == 0) {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            interfaceC1047q = null;
        }
        AbstractC0986j abstractC0986j = (AbstractC0986j) b5;
        int m5 = c0950f.m();
        int i5 = z5 ? 0 : m5 - 1;
        int i6 = z5 ? m5 - 1 : 0;
        int i7 = true == z5 ? 1 : -1;
        if (interfaceC1047q == null) {
            interfaceC1047q = c0950f.n(i5);
            i5 += i7;
        }
        while ((i6 - i5) * i7 >= 0) {
            if (c0950f.w(i5)) {
                interfaceC1047q = abstractC0986j.a(x12, Arrays.asList(interfaceC1047q, c0950f.n(i5), new C0977i(Double.valueOf(i5)), c0950f));
                if (interfaceC1047q instanceof C0968h) {
                    throw new IllegalStateException("Reduce operation failed");
                }
                i5 += i7;
            } else {
                i5 += i7;
            }
        }
        return interfaceC1047q;
    }
}
