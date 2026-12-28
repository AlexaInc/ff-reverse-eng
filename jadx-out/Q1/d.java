package Q1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {
    public static java.util.List a(android.content.Context context, java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            android.content.pm.Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
                for (android.content.pm.Signature signature : signatureArr) {
                    arrayList.add(Q1.b.b(signature.toByteArray()));
                }
                return arrayList;
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static java.lang.String b(java.util.List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append((java.lang.String) list.get(i9));
        }
        return sb.toString();
    }

    public static boolean c(android.content.Context context, java.lang.String str, java.lang.String str2) {
        java.util.List a9;
        if (!android.text.TextUtils.isEmpty(str) && !android.text.TextUtils.isEmpty(str2) && context != null && (a9 = a(context, str)) != null && a9.size() > 0) {
            java.util.Iterator it = a9.iterator();
            while (it.hasNext()) {
                if (str2.equalsIgnoreCase((java.lang.String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
