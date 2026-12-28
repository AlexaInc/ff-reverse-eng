package androidx.profileinstaller;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class n {

    /* renamed from: a, reason: collision with root package name */
    static final byte[] f10650a = {112, 114, 111, 0};

    /* renamed from: b, reason: collision with root package name */
    static final byte[] f10651b = {112, 114, 109, 0};

    private static void A(java.io.InputStream inputStream) {
        androidx.profileinstaller.f.h(inputStream);
        int j9 = androidx.profileinstaller.f.j(inputStream);
        if (j9 == 6 || j9 == 7) {
            return;
        }
        while (j9 > 0) {
            androidx.profileinstaller.f.j(inputStream);
            for (int j10 = androidx.profileinstaller.f.j(inputStream); j10 > 0; j10--) {
                androidx.profileinstaller.f.h(inputStream);
            }
            j9--;
        }
    }

    static boolean B(java.io.OutputStream outputStream, byte[] bArr, androidx.profileinstaller.e[] eVarArr) {
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10662a)) {
            N(outputStream, eVarArr);
            return true;
        }
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10663b)) {
            M(outputStream, eVarArr);
            return true;
        }
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10665d)) {
            K(outputStream, eVarArr);
            return true;
        }
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10664c)) {
            L(outputStream, eVarArr);
            return true;
        }
        if (!java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10666e)) {
            return false;
        }
        J(outputStream, eVarArr);
        return true;
    }

    private static void C(java.io.OutputStream outputStream, androidx.profileinstaller.e eVar) {
        int[] iArr = eVar.f10631h;
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int i11 = iArr[i9];
            androidx.profileinstaller.f.p(outputStream, i11 - i10);
            i9++;
            i10 = i11;
        }
    }

    private static androidx.profileinstaller.q D(androidx.profileinstaller.e[] eVarArr) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            androidx.profileinstaller.f.p(byteArrayOutputStream, eVarArr.length);
            int i9 = 2;
            for (androidx.profileinstaller.e eVar : eVarArr) {
                androidx.profileinstaller.f.q(byteArrayOutputStream, eVar.f10626c);
                androidx.profileinstaller.f.q(byteArrayOutputStream, eVar.f10627d);
                androidx.profileinstaller.f.q(byteArrayOutputStream, eVar.f10630g);
                java.lang.String j9 = j(eVar.f10624a, eVar.f10625b, androidx.profileinstaller.p.f10662a);
                int k9 = androidx.profileinstaller.f.k(j9);
                androidx.profileinstaller.f.p(byteArrayOutputStream, k9);
                i9 = i9 + 14 + k9;
                androidx.profileinstaller.f.n(byteArrayOutputStream, j9);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i9 == byteArray.length) {
                androidx.profileinstaller.q qVar = new androidx.profileinstaller.q(androidx.profileinstaller.g.DEX_FILES, i9, byteArray, false);
                byteArrayOutputStream.close();
                return qVar;
            }
            throw androidx.profileinstaller.f.c("Expected size " + i9 + ", does not match actual size " + byteArray.length);
        } catch (java.lang.Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static void E(java.io.OutputStream outputStream, byte[] bArr) {
        outputStream.write(f10650a);
        outputStream.write(bArr);
    }

    private static void F(java.io.OutputStream outputStream, androidx.profileinstaller.e eVar) {
        I(outputStream, eVar);
        C(outputStream, eVar);
        H(outputStream, eVar);
    }

    private static void G(java.io.OutputStream outputStream, androidx.profileinstaller.e eVar, java.lang.String str) {
        androidx.profileinstaller.f.p(outputStream, androidx.profileinstaller.f.k(str));
        androidx.profileinstaller.f.p(outputStream, eVar.f10628e);
        androidx.profileinstaller.f.q(outputStream, eVar.f10629f);
        androidx.profileinstaller.f.q(outputStream, eVar.f10626c);
        androidx.profileinstaller.f.q(outputStream, eVar.f10630g);
        androidx.profileinstaller.f.n(outputStream, str);
    }

    private static void H(java.io.OutputStream outputStream, androidx.profileinstaller.e eVar) {
        byte[] bArr = new byte[k(eVar.f10630g)];
        for (java.util.Map.Entry entry : eVar.f10632i.entrySet()) {
            int intValue = ((java.lang.Integer) entry.getKey()).intValue();
            int intValue2 = ((java.lang.Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                z(bArr, 2, intValue, eVar);
            }
            if ((intValue2 & 4) != 0) {
                z(bArr, 4, intValue, eVar);
            }
        }
        outputStream.write(bArr);
    }

    private static void I(java.io.OutputStream outputStream, androidx.profileinstaller.e eVar) {
        int i9 = 0;
        for (java.util.Map.Entry entry : eVar.f10632i.entrySet()) {
            int intValue = ((java.lang.Integer) entry.getKey()).intValue();
            if ((((java.lang.Integer) entry.getValue()).intValue() & 1) != 0) {
                androidx.profileinstaller.f.p(outputStream, intValue - i9);
                androidx.profileinstaller.f.p(outputStream, 0);
                i9 = intValue;
            }
        }
    }

    private static void J(java.io.OutputStream outputStream, androidx.profileinstaller.e[] eVarArr) {
        androidx.profileinstaller.f.p(outputStream, eVarArr.length);
        for (androidx.profileinstaller.e eVar : eVarArr) {
            java.lang.String j9 = j(eVar.f10624a, eVar.f10625b, androidx.profileinstaller.p.f10666e);
            androidx.profileinstaller.f.p(outputStream, androidx.profileinstaller.f.k(j9));
            androidx.profileinstaller.f.p(outputStream, eVar.f10632i.size());
            androidx.profileinstaller.f.p(outputStream, eVar.f10631h.length);
            androidx.profileinstaller.f.q(outputStream, eVar.f10626c);
            androidx.profileinstaller.f.n(outputStream, j9);
            java.util.Iterator it = eVar.f10632i.keySet().iterator();
            while (it.hasNext()) {
                androidx.profileinstaller.f.p(outputStream, ((java.lang.Integer) it.next()).intValue());
            }
            for (int i9 : eVar.f10631h) {
                androidx.profileinstaller.f.p(outputStream, i9);
            }
        }
    }

    private static void K(java.io.OutputStream outputStream, androidx.profileinstaller.e[] eVarArr) {
        androidx.profileinstaller.f.r(outputStream, eVarArr.length);
        for (androidx.profileinstaller.e eVar : eVarArr) {
            int size = eVar.f10632i.size() * 4;
            java.lang.String j9 = j(eVar.f10624a, eVar.f10625b, androidx.profileinstaller.p.f10665d);
            androidx.profileinstaller.f.p(outputStream, androidx.profileinstaller.f.k(j9));
            androidx.profileinstaller.f.p(outputStream, eVar.f10631h.length);
            androidx.profileinstaller.f.q(outputStream, size);
            androidx.profileinstaller.f.q(outputStream, eVar.f10626c);
            androidx.profileinstaller.f.n(outputStream, j9);
            java.util.Iterator it = eVar.f10632i.keySet().iterator();
            while (it.hasNext()) {
                androidx.profileinstaller.f.p(outputStream, ((java.lang.Integer) it.next()).intValue());
                androidx.profileinstaller.f.p(outputStream, 0);
            }
            for (int i9 : eVar.f10631h) {
                androidx.profileinstaller.f.p(outputStream, i9);
            }
        }
    }

    private static void L(java.io.OutputStream outputStream, androidx.profileinstaller.e[] eVarArr) {
        byte[] b9 = b(eVarArr, androidx.profileinstaller.p.f10664c);
        androidx.profileinstaller.f.r(outputStream, eVarArr.length);
        androidx.profileinstaller.f.m(outputStream, b9);
    }

    private static void M(java.io.OutputStream outputStream, androidx.profileinstaller.e[] eVarArr) {
        byte[] b9 = b(eVarArr, androidx.profileinstaller.p.f10663b);
        androidx.profileinstaller.f.r(outputStream, eVarArr.length);
        androidx.profileinstaller.f.m(outputStream, b9);
    }

    private static void N(java.io.OutputStream outputStream, androidx.profileinstaller.e[] eVarArr) {
        O(outputStream, eVarArr);
    }

    private static void O(java.io.OutputStream outputStream, androidx.profileinstaller.e[] eVarArr) {
        int length;
        java.util.ArrayList arrayList = new java.util.ArrayList(3);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(3);
        arrayList.add(D(eVarArr));
        arrayList.add(c(eVarArr));
        arrayList.add(d(eVarArr));
        long length2 = androidx.profileinstaller.p.f10662a.length + f10650a.length + 4 + (arrayList.size() * 16);
        androidx.profileinstaller.f.q(outputStream, arrayList.size());
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            androidx.profileinstaller.q qVar = (androidx.profileinstaller.q) arrayList.get(i9);
            androidx.profileinstaller.f.q(outputStream, qVar.f10669a.b());
            androidx.profileinstaller.f.q(outputStream, length2);
            if (qVar.f10672d) {
                byte[] bArr = qVar.f10671c;
                long length3 = bArr.length;
                byte[] b9 = androidx.profileinstaller.f.b(bArr);
                arrayList2.add(b9);
                androidx.profileinstaller.f.q(outputStream, b9.length);
                androidx.profileinstaller.f.q(outputStream, length3);
                length = b9.length;
            } else {
                arrayList2.add(qVar.f10671c);
                androidx.profileinstaller.f.q(outputStream, qVar.f10671c.length);
                androidx.profileinstaller.f.q(outputStream, 0L);
                length = qVar.f10671c.length;
            }
            length2 += length;
        }
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            outputStream.write((byte[]) arrayList2.get(i10));
        }
    }

    private static int a(androidx.profileinstaller.e eVar) {
        java.util.Iterator it = eVar.f10632i.entrySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            i9 |= ((java.lang.Integer) ((java.util.Map.Entry) it.next()).getValue()).intValue();
        }
        return i9;
    }

    private static byte[] b(androidx.profileinstaller.e[] eVarArr, byte[] bArr) {
        int i9 = 0;
        int i10 = 0;
        for (androidx.profileinstaller.e eVar : eVarArr) {
            i10 += androidx.profileinstaller.f.k(j(eVar.f10624a, eVar.f10625b, bArr)) + 16 + (eVar.f10628e * 2) + eVar.f10629f + k(eVar.f10630g);
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(i10);
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10664c)) {
            int length = eVarArr.length;
            while (i9 < length) {
                androidx.profileinstaller.e eVar2 = eVarArr[i9];
                G(byteArrayOutputStream, eVar2, j(eVar2.f10624a, eVar2.f10625b, bArr));
                F(byteArrayOutputStream, eVar2);
                i9++;
            }
        } else {
            for (androidx.profileinstaller.e eVar3 : eVarArr) {
                G(byteArrayOutputStream, eVar3, j(eVar3.f10624a, eVar3.f10625b, bArr));
            }
            int length2 = eVarArr.length;
            while (i9 < length2) {
                F(byteArrayOutputStream, eVarArr[i9]);
                i9++;
            }
        }
        if (byteArrayOutputStream.size() == i10) {
            return byteArrayOutputStream.toByteArray();
        }
        throw androidx.profileinstaller.f.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i10);
    }

    private static androidx.profileinstaller.q c(androidx.profileinstaller.e[] eVarArr) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i9 = 0;
        for (int i10 = 0; i10 < eVarArr.length; i10++) {
            try {
                androidx.profileinstaller.e eVar = eVarArr[i10];
                androidx.profileinstaller.f.p(byteArrayOutputStream, i10);
                androidx.profileinstaller.f.p(byteArrayOutputStream, eVar.f10628e);
                i9 = i9 + 4 + (eVar.f10628e * 2);
                C(byteArrayOutputStream, eVar);
            } catch (java.lang.Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i9 == byteArray.length) {
            androidx.profileinstaller.q qVar = new androidx.profileinstaller.q(androidx.profileinstaller.g.CLASSES, i9, byteArray, true);
            byteArrayOutputStream.close();
            return qVar;
        }
        throw androidx.profileinstaller.f.c("Expected size " + i9 + ", does not match actual size " + byteArray.length);
    }

    private static androidx.profileinstaller.q d(androidx.profileinstaller.e[] eVarArr) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i9 = 0;
        for (int i10 = 0; i10 < eVarArr.length; i10++) {
            try {
                androidx.profileinstaller.e eVar = eVarArr[i10];
                int a9 = a(eVar);
                byte[] e9 = e(eVar);
                byte[] f9 = f(eVar);
                androidx.profileinstaller.f.p(byteArrayOutputStream, i10);
                int length = e9.length + 2 + f9.length;
                androidx.profileinstaller.f.q(byteArrayOutputStream, length);
                androidx.profileinstaller.f.p(byteArrayOutputStream, a9);
                byteArrayOutputStream.write(e9);
                byteArrayOutputStream.write(f9);
                i9 = i9 + 6 + length;
            } catch (java.lang.Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i9 == byteArray.length) {
            androidx.profileinstaller.q qVar = new androidx.profileinstaller.q(androidx.profileinstaller.g.METHODS, i9, byteArray, true);
            byteArrayOutputStream.close();
            return qVar;
        }
        throw androidx.profileinstaller.f.c("Expected size " + i9 + ", does not match actual size " + byteArray.length);
    }

    private static byte[] e(androidx.profileinstaller.e eVar) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            H(byteArrayOutputStream, eVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (java.lang.Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] f(androidx.profileinstaller.e eVar) {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        try {
            I(byteArrayOutputStream, eVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (java.lang.Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static java.lang.String g(java.lang.String str, java.lang.String str2) {
        return "!".equals(str2) ? str.replace(":", "!") : ":".equals(str2) ? str.replace("!", ":") : str;
    }

    private static java.lang.String h(java.lang.String str) {
        int indexOf = str.indexOf("!");
        if (indexOf < 0) {
            indexOf = str.indexOf(":");
        }
        return indexOf > 0 ? str.substring(indexOf + 1) : str;
    }

    private static androidx.profileinstaller.e i(androidx.profileinstaller.e[] eVarArr, java.lang.String str) {
        if (eVarArr.length <= 0) {
            return null;
        }
        java.lang.String h9 = h(str);
        for (int i9 = 0; i9 < eVarArr.length; i9++) {
            if (eVarArr[i9].f10625b.equals(h9)) {
                return eVarArr[i9];
            }
        }
        return null;
    }

    private static java.lang.String j(java.lang.String str, java.lang.String str2, byte[] bArr) {
        java.lang.String a9 = androidx.profileinstaller.p.a(bArr);
        if (str.length() <= 0) {
            return g(str2, a9);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, a9);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + androidx.profileinstaller.p.a(bArr) + str2;
    }

    private static int k(int i9) {
        return y(i9 * 2) / 8;
    }

    private static int l(int i9, int i10, int i11) {
        if (i9 == 1) {
            throw androidx.profileinstaller.f.c("HOT methods are not stored in the bitmap");
        }
        if (i9 == 2) {
            return i10;
        }
        if (i9 == 4) {
            return i10 + i11;
        }
        throw androidx.profileinstaller.f.c("Unexpected flag: " + i9);
    }

    private static int[] m(java.io.InputStream inputStream, int i9) {
        int[] iArr = new int[i9];
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            i10 += androidx.profileinstaller.f.h(inputStream);
            iArr[i11] = i10;
        }
        return iArr;
    }

    private static int n(java.util.BitSet bitSet, int i9, int i10) {
        int i11 = bitSet.get(l(2, i9, i10)) ? 2 : 0;
        return bitSet.get(l(4, i9, i10)) ? i11 | 4 : i11;
    }

    static byte[] o(java.io.InputStream inputStream, byte[] bArr) {
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.f.d(inputStream, bArr.length))) {
            return androidx.profileinstaller.f.d(inputStream, androidx.profileinstaller.p.f10663b.length);
        }
        throw androidx.profileinstaller.f.c("Invalid magic");
    }

    private static void p(java.io.InputStream inputStream, androidx.profileinstaller.e eVar) {
        int available = inputStream.available() - eVar.f10629f;
        int i9 = 0;
        while (inputStream.available() > available) {
            i9 += androidx.profileinstaller.f.h(inputStream);
            eVar.f10632i.put(java.lang.Integer.valueOf(i9), 1);
            for (int h9 = androidx.profileinstaller.f.h(inputStream); h9 > 0; h9--) {
                A(inputStream);
            }
        }
        if (inputStream.available() != available) {
            throw androidx.profileinstaller.f.c("Read too much data during profile line parse");
        }
    }

    static androidx.profileinstaller.e[] q(java.io.InputStream inputStream, byte[] bArr, byte[] bArr2, androidx.profileinstaller.e[] eVarArr) {
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10667f)) {
            if (java.util.Arrays.equals(androidx.profileinstaller.p.f10662a, bArr2)) {
                throw androidx.profileinstaller.f.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return r(inputStream, bArr, eVarArr);
        }
        if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10668g)) {
            return t(inputStream, bArr2, eVarArr);
        }
        throw androidx.profileinstaller.f.c("Unsupported meta version");
    }

    static androidx.profileinstaller.e[] r(java.io.InputStream inputStream, byte[] bArr, androidx.profileinstaller.e[] eVarArr) {
        if (!java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10667f)) {
            throw androidx.profileinstaller.f.c("Unsupported meta version");
        }
        int j9 = androidx.profileinstaller.f.j(inputStream);
        byte[] e9 = androidx.profileinstaller.f.e(inputStream, (int) androidx.profileinstaller.f.i(inputStream), (int) androidx.profileinstaller.f.i(inputStream));
        if (inputStream.read() > 0) {
            throw androidx.profileinstaller.f.c("Content found after the end of file");
        }
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(e9);
        try {
            androidx.profileinstaller.e[] s9 = s(byteArrayInputStream, j9, eVarArr);
            byteArrayInputStream.close();
            return s9;
        } catch (java.lang.Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static androidx.profileinstaller.e[] s(java.io.InputStream inputStream, int i9, androidx.profileinstaller.e[] eVarArr) {
        if (inputStream.available() == 0) {
            return new androidx.profileinstaller.e[0];
        }
        if (i9 != eVarArr.length) {
            throw androidx.profileinstaller.f.c("Mismatched number of dex files found in metadata");
        }
        java.lang.String[] strArr = new java.lang.String[i9];
        int[] iArr = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int h9 = androidx.profileinstaller.f.h(inputStream);
            iArr[i10] = androidx.profileinstaller.f.h(inputStream);
            strArr[i10] = androidx.profileinstaller.f.f(inputStream, h9);
        }
        for (int i11 = 0; i11 < i9; i11++) {
            androidx.profileinstaller.e eVar = eVarArr[i11];
            if (!eVar.f10625b.equals(strArr[i11])) {
                throw androidx.profileinstaller.f.c("Order of dexfiles in metadata did not match baseline");
            }
            int i12 = iArr[i11];
            eVar.f10628e = i12;
            eVar.f10631h = m(inputStream, i12);
        }
        return eVarArr;
    }

    static androidx.profileinstaller.e[] t(java.io.InputStream inputStream, byte[] bArr, androidx.profileinstaller.e[] eVarArr) {
        int h9 = androidx.profileinstaller.f.h(inputStream);
        byte[] e9 = androidx.profileinstaller.f.e(inputStream, (int) androidx.profileinstaller.f.i(inputStream), (int) androidx.profileinstaller.f.i(inputStream));
        if (inputStream.read() > 0) {
            throw androidx.profileinstaller.f.c("Content found after the end of file");
        }
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(e9);
        try {
            androidx.profileinstaller.e[] u9 = u(byteArrayInputStream, bArr, h9, eVarArr);
            byteArrayInputStream.close();
            return u9;
        } catch (java.lang.Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static androidx.profileinstaller.e[] u(java.io.InputStream inputStream, byte[] bArr, int i9, androidx.profileinstaller.e[] eVarArr) {
        if (inputStream.available() == 0) {
            return new androidx.profileinstaller.e[0];
        }
        if (i9 != eVarArr.length) {
            throw androidx.profileinstaller.f.c("Mismatched number of dex files found in metadata");
        }
        for (int i10 = 0; i10 < i9; i10++) {
            androidx.profileinstaller.f.h(inputStream);
            java.lang.String f9 = androidx.profileinstaller.f.f(inputStream, androidx.profileinstaller.f.h(inputStream));
            long i11 = androidx.profileinstaller.f.i(inputStream);
            int h9 = androidx.profileinstaller.f.h(inputStream);
            androidx.profileinstaller.e i12 = i(eVarArr, f9);
            if (i12 == null) {
                throw androidx.profileinstaller.f.c("Missing profile key: " + f9);
            }
            i12.f10627d = i11;
            int[] m9 = m(inputStream, h9);
            if (java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10666e)) {
                i12.f10628e = h9;
                i12.f10631h = m9;
            }
        }
        return eVarArr;
    }

    private static void v(java.io.InputStream inputStream, androidx.profileinstaller.e eVar) {
        java.util.BitSet valueOf = java.util.BitSet.valueOf(androidx.profileinstaller.f.d(inputStream, androidx.profileinstaller.f.a(eVar.f10630g * 2)));
        int i9 = 0;
        while (true) {
            int i10 = eVar.f10630g;
            if (i9 >= i10) {
                return;
            }
            int n9 = n(valueOf, i9, i10);
            if (n9 != 0) {
                java.lang.Integer num = (java.lang.Integer) eVar.f10632i.get(java.lang.Integer.valueOf(i9));
                if (num == null) {
                    num = 0;
                }
                eVar.f10632i.put(java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(n9 | num.intValue()));
            }
            i9++;
        }
    }

    static androidx.profileinstaller.e[] w(java.io.InputStream inputStream, byte[] bArr, java.lang.String str) {
        if (!java.util.Arrays.equals(bArr, androidx.profileinstaller.p.f10663b)) {
            throw androidx.profileinstaller.f.c("Unsupported version");
        }
        int j9 = androidx.profileinstaller.f.j(inputStream);
        byte[] e9 = androidx.profileinstaller.f.e(inputStream, (int) androidx.profileinstaller.f.i(inputStream), (int) androidx.profileinstaller.f.i(inputStream));
        if (inputStream.read() > 0) {
            throw androidx.profileinstaller.f.c("Content found after the end of file");
        }
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(e9);
        try {
            androidx.profileinstaller.e[] x9 = x(byteArrayInputStream, str, j9);
            byteArrayInputStream.close();
            return x9;
        } catch (java.lang.Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static androidx.profileinstaller.e[] x(java.io.InputStream inputStream, java.lang.String str, int i9) {
        if (inputStream.available() == 0) {
            return new androidx.profileinstaller.e[0];
        }
        androidx.profileinstaller.e[] eVarArr = new androidx.profileinstaller.e[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int h9 = androidx.profileinstaller.f.h(inputStream);
            int h10 = androidx.profileinstaller.f.h(inputStream);
            long i11 = androidx.profileinstaller.f.i(inputStream);
            eVarArr[i10] = new androidx.profileinstaller.e(str, androidx.profileinstaller.f.f(inputStream, h9), androidx.profileinstaller.f.i(inputStream), 0L, h10, (int) i11, (int) androidx.profileinstaller.f.i(inputStream), new int[h10], new java.util.TreeMap());
        }
        for (int i12 = 0; i12 < i9; i12++) {
            androidx.profileinstaller.e eVar = eVarArr[i12];
            p(inputStream, eVar);
            eVar.f10631h = m(inputStream, eVar.f10628e);
            v(inputStream, eVar);
        }
        return eVarArr;
    }

    private static int y(int i9) {
        return (i9 + 7) & (-8);
    }

    private static void z(byte[] bArr, int i9, int i10, androidx.profileinstaller.e eVar) {
        int l9 = l(i9, i10, eVar.f10630g);
        int i11 = l9 / 8;
        bArr[i11] = (byte) ((1 << (l9 % 8)) | bArr[i11]);
    }
}
