package r4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b0 {
    public static java.lang.String a(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2) {
        z3.AbstractC3519k.l(strArr);
        z3.AbstractC3519k.l(strArr2);
        int min = java.lang.Math.min(strArr.length, strArr2.length);
        for (int i9 = 0; i9 < min; i9++) {
            java.lang.String str2 = strArr[i9];
            if ((str == null && str2 == null) || (str != null && str.equals(str2))) {
                return strArr2[i9];
            }
        }
        return null;
    }

    public static java.lang.String b(android.content.Context context, java.lang.String str, java.lang.String str2) {
        z3.AbstractC3519k.l(context);
        android.content.res.Resources resources = context.getResources();
        if (android.text.TextUtils.isEmpty(str2)) {
            str2 = r4.AbstractC3194v.a(context);
        }
        return r4.AbstractC3194v.b("google_app_id", resources, str2);
    }
}
