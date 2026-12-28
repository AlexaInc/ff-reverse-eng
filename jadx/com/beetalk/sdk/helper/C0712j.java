package com.beetalk.sdk.helper;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.beetalk.sdk.X;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata
/* renamed from: com.beetalk.sdk.helper.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0712j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0712j f10283a = new C0712j();

    @Metadata
    /* renamed from: com.beetalk.sdk.helper.j$a */
    static final class a extends G7.n implements Function1<Byte, CharSequence> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f10284b = new a();

        a() {
            super(1);
        }

        public final CharSequence a(byte b5) {
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b5 & 255)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).byteValue());
        }
    }

    private C0712j() {
    }

    private final String d(byte[] bArr) {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bArr);
        Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
        return kotlin.collections.j.K(digest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f10284b, 30, (Object) null);
    }

    public final String a(int i5) {
        String str;
        int i6 = 0;
        String[] strArr = i5 != 3 ? i5 != 11 ? i5 != 15 ? i5 != 5 ? i5 != 6 ? new String[0] : new String[]{"jp.naver.line.android"} : new String[]{"com.vkontakte.android"} : new String[]{"com.ss.android.ugc.trill", "com.zhiliaoapp.musically"} : new String[]{"com.twitter.android"} : new String[]{"com.facebook.katana", "com.facebook.lite"};
        Context M5 = X.M();
        int length = strArr.length;
        while (true) {
            if (i6 >= length) {
                str = null;
                break;
            }
            str = strArr[i6];
            if (t.u(str, M5)) {
                break;
            }
            i6++;
        }
        return str == null ? "" : str;
    }

    public final List b() {
        Signature[] signatureArr;
        SigningInfo signingInfo;
        try {
            Context M5 = X.M();
            PackageManager packageManager = M5.getPackageManager();
            String packageName = M5.getPackageName();
            if (Build.VERSION.SDK_INT >= 28) {
                signingInfo = packageManager.getPackageInfo(packageName, 134217728).signingInfo;
                signatureArr = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            } else {
                signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
            }
            if (signatureArr == null) {
                signatureArr = new Signature[0];
            }
            ArrayList arrayList = new ArrayList(signatureArr.length);
            for (Signature signature : signatureArr) {
                C0712j c0712j = f10283a;
                byte[] byteArray = signature.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                arrayList.add(c0712j.d(byteArray));
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.k();
        }
    }

    public final String c() {
        List h02 = CollectionsKt.h0(b());
        if (h02.isEmpty()) {
            return "";
        }
        byte[] bytes = CollectionsKt.V(h02, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return d(bytes);
    }
}
