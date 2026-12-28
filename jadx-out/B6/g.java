package B6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f182a;

    public g() {
        this("https://api.twitter.com");
    }

    public static java.lang.String b(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str);
        sb.append('/');
        sb.append(str2);
        sb.append(' ');
        java.lang.String str3 = android.os.Build.MODEL;
        sb.append(str3);
        sb.append('/');
        sb.append(android.os.Build.VERSION.RELEASE);
        sb.append(" (");
        sb.append(android.os.Build.MANUFACTURER);
        sb.append(';');
        sb.append(str3);
        sb.append(';');
        sb.append(android.os.Build.BRAND);
        sb.append(';');
        sb.append(android.os.Build.PRODUCT);
        sb.append(')');
        return d(sb.toString());
    }

    static java.lang.String d(java.lang.String str) {
        return e(java.text.Normalizer.normalize(str, java.text.Normalizer.Form.NFD));
    }

    static java.lang.String e(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        for (int i9 = 0; i9 < str.length(); i9++) {
            char charAt = str.charAt(i9);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public android.net.Uri.Builder a(java.lang.String... strArr) {
        android.net.Uri.Builder buildUpon = android.net.Uri.parse(c()).buildUpon();
        if (strArr != null) {
            for (java.lang.String str : strArr) {
                buildUpon.appendPath(str);
            }
        }
        return buildUpon;
    }

    public java.lang.String c() {
        return this.f182a;
    }

    public g(java.lang.String str) {
        this.f182a = str;
    }
}
