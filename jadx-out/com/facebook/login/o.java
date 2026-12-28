package com.facebook.login;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    /* renamed from: d, reason: collision with root package name */
    public static final com.facebook.login.o.a f14446d = new com.facebook.login.o.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Set f14447a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f14448b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f14449c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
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

    public final java.lang.String a() {
        return this.f14449c;
    }

    public final java.lang.String b() {
        return this.f14448b;
    }

    public final java.util.Set c() {
        return this.f14447a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(java.util.Collection collection, java.lang.String nonce) {
        this(collection, nonce, com.facebook.login.C.c());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
    }

    public o(java.util.Collection collection, java.lang.String nonce, java.lang.String codeVerifier) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        if (com.facebook.login.B.a(nonce) && com.facebook.login.C.d(codeVerifier)) {
            java.util.HashSet hashSet = collection != null ? new java.util.HashSet(collection) : new java.util.HashSet();
            hashSet.add("openid");
            java.util.Set unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(hashSet);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableSet, "unmodifiableSet(...)");
            this.f14447a = unmodifiableSet;
            this.f14448b = nonce;
            this.f14449c = codeVerifier;
            return;
        }
        throw new java.lang.IllegalArgumentException("Failed requirement.");
    }
}
