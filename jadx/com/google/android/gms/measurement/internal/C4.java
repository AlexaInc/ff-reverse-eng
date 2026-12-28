package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdj;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C4 extends Z1 {

    /* renamed from: c, reason: collision with root package name */
    private volatile C1397v4 f15747c;

    /* renamed from: d, reason: collision with root package name */
    private volatile C1397v4 f15748d;

    /* renamed from: e, reason: collision with root package name */
    protected C1397v4 f15749e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f15750f;

    /* renamed from: g, reason: collision with root package name */
    private zzdj f15751g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f15752h;

    /* renamed from: i, reason: collision with root package name */
    private volatile C1397v4 f15753i;

    /* renamed from: j, reason: collision with root package name */
    private C1397v4 f15754j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f15755k;

    /* renamed from: l, reason: collision with root package name */
    private final Object f15756l;

    public C4(X2 x22) {
        super(x22);
        this.f15756l = new Object();
        this.f15750f = new ConcurrentHashMap();
    }

    private final C1397v4 G(zzdj zzdjVar) {
        AbstractC2546k.l(zzdjVar);
        Integer valueOf = Integer.valueOf(zzdjVar.f14959a);
        Map map = this.f15750f;
        C1397v4 c1397v4 = (C1397v4) map.get(valueOf);
        if (c1397v4 == null) {
            C1397v4 c1397v42 = new C1397v4(null, u(zzdjVar.f14960b, "Activity"), this.f16617a.Q().C0());
            map.put(valueOf, c1397v42);
            c1397v4 = c1397v42;
        }
        return this.f15753i != null ? this.f15753i : c1397v4;
    }

    private final void o(String str, C1397v4 c1397v4, boolean z5) {
        C1397v4 c1397v42;
        C1397v4 c1397v43 = this.f15747c == null ? this.f15748d : this.f15747c;
        if (c1397v4.f16626b == null) {
            c1397v42 = new C1397v4(c1397v4.f16625a, str != null ? u(str, "Activity") : null, c1397v4.f16627c, c1397v4.f16629e, c1397v4.f16630f);
        } else {
            c1397v42 = c1397v4;
        }
        this.f15748d = this.f15747c;
        this.f15747c = c1397v42;
        X2 x22 = this.f16617a;
        x22.f().A(new RunnableC1411x4(this, c1397v42, c1397v43, x22.d().c(), z5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(com.google.android.gms.measurement.internal.C1397v4 r15, com.google.android.gms.measurement.internal.C1397v4 r16, long r17, boolean r19, android.os.Bundle r20) {
        /*
            r14 = this;
            r0 = r15
            r1 = r16
            r2 = r17
            r4 = r20
            r14.h()
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2a
            long r7 = r0.f16627c
            long r9 = r1.f16627c
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 != 0) goto L2a
            java.lang.String r7 = r1.f16626b
            java.lang.String r8 = r0.f16626b
            boolean r7 = j$.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L2a
            java.lang.String r7 = r1.f16625a
            java.lang.String r8 = r0.f16625a
            boolean r7 = j$.util.Objects.equals(r7, r8)
            if (r7 != 0) goto L2c
        L2a:
            r7 = 1
            goto L2d
        L2c:
            r7 = 0
        L2d:
            if (r19 == 0) goto L34
            com.google.android.gms.measurement.internal.v4 r8 = r14.f15749e
            if (r8 == 0) goto L34
            r5 = 1
        L34:
            if (r7 == 0) goto Lbf
            if (r4 == 0) goto L3f
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r4)
        L3d:
            r13 = r7
            goto L45
        L3f:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto L3d
        L45:
            com.google.android.gms.measurement.internal.f6.B(r15, r13, r6)
            if (r1 == 0) goto L63
            java.lang.String r4 = r1.f16625a
            if (r4 == 0) goto L53
            java.lang.String r7 = "_pn"
            r13.putString(r7, r4)
        L53:
            java.lang.String r4 = r1.f16626b
            if (r4 == 0) goto L5c
            java.lang.String r7 = "_pc"
            r13.putString(r7, r4)
        L5c:
            long r7 = r1.f16627c
            java.lang.String r1 = "_pi"
            r13.putLong(r1, r7)
        L63:
            r7 = 0
            if (r5 == 0) goto L82
            com.google.android.gms.measurement.internal.X2 r1 = r14.f16617a
            com.google.android.gms.measurement.internal.v5 r1 = r1.P()
            com.google.android.gms.measurement.internal.t5 r1 = r1.f16634f
            long r9 = r1.f16608b
            long r9 = r2 - r9
            r1.f16608b = r2
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto L82
            com.google.android.gms.measurement.internal.X2 r1 = r14.f16617a
            com.google.android.gms.measurement.internal.f6 r1 = r1.Q()
            r1.z(r13, r9)
        L82:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f16617a
            com.google.android.gms.measurement.internal.k r4 = r1.B()
            boolean r4 = r4.R()
            if (r4 != 0) goto L95
            java.lang.String r4 = "_mst"
            r9 = 1
            r13.putLong(r4, r9)
        L95:
            boolean r4 = r0.f16629e
            if (r6 == r4) goto L9c
            java.lang.String r9 = "auto"
            goto L9e
        L9c:
            java.lang.String r9 = "app"
        L9e:
            com.google.android.gms.common.util.e r1 = r1.d()
            long r10 = r1.a()
            if (r4 == 0) goto Lb3
            r19 = r7
            long r7 = r0.f16630f
            int r1 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r1 != 0) goto Lb1
            goto Lb3
        Lb1:
            r11 = r7
            goto Lb4
        Lb3:
            r11 = r10
        Lb4:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f16617a
            java.lang.String r10 = "_vs"
            com.google.android.gms.measurement.internal.n4 r8 = r1.K()
            r8.G(r9, r10, r11, r13)
        Lbf:
            if (r5 == 0) goto Lc6
            com.google.android.gms.measurement.internal.v4 r1 = r14.f15749e
            r14.q(r1, r6, r2)
        Lc6:
            r14.f15749e = r0
            boolean r1 = r0.f16629e
            if (r1 == 0) goto Lce
            r14.f15754j = r0
        Lce:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f16617a
            com.google.android.gms.measurement.internal.h5 r1 = r1.O()
            r1.F(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4.p(com.google.android.gms.measurement.internal.v4, com.google.android.gms.measurement.internal.v4, long, boolean, android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(C1397v4 c1397v4, boolean z5, long j5) {
        X2 x22 = this.f16617a;
        x22.A().n(x22.d().c());
        if (!x22.P().f16634f.d(c1397v4 != null && c1397v4.f16628d, z5, j5) || c1397v4 == null) {
            return;
        }
        c1397v4.f16628d = false;
    }

    static /* bridge */ /* synthetic */ void x(C4 c42, Bundle bundle, C1397v4 c1397v4, C1397v4 c1397v42, long j5) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        c42.p(c1397v4, c1397v42, j5, true, c42.f16617a.Q().o(null, "screen_view", bundle, null, false));
    }

    public final void A(zzdj zzdjVar) {
        synchronized (this.f15756l) {
            try {
                if (Objects.equals(this.f15751g, zzdjVar)) {
                    this.f15751g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f16617a.B().R()) {
            this.f15750f.remove(Integer.valueOf(zzdjVar.f14959a));
        }
    }

    public final void B(zzdj zzdjVar) {
        synchronized (this.f15756l) {
            this.f15755k = false;
            this.f15752h = true;
        }
        X2 x22 = this.f16617a;
        long c5 = x22.d().c();
        if (!x22.B().R()) {
            this.f15747c = null;
            x22.f().A(new RunnableC1425z4(this, c5));
        } else {
            C1397v4 G5 = G(zzdjVar);
            this.f15748d = this.f15747c;
            this.f15747c = null;
            x22.f().A(new A4(this, G5, c5));
        }
    }

    public final void C(zzdj zzdjVar) {
        Object obj = this.f15756l;
        synchronized (obj) {
            this.f15755k = true;
            if (!Objects.equals(zzdjVar, this.f15751g)) {
                synchronized (obj) {
                    this.f15751g = zzdjVar;
                    this.f15752h = false;
                    X2 x22 = this.f16617a;
                    if (x22.B().R()) {
                        this.f15753i = null;
                        x22.f().A(new B4(this));
                    }
                }
            }
        }
        X2 x23 = this.f16617a;
        if (!x23.B().R()) {
            this.f15747c = this.f15753i;
            x23.f().A(new RunnableC1418y4(this));
            return;
        }
        o(zzdjVar.f14960b, G(zzdjVar), false);
        C1400w0 A5 = this.f16617a.A();
        X2 x24 = A5.f16617a;
        x24.f().A(new V(A5, x24.d().c()));
    }

    public final void D(zzdj zzdjVar, Bundle bundle) {
        C1397v4 c1397v4;
        if (!this.f16617a.B().R() || bundle == null || (c1397v4 = (C1397v4) this.f15750f.get(Integer.valueOf(zzdjVar.f14959a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", c1397v4.f16627c);
        bundle2.putString("name", c1397v4.f16625a);
        bundle2.putString("referrer_name", c1397v4.f16626b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void E(zzdj zzdjVar, String str, String str2) {
        X2 x22 = this.f16617a;
        if (!x22.B().R()) {
            x22.b().x().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        C1397v4 c1397v4 = this.f15747c;
        if (c1397v4 == null) {
            x22.b().x().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f15750f;
        Integer valueOf = Integer.valueOf(zzdjVar.f14959a);
        if (map.get(valueOf) == null) {
            x22.b().x().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = u(zzdjVar.f14960b, "Activity");
        }
        String str3 = c1397v4.f16626b;
        String str4 = c1397v4.f16625a;
        boolean equals = Objects.equals(str3, str2);
        boolean equals2 = Objects.equals(str4, str);
        if (equals && equals2) {
            x22.b().x().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > x22.B().v(null, false))) {
            x22.b().x().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > x22.B().v(null, false))) {
            x22.b().x().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        x22.b().v().c("Setting current screen to name, class", str == null ? "null" : str, str2);
        C1397v4 c1397v42 = new C1397v4(str, str2, x22.Q().C0());
        map.put(valueOf, c1397v42);
        o(zzdjVar.f14960b, c1397v42, true);
    }

    public final void F(Bundle bundle, long j5) {
        synchronized (this.f15756l) {
            try {
                if (!this.f15755k) {
                    this.f16617a.b().x().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f16617a.B().v(null, false))) {
                    this.f16617a.b().x().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f16617a.B().v(null, false))) {
                    this.f16617a.b().x().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    zzdj zzdjVar = this.f15751g;
                    string2 = zzdjVar != null ? u(zzdjVar.f14960b, "Activity") : "Activity";
                }
                C1397v4 c1397v4 = this.f15747c;
                if (this.f15752h && c1397v4 != null) {
                    this.f15752h = false;
                    boolean equals = Objects.equals(c1397v4.f16626b, string2);
                    boolean equals2 = Objects.equals(c1397v4.f16625a, string);
                    if (equals && equals2) {
                        this.f16617a.b().x().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                X2 x22 = this.f16617a;
                x22.b().v().c("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                C1397v4 c1397v42 = this.f15747c == null ? this.f15748d : this.f15747c;
                C1397v4 c1397v43 = new C1397v4(string, string2, x22.Q().C0(), true, j5);
                this.f15747c = c1397v43;
                this.f15748d = c1397v42;
                this.f15753i = c1397v43;
                x22.f().A(new RunnableC1404w4(this, bundle, c1397v43, c1397v42, x22.d().c()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    public final C1397v4 s() {
        return this.f15747c;
    }

    public final C1397v4 t(boolean z5) {
        i();
        h();
        if (!z5) {
            return this.f15749e;
        }
        C1397v4 c1397v4 = this.f15749e;
        return c1397v4 != null ? c1397v4 : this.f15754j;
    }

    final String u(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] split = str.split("\\.");
        int length = split.length;
        String str3 = length > 0 ? split[length - 1] : "";
        X2 x22 = this.f16617a;
        return str3.length() > x22.B().v(null, false) ? str3.substring(0, x22.B().v(null, false)) : str3;
    }

    public final void z(zzdj zzdjVar, Bundle bundle) {
        Bundle bundle2;
        if (!this.f16617a.B().R() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f15750f.put(Integer.valueOf(zzdjVar.f14959a), new C1397v4(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }
}
