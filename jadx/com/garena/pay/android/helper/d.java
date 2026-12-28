package com.garena.pay.android.helper;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.UrlQuerySanitizer;
import android.os.Bundle;
import c1.f;
import c1.g;
import c1.i;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final Random f12010a = new Random();

    class a implements g {
        a() {
        }

        @Override // c1.g
        public Object a(i iVar) {
            throw new TimeoutException();
        }
    }

    public static Map a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        HashMap hashMap = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj == null) {
                hashMap.put(str, "");
            } else {
                hashMap.put(str, obj.toString());
            }
        }
        return hashMap;
    }

    public static String b(Context context) {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0) {
                try {
                    byte[] digest = MessageDigest.getInstance("SHA1").digest(signatureArr[0].toByteArray());
                    StringBuilder sb = new StringBuilder();
                    for (byte b5 : digest) {
                        String hexString = Integer.toHexString(b5 & 255);
                        if (sb.length() > 0) {
                            sb.append(":");
                        }
                        if (hexString.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(hexString);
                    }
                    return sb.toString().toUpperCase();
                } catch (NoSuchAlgorithmException e5) {
                    e5.printStackTrace();
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException e6) {
            e6.printStackTrace();
            return null;
        }
    }

    public static String c(Context context, int i5) {
        return context.getResources().getString(i5);
    }

    public static boolean d(Context context) {
        if (context instanceof Activity) {
            return !((Activity) context).isFinishing();
        }
        if (context instanceof ContextWrapper) {
            if (((ContextWrapper) context).getBaseContext() instanceof Activity) {
                return !((Activity) r2).isFinishing();
            }
        }
        return true;
    }

    public static boolean e(String str) {
        return str == null || str.length() == 0;
    }

    public static i f(long j5, TimeUnit timeUnit, f fVar) {
        return i.q(timeUnit.toMillis(j5), fVar.c()).k(new a());
    }

    public static Map g(String str) {
        HashMap hashMap = new HashMap();
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseUrl(str);
        for (UrlQuerySanitizer.ParameterValuePair parameterValuePair : urlQuerySanitizer.getParameterList()) {
            hashMap.put(parameterValuePair.mParameter, parameterValuePair.mValue);
        }
        return hashMap;
    }
}
