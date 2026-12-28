package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1bSDK {
    public static boolean AFAdRevenueData(java.util.Map<java.lang.String, java.lang.Object> map, java.lang.String[] strArr, com.appsflyer.internal.AFc1pSDK aFc1pSDK) throws java.lang.IllegalStateException {
        if (map == null || map.isEmpty()) {
            return false;
        }
        for (java.lang.String str : strArr) {
            if (!map.containsKey(str)) {
                return false;
            }
        }
        java.lang.String str2 = (java.lang.String) map.remove("sig");
        if (str2 == null) {
            return false;
        }
        java.lang.String component2 = com.appsflyer.internal.AFc1pSDK.component2();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(new org.json.JSONObject(map));
        sb.append(component2);
        return getRevenue(sb.toString(), com.appsflyer.internal.AFb1jSDK.getRevenue(aFc1pSDK.getMonetizationNetwork)).equals(str2);
    }

    public static java.lang.String getCurrencyIso4217Code(java.lang.String str) {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(java.nio.charset.Charset.defaultCharset()));
            return getCurrencyIso4217Code(messageDigest.digest());
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.afErrorLog("Error turning data to SHA-256 string", e9);
            return null;
        }
    }

    public static byte[] getMonetizationNetwork(@androidx.annotation.NonNull java.lang.String str) {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(java.nio.charset.Charset.defaultCharset()));
            return messageDigest.digest();
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.afErrorLog("Error turning string to SHA-256 byte array", e9);
            return null;
        }
    }

    public static java.lang.String getRevenue(java.lang.String str, java.lang.String str2) {
        try {
            javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
            mac.init(new javax.crypto.spec.SecretKeySpec(str2.getBytes(java.nio.charset.Charset.defaultCharset()), "HmacSHA256"));
            return getCurrencyIso4217Code(mac.doFinal(str.getBytes(java.nio.charset.Charset.defaultCharset()))).toLowerCase(java.util.Locale.getDefault());
        } catch (java.security.InvalidKeyException | java.security.NoSuchAlgorithmException e9) {
            com.appsflyer.AFLogger.afErrorLog(e9.getMessage(), e9, true);
            return e9.getMessage();
        }
    }

    private static java.lang.String getCurrencyIso4217Code(byte[] bArr) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (byte b9 : bArr) {
            sb.append(java.lang.Integer.toString((b9 & 255) + 256, 16).substring(1));
        }
        return sb.toString();
    }

    public static long getMonetizationNetwork(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return -1L;
        }
        if (bArr.length > 8) {
            bArr = java.util.Arrays.copyOfRange(bArr, 0, 8);
        }
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(8);
        allocate.put(bArr);
        allocate.flip();
        return allocate.getLong();
    }
}
