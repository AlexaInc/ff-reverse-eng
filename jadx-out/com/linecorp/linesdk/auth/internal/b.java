package com.linecorp.linesdk.auth.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final int f22677a;

    /* renamed from: b, reason: collision with root package name */
    private final int f22678b;

    /* renamed from: c, reason: collision with root package name */
    private final int f22679c;

    public b(int i9, int i10, int i11) {
        this.f22677a = i9;
        this.f22678b = i10;
        this.f22679c = i11;
    }

    public static com.linecorp.linesdk.auth.internal.b a(android.content.Context context) {
        try {
            java.lang.String str = context.getPackageManager().getPackageInfo("jp.naver.line.android", 128).versionName;
            if (android.text.TextUtils.isEmpty(str)) {
                return null;
            }
            java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(str, ".");
            return new com.linecorp.linesdk.auth.internal.b(java.lang.Integer.parseInt(stringTokenizer.nextToken()), java.lang.Integer.parseInt(stringTokenizer.nextToken()), java.lang.Integer.parseInt(stringTokenizer.nextToken()));
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.NullPointerException | java.lang.NumberFormatException unused) {
            return null;
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.linecorp.linesdk.auth.internal.b bVar = (com.linecorp.linesdk.auth.internal.b) obj;
        return this.f22677a == bVar.f22677a && this.f22678b == bVar.f22678b && this.f22679c == bVar.f22679c;
    }

    public int hashCode() {
        return (((this.f22677a * 31) + this.f22678b) * 31) + this.f22679c;
    }
}
