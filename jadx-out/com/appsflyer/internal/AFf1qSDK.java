package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFf1qSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFAdRevenueData = 0;
    private static int areAllFieldsValid = 0;
    private static int component1 = 1;
    private static int getCurrencyIso4217Code;
    private static byte[] getMediationNetwork;
    private static short[] getMonetizationNetwork;
    private static int getRevenue;

    static {
        getRevenue();
        android.view.ViewConfiguration.getMaximumDrawingCacheSize();
        android.util.TypedValue.complexToFloat(0);
        android.widget.ExpandableListView.getPackedPositionForChild(0, 0);
        android.text.AndroidCharacter.getMirror('0');
        android.text.AndroidCharacter.getMirror('0');
        int i9 = areAllFieldsValid + 71;
        component1 = i9 % 128;
        if (i9 % 2 == 0) {
            throw null;
        }
    }

    private static void a(int i9, byte b9, short s9, int i10, int i11, java.lang.Object[] objArr) {
        int i12;
        int length;
        byte[] bArr;
        int i13;
        com.appsflyer.internal.AFk1kSDK aFk1kSDK = new com.appsflyer.internal.AFk1kSDK();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int i14 = i10 + ((int) (AFAdRevenueData ^ 6918351348135370604L));
        boolean z9 = i14 == -1;
        if (z9) {
            byte[] bArr2 = getMediationNetwork;
            if (bArr2 != null) {
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                for (int i15 = 0; i15 < length2; i15++) {
                    $10 = ($11 + 69) % 128;
                    bArr3[i15] = (byte) (bArr2[i15] ^ 6918351348135370604L);
                }
                bArr2 = bArr3;
            }
            if (bArr2 != null) {
                i14 = (byte) (((byte) (getMediationNetwork[((int) (getCurrencyIso4217Code ^ 6918351348135370604L)) + i9] ^ 6918351348135370604L)) + ((int) (AFAdRevenueData ^ 6918351348135370604L)));
                $10 = ($11 + 91) % 128;
            } else {
                i14 = (short) (((short) (getMonetizationNetwork[((int) (getCurrencyIso4217Code ^ 6918351348135370604L)) + i9] ^ 6918351348135370604L)) + ((int) (AFAdRevenueData ^ 6918351348135370604L)));
            }
        }
        if (i14 > 0) {
            int i16 = ((i9 + i14) - 2) + ((int) (getCurrencyIso4217Code ^ 6918351348135370604L));
            if (z9) {
                i12 = 1;
            } else {
                $10 = ($11 + 107) % 128;
                i12 = 0;
            }
            aFk1kSDK.getCurrencyIso4217Code = i16 + i12;
            char c9 = (char) (i11 + ((int) (getRevenue ^ 6918351348135370604L)));
            aFk1kSDK.getRevenue = c9;
            sb.append(c9);
            aFk1kSDK.getMediationNetwork = aFk1kSDK.getRevenue;
            byte[] bArr4 = getMediationNetwork;
            if (bArr4 != null) {
                int i17 = $10 + 97;
                $11 = i17 % 128;
                if (i17 % 2 == 0) {
                    length = bArr4.length;
                    bArr = new byte[length];
                    i13 = 1;
                } else {
                    length = bArr4.length;
                    bArr = new byte[length];
                    i13 = 0;
                }
                while (i13 < length) {
                    bArr[i13] = (byte) (bArr4[i13] ^ 6918351348135370604L);
                    i13++;
                }
                bArr4 = bArr;
            }
            boolean z10 = bArr4 != null;
            aFk1kSDK.AFAdRevenueData = 1;
            while (aFk1kSDK.AFAdRevenueData < i14) {
                if (!(!z10)) {
                    byte[] bArr5 = getMediationNetwork;
                    aFk1kSDK.getCurrencyIso4217Code = aFk1kSDK.getCurrencyIso4217Code - 1;
                    aFk1kSDK.getRevenue = (char) (aFk1kSDK.getMediationNetwork + (((byte) (((byte) (bArr5[r8] ^ 6918351348135370604L)) + s9)) ^ b9));
                } else {
                    short[] sArr = getMonetizationNetwork;
                    aFk1kSDK.getCurrencyIso4217Code = aFk1kSDK.getCurrencyIso4217Code - 1;
                    aFk1kSDK.getRevenue = (char) (aFk1kSDK.getMediationNetwork + (((short) (((short) (sArr[r8] ^ 6918351348135370604L)) + s9)) ^ b9));
                }
                sb.append(aFk1kSDK.getRevenue);
                aFk1kSDK.getMediationNetwork = aFk1kSDK.getRevenue;
                aFk1kSDK.AFAdRevenueData++;
                $10 = ($11 + 31) % 128;
            }
        }
        objArr[0] = sb.toString();
    }

    @androidx.annotation.NonNull
    private static com.appsflyer.internal.AFi1rSDK getCurrencyIso4217Code(@androidx.annotation.NonNull com.appsflyer.internal.AFi1wSDK aFi1wSDK, java.lang.String str, @androidx.annotation.NonNull java.lang.String str2, @androidx.annotation.NonNull java.lang.String str3) {
        if (str == null) {
            return new com.appsflyer.internal.AFi1rSDK(aFi1wSDK.getMediationNetwork == com.appsflyer.internal.AFh1cSDK.DEFAULT, com.appsflyer.internal.AFi1uSDK.NA);
        }
        java.lang.String str4 = "";
        java.lang.Object[] objArr = new java.lang.Object[1];
        a((android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + 1522762699, (byte) (-(android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (short) ((android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 107), (-82) - ((android.os.Process.getThreadPriority(0) + 20) >> 6), android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0', 0, 0) - 1963671201, objArr);
        java.lang.String intern = ((java.lang.String) objArr[0]).intern();
        if (aFi1wSDK.getMediationNetwork == com.appsflyer.internal.AFh1cSDK.CUSTOM) {
            str4 = new java.lang.StringBuilder(str2).reverse().toString();
        } else {
            str3 = intern;
        }
        boolean equals = getMediationNetwork(new java.lang.StringBuilder(str3).reverse().toString(), aFi1wSDK.getRevenue, "android", "v1", str4).equals(str);
        return new com.appsflyer.internal.AFi1rSDK(equals, equals ? com.appsflyer.internal.AFi1uSDK.SUCCESS : com.appsflyer.internal.AFi1uSDK.FAILURE);
    }

    private static java.lang.String getMediationNetwork(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5) {
        component1 = (areAllFieldsValid + 17) % 128;
        java.lang.String revenue = com.appsflyer.internal.AFj1bSDK.getRevenue(android.text.TextUtils.join("\u2063", new java.lang.String[]{str2, str3, str4, str5, ""}), str);
        if (revenue.length() >= 12) {
            return revenue.substring(0, 12);
        }
        component1 = (areAllFieldsValid + 109) % 128;
        return revenue;
    }

    @androidx.annotation.NonNull
    public final com.appsflyer.internal.AFi1rSDK getRevenue(@androidx.annotation.NonNull com.appsflyer.internal.AFi1wSDK aFi1wSDK, java.lang.String str, @androidx.annotation.NonNull java.lang.String str2, @androidx.annotation.NonNull java.lang.String str3) {
        int i9 = (areAllFieldsValid + 67) % 128;
        component1 = i9;
        if (aFi1wSDK != null && str2 != null) {
            int i10 = i9 + 61;
            areAllFieldsValid = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            if (str3 != null) {
                return getCurrencyIso4217Code(aFi1wSDK, str, str2, str3);
            }
        }
        com.appsflyer.internal.AFi1rSDK aFi1rSDK = new com.appsflyer.internal.AFi1rSDK(false, com.appsflyer.internal.AFi1uSDK.INTERNAL_ERROR);
        areAllFieldsValid = (component1 + 59) % 128;
        return aFi1rSDK;
    }

    static void getRevenue() {
        getCurrencyIso4217Code = -842505383;
        AFAdRevenueData = 1760829245;
        getRevenue = 503259577;
        getMediationNetwork = new byte[]{-125, -23, -7, -7, -7, -3, -49, -26, -30, -7, -11, -8, -8, -4, -7, -5, -3, -1, -2, -10, -14, -28, -56, -23, -7, -2, -52, -27, -2, -7, -7, -8, -29, -12, -2, -5, -50, -24, -4, -12, -12, -4, -11, -31, -5, -1, -6, -4, -8, -6, -8, -2, -9, -2, -6, -30, -5, -7, -1, -3, -8, -12, -4, -8};
    }
}
