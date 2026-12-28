package com.garena.pay.android.helper;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Random f15093a = new java.util.Random();

    class a implements c1.g {
        a() {
        }

        @Override // c1.g
        public java.lang.Object a(c1.i iVar) {
            throw new java.util.concurrent.TimeoutException();
        }
    }

    public static java.util.Map a(android.os.Bundle bundle) {
        if (bundle == null) {
            bundle = new android.os.Bundle();
        }
        java.util.HashMap hashMap = new java.util.HashMap();
        for (java.lang.String str : bundle.keySet()) {
            java.lang.Object obj = bundle.get(str);
            if (obj == null) {
                hashMap.put(str, "");
            } else {
                hashMap.put(str, obj.toString());
            }
        }
        return hashMap;
    }

    public static java.lang.String b(android.content.Context context) {
        android.content.pm.Signature[] signatureArr;
        try {
            android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0) {
                try {
                    byte[] digest = java.security.MessageDigest.getInstance("SHA1").digest(signatureArr[0].toByteArray());
                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                    for (byte b9 : digest) {
                        java.lang.String hexString = java.lang.Integer.toHexString(b9 & 255);
                        if (sb.length() > 0) {
                            sb.append(":");
                        }
                        if (hexString.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(hexString);
                    }
                    return sb.toString().toUpperCase();
                } catch (java.security.NoSuchAlgorithmException e9) {
                    e9.printStackTrace();
                }
            }
            return null;
        } catch (android.content.pm.PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static java.lang.String c(android.content.Context context, int i9) {
        return context.getResources().getString(i9);
    }

    public static boolean d(android.content.Context context) {
        if (context instanceof android.app.Activity) {
            return !((android.app.Activity) context).isFinishing();
        }
        if (context instanceof android.content.ContextWrapper) {
            if (((android.content.ContextWrapper) context).getBaseContext() instanceof android.app.Activity) {
                return !((android.app.Activity) r2).isFinishing();
            }
        }
        return true;
    }

    public static boolean e(java.lang.String str) {
        return str == null || str.length() == 0;
    }

    public static c1.i f(long j9, java.util.concurrent.TimeUnit timeUnit, c1.f fVar) {
        return c1.i.q(timeUnit.toMillis(j9), fVar.c()).k(new com.garena.pay.android.helper.d.a());
    }

    public static java.util.Map g(java.lang.String str) {
        java.util.HashMap hashMap = new java.util.HashMap();
        android.net.UrlQuerySanitizer urlQuerySanitizer = new android.net.UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseUrl(str);
        for (android.net.UrlQuerySanitizer.ParameterValuePair parameterValuePair : urlQuerySanitizer.getParameterList()) {
            hashMap.put(parameterValuePair.mParameter, parameterValuePair.mValue);
        }
        return hashMap;
    }
}
