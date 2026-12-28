package com.dts.freefireth.FFNetCommand;

/* loaded from: /home/user/ff_apk/classes.dex */
public class IPUtil {
    private static final java.lang.String TAG = "IPUtil";

    public static boolean isIPv4(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    }

    public static java.net.InetAddress parseIPv4Address(java.lang.String str) throws java.net.UnknownHostException {
        java.util.List<java.net.InetAddress> parseIPv4Addresses = parseIPv4Addresses(str);
        if (parseIPv4Addresses == null || parseIPv4Addresses.size() <= 0) {
            throw new java.net.UnknownHostException(str);
        }
        return parseIPv4Addresses.get(0);
    }

    public static java.lang.String parseIPv4AddressString(java.lang.String str) throws java.net.UnknownHostException {
        java.net.InetAddress parseIPv4Address = parseIPv4Address(str);
        if (parseIPv4Address != null) {
            return parseIPv4Address.getHostAddress();
        }
        throw new java.net.UnknownHostException(str);
    }

    public static java.util.List<java.net.InetAddress> parseIPv4Addresses(java.lang.String str) throws java.net.UnknownHostException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.net.InetAddress inetAddress : java.net.InetAddress.getAllByName(str)) {
            if (isIPv4(inetAddress.getHostAddress())) {
                arrayList.add(inetAddress);
            }
        }
        return arrayList;
    }
}
