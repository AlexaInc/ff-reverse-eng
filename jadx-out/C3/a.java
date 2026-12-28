package C3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f402a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f403b;

    /* renamed from: c, reason: collision with root package name */
    private final z3.C3513e f404c;

    /* renamed from: d, reason: collision with root package name */
    private final int f405d;

    public a(java.lang.String str, java.lang.String... strArr) {
        java.lang.String sb;
        if (strArr.length == 0) {
            sb = "";
        } else {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            sb2.append('[');
            for (java.lang.String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.f403b = sb;
        this.f402a = str;
        this.f404c = new z3.C3513e(str);
        int i9 = 2;
        while (i9 <= 7 && !android.util.Log.isLoggable(this.f402a, i9)) {
            i9++;
        }
        this.f405d = i9;
    }

    public void a(java.lang.String str, java.lang.Object... objArr) {
        if (d(3)) {
            android.util.Log.d(this.f402a, c(str, objArr));
        }
    }

    public void b(java.lang.String str, java.lang.Object... objArr) {
        android.util.Log.e(this.f402a, c(str, objArr));
    }

    protected java.lang.String c(java.lang.String str, java.lang.Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = java.lang.String.format(java.util.Locale.US, str, objArr);
        }
        return this.f403b.concat(str);
    }

    public boolean d(int i9) {
        return this.f405d <= i9;
    }
}
