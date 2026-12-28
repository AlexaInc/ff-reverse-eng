package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1iSDK extends java.util.HashMap<java.lang.String, java.lang.Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int areAllFieldsValid = 1;
    private static int getMediationNetwork;
    private static long getMonetizationNetwork;
    private static int getRevenue;
    private final java.util.Map<java.lang.String, java.lang.Object> AFAdRevenueData;
    private final android.content.Context getCurrencyIso4217Code;

    public static class AFa1zSDK {
        static byte[] AFAdRevenueData(@androidx.annotation.NonNull byte[] bArr) throws java.lang.Exception {
            for (int i9 = 0; i9 < bArr.length; i9++) {
                bArr[i9] = (byte) (bArr[i9] ^ ((i9 % 2) + 42));
            }
            return bArr;
        }

        @androidx.annotation.NonNull
        static byte[] getMonetizationNetwork(@androidx.annotation.NonNull java.lang.String str) throws java.lang.Exception {
            return str.getBytes(java.nio.charset.Charset.defaultCharset());
        }
    }

    static {
        AFAdRevenueData();
        android.graphics.PointF.length(0.0f, 0.0f);
        android.widget.ExpandableListView.getPackedPositionChild(0L);
        android.view.ViewConfiguration.getZoomControlsTimeout();
        android.view.ViewConfiguration.getScrollDefaultDelay();
        android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        android.graphics.ImageFormat.getBitsPerPixel(0);
        android.view.ViewConfiguration.getFadingEdgeLength();
        android.os.SystemClock.currentThreadTimeMillis();
        android.view.KeyEvent.getModifierMetaStateMask();
        android.view.ViewConfiguration.getTouchSlop();
        android.view.ViewConfiguration.getScrollBarSize();
        android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f);
        android.view.ViewConfiguration.getScrollFriction();
        android.os.Process.myPid();
        android.view.View.resolveSizeAndState(0, 0, 0);
        android.widget.ExpandableListView.getPackedPositionChild(0L);
        android.view.ViewConfiguration.getFadingEdgeLength();
        android.view.ViewConfiguration.getTapTimeout();
        android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0', 0, 0);
        int i9 = areAllFieldsValid + 19;
        getRevenue = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
    }

    public AFc1iSDK(java.util.Map<java.lang.String, java.lang.Object> map, android.content.Context context) {
        this.AFAdRevenueData = map;
        this.getCurrencyIso4217Code = context;
        put(getMediationNetwork(), getMonetizationNetwork());
    }

    static void AFAdRevenueData() {
        getMediationNetwork = -33994396;
        getMonetizationNetwork = 8254201675162375375L;
    }

    private static void a(java.lang.String str, int i9, int i10, int i11, boolean z9, java.lang.Object[] objArr) {
        char[] cArr = str;
        if (str != null) {
            int i12 = $10 + 15;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        com.appsflyer.internal.AFk1cSDK aFk1cSDK = new com.appsflyer.internal.AFk1cSDK();
        char[] cArr3 = new char[i10];
        aFk1cSDK.getMonetizationNetwork = 0;
        while (true) {
            int i13 = aFk1cSDK.getMonetizationNetwork;
            if (i13 >= i10) {
                break;
            }
            $10 = ($11 + 45) % 128;
            char c9 = cArr2[i13];
            aFk1cSDK.AFAdRevenueData = c9;
            char c10 = (char) (c9 + i11);
            cArr3[i13] = c10;
            cArr3[i13] = (char) (c10 - ((int) (getMediationNetwork ^ (-1147347204026316506L))));
            aFk1cSDK.getMonetizationNetwork = i13 + 1;
        }
        if (i9 > 0) {
            $10 = ($11 + 43) % 128;
            aFk1cSDK.getCurrencyIso4217Code = i9;
            char[] cArr4 = new char[i10];
            java.lang.System.arraycopy(cArr3, 0, cArr4, 0, i10);
            int i14 = aFk1cSDK.getCurrencyIso4217Code;
            java.lang.System.arraycopy(cArr4, 0, cArr3, i10 - i14, i14);
            int i15 = aFk1cSDK.getCurrencyIso4217Code;
            java.lang.System.arraycopy(cArr4, i15, cArr3, 0, i10 - i15);
        }
        if (z9) {
            char[] cArr5 = new char[i10];
            aFk1cSDK.getMonetizationNetwork = 0;
            while (true) {
                int i16 = aFk1cSDK.getMonetizationNetwork;
                if (i16 >= i10) {
                    break;
                }
                cArr5[i16] = cArr3[(i10 - i16) - 1];
                aFk1cSDK.getMonetizationNetwork = i16 + 1;
            }
            cArr3 = cArr5;
        }
        objArr[0] = new java.lang.String(cArr3);
    }

    private static void b(java.lang.String str, int i9, java.lang.Object[] objArr) {
        char[] cArr;
        int i10 = $10;
        $11 = (i10 + 27) % 128;
        char[] cArr2 = str;
        if (str != null) {
            int i11 = i10 + 97;
            $11 = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 74 / 0;
                cArr = str.toCharArray();
            } else {
                cArr = str.toCharArray();
            }
            $11 = ($10 + 9) % 128;
            cArr2 = cArr;
        }
        com.appsflyer.internal.AFk1gSDK aFk1gSDK = new com.appsflyer.internal.AFk1gSDK();
        char[] currencyIso4217Code = com.appsflyer.internal.AFk1gSDK.getCurrencyIso4217Code(getMonetizationNetwork ^ 7975055078221964256L, cArr2, i9);
        aFk1gSDK.getCurrencyIso4217Code = 4;
        while (true) {
            int i13 = aFk1gSDK.getCurrencyIso4217Code;
            if (i13 >= currencyIso4217Code.length) {
                objArr[0] = new java.lang.String(currencyIso4217Code, 4, currencyIso4217Code.length - 4);
                return;
            }
            $11 = ($10 + 23) % 128;
            aFk1gSDK.getMediationNetwork = i13 - 4;
            currencyIso4217Code[i13] = (char) ((currencyIso4217Code[i13] ^ currencyIso4217Code[i13 % 4]) ^ (r3 * (getMonetizationNetwork ^ 7975055078221964256L)));
            aFk1gSDK.getCurrencyIso4217Code = i13 + 1;
        }
    }

    private static java.lang.StringBuilder getCurrencyIso4217Code(@androidx.annotation.NonNull java.lang.String... strArr) throws java.lang.Exception {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = strArr.length;
        for (int i9 = 0; i9 < 3; i9++) {
            arrayList.add(java.lang.Integer.valueOf(strArr[i9].length()));
        }
        java.util.Collections.sort(arrayList);
        int intValue = ((java.lang.Integer) arrayList.get(0)).intValue();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i10 = 0; i10 < intValue; i10++) {
            java.lang.Integer num = null;
            for (int i11 = 0; i11 < 3; i11++) {
                getRevenue = (areAllFieldsValid + 57) % 128;
                int charAt = strArr[i11].charAt(i10);
                if (num == null) {
                    int i12 = areAllFieldsValid + 69;
                    getRevenue = i12 % 128;
                    if (i12 % 2 != 0) {
                        throw null;
                    }
                } else {
                    charAt ^= num.intValue();
                }
                num = java.lang.Integer.valueOf(charAt);
            }
            sb.append(java.lang.Integer.toHexString(num.intValue()));
        }
        return sb;
    }

    @androidx.annotation.NonNull
    private java.lang.String getMediationNetwork() {
        try {
            java.lang.String num = java.lang.Integer.toString(android.os.Build.VERSION.SDK_INT);
            java.util.Map<java.lang.String, java.lang.Object> map = this.AFAdRevenueData;
            java.lang.Object[] objArr = new java.lang.Object[1];
            a("\n\ufff7\u0003\u0006\ufff7￼\ufff5\n\uffff\u0003\ufffb\t", android.widget.ExpandableListView.getPackedPositionGroup(0L) + 4, 11 - android.widget.ExpandableListView.getPackedPositionChild(0L), android.text.TextUtils.getCapsMode("", 0, 0) + 172, false, objArr);
            java.lang.String obj = map.get(((java.lang.String) objArr[0]).intern()).toString();
            java.util.Map<java.lang.String, java.lang.Object> map2 = this.AFAdRevenueData;
            java.lang.Object[] objArr2 = new java.lang.Object[1];
            a("\ufffa\u000b\ufffb�\u0007", 3 - android.view.View.MeasureSpec.makeMeasureSpec(0, 0), 5 - android.graphics.Color.blue(0), (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 169, true, objArr2);
            java.lang.String obj2 = map2.get(((java.lang.String) objArr2[0]).intern()).toString();
            if (obj2 == null) {
                java.lang.Object[] objArr3 = new java.lang.Object[1];
                a("\u0003\u0002\ufff8\u0002\ufff5\u0006\ufff6\u0013", android.text.TextUtils.indexOf("", "") + 2, 8 - (android.view.ViewConfiguration.getTapTimeout() >> 16), 142 - android.graphics.drawable.Drawable.resolveOpacity(0, 0), true, objArr3);
                obj2 = ((java.lang.String) objArr3[0]).intern();
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder(obj);
            sb.reverse();
            java.lang.StringBuilder currencyIso4217Code = getCurrencyIso4217Code(num, obj2, sb.toString());
            int length = currencyIso4217Code.length();
            if (length > 4) {
                int i9 = areAllFieldsValid + 97;
                getRevenue = i9 % 128;
                int i10 = i9 % 2;
                currencyIso4217Code.delete(4, length);
            } else {
                while (length < 4) {
                    getRevenue = (areAllFieldsValid + 89) % 128;
                    length++;
                    currencyIso4217Code.append('1');
                }
            }
            java.lang.Object[] objArr4 = new java.lang.Object[1];
            b("퍵ƅ哆鈷팞뛏㫾", (android.view.ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr4);
            currencyIso4217Code.insert(0, ((java.lang.String) objArr4[0]).intern());
            return currencyIso4217Code.toString();
        } catch (java.lang.Exception e9) {
            java.lang.Object[] objArr5 = new java.lang.Object[1];
            b("쬇\udc3a\uf4e9ꃕ쬧歲髒蔬\u17ed俣뾸ꋹ爆경퍙羱嵚鄵\uf01e᭰맗\uf642ᗂ㣆蓎\uda93䪂햘\ue706㿃湈\uf100쉈ᰌ茍蹄⺌䅐ꂮꮘ৬ꖘ쑧䢔", -((byte) android.view.KeyEvent.getModifierMetaStateMask()), objArr5);
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(((java.lang.String) objArr5[0]).intern(), e9);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
            java.lang.Object[] objArr6 = new java.lang.Object[1];
            b("╨鳵다턗┎⮻\udcd3\uf4f6鈴ེ吏팹鱵\uec3c镗\u0e60댽퇢똟檸埿뛊叁䤏檢騎ಅꑋॹ罂⡕肋ⰸ峎앆ￃ샰ƙ\ue6bf\uda0a\ue780\ue557艱㥐먊쩒", -((byte) android.view.KeyEvent.getModifierMetaStateMask()), objArr6);
            sb2.append(((java.lang.String) objArr6[0]).intern());
            sb2.append(e9);
            com.appsflyer.AFLogger.afRDLog(sb2.toString());
            java.lang.Object[] objArr7 = new java.lang.Object[1];
            b("쁃w\uf497꜍쀨뜽骯芹᳆鎥뾴", android.graphics.drawable.Drawable.resolveOpacity(0, 0) + 1, objArr7);
            return ((java.lang.String) objArr7[0]).intern();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|1|2|3|4|5|6|7|8|(5:9|10|11|(2:13|14)|15)|(2:17|(13:19|20|21|22|23|24|25|26|(3:28|(3:30|31|32)(1:34)|33)|35|36|37|(1:39)(1:41)))|50|20|21|22|23|24|25|26|(0)|35|36|37|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|(2:13|14)|15|(2:17|(13:19|20|21|22|23|24|25|26|(3:28|(3:30|31|32)(1:34)|33)|35|36|37|(1:39)(1:41)))|50|20|21|22|23|24|25|26|(0)|35|36|37|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x02f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x030d, code lost:
    
        r15 = new java.lang.Object[1];
        a("\u0005\u0015\f\u0001\ufff6ￒ\ufff6\u0014\u0005\u0007\u0012\u000f\u0012\u0012\u0005\uffc0", android.widget.ExpandableListView.getPackedPositionType(r18) + 10, 16 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), android.view.KeyEvent.getDeadChar(0, 0) + 162, true, r15);
        com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(((java.lang.String) r15[0]).intern(), r0);
        r3 = new java.lang.StringBuilder();
        r6 = new java.lang.Object[1];
        b("罹写䟍老缟\ue6d7⧺ꗠꎠ숖\u0cf7舯왤⅐恾彶\ue92c\u1c8e䌶㮮෮箦ꛨ᠙コ坢鈴\uf559卽뉻\udd6e퇔瘪醣〻께骹쳳ᎋ謏부⠢睃桁\ue04eݰ䩁䓄", (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1, r6);
        r3.append(((java.lang.String) r6[0]).intern());
        r3.append(r0);
        com.appsflyer.AFLogger.afRDLog(r3.toString());
        r0 = new java.lang.StringBuilder();
        r0.append(r5);
        r15 = new java.lang.Object[1];
        a("\u001bￜ\u001b\uffdd\uffdd\u000e\u0013\u001f\f\u0018\u0011ￛ\u001cￛ\u001cￜ", 9 - android.widget.ExpandableListView.getPackedPositionChild(r18), '@' - android.text.AndroidCharacter.getMirror(r20), android.view.KeyEvent.normalizeMetaState(0) + 151, false, r15);
        r0.append(((java.lang.String) r15[0]).intern());
        r0 = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x030a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x030b, code lost:
    
        r21 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01cb A[Catch: Exception -> 0x01ba, TRY_LEAVE, TryCatch #3 {Exception -> 0x01ba, blocks: (B:10:0x0162, B:14:0x01a1, B:15:0x01c1, B:17:0x01cb, B:20:0x01f1), top: B:9:0x0162 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02da A[Catch: Exception -> 0x02f5, TRY_LEAVE, TryCatch #4 {Exception -> 0x02f5, blocks: (B:26:0x020f, B:28:0x02da, B:31:0x02ee, B:33:0x02f7, B:36:0x02fd), top: B:25:0x020f }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0395 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0396  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String getMonetizationNetwork() {
        /*
            Method dump skipped, instructions count: 919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1iSDK.getMonetizationNetwork():java.lang.String");
    }
}
