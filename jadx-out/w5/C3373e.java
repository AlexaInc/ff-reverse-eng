package w5;

/* renamed from: w5.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C3373e {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f31904a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final int f31905b;

    /* renamed from: c, reason: collision with root package name */
    private final int f31906c;

    public C3373e(int i9, int i10) {
        this.f31905b = i9;
        this.f31906c = i10;
    }

    private java.lang.String b(java.lang.String str) {
        if (str != null) {
            return c(str, this.f31906c);
        }
        throw new java.lang.IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static java.lang.String c(java.lang.String str, int i9) {
        if (str == null) {
            return str;
        }
        java.lang.String trim = str.trim();
        return trim.length() > i9 ? trim.substring(0, i9) : trim;
    }

    public synchronized java.util.Map a() {
        return j$.util.DesugarCollections.unmodifiableMap(new java.util.HashMap(this.f31904a));
    }

    public synchronized boolean d(java.lang.String str, java.lang.String str2) {
        java.lang.String b9 = b(str);
        if (this.f31904a.size() >= this.f31905b && !this.f31904a.containsKey(b9)) {
            s5.f.f().k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f31905b);
            return false;
        }
        java.lang.String c9 = c(str2, this.f31906c);
        if (com.google.firebase.crashlytics.internal.common.AbstractC1843h.z((java.lang.String) this.f31904a.get(b9), c9)) {
            return false;
        }
        java.util.Map map = this.f31904a;
        if (str2 == null) {
            c9 = "";
        }
        map.put(b9, c9);
        return true;
    }

    public synchronized void e(java.util.Map map) {
        try {
            int i9 = 0;
            for (java.util.Map.Entry entry : map.entrySet()) {
                java.lang.String b9 = b((java.lang.String) entry.getKey());
                if (this.f31904a.size() >= this.f31905b && !this.f31904a.containsKey(b9)) {
                    i9++;
                }
                java.lang.String str = (java.lang.String) entry.getValue();
                this.f31904a.put(b9, str == null ? "" : c(str, this.f31906c));
            }
            if (i9 > 0) {
                s5.f.f().k("Ignored " + i9 + " entries when adding custom keys. Maximum allowable: " + this.f31905b);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }
}
