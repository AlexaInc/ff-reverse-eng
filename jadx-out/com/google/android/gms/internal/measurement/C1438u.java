package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1438u implements com.google.android.gms.internal.measurement.InterfaceC1407q, java.lang.Iterable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f17983a;

    public C1438u(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("StringValue cannot be null.");
        }
        this.f17983a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return new com.google.android.gms.internal.measurement.C1438u(this.f17983a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        java.lang.String str = this.f17983a;
        if (str.isEmpty()) {
            return java.lang.Double.valueOf(0.0d);
        }
        try {
            return java.lang.Double.valueOf(str);
        } catch (java.lang.NumberFormatException unused) {
            return java.lang.Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        return java.lang.Boolean.valueOf(!this.f17983a.isEmpty());
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.measurement.C1438u) {
            return this.f17983a.equals(((com.google.android.gms.internal.measurement.C1438u) obj).f17983a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        return this.f17983a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        java.lang.String str2;
        java.lang.String str3;
        java.lang.String str4;
        java.lang.String str5;
        char c9;
        int i9;
        java.lang.String str6;
        int i10;
        int i11;
        int i12;
        com.google.android.gms.internal.measurement.X1 x13;
        int i13;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "hasOwnProperty";
            str3 = "trim";
        } else {
            str2 = "hasOwnProperty";
            str3 = "trim";
            if (!str3.equals(str)) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("%s is not a String function", str));
            }
        }
        switch (str.hashCode()) {
            case -1789698943:
                str4 = str2;
                str5 = "charAt";
                if (str.equals(str4)) {
                    c9 = 2;
                    break;
                }
                c9 = 65535;
                break;
            case -1776922004:
                str5 = "charAt";
                if (str.equals("toString")) {
                    c9 = 14;
                    str4 = str2;
                    break;
                }
                str4 = str2;
                c9 = 65535;
                break;
            case -1464939364:
                str5 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    c9 = '\f';
                    str4 = str2;
                    break;
                }
                str4 = str2;
                c9 = 65535;
                break;
            case -1361633751:
                str5 = "charAt";
                if (str.equals(str5)) {
                    str4 = str2;
                    c9 = 0;
                    break;
                }
                str4 = str2;
                c9 = 65535;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    str4 = str2;
                    str5 = "charAt";
                    c9 = 1;
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    c9 = '\r';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case -906336856:
                if (str.equals("search")) {
                    c9 = 7;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    c9 = 11;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c9 = 4;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    c9 = 15;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 3568674:
                if (str.equals(str3)) {
                    c9 = 16;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 103668165:
                if (str.equals("match")) {
                    c9 = 5;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c9 = '\b';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 109648666:
                if (str.equals("split")) {
                    c9 = '\t';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 530542161:
                if (str.equals("substring")) {
                    c9 = '\n';
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    c9 = 6;
                    str4 = str2;
                    str5 = "charAt";
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    str4 = str2;
                    str5 = "charAt";
                    c9 = 3;
                    break;
                }
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
            default:
                str4 = str2;
                str5 = "charAt";
                c9 = 65535;
                break;
        }
        switch (c9) {
            case 0:
                com.google.android.gms.internal.measurement.AbstractC1473y2.j(str5, 1, list);
                int a9 = !list.isEmpty() ? (int) com.google.android.gms.internal.measurement.AbstractC1473y2.a(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) : 0;
                java.lang.String str7 = this.f17983a;
                return (a9 < 0 || a9 >= str7.length()) ? com.google.android.gms.internal.measurement.InterfaceC1407q.f17934C : new com.google.android.gms.internal.measurement.C1438u(java.lang.String.valueOf(str7.charAt(a9)));
            case 1:
                if (list.isEmpty()) {
                    return this;
                }
                java.lang.StringBuilder sb = new java.lang.StringBuilder(this.f17983a);
                for (int i14 = 0; i14 < list.size(); i14++) {
                    sb.append(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(i14)).g());
                }
                return new com.google.android.gms.internal.measurement.C1438u(sb.toString());
            case 2:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(str4, 1, list);
                java.lang.String str8 = this.f17983a;
                com.google.android.gms.internal.measurement.InterfaceC1407q b9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0));
                if ("length".equals(b9.g())) {
                    return com.google.android.gms.internal.measurement.InterfaceC1407q.f17932A;
                }
                double doubleValue = b9.d().doubleValue();
                return (doubleValue != java.lang.Math.floor(doubleValue) || (i9 = (int) doubleValue) < 0 || i9 >= str8.length()) ? com.google.android.gms.internal.measurement.InterfaceC1407q.f17933B : com.google.android.gms.internal.measurement.InterfaceC1407q.f17932A;
            case 3:
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("indexOf", 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(this.f17983a.indexOf(list.size() > 0 ? x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g() : "undefined", (int) com.google.android.gms.internal.measurement.AbstractC1473y2.a(list.size() >= 2 ? x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue() : 0.0d))));
            case 4:
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("lastIndexOf", 2, list);
                java.lang.String str9 = this.f17983a;
                java.lang.String g9 = list.size() > 0 ? x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g() : "undefined";
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(str9.lastIndexOf(g9, (int) (java.lang.Double.isNaN(list.size() < 2 ? Double.NaN : x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue()) ? Double.POSITIVE_INFINITY : com.google.android.gms.internal.measurement.AbstractC1473y2.a(r3)))));
            case 5:
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("match", 1, list);
                java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(list.size() <= 0 ? "" : x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g()).matcher(this.f17983a);
                return matcher.find() ? new com.google.android.gms.internal.measurement.C1310f(java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C1438u(matcher.group()))) : com.google.android.gms.internal.measurement.InterfaceC1407q.f17936s;
            case 6:
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("replace", 2, list);
                com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q = com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
                if (!list.isEmpty()) {
                    str6 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g();
                    if (list.size() > 1) {
                        interfaceC1407q = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1));
                    }
                }
                java.lang.String str10 = str6;
                java.lang.String str11 = this.f17983a;
                int indexOf = str11.indexOf(str10);
                if (indexOf < 0) {
                    return this;
                }
                if (interfaceC1407q instanceof com.google.android.gms.internal.measurement.AbstractC1346j) {
                    i10 = 0;
                    interfaceC1407q = ((com.google.android.gms.internal.measurement.AbstractC1346j) interfaceC1407q).a(x12, java.util.Arrays.asList(new com.google.android.gms.internal.measurement.C1438u(str10), new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(indexOf)), this));
                } else {
                    i10 = 0;
                }
                return new com.google.android.gms.internal.measurement.C1438u(str11.substring(i10, indexOf) + interfaceC1407q.g() + str11.substring(indexOf + str10.length()));
            case 7:
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("search", 1, list);
                return java.util.regex.Pattern.compile(list.isEmpty() ? "undefined" : x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g()).matcher(this.f17983a).find() ? new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(r0.start())) : new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(-1.0d));
            case '\b':
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("slice", 2, list);
                java.lang.String str12 = this.f17983a;
                double a10 = com.google.android.gms.internal.measurement.AbstractC1473y2.a(!list.isEmpty() ? x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue() : 0.0d);
                double max = a10 < 0.0d ? java.lang.Math.max(str12.length() + a10, 0.0d) : java.lang.Math.min(a10, str12.length());
                double a11 = com.google.android.gms.internal.measurement.AbstractC1473y2.a(list.size() > 1 ? x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue() : str12.length());
                double max2 = a11 < 0.0d ? java.lang.Math.max(str12.length() + a11, 0.0d) : java.lang.Math.min(a11, str12.length());
                int i15 = (int) max;
                return new com.google.android.gms.internal.measurement.C1438u(str12.substring(i15, java.lang.Math.max(0, ((int) max2) - i15) + i15));
            case '\t':
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("split", 2, list);
                java.lang.String str13 = this.f17983a;
                if (str13.length() == 0) {
                    return new com.google.android.gms.internal.measurement.C1310f(java.util.Arrays.asList(this));
                }
                java.util.ArrayList arrayList = new java.util.ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    java.lang.String g10 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g();
                    long d9 = list.size() > 1 ? com.google.android.gms.internal.measurement.AbstractC1473y2.d(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue()) : 2147483647L;
                    if (d9 == 0) {
                        return new com.google.android.gms.internal.measurement.C1310f();
                    }
                    java.lang.String[] split = str13.split(java.util.regex.Pattern.quote(g10), ((int) d9) + 1);
                    int length = split.length;
                    if (!g10.isEmpty() || length <= 0) {
                        i11 = length;
                        i12 = 0;
                    } else {
                        boolean isEmpty = split[0].isEmpty();
                        i11 = length - 1;
                        i12 = isEmpty;
                        if (!split[i11].isEmpty()) {
                            i11 = length;
                            i12 = isEmpty;
                        }
                    }
                    if (length > d9) {
                        i11--;
                    }
                    while (i12 < i11) {
                        arrayList.add(new com.google.android.gms.internal.measurement.C1438u(split[i12]));
                        i12++;
                    }
                }
                return new com.google.android.gms.internal.measurement.C1310f(arrayList);
            case '\n':
                com.google.android.gms.internal.measurement.AbstractC1473y2.j("substring", 2, list);
                java.lang.String str14 = this.f17983a;
                if (list.isEmpty()) {
                    x13 = x12;
                    i13 = 0;
                } else {
                    x13 = x12;
                    i13 = (int) com.google.android.gms.internal.measurement.AbstractC1473y2.a(x13.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue());
                }
                int a12 = list.size() > 1 ? (int) com.google.android.gms.internal.measurement.AbstractC1473y2.a(x13.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue()) : str14.length();
                int min = java.lang.Math.min(java.lang.Math.max(i13, 0), str14.length());
                int min2 = java.lang.Math.min(java.lang.Math.max(a12, 0), str14.length());
                return new com.google.android.gms.internal.measurement.C1438u(str14.substring(java.lang.Math.min(min, min2), java.lang.Math.max(min, min2)));
            case 11:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h("toLocaleUpperCase", 0, list);
                return new com.google.android.gms.internal.measurement.C1438u(this.f17983a.toUpperCase());
            case '\f':
                com.google.android.gms.internal.measurement.AbstractC1473y2.h("toLocaleLowerCase", 0, list);
                return new com.google.android.gms.internal.measurement.C1438u(this.f17983a.toLowerCase());
            case '\r':
                com.google.android.gms.internal.measurement.AbstractC1473y2.h("toLowerCase", 0, list);
                return new com.google.android.gms.internal.measurement.C1438u(this.f17983a.toLowerCase(java.util.Locale.ENGLISH));
            case 14:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h("toString", 0, list);
                return this;
            case 15:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h("toUpperCase", 0, list);
                return new com.google.android.gms.internal.measurement.C1438u(this.f17983a.toUpperCase(java.util.Locale.ENGLISH));
            case 16:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h("toUpperCase", 0, list);
                return new com.google.android.gms.internal.measurement.C1438u(this.f17983a.trim());
            default:
                throw new java.lang.IllegalArgumentException("Command not supported");
        }
    }

    public final int hashCode() {
        return this.f17983a.hashCode();
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
        return new com.google.android.gms.internal.measurement.C1430t(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return new com.google.android.gms.internal.measurement.C1422s(this);
    }

    public final java.lang.String toString() {
        return "\"" + this.f17983a + "\"";
    }
}
