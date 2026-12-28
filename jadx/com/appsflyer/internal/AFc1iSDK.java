package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFc1iSDK extends HashMap<String, Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int areAllFieldsValid = 1;
    private static int getMediationNetwork;
    private static long getMonetizationNetwork;
    private static int getRevenue;
    private final Map<String, Object> AFAdRevenueData;
    private final Context getCurrencyIso4217Code;

    public static class AFa1zSDK {
        static byte[] AFAdRevenueData(@NonNull byte[] bArr) throws Exception {
            for (int i5 = 0; i5 < bArr.length; i5++) {
                bArr[i5] = (byte) (bArr[i5] ^ ((i5 % 2) + 42));
            }
            return bArr;
        }

        @NonNull
        static byte[] getMonetizationNetwork(@NonNull String str) throws Exception {
            return str.getBytes(Charset.defaultCharset());
        }
    }

    static {
        AFAdRevenueData();
        PointF.length(0.0f, 0.0f);
        ExpandableListView.getPackedPositionChild(0L);
        ViewConfiguration.getZoomControlsTimeout();
        ViewConfiguration.getScrollDefaultDelay();
        View.MeasureSpec.makeMeasureSpec(0, 0);
        ImageFormat.getBitsPerPixel(0);
        ViewConfiguration.getFadingEdgeLength();
        SystemClock.currentThreadTimeMillis();
        KeyEvent.getModifierMetaStateMask();
        ViewConfiguration.getTouchSlop();
        ViewConfiguration.getScrollBarSize();
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        ViewConfiguration.getScrollFriction();
        Process.myPid();
        View.resolveSizeAndState(0, 0, 0);
        ExpandableListView.getPackedPositionChild(0L);
        ViewConfiguration.getFadingEdgeLength();
        ViewConfiguration.getTapTimeout();
        TextUtils.indexOf((CharSequence) "", '0', 0, 0);
        int i5 = areAllFieldsValid + 19;
        getRevenue = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public AFc1iSDK(Map<String, Object> map, Context context) {
        this.AFAdRevenueData = map;
        this.getCurrencyIso4217Code = context;
        put(getMediationNetwork(), getMonetizationNetwork());
    }

    static void AFAdRevenueData() {
        getMediationNetwork = -33994396;
        getMonetizationNetwork = 8254201675162375375L;
    }

    private static void a(String str, int i5, int i6, int i7, boolean z5, Object[] objArr) {
        char[] cArr = str;
        if (str != null) {
            int i8 = $10 + 15;
            $11 = i8 % 128;
            if (i8 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        AFk1cSDK aFk1cSDK = new AFk1cSDK();
        char[] cArr3 = new char[i6];
        aFk1cSDK.getMonetizationNetwork = 0;
        while (true) {
            int i9 = aFk1cSDK.getMonetizationNetwork;
            if (i9 >= i6) {
                break;
            }
            $10 = ($11 + 45) % 128;
            char c5 = cArr2[i9];
            aFk1cSDK.AFAdRevenueData = c5;
            char c6 = (char) (c5 + i7);
            cArr3[i9] = c6;
            cArr3[i9] = (char) (c6 - ((int) (getMediationNetwork ^ (-1147347204026316506L))));
            aFk1cSDK.getMonetizationNetwork = i9 + 1;
        }
        if (i5 > 0) {
            $10 = ($11 + 43) % 128;
            aFk1cSDK.getCurrencyIso4217Code = i5;
            char[] cArr4 = new char[i6];
            System.arraycopy(cArr3, 0, cArr4, 0, i6);
            int i10 = aFk1cSDK.getCurrencyIso4217Code;
            System.arraycopy(cArr4, 0, cArr3, i6 - i10, i10);
            int i11 = aFk1cSDK.getCurrencyIso4217Code;
            System.arraycopy(cArr4, i11, cArr3, 0, i6 - i11);
        }
        if (z5) {
            char[] cArr5 = new char[i6];
            aFk1cSDK.getMonetizationNetwork = 0;
            while (true) {
                int i12 = aFk1cSDK.getMonetizationNetwork;
                if (i12 >= i6) {
                    break;
                }
                cArr5[i12] = cArr3[(i6 - i12) - 1];
                aFk1cSDK.getMonetizationNetwork = i12 + 1;
            }
            cArr3 = cArr5;
        }
        objArr[0] = new String(cArr3);
    }

    private static void b(String str, int i5, Object[] objArr) {
        char[] cArr;
        int i6 = $10;
        $11 = (i6 + 27) % 128;
        char[] cArr2 = str;
        if (str != null) {
            int i7 = i6 + 97;
            $11 = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 74 / 0;
                cArr = str.toCharArray();
            } else {
                cArr = str.toCharArray();
            }
            $11 = ($10 + 9) % 128;
            cArr2 = cArr;
        }
        AFk1gSDK aFk1gSDK = new AFk1gSDK();
        char[] currencyIso4217Code = AFk1gSDK.getCurrencyIso4217Code(getMonetizationNetwork ^ 7975055078221964256L, cArr2, i5);
        aFk1gSDK.getCurrencyIso4217Code = 4;
        while (true) {
            int i9 = aFk1gSDK.getCurrencyIso4217Code;
            if (i9 >= currencyIso4217Code.length) {
                objArr[0] = new String(currencyIso4217Code, 4, currencyIso4217Code.length - 4);
                return;
            }
            $11 = ($10 + 23) % 128;
            aFk1gSDK.getMediationNetwork = i9 - 4;
            currencyIso4217Code[i9] = (char) ((currencyIso4217Code[i9] ^ currencyIso4217Code[i9 % 4]) ^ (r3 * (getMonetizationNetwork ^ 7975055078221964256L)));
            aFk1gSDK.getCurrencyIso4217Code = i9 + 1;
        }
    }

    private static StringBuilder getCurrencyIso4217Code(@NonNull String... strArr) throws Exception {
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        for (int i5 = 0; i5 < 3; i5++) {
            arrayList.add(Integer.valueOf(strArr[i5].length()));
        }
        Collections.sort(arrayList);
        int intValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < intValue; i6++) {
            Integer num = null;
            for (int i7 = 0; i7 < 3; i7++) {
                getRevenue = (areAllFieldsValid + 57) % 128;
                int charAt = strArr[i7].charAt(i6);
                if (num == null) {
                    int i8 = areAllFieldsValid + 69;
                    getRevenue = i8 % 128;
                    if (i8 % 2 != 0) {
                        throw null;
                    }
                } else {
                    charAt ^= num.intValue();
                }
                num = Integer.valueOf(charAt);
            }
            sb.append(Integer.toHexString(num.intValue()));
        }
        return sb;
    }

    @NonNull
    private String getMediationNetwork() {
        try {
            String num = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.AFAdRevenueData;
            Object[] objArr = new Object[1];
            a("\n\ufff7\u0003\u0006\ufff7￼\ufff5\n\uffff\u0003\ufffb\t", ExpandableListView.getPackedPositionGroup(0L) + 4, 11 - ExpandableListView.getPackedPositionChild(0L), TextUtils.getCapsMode("", 0, 0) + 172, false, objArr);
            String obj = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.AFAdRevenueData;
            Object[] objArr2 = new Object[1];
            a("\ufffa\u000b\ufffb�\u0007", 3 - View.MeasureSpec.makeMeasureSpec(0, 0), 5 - Color.blue(0), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 169, true, objArr2);
            String obj2 = map2.get(((String) objArr2[0]).intern()).toString();
            if (obj2 == null) {
                Object[] objArr3 = new Object[1];
                a("\u0003\u0002\ufff8\u0002\ufff5\u0006\ufff6\u0013", TextUtils.indexOf("", "") + 2, 8 - (ViewConfiguration.getTapTimeout() >> 16), 142 - Drawable.resolveOpacity(0, 0), true, objArr3);
                obj2 = ((String) objArr3[0]).intern();
            }
            StringBuilder sb = new StringBuilder(obj);
            sb.reverse();
            StringBuilder currencyIso4217Code = getCurrencyIso4217Code(num, obj2, sb.toString());
            int length = currencyIso4217Code.length();
            if (length > 4) {
                int i5 = areAllFieldsValid + 97;
                getRevenue = i5 % 128;
                int i6 = i5 % 2;
                currencyIso4217Code.delete(4, length);
            } else {
                while (length < 4) {
                    getRevenue = (areAllFieldsValid + 89) % 128;
                    length++;
                    currencyIso4217Code.append('1');
                }
            }
            Object[] objArr4 = new Object[1];
            b("퍵ƅ哆鈷팞뛏㫾", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr4);
            currencyIso4217Code.insert(0, ((String) objArr4[0]).intern());
            return currencyIso4217Code.toString();
        } catch (Exception e5) {
            Object[] objArr5 = new Object[1];
            b("쬇\udc3a\uf4e9ꃕ쬧歲髒蔬\u17ed俣뾸ꋹ爆경퍙羱嵚鄵\uf01e᭰맗\uf642ᗂ㣆蓎\uda93䪂햘\ue706㿃湈\uf100쉈ᰌ茍蹄⺌䅐ꂮꮘ৬ꖘ쑧䢔", -((byte) KeyEvent.getModifierMetaStateMask()), objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e5);
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b("╨鳵다턗┎⮻\udcd3\uf4f6鈴ེ吏팹鱵\uec3c镗\u0e60댽퇢똟檸埿뛊叁䤏檢騎ಅꑋॹ罂⡕肋ⰸ峎앆ￃ샰ƙ\ue6bf\uda0a\ue780\ue557艱㥐먊쩒", -((byte) KeyEvent.getModifierMetaStateMask()), objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(e5);
            AFLogger.afRDLog(sb2.toString());
            Object[] objArr7 = new Object[1];
            b("쁃w\uf497꜍쀨뜽骯芹᳆鎥뾴", Drawable.resolveOpacity(0, 0) + 1, objArr7);
            return ((String) objArr7[0]).intern();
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
