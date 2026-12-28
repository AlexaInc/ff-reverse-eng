package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.appff.haptic.base.Utils;
import com.google.android.gms.internal.measurement.EnumC1027n4;
import com.google.android.gms.internal.measurement.EnumC1036o4;
import com.google.common.collect.j;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.y5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1419y5 {

    /* renamed from: a, reason: collision with root package name */
    static final com.google.common.collect.i f16686a = com.google.common.collect.i.s(Utils.HE_VERSION_KEY, "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    static int a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final Map c(com.google.common.collect.j jVar, com.google.common.collect.j jVar2, com.google.common.collect.k kVar, char[] cArr, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, boolean z5, boolean z6) {
        EnumC1027n4 enumC1027n4;
        Object obj;
        EnumC1027n4 enumC1027n42;
        Object obj2;
        EnumC1027n4 enumC1027n43 = EnumC1027n4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        EnumC1036o4 enumC1036o4 = (EnumC1036o4) jVar2.get(enumC1027n43);
        EnumC1027n4 enumC1027n44 = EnumC1027n4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE;
        EnumC1036o4 enumC1036o42 = (EnumC1036o4) jVar2.get(enumC1027n44);
        EnumC1027n4 enumC1027n45 = EnumC1027n4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS;
        EnumC1036o4 enumC1036o43 = (EnumC1036o4) jVar2.get(enumC1027n45);
        EnumC1027n4 enumC1027n46 = EnumC1027n4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE;
        EnumC1036o4 enumC1036o44 = (EnumC1036o4) jVar2.get(enumC1027n46);
        j.a i10 = com.google.common.collect.j.c().f(Utils.HE_VERSION_KEY, "2").f("VendorConsent", true != z5 ? "0" : "1").f("VendorLegitimateInterest", true != z6 ? "0" : "1").f("gdprApplies", i7 != 1 ? "0" : "1").f("EnableAdvertiserConsentMode", i6 != 1 ? "0" : "1").f("PolicyVersion", String.valueOf(i8)).f("CmpSdkID", String.valueOf(i5)).f("PurposeOneTreatment", i9 != 1 ? "0" : "1").f("PublisherCC", str).f("PublisherRestrictions1", String.valueOf(enumC1036o4 != null ? enumC1036o4.a() : EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED.a())).f("PublisherRestrictions3", String.valueOf(enumC1036o42 != null ? enumC1036o42.a() : EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED.a())).f("PublisherRestrictions4", String.valueOf(enumC1036o43 != null ? enumC1036o43.a() : EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED.a())).f("PublisherRestrictions7", String.valueOf(enumC1036o44 != null ? enumC1036o44.a() : EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED.a())).i(com.google.common.collect.j.j("Purpose1", g(enumC1027n43, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6), "Purpose3", g(enumC1027n44, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6), "Purpose4", g(enumC1027n45, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6), "Purpose7", g(enumC1027n46, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6)));
        if (true != d(enumC1027n43, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6)) {
            enumC1027n4 = enumC1027n44;
            obj = "0";
        } else {
            enumC1027n4 = enumC1027n44;
            obj = "1";
        }
        if (true != d(enumC1027n4, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6)) {
            enumC1027n42 = enumC1027n45;
            obj2 = "0";
        } else {
            enumC1027n42 = enumC1027n45;
            obj2 = "1";
        }
        return i10.i(com.google.common.collect.j.k("AuthorizePurpose1", obj, "AuthorizePurpose3", obj2, "AuthorizePurpose4", true != d(enumC1027n42, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6) ? "0" : "1", "AuthorizePurpose7", true != d(enumC1027n46, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6) ? "0" : "1", "PurposeDiagnostics", new String(cArr))).c();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final boolean d(com.google.android.gms.internal.measurement.EnumC1027n4 r17, com.google.common.collect.j r18, com.google.common.collect.j r19, com.google.common.collect.k r20, char[] r21, int r22, int r23, int r24, int r25, int r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AbstractC1419y5.d(com.google.android.gms.internal.measurement.n4, com.google.common.collect.j, com.google.common.collect.j, com.google.common.collect.k, char[], int, int, int, int, int, java.lang.String, java.lang.String, java.lang.String, boolean, boolean):boolean");
    }

    private static final int e(EnumC1027n4 enumC1027n4, com.google.common.collect.j jVar, com.google.common.collect.j jVar2, com.google.common.collect.k kVar, char[] cArr, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, boolean z5, boolean z6) {
        if (enumC1027n4 == EnumC1027n4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (enumC1027n4 == EnumC1027n4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (enumC1027n4 == EnumC1027n4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return enumC1027n4 == EnumC1027n4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    private static final EnumC1036o4 f(EnumC1027n4 enumC1027n4, com.google.common.collect.j jVar, com.google.common.collect.j jVar2, com.google.common.collect.k kVar, char[] cArr, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, boolean z5, boolean z6) {
        return (EnumC1036o4) jVar2.getOrDefault(enumC1027n4, EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED);
    }

    private static final String g(EnumC1027n4 enumC1027n4, com.google.common.collect.j jVar, com.google.common.collect.j jVar2, com.google.common.collect.k kVar, char[] cArr, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, boolean z5, boolean z6) {
        String str4 = "0";
        String valueOf = (TextUtils.isEmpty(str2) || str2.length() < enumC1027n4.a()) ? "0" : String.valueOf(str2.charAt(enumC1027n4.a() - 1));
        if (!TextUtils.isEmpty(str3) && str3.length() >= enumC1027n4.a()) {
            str4 = String.valueOf(str3.charAt(enumC1027n4.a() - 1));
        }
        return String.valueOf(valueOf).concat(String.valueOf(str4));
    }

    private static final boolean h(EnumC1027n4 enumC1027n4, com.google.common.collect.j jVar, com.google.common.collect.j jVar2, com.google.common.collect.k kVar, char[] cArr, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, boolean z5, boolean z6) {
        char c5;
        int e5 = e(enumC1027n4, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6);
        if (!z5) {
            c5 = '4';
        } else {
            if (str2.length() >= enumC1027n4.a()) {
                char charAt = str2.charAt(enumC1027n4.a() - 1);
                boolean z7 = charAt == '1';
                if (e5 > 0 && cArr[e5] != '2') {
                    cArr[e5] = charAt != '1' ? '6' : '1';
                }
                return z7;
            }
            c5 = '0';
        }
        if (e5 > 0 && cArr[e5] != '2') {
            cArr[e5] = c5;
        }
        return false;
    }

    private static final boolean i(EnumC1027n4 enumC1027n4, com.google.common.collect.j jVar, com.google.common.collect.j jVar2, com.google.common.collect.k kVar, char[] cArr, int i5, int i6, int i7, int i8, int i9, String str, String str2, String str3, boolean z5, boolean z6) {
        char c5;
        int e5 = e(enumC1027n4, jVar, jVar2, kVar, cArr, i5, i6, i7, i8, i9, str, str2, str3, z5, z6);
        if (!z6) {
            c5 = '5';
        } else {
            if (str3.length() >= enumC1027n4.a()) {
                char charAt = str3.charAt(enumC1027n4.a() - 1);
                boolean z7 = charAt == '1';
                if (e5 > 0 && cArr[e5] != '2') {
                    cArr[e5] = charAt != '1' ? '7' : '1';
                }
                return z7;
            }
            c5 = '0';
        }
        if (e5 > 0 && cArr[e5] != '2') {
            cArr[e5] = c5;
        }
        return false;
    }
}
