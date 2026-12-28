package T3;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u implements a.d.InterfaceC0185a, a.d {

    /* renamed from: e, reason: collision with root package name */
    public final int f2575e;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f2577g;

    /* renamed from: k, reason: collision with root package name */
    public final GoogleSignInAccount f2581k;

    /* renamed from: x, reason: collision with root package name */
    public final String f2585x;

    /* renamed from: y, reason: collision with root package name */
    public final U3.t f2586y;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2571a = false;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2572b = true;

    /* renamed from: c, reason: collision with root package name */
    public final int f2573c = 17;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2574d = false;

    /* renamed from: f, reason: collision with root package name */
    public final String f2576f = null;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f2578h = false;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f2579i = false;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f2580j = false;

    /* renamed from: l, reason: collision with root package name */
    public final String f2582l = null;

    /* renamed from: v, reason: collision with root package name */
    private final int f2583v = 0;

    /* renamed from: w, reason: collision with root package name */
    public final int f2584w = 9;

    /* synthetic */ u(boolean z5, boolean z6, int i5, boolean z7, int i6, String str, ArrayList arrayList, boolean z8, boolean z9, boolean z10, GoogleSignInAccount googleSignInAccount, String str2, int i7, int i8, String str3, U3.t tVar, t tVar2) {
        this.f2575e = i6;
        this.f2577g = arrayList;
        this.f2581k = googleSignInAccount;
        this.f2585x = str3;
        this.f2586y = tVar;
    }

    public static s b() {
        return new s(null);
    }

    @Override // com.google.android.gms.common.api.a.d.InterfaceC0185a
    public final GoogleSignInAccount V0() {
        return this.f2581k;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.games.key.isHeadless", false);
        bundle.putBoolean("com.google.android.gms.games.key.showConnectingPopup", true);
        bundle.putInt("com.google.android.gms.games.key.connectingPopupGravity", 17);
        bundle.putBoolean("com.google.android.gms.games.key.retryingSignIn", false);
        bundle.putInt("com.google.android.gms.games.key.sdkVariant", this.f2575e);
        bundle.putString("com.google.android.gms.games.key.forceResolveAccountKey", null);
        bundle.putStringArrayList("com.google.android.gms.games.key.proxyApis", this.f2577g);
        bundle.putBoolean("com.google.android.gms.games.key.unauthenticated", false);
        bundle.putBoolean("com.google.android.gms.games.key.skipPgaCheck", false);
        bundle.putBoolean("com.google.android.gms.games.key.skipWelcomePopup", false);
        bundle.putParcelable("com.google.android.gms.games.key.googleSignInAccount", this.f2581k);
        bundle.putString("com.google.android.gms.games.key.realClientPackageName", null);
        bundle.putInt("com.google.android.gms.games.key.API_VERSION", 9);
        bundle.putString("com.google.android.gms.games.key.gameRunToken", this.f2585x);
        return bundle;
    }

    public final boolean equals(Object obj) {
        GoogleSignInAccount googleSignInAccount;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        boolean z5 = uVar.f2571a;
        return this.f2575e == uVar.f2575e && this.f2577g.equals(uVar.f2577g) && ((googleSignInAccount = this.f2581k) != null ? googleSignInAccount.equals(uVar.f2581k) : uVar.f2581k == null) && TextUtils.equals(null, null) && AbstractC2544i.a(this.f2585x, uVar.f2585x);
    }

    public final int hashCode() {
        int hashCode = ((this.f2575e + 486741695) * 961) + this.f2577g.hashCode();
        GoogleSignInAccount googleSignInAccount = this.f2581k;
        int hashCode2 = googleSignInAccount == null ? 0 : googleSignInAccount.hashCode();
        int i5 = hashCode * 923521;
        String str = this.f2585x;
        return ((((i5 + hashCode2) * 29791) + 9) * 31) + (str != null ? str.hashCode() : 0);
    }
}
