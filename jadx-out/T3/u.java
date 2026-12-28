package T3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u implements com.google.android.gms.common.api.a.d.InterfaceC0253a, com.google.android.gms.common.api.a.d {

    /* renamed from: e, reason: collision with root package name */
    public final int f4366e;

    /* renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f4368g;

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.GoogleSignInAccount f4372k;

    /* renamed from: x, reason: collision with root package name */
    public final java.lang.String f4376x;

    /* renamed from: y, reason: collision with root package name */
    public final U3.t f4377y;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4362a = false;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4363b = true;

    /* renamed from: c, reason: collision with root package name */
    public final int f4364c = 17;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4365d = false;

    /* renamed from: f, reason: collision with root package name */
    public final java.lang.String f4367f = null;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f4369h = false;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4370i = false;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f4371j = false;

    /* renamed from: l, reason: collision with root package name */
    public final java.lang.String f4373l = null;

    /* renamed from: v, reason: collision with root package name */
    private final int f4374v = 0;

    /* renamed from: w, reason: collision with root package name */
    public final int f4375w = 9;

    /* synthetic */ u(boolean z9, boolean z10, int i9, boolean z11, int i10, java.lang.String str, java.util.ArrayList arrayList, boolean z12, boolean z13, boolean z14, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, java.lang.String str2, int i11, int i12, java.lang.String str3, U3.t tVar, T3.t tVar2) {
        this.f4366e = i10;
        this.f4368g = arrayList;
        this.f4372k = googleSignInAccount;
        this.f4376x = str3;
        this.f4377y = tVar;
    }

    public static T3.s b() {
        return new T3.s(null);
    }

    @Override // com.google.android.gms.common.api.a.d.InterfaceC0253a
    public final com.google.android.gms.auth.api.signin.GoogleSignInAccount V0() {
        return this.f4372k;
    }

    public final android.os.Bundle a() {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putBoolean("com.google.android.gms.games.key.isHeadless", false);
        bundle.putBoolean("com.google.android.gms.games.key.showConnectingPopup", true);
        bundle.putInt("com.google.android.gms.games.key.connectingPopupGravity", 17);
        bundle.putBoolean("com.google.android.gms.games.key.retryingSignIn", false);
        bundle.putInt("com.google.android.gms.games.key.sdkVariant", this.f4366e);
        bundle.putString("com.google.android.gms.games.key.forceResolveAccountKey", null);
        bundle.putStringArrayList("com.google.android.gms.games.key.proxyApis", this.f4368g);
        bundle.putBoolean("com.google.android.gms.games.key.unauthenticated", false);
        bundle.putBoolean("com.google.android.gms.games.key.skipPgaCheck", false);
        bundle.putBoolean("com.google.android.gms.games.key.skipWelcomePopup", false);
        bundle.putParcelable("com.google.android.gms.games.key.googleSignInAccount", this.f4372k);
        bundle.putString("com.google.android.gms.games.key.realClientPackageName", null);
        bundle.putInt("com.google.android.gms.games.key.API_VERSION", 9);
        bundle.putString("com.google.android.gms.games.key.gameRunToken", this.f4376x);
        return bundle;
    }

    public final boolean equals(java.lang.Object obj) {
        com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof T3.u)) {
            return false;
        }
        T3.u uVar = (T3.u) obj;
        boolean z9 = uVar.f4362a;
        return this.f4366e == uVar.f4366e && this.f4368g.equals(uVar.f4368g) && ((googleSignInAccount = this.f4372k) != null ? googleSignInAccount.equals(uVar.f4372k) : uVar.f4372k == null) && android.text.TextUtils.equals(null, null) && z3.AbstractC3517i.a(this.f4376x, uVar.f4376x);
    }

    public final int hashCode() {
        int hashCode = ((this.f4366e + 486741695) * 961) + this.f4368g.hashCode();
        com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount = this.f4372k;
        int hashCode2 = googleSignInAccount == null ? 0 : googleSignInAccount.hashCode();
        int i9 = hashCode * 923521;
        java.lang.String str = this.f4376x;
        return ((((i9 + hashCode2) * 29791) + 9) * 31) + (str != null ? str.hashCode() : 0);
    }
}
