package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.GraphRequest;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final C f11198a = new C();

    private C() {
    }

    public static final GraphRequest a(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "authorizationCode");
        Intrinsics.checkNotNullParameter(str2, "redirectUri");
        Intrinsics.checkNotNullParameter(str3, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString("code", str);
        bundle.putString("client_id", com.facebook.e.m());
        bundle.putString("redirect_uri", str2);
        bundle.putString("code_verifier", str3);
        GraphRequest x5 = GraphRequest.f11045n.x(null, "oauth/access_token", null);
        x5.G(R1.A.f2201a);
        x5.H(bundle);
        return x5;
    }

    public static final String b(String str, EnumC0781a enumC0781a) {
        Intrinsics.checkNotNullParameter(str, "codeVerifier");
        Intrinsics.checkNotNullParameter(enumC0781a, "codeChallengeMethod");
        if (!d(str)) {
            throw new R1.j("Invalid Code Verifier.");
        }
        if (enumC0781a == EnumC0781a.f11314b) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(Charsets.e);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String encodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            Intrinsics.c(encodeToString);
            return encodeToString;
        } catch (Exception e5) {
            throw new R1.j(e5);
        }
    }

    public static final String c() {
        int i5 = kotlin.ranges.d.i(new IntRange(43, 128), kotlin.random.c.a);
        List b02 = CollectionsKt.b0(CollectionsKt.b0(CollectionsKt.b0(CollectionsKt.b0(CollectionsKt.a0(CollectionsKt.Z(new kotlin.ranges.b('a', 'z'), new kotlin.ranges.b('A', 'Z')), new kotlin.ranges.b('0', '9')), '-'), '.'), '_'), '~');
        ArrayList arrayList = new ArrayList(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            Character ch = (Character) CollectionsKt.c0(b02, kotlin.random.c.a);
            ch.charValue();
            arrayList.add(ch);
        }
        return CollectionsKt.V(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static final boolean d(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").h(str);
    }
}
