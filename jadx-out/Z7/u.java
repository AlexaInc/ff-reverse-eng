package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class u implements java.lang.Iterable, H7.a {

    /* renamed from: b, reason: collision with root package name */
    public static final Z7.u.b f6363b = new Z7.u.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String[] f6364a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f6365a = new java.util.ArrayList(20);

        public final Z7.u.a a(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            Z7.u.b bVar = Z7.u.f6363b;
            bVar.d(name);
            bVar.e(value, name);
            d(name, value);
            return this;
        }

        public final Z7.u.a b(Z7.u headers) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
            int size = headers.size();
            for (int i9 = 0; i9 < size; i9++) {
                d(headers.c(i9), headers.g(i9));
            }
            return this;
        }

        public final Z7.u.a c(java.lang.String line) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(line, "line");
            int Y8 = kotlin.text.StringsKt.Y(line, ':', 1, false, 4, null);
            if (Y8 != -1) {
                java.lang.String substring = line.substring(0, Y8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                java.lang.String substring2 = line.substring(Y8 + 1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                d(substring, substring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                d("", line);
                return this;
            }
            java.lang.String substring3 = line.substring(1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String).substring(startIndex)");
            d("", substring3);
            return this;
        }

        public final Z7.u.a d(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.f6365a.add(name);
            this.f6365a.add(kotlin.text.StringsKt.M0(value).toString());
            return this;
        }

        public final Z7.u.a e(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            Z7.u.f6363b.d(name);
            d(name, value);
            return this;
        }

        public final Z7.u f() {
            return new Z7.u((java.lang.String[]) this.f6365a.toArray(new java.lang.String[0]), null);
        }

        public final java.lang.String g(java.lang.String name) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            int size = this.f6365a.size() - 2;
            int b9 = z7.AbstractC3528c.b(size, 0, -2);
            if (b9 > size) {
                return null;
            }
            while (!kotlin.text.StringsKt.y(name, (java.lang.String) this.f6365a.get(size), true)) {
                if (size == b9) {
                    return null;
                }
                size -= 2;
            }
            return (java.lang.String) this.f6365a.get(size + 1);
        }

        public final java.util.List h() {
            return this.f6365a;
        }

        public final Z7.u.a i(java.lang.String name) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            int i9 = 0;
            while (i9 < this.f6365a.size()) {
                if (kotlin.text.StringsKt.y(name, (java.lang.String) this.f6365a.get(i9), true)) {
                    this.f6365a.remove(i9);
                    this.f6365a.remove(i9);
                    i9 -= 2;
                }
                i9 += 2;
            }
            return this;
        }

        public final Z7.u.a j(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            Z7.u.b bVar = Z7.u.f6363b;
            bVar.d(name);
            bVar.e(value, name);
            i(name);
            d(name, value);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(java.lang.String str) {
            if (str.length() <= 0) {
                throw new java.lang.IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i9 = 0; i9 < length; i9++) {
                char charAt = str.charAt(i9);
                if ('!' > charAt || charAt >= 127) {
                    throw new java.lang.IllegalArgumentException(a8.d.t("Unexpected char %#04x at %d in header name: %s", java.lang.Integer.valueOf(charAt), java.lang.Integer.valueOf(i9), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(java.lang.String str, java.lang.String str2) {
            int length = str.length();
            for (int i9 = 0; i9 < length; i9++) {
                char charAt = str.charAt(i9);
                if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    sb.append(a8.d.t("Unexpected char %#04x at %d in %s value", java.lang.Integer.valueOf(charAt), java.lang.Integer.valueOf(i9), str2));
                    sb.append(a8.d.H(str2) ? "" : ": " + str);
                    throw new java.lang.IllegalArgumentException(sb.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.lang.String f(java.lang.String[] strArr, java.lang.String str) {
            int length = strArr.length - 2;
            int b9 = z7.AbstractC3528c.b(length, 0, -2);
            if (b9 > length) {
                return null;
            }
            while (!kotlin.text.StringsKt.y(str, strArr[length], true)) {
                if (length == b9) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        public final Z7.u g(java.lang.String... namesAndValues) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
            if (namesAndValues.length % 2 != 0) {
                throw new java.lang.IllegalArgumentException("Expected alternating header names and values");
            }
            java.lang.String[] strArr = (java.lang.String[]) namesAndValues.clone();
            int length = strArr.length;
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                java.lang.String str = strArr[i10];
                if (str == null) {
                    throw new java.lang.IllegalArgumentException("Headers cannot be null");
                }
                strArr[i10] = kotlin.text.StringsKt.M0(str).toString();
            }
            int b9 = z7.AbstractC3528c.b(0, strArr.length - 1, 2);
            if (b9 >= 0) {
                while (true) {
                    java.lang.String str2 = strArr[i9];
                    java.lang.String str3 = strArr[i9 + 1];
                    d(str2);
                    e(str3, str2);
                    if (i9 == b9) {
                        break;
                    }
                    i9 += 2;
                }
            }
            return new Z7.u(strArr, null);
        }

        private b() {
        }
    }

    public /* synthetic */ u(java.lang.String[] strArr, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }

    public static final Z7.u f(java.lang.String... strArr) {
        return f6363b.g(strArr);
    }

    public final java.lang.String b(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return f6363b.f(this.f6364a, name);
    }

    public final java.lang.String c(int i9) {
        return this.f6364a[i9 * 2];
    }

    public final java.util.Set d() {
        java.util.TreeSet treeSet = new java.util.TreeSet(kotlin.text.StringsKt.z(G7.G.f1234a));
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            treeSet.add(c(i9));
        }
        java.util.Set unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(treeSet);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(result)");
        return unmodifiableSet;
    }

    public final Z7.u.a e() {
        Z7.u.a aVar = new Z7.u.a();
        kotlin.collections.CollectionsKt.A(aVar.h(), this.f6364a);
        return aVar;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof Z7.u) && java.util.Arrays.equals(this.f6364a, ((Z7.u) obj).f6364a);
    }

    public final java.lang.String g(int i9) {
        return this.f6364a[(i9 * 2) + 1];
    }

    public final java.util.List h(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        int size = size();
        java.util.ArrayList arrayList = null;
        for (int i9 = 0; i9 < size; i9++) {
            if (kotlin.text.StringsKt.y(name, c(i9), true)) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList(2);
                }
                arrayList.add(g(i9));
            }
        }
        if (arrayList == null) {
            return kotlin.collections.CollectionsKt.k();
        }
        java.util.List unmodifiableList = j$.util.DesugarCollections.unmodifiableList(arrayList);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return unmodifiableList;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(this.f6364a);
    }

    @Override // java.lang.Iterable
    public java.util.Iterator iterator() {
        int size = size();
        kotlin.Pair[] pairArr = new kotlin.Pair[size];
        for (int i9 = 0; i9 < size; i9++) {
            pairArr[i9] = s7.AbstractC3248u.a(c(i9), g(i9));
        }
        return G7.AbstractC0492c.a(pairArr);
    }

    public final int size() {
        return this.f6364a.length / 2;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            java.lang.String c9 = c(i9);
            java.lang.String g9 = g(i9);
            sb.append(c9);
            sb.append(": ");
            if (a8.d.H(c9)) {
                g9 = "██";
            }
            sb.append(g9);
            sb.append("\n");
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    private u(java.lang.String[] strArr) {
        this.f6364a = strArr;
    }
}
