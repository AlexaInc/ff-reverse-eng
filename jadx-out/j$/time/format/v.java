package j$.time.format;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.format.DateTimeFormatter f25145a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f25146b = true;

    /* renamed from: c, reason: collision with root package name */
    public boolean f25147c = true;

    /* renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f25148d;

    /* renamed from: e, reason: collision with root package name */
    public java.util.ArrayList f25149e;

    public v(j$.time.format.DateTimeFormatter dateTimeFormatter) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f25148d = arrayList;
        this.f25149e = null;
        this.f25145a = dateTimeFormatter;
        arrayList.add(new j$.time.format.D());
    }

    public final boolean a(char c9, char c10) {
        if (this.f25146b) {
            return c9 == c10;
        }
        return b(c9, c10);
    }

    public final boolean g(java.lang.CharSequence charSequence, int i9, java.lang.CharSequence charSequence2, int i10, int i11) {
        if (i9 + i11 <= charSequence.length() && i10 + i11 <= charSequence2.length()) {
            if (this.f25146b) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (charSequence.charAt(i9 + i12) == charSequence2.charAt(i10 + i12)) {
                    }
                }
                return true;
            }
            for (int i13 = 0; i13 < i11; i13++) {
                char charAt = charSequence.charAt(i9 + i13);
                char charAt2 = charSequence2.charAt(i10 + i13);
                if (charAt == charAt2 || java.lang.Character.toUpperCase(charAt) == java.lang.Character.toUpperCase(charAt2) || java.lang.Character.toLowerCase(charAt) == java.lang.Character.toLowerCase(charAt2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(char c9, char c10) {
        return c9 == c10 || java.lang.Character.toUpperCase(c9) == java.lang.Character.toUpperCase(c10) || java.lang.Character.toLowerCase(c9) == java.lang.Character.toLowerCase(c10);
    }

    public final j$.time.format.D c() {
        return (j$.time.format.D) this.f25148d.get(r0.size() - 1);
    }

    public final java.lang.Long d(j$.time.temporal.a aVar) {
        return (java.lang.Long) c().f25060a.get(aVar);
    }

    public final int f(j$.time.temporal.q qVar, long j9, int i9, int i10) {
        j$.util.Objects.requireNonNull(qVar, "field");
        java.lang.Long l9 = (java.lang.Long) c().f25060a.put(qVar, java.lang.Long.valueOf(j9));
        return (l9 == null || l9.longValue() == j9) ? i10 : ~i9;
    }

    public final void e(j$.time.x xVar) {
        j$.util.Objects.requireNonNull(xVar, "zone");
        c().f25061b = xVar;
    }

    public final java.lang.String toString() {
        return c().toString();
    }
}
