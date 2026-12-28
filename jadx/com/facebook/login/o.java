package com.facebook.login;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final a f11363d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Set f11364a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11365b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11366c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ o(java.util.Collection r1, java.lang.String r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L11
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        L11:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.o.<init>(java.util.Collection, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final String a() {
        return this.f11366c;
    }

    public final String b() {
        return this.f11365b;
    }

    public final Set c() {
        return this.f11364a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(Collection collection, String str) {
        this(collection, str, C.c());
        Intrinsics.checkNotNullParameter(str, "nonce");
    }

    public o(Collection collection, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "codeVerifier");
        if (B.a(str) && C.d(str2)) {
            HashSet hashSet = collection != null ? new HashSet(collection) : new HashSet();
            hashSet.add("openid");
            Set unmodifiableSet = DesugarCollections.unmodifiableSet(hashSet);
            Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(...)");
            this.f11364a = unmodifiableSet;
            this.f11365b = str;
            this.f11366c = str2;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
