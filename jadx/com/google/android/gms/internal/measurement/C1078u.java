package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1078u implements InterfaceC1047q, Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final String f14900a;

    public C1078u(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f14900a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        return new C1078u(this.f14900a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        String str = this.f14900a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        return Boolean.valueOf(!this.f14900a.isEmpty());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1078u) {
            return this.f14900a.equals(((C1078u) obj).f14900a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        return this.f14900a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        char c5;
        int i5;
        String str6;
        int i6;
        int i7;
        int i8;
        X1 x13;
        int i9;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "hasOwnProperty";
            str3 = "trim";
        } else {
            str2 = "hasOwnProperty";
            str3 = "trim";
            if (!str3.equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        switch (str.hashCode()) {
            case -1789698943:
                str4 = str2;
                str5 = "charAt";
                if (str.equals(str4)) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case -1776922004:
                str5 = "charAt";
                if (str.equals("toString")) {
                    c5 = 14;
                    str4 = str2;
                    break;
                }
                str4 = str2;
                c5 = 65535;
                break;
            case -1464939364:
                str5 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    c5 = '\f';
                    str4 = str2;
                    break;
                }
                str4 = str2;
                c5 = 65535;
                break;
            case -1361633751:
                str5 = "charAt";
                if (str.equals(str5)) {
                    str4 = str2;
                    c5 = 0;
                    break;
                }
                str4 = str2;
                c5 = 65535;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = str2;
                    str5 = "charAt";
                    c5 = 1;
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    c5 = '\r';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case -906336856:
                if (str.equals("search")) {
                    c5 = 7;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    c5 = 11;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c5 = 4;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    c5 = 15;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 3568674:
                if (str.equals(str3)) {
                    c5 = 16;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 103668165:
                if (str.equals("match")) {
                    c5 = 5;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c5 = '\b';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 109648666:
                if (str.equals("split")) {
                    c5 = '\t';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 530542161:
                if (str.equals("substring")) {
                    c5 = '\n';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    c5 = 6;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str4 = str2;
                    str5 = "charAt";
                    c5 = 3;
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
            default:
                str4 = str2;
                str5 = "charAt";
                c5 = 65535;
                break;
        }
        switch (c5) {
            case 0:
                AbstractC1113y2.j(str5, 1, list);
                int a5 = !list.isEmpty() ? (int) AbstractC1113y2.a(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()) : 0;
                String str7 = this.f14900a;
                return (a5 < 0 || a5 >= str7.length()) ? InterfaceC1047q.f14851C : new C1078u(String.valueOf(str7.charAt(a5)));
            case 1:
                if (list.isEmpty()) {
                    return this;
                }
                StringBuilder sb = new StringBuilder(this.f14900a);
                for (int i10 = 0; i10 < list.size(); i10++) {
                    sb.append(x12.b((InterfaceC1047q) list.get(i10)).g());
                }
                return new C1078u(sb.toString());
            case 2:
                AbstractC1113y2.h(str4, 1, list);
                String str8 = this.f14900a;
                InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
                if ("length".equals(b5.g())) {
                    return InterfaceC1047q.f14849A;
                }
                double doubleValue = b5.d().doubleValue();
                return (doubleValue != Math.floor(doubleValue) || (i5 = (int) doubleValue) < 0 || i5 >= str8.length()) ? InterfaceC1047q.f14850B : InterfaceC1047q.f14849A;
            case 3:
                AbstractC1113y2.j("indexOf", 2, list);
                return new C0977i(Double.valueOf(this.f14900a.indexOf(list.size() > 0 ? x12.b((InterfaceC1047q) list.get(0)).g() : "undefined", (int) AbstractC1113y2.a(list.size() >= 2 ? x12.b((InterfaceC1047q) list.get(1)).d().doubleValue() : 0.0d))));
            case 4:
                AbstractC1113y2.j("lastIndexOf", 2, list);
                String str9 = this.f14900a;
                String g5 = list.size() > 0 ? x12.b((InterfaceC1047q) list.get(0)).g() : "undefined";
                return new C0977i(Double.valueOf(str9.lastIndexOf(g5, (int) (Double.isNaN(list.size() < 2 ? Double.NaN : x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()) ? Double.POSITIVE_INFINITY : AbstractC1113y2.a(r3)))));
            case 5:
                AbstractC1113y2.j("match", 1, list);
                Matcher matcher = Pattern.compile(list.size() <= 0 ? "" : x12.b((InterfaceC1047q) list.get(0)).g()).matcher(this.f14900a);
                return matcher.find() ? new C0950f(Arrays.asList(new C1078u(matcher.group()))) : InterfaceC1047q.f14853s;
            case 6:
                AbstractC1113y2.j("replace", 2, list);
                InterfaceC1047q interfaceC1047q = InterfaceC1047q.f14852r;
                if (!list.isEmpty()) {
                    str6 = x12.b((InterfaceC1047q) list.get(0)).g();
                    if (list.size() > 1) {
                        interfaceC1047q = x12.b((InterfaceC1047q) list.get(1));
                    }
                }
                String str10 = str6;
                String str11 = this.f14900a;
                int indexOf = str11.indexOf(str10);
                if (indexOf < 0) {
                    return this;
                }
                if (interfaceC1047q instanceof AbstractC0986j) {
                    i6 = 0;
                    interfaceC1047q = ((AbstractC0986j) interfaceC1047q).a(x12, Arrays.asList(new C1078u(str10), new C0977i(Double.valueOf(indexOf)), this));
                } else {
                    i6 = 0;
                }
                return new C1078u(str11.substring(i6, indexOf) + interfaceC1047q.g() + str11.substring(indexOf + str10.length()));
            case 7:
                AbstractC1113y2.j("search", 1, list);
                return Pattern.compile(list.isEmpty() ? "undefined" : x12.b((InterfaceC1047q) list.get(0)).g()).matcher(this.f14900a).find() ? new C0977i(Double.valueOf(r0.start())) : new C0977i(Double.valueOf(-1.0d));
            case '\b':
                AbstractC1113y2.j("slice", 2, list);
                String str12 = this.f14900a;
                double a6 = AbstractC1113y2.a(!list.isEmpty() ? x12.b((InterfaceC1047q) list.get(0)).d().doubleValue() : 0.0d);
                double max = a6 < 0.0d ? Math.max(str12.length() + a6, 0.0d) : Math.min(a6, str12.length());
                double a7 = AbstractC1113y2.a(list.size() > 1 ? x12.b((InterfaceC1047q) list.get(1)).d().doubleValue() : str12.length());
                double max2 = a7 < 0.0d ? Math.max(str12.length() + a7, 0.0d) : Math.min(a7, str12.length());
                int i11 = (int) max;
                return new C1078u(str12.substring(i11, Math.max(0, ((int) max2) - i11) + i11));
            case '\t':
                AbstractC1113y2.j("split", 2, list);
                String str13 = this.f14900a;
                if (str13.length() == 0) {
                    return new C0950f(Arrays.asList(this));
                }
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    String g6 = x12.b((InterfaceC1047q) list.get(0)).g();
                    long d5 = list.size() > 1 ? AbstractC1113y2.d(x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()) : 2147483647L;
                    if (d5 == 0) {
                        return new C0950f();
                    }
                    String[] split = str13.split(Pattern.quote(g6), ((int) d5) + 1);
                    int length = split.length;
                    if (!g6.isEmpty() || length <= 0) {
                        i7 = length;
                        i8 = 0;
                    } else {
                        boolean isEmpty = split[0].isEmpty();
                        i7 = length - 1;
                        i8 = isEmpty;
                        if (!split[i7].isEmpty()) {
                            i7 = length;
                            i8 = isEmpty;
                        }
                    }
                    if (length > d5) {
                        i7--;
                    }
                    while (i8 < i7) {
                        arrayList.add(new C1078u(split[i8]));
                        i8++;
                    }
                }
                return new C0950f(arrayList);
            case '\n':
                AbstractC1113y2.j("substring", 2, list);
                String str14 = this.f14900a;
                if (list.isEmpty()) {
                    x13 = x12;
                    i9 = 0;
                } else {
                    x13 = x12;
                    i9 = (int) AbstractC1113y2.a(x13.b((InterfaceC1047q) list.get(0)).d().doubleValue());
                }
                int a8 = list.size() > 1 ? (int) AbstractC1113y2.a(x13.b((InterfaceC1047q) list.get(1)).d().doubleValue()) : str14.length();
                int min = Math.min(Math.max(i9, 0), str14.length());
                int min2 = Math.min(Math.max(a8, 0), str14.length());
                return new C1078u(str14.substring(Math.min(min, min2), Math.max(min, min2)));
            case 11:
                AbstractC1113y2.h("toLocaleUpperCase", 0, list);
                return new C1078u(this.f14900a.toUpperCase());
            case '\f':
                AbstractC1113y2.h("toLocaleLowerCase", 0, list);
                return new C1078u(this.f14900a.toLowerCase());
            case '\r':
                AbstractC1113y2.h("toLowerCase", 0, list);
                return new C1078u(this.f14900a.toLowerCase(Locale.ENGLISH));
            case 14:
                AbstractC1113y2.h("toString", 0, list);
                return this;
            case 15:
                AbstractC1113y2.h("toUpperCase", 0, list);
                return new C1078u(this.f14900a.toUpperCase(Locale.ENGLISH));
            case 16:
                AbstractC1113y2.h("toUpperCase", 0, list);
                return new C1078u(this.f14900a.trim());
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final int hashCode() {
        return this.f14900a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1070t(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return new C1062s(this);
    }

    public final String toString() {
        return "\"" + this.f14900a + "\"";
    }
}
