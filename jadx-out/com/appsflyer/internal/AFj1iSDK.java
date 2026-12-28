package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1iSDK {
    @android.annotation.SuppressLint({"NewApi"})
    public static boolean AFAdRevenueData(android.content.Context context) {
        java.lang.Object systemService;
        if (context != null && android.os.Build.VERSION.SDK_INT >= 33) {
            try {
                systemService = context.getApplicationContext().getSystemService((java.lang.Class<java.lang.Object>) androidx.privacysandbox.ads.adservices.measurement.e.a());
                return androidx.privacysandbox.ads.adservices.measurement.g.a(systemService) != null;
            } catch (java.lang.Throwable th) {
                com.appsflyer.AFLogger.INSTANCE.e(com.appsflyer.internal.AFg1cSDK.PRIVACY_SANDBOX, th.getMessage() != null ? th.getMessage() : "", th, false, false);
            }
        }
        return false;
    }

    public static boolean L_(android.content.Context context, android.content.Intent intent) {
        return context.getPackageManager().queryIntentServices(intent, 0).size() > 0;
    }

    public static java.util.Map<java.lang.String, java.lang.String> M_(android.content.pm.PackageInfo packageInfo, java.util.Map<java.lang.String, java.lang.String> map, android.net.Uri uri) {
        java.util.Iterator<java.lang.String> it = uri.getQueryParameterNames().iterator();
        while (true) {
            java.lang.String str = "media_source";
            if (!it.hasNext()) {
                try {
                    if (!map.containsKey("install_time")) {
                        java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.US);
                        long j9 = packageInfo.firstInstallTime;
                        simpleDateFormat.setTimeZone(j$.util.DesugarTimeZone.getTimeZone("UTC"));
                        map.put("install_time", simpleDateFormat.format(new java.util.Date(j9)));
                    }
                } catch (java.lang.Exception e9) {
                    com.appsflyer.AFLogger.afErrorLog("Could not fetch install time. ", e9);
                }
                if (map.containsKey("af_deeplink") && !map.containsKey("af_status")) {
                    map.put("af_status", "Non-organic");
                }
                if (map.containsKey("agency")) {
                    map.remove("media_source");
                }
                java.lang.String path = uri.getPath();
                if (path != null) {
                    map.put("path", path);
                }
                java.lang.String scheme = uri.getScheme();
                if (scheme != null) {
                    map.put("scheme", scheme);
                }
                java.lang.String host = uri.getHost();
                if (host != null) {
                    map.put("host", host);
                }
                return map;
            }
            java.lang.String next = it.next();
            java.lang.String queryParameter = uri.getQueryParameter(next);
            if (!map.containsKey(next)) {
                next.getClass();
                switch (next) {
                    case "af_prt":
                        str = "agency";
                        break;
                    case "c":
                        str = "campaign";
                        break;
                }
                map.put(str, queryParameter);
            }
            str = next;
            map.put(str, queryParameter);
        }
    }

    @android.annotation.SuppressLint({"PackageManagerGetSignatures"})
    public static java.lang.String N_(android.content.pm.PackageManager packageManager, java.lang.String str) throws android.content.pm.PackageManager.NameNotFoundException, java.security.cert.CertificateException, java.security.NoSuchAlgorithmException {
        android.content.pm.Signature[] signatureArr = packageManager.getPackageInfo(str, 64).signatures;
        if (signatureArr == null) {
            return null;
        }
        java.security.cert.X509Certificate x509Certificate = (java.security.cert.X509Certificate) java.security.cert.CertificateFactory.getInstance("X.509").generateCertificate(new java.io.ByteArrayInputStream(signatureArr[0].toByteArray()));
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA256");
        messageDigest.update(x509Certificate.getEncoded());
        return java.lang.String.format("%032X", new java.math.BigInteger(1, messageDigest.digest()));
    }

    public static android.app.Application O_(@androidx.annotation.NonNull android.content.Context context) {
        if (context instanceof android.app.Application) {
            return (android.app.Application) context;
        }
        if (context instanceof android.app.Activity) {
            return ((android.app.Activity) context).getApplication();
        }
        try {
            return (android.app.Application) context.getApplicationContext();
        } catch (java.lang.ClassCastException unused) {
            com.appsflyer.AFLogger.afErrorLog("Application or Activity Context should be used", new java.lang.IllegalStateException(), true, true);
            return null;
        }
    }

    public static long getCurrencyIso4217Code(android.content.Context context, java.lang.String str) {
        long longVersionCode;
        try {
            android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (android.os.Build.VERSION.SDK_INT < 28) {
                return packageInfo.versionCode;
            }
            longVersionCode = packageInfo.getLongVersionCode();
            return longVersionCode;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            com.appsflyer.AFLogger.afErrorLog(e9.getMessage(), e9);
            return 0L;
        }
    }

    public static boolean getMediationNetwork(android.content.Context context) {
        if (context == null) {
            return false;
        }
        try {
            com.google.android.play.core.integrity.IntegrityManagerFactory.create(context);
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    public static boolean getMonetizationNetwork(android.content.Context context) {
        if (context == null) {
            return false;
        }
        try {
            com.google.android.gms.appset.AppSet.getClient(context);
            return true;
        } catch (java.lang.Throwable unused) {
            return false;
        }
    }

    public static boolean getRevenue(android.content.Context context) {
        if (context != null) {
            try {
                if (com.google.android.gms.common.GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0) {
                    return true;
                }
            } catch (java.lang.Throwable unused) {
            }
        }
        return false;
    }

    public static boolean getMediationNetwork(android.content.Context context, java.lang.String str) {
        int checkPermission = context.checkPermission(str, android.os.Process.myPid(), android.os.Process.myUid());
        java.lang.StringBuilder sb = new java.lang.StringBuilder("is Permission Available: ");
        sb.append(str);
        sb.append("; res: ");
        sb.append(checkPermission);
        com.appsflyer.AFLogger.afRDLog(sb.toString());
        return checkPermission == 0;
    }

    public static boolean getMonetizationNetwork() {
        return android.os.Build.BRAND.equals("OPPO");
    }

    public static kotlin.Pair<java.lang.Long, java.lang.String> getMonetizationNetwork(android.content.Context context, java.lang.String str) {
        long j9;
        try {
            android.content.pm.PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                j9 = packageInfo.getLongVersionCode();
            } else {
                j9 = packageInfo.versionCode;
            }
            return new kotlin.Pair<>(java.lang.Long.valueOf(j9), packageInfo.versionName);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return new kotlin.Pair<>(0L, "");
        }
    }

    public static java.lang.String getRevenue(android.content.Context context, java.lang.String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
            com.appsflyer.AFLogger.afErrorLog(e9.getMessage(), e9);
            return "";
        }
    }
}
