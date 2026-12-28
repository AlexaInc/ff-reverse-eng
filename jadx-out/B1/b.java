package B1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f123a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f124b;

    public b(@org.jetbrains.annotations.NotNull java.util.List<java.lang.Integer> availablePlatformsToLink, @org.jetbrains.annotations.NotNull java.util.List<B1.a> profiles) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(availablePlatformsToLink, "availablePlatformsToLink");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(profiles, "profiles");
        this.f123a = availablePlatformsToLink;
        this.f124b = profiles;
    }

    public final java.util.List a() {
        return this.f123a;
    }

    public final java.util.List b() {
        return this.f124b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(@org.jetbrains.annotations.NotNull C1.a r5) {
        /*
            r4 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r5.a()
            java.util.List r5 = r5.b()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.v(r5, r2)
            r1.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L1c:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L31
            java.lang.Object r2 = r5.next()
            com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse r2 = (com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse) r2
            B1.a r3 = new B1.a
            r3.<init>(r2)
            r1.add(r3)
            goto L1c
        L31:
            r4.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.b.<init>(C1.a):void");
    }
}
