package N6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l implements Z7.w {

    /* renamed from: a, reason: collision with root package name */
    private final S6.j f2904a;

    public l(S6.j userAgent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        this.f2904a = userAgent;
    }

    @Override // Z7.w
    public Z7.D intercept(Z7.w.a chain) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.b(chain.request().i().e("User-Agent", this.f2904a.a()).b());
    }
}
