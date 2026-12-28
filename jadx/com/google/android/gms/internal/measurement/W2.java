package com.google.android.gms.internal.measurement;

import com.appff.haptic.base.Utils;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class W2 extends Z4 implements InterfaceC1116y5 {
    private static final W2 zzb;
    private long zzA;
    private int zzB;
    private boolean zzE;
    private int zzH;
    private int zzI;
    private int zzJ;
    private long zzL;
    private long zzM;
    private int zzP;
    private C0909a3 zzR;
    private long zzT;
    private long zzU;
    private int zzX;
    private boolean zzY;
    private boolean zzaa;
    private R2 zzab;
    private long zzaf;
    private boolean zzag;
    private boolean zzai;
    private int zzak;
    private F2 zzam;
    private int zzan;
    private B2 zzao;
    private C1017m3 zzaq;
    private long zzar;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private int zzr;
    private long zzv;
    private long zzw;
    private boolean zzy;
    private InterfaceC0956f5 zzg = Z4.t();
    private InterfaceC0956f5 zzh = Z4.t();
    private String zzn = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzs = "";
    private String zzt = "";
    private String zzu = "";
    private String zzx = "";
    private String zzz = "";
    private String zzC = "";
    private String zzD = "";
    private InterfaceC0956f5 zzF = Z4.t();
    private String zzG = "";
    private String zzK = "";
    private String zzN = "";
    private String zzO = "";
    private String zzQ = "";
    private InterfaceC0938d5 zzS = Z4.p();
    private String zzV = "";
    private String zzW = "";
    private String zzZ = "";
    private String zzac = "";
    private InterfaceC0956f5 zzad = Z4.t();
    private String zzae = "";
    private String zzah = "";
    private String zzaj = "";
    private String zzal = "";
    private String zzap = "";
    private String zzas = "";

    static {
        W2 w22 = new W2();
        zzb = w22;
        Z4.z(W2.class, w22);
    }

    private W2() {
    }

    static /* synthetic */ void A0(W2 w22, String str) {
        w22.zze |= 268435456;
        w22.zzas = "";
    }

    static /* synthetic */ void B0(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 16777216;
        w22.zzG = str;
    }

    static /* synthetic */ void C0(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 4194304;
        w22.zzD = str;
    }

    static /* synthetic */ void D0(W2 w22, long j5) {
        w22.zzd |= 16384;
        w22.zzv = j5;
    }

    static /* synthetic */ void E0(W2 w22, String str) {
        w22.zzd |= 2097152;
        w22.zzC = str;
    }

    public static V2 F(W2 w22) {
        W4 k5 = zzb.k();
        k5.q(w22);
        return (V2) k5;
    }

    static /* synthetic */ void F0(W2 w22, boolean z5) {
        w22.zze |= 262144;
        w22.zzai = z5;
    }

    public static V2 F2() {
        return (V2) zzb.k();
    }

    static /* synthetic */ void G0(W2 w22, Iterable iterable) {
        w22.i2();
        AbstractC1052q4.f(iterable, w22.zzg);
    }

    static /* synthetic */ void H0(W2 w22, Iterable iterable) {
        InterfaceC0938d5 interfaceC0938d5 = w22.zzS;
        if (!interfaceC0938d5.a()) {
            int size = interfaceC0938d5.size();
            w22.zzS = interfaceC0938d5.o(size + size);
        }
        AbstractC1052q4.f(iterable, w22.zzS);
    }

    static /* synthetic */ void H1(W2 w22, boolean z5) {
        w22.zzd |= 131072;
        w22.zzy = z5;
    }

    static /* synthetic */ void I0(W2 w22, Iterable iterable) {
        InterfaceC0956f5 interfaceC0956f5 = w22.zzad;
        if (!interfaceC0956f5.a()) {
            w22.zzad = Z4.u(interfaceC0956f5);
        }
        AbstractC1052q4.f(iterable, w22.zzad);
    }

    static /* synthetic */ void I1(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 128;
        w22.zzo = str;
    }

    static /* synthetic */ void J0(W2 w22, Iterable iterable) {
        w22.j2();
        AbstractC1052q4.f(iterable, w22.zzh);
    }

    static /* synthetic */ void J1(W2 w22, String str) {
        w22.zzd |= 64;
        w22.zzn = "android";
    }

    static /* synthetic */ void K0(W2 w22, L2 l22) {
        l22.getClass();
        w22.i2();
        w22.zzg.add(l22);
    }

    static /* synthetic */ void K1(W2 w22, C0909a3 c0909a3) {
        c0909a3.getClass();
        w22.zzR = c0909a3;
        w22.zze |= 8;
    }

    static /* synthetic */ void L0(W2 w22, C1035o3 c1035o3) {
        c1035o3.getClass();
        w22.j2();
        w22.zzh.add(c1035o3);
    }

    static /* synthetic */ void L1(W2 w22, long j5) {
        w22.zzd |= 32;
        w22.zzm = j5;
    }

    static /* synthetic */ void M0(W2 w22) {
        w22.zzd &= -262145;
        w22.zzz = zzb.zzz;
    }

    static /* synthetic */ void M1(W2 w22, long j5) {
        w22.zzd |= 16;
        w22.zzl = j5;
    }

    static /* synthetic */ void N1(W2 w22, int i5) {
        w22.zzd |= 1;
        w22.zzf = 1;
    }

    static /* synthetic */ void O0(W2 w22) {
        w22.zzd &= -257;
        w22.zzp = zzb.zzp;
    }

    static /* synthetic */ void O1(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 65536;
        w22.zzx = str;
    }

    static /* synthetic */ void P0(W2 w22) {
        w22.zzd &= Integer.MAX_VALUE;
        w22.zzN = zzb.zzN;
    }

    static /* synthetic */ void P1(W2 w22, int i5) {
        w22.zze |= 2;
        w22.zzP = i5;
    }

    static /* synthetic */ void Q1(W2 w22, boolean z5) {
        w22.zzd |= 8388608;
        w22.zzE = z5;
    }

    static /* synthetic */ void R0(W2 w22) {
        w22.zzd &= -2097153;
        w22.zzC = zzb.zzC;
    }

    static /* synthetic */ void R1(W2 w22, String str) {
        str.getClass();
        w22.zze |= 8192;
        w22.zzac = str;
    }

    static /* synthetic */ void S0(W2 w22) {
        w22.zzd &= -131073;
        w22.zzy = false;
    }

    static /* synthetic */ void S1(W2 w22, C1017m3 c1017m3) {
        w22.zzaq = c1017m3;
        w22.zze |= 67108864;
    }

    static /* synthetic */ void T0(W2 w22) {
        w22.zzd &= -33;
        w22.zzm = 0L;
    }

    static /* synthetic */ void T1(W2 w22, long j5) {
        w22.zzd |= 4;
        w22.zzj = j5;
    }

    static /* synthetic */ void U0(W2 w22) {
        w22.zzd &= -17;
        w22.zzl = 0L;
    }

    static /* synthetic */ void U1(W2 w22, long j5) {
        w22.zze |= 32768;
        w22.zzaf = j5;
    }

    static /* synthetic */ void V0(W2 w22) {
        w22.zzd &= -65537;
        w22.zzx = zzb.zzx;
    }

    static /* synthetic */ void V1(W2 w22, int i5) {
        w22.zzd |= 1024;
        w22.zzr = i5;
    }

    static /* synthetic */ void W0(W2 w22) {
        w22.zze &= -8193;
        w22.zzac = zzb.zzac;
    }

    static /* synthetic */ void W1(W2 w22, long j5) {
        w22.zzd |= 2;
        w22.zzi = j5;
    }

    static /* synthetic */ void X0(W2 w22) {
        w22.zzd &= -268435457;
        w22.zzK = zzb.zzK;
    }

    static /* synthetic */ void X1(W2 w22, long j5) {
        w22.zzd |= 32768;
        w22.zzw = 119002L;
    }

    static /* synthetic */ void Y0(W2 w22) {
        w22.zzd &= -3;
        w22.zzi = 0L;
    }

    static /* synthetic */ void Y1(W2 w22, int i5, C1035o3 c1035o3) {
        c1035o3.getClass();
        w22.j2();
        w22.zzh.set(i5, c1035o3);
    }

    static /* synthetic */ void Z0(W2 w22, int i5) {
        w22.i2();
        w22.zzg.remove(i5);
    }

    static /* synthetic */ void Z1(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 512;
        w22.zzq = str;
    }

    static /* synthetic */ void a1(W2 w22, int i5) {
        w22.j2();
        w22.zzh.remove(i5);
    }

    static /* synthetic */ void b1(W2 w22, B2 b22) {
        b22.getClass();
        w22.zzao = b22;
        w22.zze |= 16777216;
    }

    static /* synthetic */ void c1(W2 w22, int i5) {
        w22.zze |= 1048576;
        w22.zzak = i5;
    }

    static /* synthetic */ void d1(W2 w22, String str) {
        str.getClass();
        w22.zze |= 4;
        w22.zzQ = str;
    }

    static /* synthetic */ void e0(W2 w22, Iterable iterable) {
        InterfaceC0956f5 interfaceC0956f5 = w22.zzF;
        if (!interfaceC0956f5.a()) {
            w22.zzF = Z4.u(interfaceC0956f5);
        }
        AbstractC1052q4.f(iterable, w22.zzF);
    }

    static /* synthetic */ void e1(W2 w22, String str) {
        str.getClass();
        w22.zzd |= Utils.CONTINUOUS_EVENT;
        w22.zzt = str;
    }

    static /* synthetic */ void f1(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 262144;
        w22.zzz = str;
    }

    static /* synthetic */ void g0(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 2048;
        w22.zzs = str;
    }

    static /* synthetic */ void h0(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 8192;
        w22.zzu = str;
    }

    static /* synthetic */ void i0(W2 w22, int i5) {
        w22.zzd |= 33554432;
        w22.zzH = i5;
    }

    private final void i2() {
        InterfaceC0956f5 interfaceC0956f5 = this.zzg;
        if (interfaceC0956f5.a()) {
            return;
        }
        this.zzg = Z4.u(interfaceC0956f5);
    }

    static /* synthetic */ void j0(W2 w22, F2 f22) {
        f22.getClass();
        w22.zzam = f22;
        w22.zze |= 4194304;
    }

    private final void j2() {
        InterfaceC0956f5 interfaceC0956f5 = this.zzh;
        if (interfaceC0956f5.a()) {
            return;
        }
        this.zzh = Z4.u(interfaceC0956f5);
    }

    static /* synthetic */ void k0(W2 w22, long j5) {
        w22.zze |= 134217728;
        w22.zzar = j5;
    }

    static /* synthetic */ void l0(W2 w22, int i5) {
        w22.zzd |= 1048576;
        w22.zzB = i5;
    }

    static /* synthetic */ void m0(W2 w22, long j5) {
        w22.zze |= 32;
        w22.zzU = j5;
    }

    static /* synthetic */ void n0(W2 w22, long j5) {
        w22.zzd |= 536870912;
        w22.zzL = j5;
    }

    static /* synthetic */ void o0(W2 w22, String str) {
        w22.zze |= 131072;
        w22.zzah = str;
    }

    static /* synthetic */ void p0(W2 w22, String str) {
        w22.zze |= 128;
        w22.zzW = str;
    }

    static /* synthetic */ void q0(W2 w22, String str) {
        str.getClass();
        w22.zze |= 524288;
        w22.zzaj = str;
    }

    static /* synthetic */ void r0(W2 w22, int i5) {
        w22.zze |= 8388608;
        w22.zzan = i5;
    }

    static /* synthetic */ void s0(W2 w22, long j5) {
        w22.zzd |= 524288;
        w22.zzA = j5;
    }

    static /* synthetic */ void t0(W2 w22, String str) {
        str.getClass();
        w22.zzd |= 256;
        w22.zzp = str;
    }

    static /* synthetic */ void u0(W2 w22, String str) {
        str.getClass();
        w22.zzd |= Integer.MIN_VALUE;
        w22.zzN = str;
    }

    static /* synthetic */ void v0(W2 w22, long j5) {
        w22.zze |= 16;
        w22.zzT = j5;
    }

    static /* synthetic */ void w0(W2 w22, boolean z5) {
        w22.zze |= 65536;
        w22.zzag = z5;
    }

    static /* synthetic */ void x0(W2 w22, long j5) {
        w22.zzd |= 8;
        w22.zzk = j5;
    }

    static /* synthetic */ void y0(W2 w22, String str) {
        str.getClass();
        w22.zze |= 16384;
        w22.zzae = str;
    }

    static /* synthetic */ void z0(W2 w22, int i5, L2 l22) {
        l22.getClass();
        w22.i2();
        w22.zzg.set(i5, l22);
    }

    public final boolean A1() {
        return (this.zze & 8192) != 0;
    }

    public final long A2() {
        return this.zzi;
    }

    public final boolean B1() {
        return (this.zze & 67108864) != 0;
    }

    public final long B2() {
        return this.zzw;
    }

    public final boolean C1() {
        return (this.zzd & 4) != 0;
    }

    public final B2 C2() {
        B2 b22 = this.zzao;
        return b22 == null ? B2.R() : b22;
    }

    public final boolean D1() {
        return (this.zze & 32768) != 0;
    }

    public final F2 D2() {
        F2 f22 = this.zzam;
        return f22 == null ? F2.H() : f22;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004B\u0000\u0002\u0001SB\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<", new Object[]{"zzd", "zze", "zzf", "zzg", L2.class, "zzh", C1035o3.class, "zzi", "zzj", "zzk", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzl", "zzE", "zzF", H2.class, "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", C1121z2.f14946a, "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i6 == 3) {
            return new W2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new V2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final boolean E1() {
        return (this.zzd & 1024) != 0;
    }

    public final L2 E2(int i5) {
        return (L2) this.zzg.get(i5);
    }

    public final boolean F1() {
        return (this.zzd & 2) != 0;
    }

    public final boolean G1() {
        return (this.zzd & 32768) != 0;
    }

    public final C1017m3 H() {
        C1017m3 c1017m3 = this.zzaq;
        return c1017m3 == null ? C1017m3.I() : c1017m3;
    }

    public final C1035o3 I(int i5) {
        return (C1035o3) this.zzh.get(i5);
    }

    public final String J() {
        return this.zzQ;
    }

    public final String K() {
        return this.zzt;
    }

    public final String L() {
        return this.zzz;
    }

    public final String M() {
        return this.zzs;
    }

    public final String N() {
        return this.zzu;
    }

    public final String O() {
        return this.zzah;
    }

    public final String P() {
        return this.zzW;
    }

    public final String Q() {
        return this.zzaj;
    }

    public final String R() {
        return this.zzp;
    }

    public final String S() {
        return this.zzN;
    }

    public final String T() {
        return this.zzG;
    }

    public final String U() {
        return this.zzD;
    }

    public final String V() {
        return this.zzC;
    }

    public final String W() {
        return this.zzo;
    }

    public final String X() {
        return this.zzn;
    }

    public final String Y() {
        return this.zzx;
    }

    public final String Z() {
        return this.zzac;
    }

    public final String a0() {
        return this.zzq;
    }

    public final boolean a2() {
        return this.zzag;
    }

    public final List b0() {
        return this.zzF;
    }

    public final boolean b2() {
        return this.zzai;
    }

    public final List c0() {
        return this.zzg;
    }

    public final boolean c2() {
        return this.zzy;
    }

    public final List d0() {
        return this.zzh;
    }

    public final boolean d2() {
        return this.zzE;
    }

    public final boolean e2() {
        return (this.zze & 16777216) != 0;
    }

    public final int f0() {
        return this.zzak;
    }

    public final boolean f2() {
        return (this.zzd & 33554432) != 0;
    }

    public final int g1() {
        return this.zzH;
    }

    public final boolean g2() {
        return (this.zze & 4194304) != 0;
    }

    public final boolean h1() {
        return (this.zze & 134217728) != 0;
    }

    public final int h2() {
        return this.zzB;
    }

    public final boolean i1() {
        return (this.zzd & 1048576) != 0;
    }

    public final boolean j1() {
        return (this.zzd & 536870912) != 0;
    }

    public final boolean k1() {
        return (this.zze & 131072) != 0;
    }

    public final int k2() {
        return this.zzan;
    }

    public final boolean l1() {
        return (this.zze & 128) != 0;
    }

    public final int l2() {
        return this.zzg.size();
    }

    public final boolean m1() {
        return (this.zze & 524288) != 0;
    }

    public final int m2() {
        return this.zzf;
    }

    public final boolean n1() {
        return (this.zze & 8388608) != 0;
    }

    public final int n2() {
        return this.zzP;
    }

    public final boolean o1() {
        return (this.zzd & 524288) != 0;
    }

    public final int o2() {
        return this.zzr;
    }

    public final boolean p1() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final int p2() {
        return this.zzh.size();
    }

    public final boolean q1() {
        return (this.zze & 16) != 0;
    }

    public final long q2() {
        return this.zzar;
    }

    public final boolean r1() {
        return (this.zzd & 8) != 0;
    }

    public final long r2() {
        return this.zzL;
    }

    public final boolean s1() {
        return (this.zzd & 16384) != 0;
    }

    public final long s2() {
        return this.zzA;
    }

    public final boolean t1() {
        return (this.zze & 262144) != 0;
    }

    public final long t2() {
        return this.zzT;
    }

    public final boolean u1() {
        return (this.zzd & 131072) != 0;
    }

    public final long u2() {
        return this.zzk;
    }

    public final boolean v1() {
        return (this.zzd & 32) != 0;
    }

    public final long v2() {
        return this.zzv;
    }

    public final boolean w1() {
        return (this.zzd & 16) != 0;
    }

    public final long w2() {
        return this.zzm;
    }

    public final boolean x1() {
        return (this.zzd & 1) != 0;
    }

    public final long x2() {
        return this.zzl;
    }

    public final boolean y1() {
        return (this.zze & 2) != 0;
    }

    public final long y2() {
        return this.zzj;
    }

    public final boolean z1() {
        return (this.zzd & 8388608) != 0;
    }

    public final long z2() {
        return this.zzaf;
    }
}
