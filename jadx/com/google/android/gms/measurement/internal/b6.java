package com.google.android.gms.measurement.internal;

import A3.a;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0914b;
import com.google.android.gms.internal.measurement.C0922b7;
import com.google.android.gms.internal.measurement.C0927c3;
import com.google.android.gms.internal.measurement.C0945e3;
import com.google.android.gms.internal.measurement.C1017m3;
import com.google.android.gms.internal.measurement.C1026n3;
import com.google.android.gms.internal.measurement.C1035o3;
import com.google.android.gms.internal.measurement.InterfaceC1100w5;
import com.google.android.gms.internal.measurement.o7;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b6 extends I5 {
    b6(W5 w5) {
        super(w5);
    }

    private static final void A(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] split = str.split(",");
            String str2 = split[0];
            String str3 = split[split.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                y(builder, str3, string, set);
            }
        }
    }

    private static final void B(StringBuilder sb, int i5, String str, C0927c3 c0927c3) {
        if (c0927c3 == null) {
            return;
        }
        x(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (c0927c3.G() != 0) {
            x(sb, 4);
            sb.append("results: ");
            int i6 = 0;
            for (Long l5 : c0927c3.N()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(l5);
                i6 = i7;
            }
            sb.append('\n');
        }
        if (c0927c3.I() != 0) {
            x(sb, 4);
            sb.append("status: ");
            int i8 = 0;
            for (Long l6 : c0927c3.P()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(l6);
                i8 = i9;
            }
            sb.append('\n');
        }
        if (c0927c3.F() != 0) {
            x(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i10 = 0;
            for (com.google.android.gms.internal.measurement.J2 j22 : c0927c3.M()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb.append(", ");
                }
                sb.append(j22.M() ? Integer.valueOf(j22.F()) : null);
                sb.append(":");
                sb.append(j22.L() ? Long.valueOf(j22.G()) : null);
                i10 = i11;
            }
            sb.append("}\n");
        }
        if (c0927c3.H() != 0) {
            x(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i12 = 0;
            for (C0945e3 c0945e3 : c0927c3.O()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb.append(", ");
                }
                sb.append(c0945e3.N() ? Integer.valueOf(c0945e3.G()) : null);
                sb.append(": [");
                Iterator it = c0945e3.K().iterator();
                int i14 = 0;
                while (it.hasNext()) {
                    long longValue = ((Long) it.next()).longValue();
                    int i15 = i14 + 1;
                    if (i14 != 0) {
                        sb.append(", ");
                    }
                    sb.append(longValue);
                    i14 = i15;
                }
                sb.append("]");
                i12 = i13;
            }
            sb.append("}\n");
        }
        x(sb, 3);
        sb.append("}\n");
    }

    private static final void C(StringBuilder sb, int i5, String str, Object obj) {
        if (obj == null) {
            return;
        }
        x(sb, i5 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static final void D(StringBuilder sb, int i5, String str, com.google.android.gms.internal.measurement.M1 m12) {
        if (m12 == null) {
            return;
        }
        x(sb, i5);
        sb.append(str);
        sb.append(" {\n");
        if (m12.L()) {
            int Q5 = m12.Q();
            C(sb, i5, "comparison_type", Q5 != 1 ? Q5 != 2 ? Q5 != 3 ? Q5 != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (m12.N()) {
            C(sb, i5, "match_as_float", Boolean.valueOf(m12.K()));
        }
        if (m12.M()) {
            C(sb, i5, "comparison_value", m12.H());
        }
        if (m12.P()) {
            C(sb, i5, "min_comparison_value", m12.J());
        }
        if (m12.O()) {
            C(sb, i5, "max_comparison_value", m12.I());
        }
        x(sb, i5);
        sb.append("}\n");
    }

    static int E(com.google.android.gms.internal.measurement.V2 v22, String str) {
        for (int i5 = 0; i5 < v22.U0(); i5++) {
            if (str.equals(v22.f0(i5).L())) {
                return i5;
            }
        }
        return -1;
    }

    static InterfaceC1100w5 M(InterfaceC1100w5 interfaceC1100w5, byte[] bArr) {
        com.google.android.gms.internal.measurement.P4 a5 = com.google.android.gms.internal.measurement.P4.a();
        return a5 != null ? interfaceC1100w5.r(bArr, a5) : interfaceC1100w5.C(bArr);
    }

    static List R(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i5 = 0; i5 < length; i5++) {
            long j5 = 0;
            for (int i6 = 0; i6 < 64; i6++) {
                int i7 = (i5 * 64) + i6;
                if (i7 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i7)) {
                    j5 |= 1 << i6;
                }
            }
            arrayList.add(Long.valueOf(j5));
        }
        return arrayList;
    }

    static boolean V(List list, int i5) {
        if (i5 < list.size() * 64) {
            return ((1 << (i5 % 64)) & ((Long) list.get(i5 / 64)).longValue()) != 0;
        }
        return false;
    }

    static boolean m(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static Bundle[] o(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.P2 p22 = (com.google.android.gms.internal.measurement.P2) it.next();
            if (p22 != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.P2 p23 : p22.N()) {
                    if (p23.c0()) {
                        bundle.putString(p23.L(), p23.M());
                    } else if (p23.a0()) {
                        bundle.putLong(p23.L(), p23.I());
                    } else if (p23.Y()) {
                        bundle.putDouble(p23.L(), p23.F());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    static final void p(com.google.android.gms.internal.measurement.K2 k22, String str, Object obj) {
        List P5 = k22.P();
        int i5 = 0;
        while (true) {
            if (i5 >= P5.size()) {
                i5 = -1;
                break;
            } else if (str.equals(((com.google.android.gms.internal.measurement.P2) P5.get(i5)).L())) {
                break;
            } else {
                i5++;
            }
        }
        com.google.android.gms.internal.measurement.O2 J5 = com.google.android.gms.internal.measurement.P2.J();
        J5.J(str);
        J5.I(((Long) obj).longValue());
        if (i5 >= 0) {
            k22.J(i5, J5);
        } else {
            k22.D(J5);
        }
    }

    static final boolean q(zzbh zzbhVar, zzr zzrVar) {
        AbstractC2546k.l(zzbhVar);
        AbstractC2546k.l(zzrVar);
        return (TextUtils.isEmpty(zzrVar.f16751b) && TextUtils.isEmpty(zzrVar.f16774y)) ? false : true;
    }

    static final Bundle r(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.P2 p22 = (com.google.android.gms.internal.measurement.P2) it.next();
            String L5 = p22.L();
            if (p22.Y()) {
                bundle.putDouble(L5, p22.F());
            } else if (p22.Z()) {
                bundle.putFloat(L5, p22.G());
            } else if (p22.c0()) {
                bundle.putString(L5, p22.M());
            } else if (p22.a0()) {
                bundle.putLong(L5, p22.I());
            }
        }
        return bundle;
    }

    static final com.google.android.gms.internal.measurement.P2 s(com.google.android.gms.internal.measurement.L2 l22, String str) {
        for (com.google.android.gms.internal.measurement.P2 p22 : l22.N()) {
            if (p22.L().equals(str)) {
                return p22;
            }
        }
        return null;
    }

    static final Object t(com.google.android.gms.internal.measurement.L2 l22, String str) {
        com.google.android.gms.internal.measurement.P2 s5 = s(l22, str);
        if (s5 == null) {
            return null;
        }
        if (s5.c0()) {
            return s5.M();
        }
        if (s5.a0()) {
            return Long.valueOf(s5.I());
        }
        if (s5.Y()) {
            return Double.valueOf(s5.F());
        }
        if (s5.H() > 0) {
            return o(s5.N());
        }
        return null;
    }

    static final Object u(com.google.android.gms.internal.measurement.L2 l22, String str, Object obj) {
        Object t5 = t(l22, str);
        return t5 == null ? obj : t5;
    }

    private final void v(StringBuilder sb, int i5, List list) {
        if (list == null) {
            return;
        }
        int i6 = i5 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.P2 p22 = (com.google.android.gms.internal.measurement.P2) it.next();
            if (p22 != null) {
                x(sb, i6);
                sb.append("param {\n");
                C(sb, i6, "name", p22.b0() ? this.f16617a.F().e(p22.L()) : null);
                C(sb, i6, "string_value", p22.c0() ? p22.M() : null);
                C(sb, i6, "int_value", p22.a0() ? Long.valueOf(p22.I()) : null);
                C(sb, i6, "double_value", p22.Y() ? Double.valueOf(p22.F()) : null);
                if (p22.H() > 0) {
                    v(sb, i6, p22.N());
                }
                x(sb, i6);
                sb.append("}\n");
            }
        }
    }

    private final void w(StringBuilder sb, int i5, com.google.android.gms.internal.measurement.I1 i12) {
        String str;
        if (i12 == null) {
            return;
        }
        x(sb, i5);
        sb.append("filter {\n");
        if (i12.M()) {
            C(sb, i5, "complement", Boolean.valueOf(i12.L()));
        }
        if (i12.O()) {
            C(sb, i5, "param_name", this.f16617a.F().e(i12.J()));
        }
        if (i12.P()) {
            int i6 = i5 + 1;
            com.google.android.gms.internal.measurement.S1 I5 = i12.I();
            if (I5 != null) {
                x(sb, i6);
                sb.append("string_filter {\n");
                if (I5.N()) {
                    switch (I5.O()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    C(sb, i6, "match_type", str);
                }
                if (I5.M()) {
                    C(sb, i6, "expression", I5.I());
                }
                if (I5.L()) {
                    C(sb, i6, "case_sensitive", Boolean.valueOf(I5.K()));
                }
                if (I5.F() > 0) {
                    x(sb, i5 + 2);
                    sb.append("expression_list {\n");
                    for (String str2 : I5.J()) {
                        x(sb, i5 + 3);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                x(sb, i6);
                sb.append("}\n");
            }
        }
        if (i12.N()) {
            D(sb, i5 + 1, "number_filter", i12.H());
        }
        x(sb, i5);
        sb.append("}\n");
    }

    private static final void x(StringBuilder sb, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append("  ");
        }
    }

    private static final void y(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    private static final String z(boolean z5, boolean z6, boolean z7) {
        StringBuilder sb = new StringBuilder();
        if (z5) {
            sb.append("Dynamic ");
        }
        if (z6) {
            sb.append("Sequence ");
        }
        if (z7) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    final long F(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return G(str.getBytes(Charset.forName("UTF-8")));
    }

    final long G(byte[] bArr) {
        AbstractC2546k.l(bArr);
        X2 x22 = this.f16617a;
        x22.Q().h();
        MessageDigest w5 = f6.w();
        if (w5 != null) {
            return f6.B0(w5.digest(bArr));
        }
        x22.b().r().a("Failed to get MD5");
        return 0L;
    }

    final Bundle H(Map map, boolean z5) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z5) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList2.add(H((Map) arrayList.get(i5), false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    final Parcelable I(byte[] bArr, Parcelable.Creator creator) {
        Parcelable parcelable = null;
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            try {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                parcelable = (Parcelable) creator.createFromParcel(obtain);
            } catch (a.C0007a unused) {
                this.f16617a.b().r().a("Failed to load parcelable from buffer");
            }
            return parcelable;
        } finally {
            obtain.recycle();
        }
    }

    final zzbh J(C0914b c0914b) {
        Object obj;
        Bundle H5 = H(c0914b.f(), true);
        String obj2 = (!H5.containsKey("_o") || (obj = H5.get("_o")) == null) ? "app" : obj.toString();
        String b5 = r4.J.b(c0914b.e());
        if (b5 == null) {
            b5 = c0914b.e();
        }
        return new zzbh(b5, new zzbf(H5), obj2, c0914b.a());
    }

    final zzov K(String str, com.google.android.gms.internal.measurement.V2 v22, com.google.android.gms.internal.measurement.K2 k22, String str2) {
        int indexOf;
        C0922b7.b();
        X2 x22 = this.f16617a;
        if (!x22.B().P(str, AbstractC1298h2.f16246W0)) {
            return null;
        }
        long a5 = x22.d().a();
        String[] split = x22.B().J(str, AbstractC1298h2.f16313u0).split(",");
        HashSet hashSet = new HashSet(split.length);
        for (String str3 : split) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: ".concat(str3));
            }
        }
        Set unmodifiableSet = DesugarCollections.unmodifiableSet(hashSet);
        W5 w5 = this.f15773b;
        K5 R02 = w5.R0();
        String H5 = R02.f15773b.K0().H(str);
        Uri.Builder builder = new Uri.Builder();
        X2 x23 = R02.f16617a;
        builder.scheme(x23.B().J(str, AbstractC1298h2.f16293n0));
        if (TextUtils.isEmpty(H5)) {
            builder.authority(x23.B().J(str, AbstractC1298h2.f16296o0));
        } else {
            builder.authority(H5 + "." + x23.B().J(str, AbstractC1298h2.f16296o0));
        }
        builder.path(x23.B().J(str, AbstractC1298h2.f16299p0));
        y(builder, "gmp_app_id", v22.k0(), unmodifiableSet);
        x22.B().B();
        y(builder, "gmp_version", String.valueOf(119002L), unmodifiableSet);
        String h02 = v22.h0();
        C1316k B5 = x22.B();
        C1291g2 c1291g2 = AbstractC1298h2.f16252Z0;
        if (B5.P(str, c1291g2) && w5.K0().m(str)) {
            h02 = "";
        }
        y(builder, "app_instance_id", h02, unmodifiableSet);
        y(builder, "rdid", v22.m0(), unmodifiableSet);
        y(builder, "bundle_id", v22.g0(), unmodifiableSet);
        String O5 = k22.O();
        String a6 = r4.J.a(O5);
        if (true != TextUtils.isEmpty(a6)) {
            O5 = a6;
        }
        y(builder, "app_event_name", O5, unmodifiableSet);
        y(builder, "app_version", String.valueOf(v22.S0()), unmodifiableSet);
        String l02 = v22.l0();
        if (x22.B().P(str, c1291g2) && w5.K0().q(str) && !TextUtils.isEmpty(l02) && (indexOf = l02.indexOf(".")) != -1) {
            l02 = l02.substring(0, indexOf);
        }
        y(builder, "os_version", l02, unmodifiableSet);
        y(builder, "timestamp", String.valueOf(k22.A()), unmodifiableSet);
        if (v22.q0()) {
            y(builder, "lat", "1", unmodifiableSet);
        }
        y(builder, "privacy_sandbox_version", String.valueOf(v22.a0()), unmodifiableSet);
        y(builder, "trigger_uri_source", "1", unmodifiableSet);
        y(builder, "trigger_uri_timestamp", String.valueOf(a5), unmodifiableSet);
        y(builder, "request_uuid", str2, unmodifiableSet);
        List<com.google.android.gms.internal.measurement.P2> P5 = k22.P();
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.P2 p22 : P5) {
            String L5 = p22.L();
            if (p22.Y()) {
                bundle.putString(L5, String.valueOf(p22.F()));
            } else if (p22.Z()) {
                bundle.putString(L5, String.valueOf(p22.G()));
            } else if (p22.c0()) {
                bundle.putString(L5, p22.M());
            } else if (p22.a0()) {
                bundle.putString(L5, String.valueOf(p22.I()));
            }
        }
        A(builder, x22.B().J(str, AbstractC1298h2.f16311t0).split("\\|"), bundle, unmodifiableSet);
        List<C1035o3> o02 = v22.o0();
        Bundle bundle2 = new Bundle();
        for (C1035o3 c1035o3 : o02) {
            String L6 = c1035o3.L();
            if (c1035o3.V()) {
                bundle2.putString(L6, String.valueOf(c1035o3.F()));
            } else if (c1035o3.W()) {
                bundle2.putString(L6, String.valueOf(c1035o3.G()));
            } else if (c1035o3.Z()) {
                bundle2.putString(L6, c1035o3.M());
            } else if (c1035o3.X()) {
                bundle2.putString(L6, String.valueOf(c1035o3.H()));
            }
        }
        A(builder, x22.B().J(str, AbstractC1298h2.f16308s0).split("\\|"), bundle2, unmodifiableSet);
        y(builder, "dma", true != v22.p0() ? "0" : "1", unmodifiableSet);
        if (!v22.j0().isEmpty()) {
            y(builder, "dma_cps", v22.j0(), unmodifiableSet);
        }
        if (v22.r0()) {
            com.google.android.gms.internal.measurement.B2 X02 = v22.X0();
            if (!X02.U().isEmpty()) {
                y(builder, "dl_gclid", X02.U(), unmodifiableSet);
            }
            if (!X02.T().isEmpty()) {
                y(builder, "dl_gbraid", X02.T(), unmodifiableSet);
            }
            if (!X02.S().isEmpty()) {
                y(builder, "dl_gs", X02.S(), unmodifiableSet);
            }
            if (X02.N() > 0) {
                y(builder, "dl_ss_ts", String.valueOf(X02.N()), unmodifiableSet);
            }
            if (!X02.X().isEmpty()) {
                y(builder, "mr_gclid", X02.X(), unmodifiableSet);
            }
            if (!X02.W().isEmpty()) {
                y(builder, "mr_gbraid", X02.W(), unmodifiableSet);
            }
            if (!X02.V().isEmpty()) {
                y(builder, "mr_gs", X02.V(), unmodifiableSet);
            }
            if (X02.O() > 0) {
                y(builder, "mr_click_ts", String.valueOf(X02.O()), unmodifiableSet);
            }
        }
        return new zzov(builder.build().toString(), a5, 1);
    }

    final com.google.android.gms.internal.measurement.L2 L(C1420z c1420z) {
        com.google.android.gms.internal.measurement.K2 J5 = com.google.android.gms.internal.measurement.L2.J();
        J5.L(c1420z.f16691e);
        zzbf zzbfVar = c1420z.f16692f;
        B b5 = new B(zzbfVar);
        while (b5.hasNext()) {
            String next = b5.next();
            com.google.android.gms.internal.measurement.O2 J6 = com.google.android.gms.internal.measurement.P2.J();
            J6.J(next);
            Object M22 = zzbfVar.M2(next);
            AbstractC2546k.l(M22);
            T(J6, M22);
            J5.D(J6);
        }
        String str = c1420z.f16689c;
        if (!TextUtils.isEmpty(str) && zzbfVar.M2("_o") == null) {
            com.google.android.gms.internal.measurement.O2 J7 = com.google.android.gms.internal.measurement.P2.J();
            J7.J("_o");
            J7.K(str);
            J5.F((com.google.android.gms.internal.measurement.P2) J7.t());
        }
        return (com.google.android.gms.internal.measurement.L2) J5.t();
    }

    final String N(com.google.android.gms.internal.measurement.U2 u22) {
        com.google.android.gms.internal.measurement.F2 D22;
        if (u22 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (u22.U()) {
            C(sb, 0, "upload_subdomain", u22.L());
        }
        if (u22.T()) {
            C(sb, 0, "sgtm_join_id", u22.K());
        }
        for (com.google.android.gms.internal.measurement.W2 w22 : u22.M()) {
            if (w22 != null) {
                x(sb, 1);
                sb.append("bundle {\n");
                if (w22.x1()) {
                    C(sb, 1, "protocol_version", Integer.valueOf(w22.m2()));
                }
                o7.b();
                X2 x22 = this.f16617a;
                if (x22.B().P(w22.K(), AbstractC1298h2.f16226M0) && w22.A1()) {
                    C(sb, 1, "session_stitching_token", w22.Z());
                }
                C(sb, 1, "platform", w22.X());
                if (w22.s1()) {
                    C(sb, 1, "gmp_version", Long.valueOf(w22.v2()));
                }
                if (w22.G1()) {
                    C(sb, 1, "uploading_gmp_version", Long.valueOf(w22.B2()));
                }
                if (w22.q1()) {
                    C(sb, 1, "dynamite_version", Long.valueOf(w22.t2()));
                }
                if (w22.j1()) {
                    C(sb, 1, "config_version", Long.valueOf(w22.r2()));
                }
                C(sb, 1, "gmp_app_id", w22.U());
                C(sb, 1, "admob_app_id", w22.J());
                C(sb, 1, "app_id", w22.K());
                C(sb, 1, "app_version", w22.N());
                if (w22.f2()) {
                    C(sb, 1, "app_version_major", Integer.valueOf(w22.g1()));
                }
                C(sb, 1, "firebase_instance_id", w22.T());
                if (w22.o1()) {
                    C(sb, 1, "dev_cert_hash", Long.valueOf(w22.s2()));
                }
                C(sb, 1, "app_store", w22.M());
                if (w22.F1()) {
                    C(sb, 1, "upload_timestamp_millis", Long.valueOf(w22.A2()));
                }
                if (w22.C1()) {
                    C(sb, 1, "start_timestamp_millis", Long.valueOf(w22.y2()));
                }
                if (w22.r1()) {
                    C(sb, 1, "end_timestamp_millis", Long.valueOf(w22.u2()));
                }
                if (w22.w1()) {
                    C(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(w22.x2()));
                }
                if (w22.v1()) {
                    C(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(w22.w2()));
                }
                C(sb, 1, "app_instance_id", w22.L());
                C(sb, 1, "resettable_device_id", w22.Y());
                C(sb, 1, "ds_id", w22.S());
                if (w22.u1()) {
                    C(sb, 1, "limited_ad_tracking", Boolean.valueOf(w22.c2()));
                }
                C(sb, 1, "os_version", w22.W());
                C(sb, 1, "device_model", w22.R());
                C(sb, 1, "user_default_language", w22.a0());
                if (w22.E1()) {
                    C(sb, 1, "time_zone_offset_minutes", Integer.valueOf(w22.o2()));
                }
                if (w22.i1()) {
                    C(sb, 1, "bundle_sequential_index", Integer.valueOf(w22.h2()));
                }
                if (w22.n1()) {
                    C(sb, 1, "delivery_index", Integer.valueOf(w22.k2()));
                }
                if (w22.z1()) {
                    C(sb, 1, "service_upload", Boolean.valueOf(w22.d2()));
                }
                C(sb, 1, "health_monitor", w22.V());
                if (w22.y1()) {
                    C(sb, 1, "retry_counter", Integer.valueOf(w22.n2()));
                }
                if (w22.l1()) {
                    C(sb, 1, "consent_signals", w22.P());
                }
                if (w22.t1()) {
                    C(sb, 1, "is_dma_region", Boolean.valueOf(w22.b2()));
                }
                if (w22.m1()) {
                    C(sb, 1, "core_platform_services", w22.Q());
                }
                if (w22.k1()) {
                    C(sb, 1, "consent_diagnostics", w22.O());
                }
                if (w22.D1()) {
                    C(sb, 1, "target_os_version", Long.valueOf(w22.z2()));
                }
                C0922b7.b();
                if (x22.B().P(w22.K(), AbstractC1298h2.f16246W0)) {
                    C(sb, 1, "ad_services_version", Integer.valueOf(w22.f0()));
                    if (w22.g2() && (D22 = w22.D2()) != null) {
                        x(sb, 2);
                        sb.append("attribution_eligibility_status {\n");
                        C(sb, 2, "eligible", Boolean.valueOf(D22.R()));
                        C(sb, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(D22.T()));
                        C(sb, 2, "pre_r", Boolean.valueOf(D22.U()));
                        C(sb, 2, "r_extensions_too_old", Boolean.valueOf(D22.V()));
                        C(sb, 2, "adservices_extension_too_old", Boolean.valueOf(D22.Q()));
                        C(sb, 2, "ad_storage_not_allowed", Boolean.valueOf(D22.P()));
                        C(sb, 2, "measurement_manager_disabled", Boolean.valueOf(D22.S()));
                        x(sb, 2);
                        sb.append("}\n");
                    }
                }
                if (w22.e2()) {
                    com.google.android.gms.internal.measurement.B2 C22 = w22.C2();
                    x(sb, 2);
                    sb.append("ad_campaign_info {\n");
                    if (C22.H()) {
                        C(sb, 2, "deep_link_gclid", C22.U());
                    }
                    if (C22.G()) {
                        C(sb, 2, "deep_link_gbraid", C22.T());
                    }
                    if (C22.F()) {
                        C(sb, 2, "deep_link_gad_source", C22.S());
                    }
                    if (C22.I()) {
                        C(sb, 2, "deep_link_session_millis", Long.valueOf(C22.N()));
                    }
                    if (C22.M()) {
                        C(sb, 2, "market_referrer_gclid", C22.X());
                    }
                    if (C22.L()) {
                        C(sb, 2, "market_referrer_gbraid", C22.W());
                    }
                    if (C22.K()) {
                        C(sb, 2, "market_referrer_gad_source", C22.V());
                    }
                    if (C22.J()) {
                        C(sb, 2, "market_referrer_click_millis", Long.valueOf(C22.O()));
                    }
                    x(sb, 2);
                    sb.append("}\n");
                }
                if (w22.h1()) {
                    C(sb, 1, "batching_timestamp_millis", Long.valueOf(w22.q2()));
                }
                if (w22.B1()) {
                    C1017m3 H5 = w22.H();
                    x(sb, 2);
                    sb.append("sgtm_diagnostics {\n");
                    int L5 = H5.L();
                    C(sb, 2, "upload_type", L5 != 1 ? L5 != 2 ? L5 != 3 ? L5 != 4 ? "SDK_SERVICE_UPLOAD" : "PACKAGE_SERVICE_UPLOAD" : "SDK_CLIENT_UPLOAD" : "GA_UPLOAD" : "UPLOAD_TYPE_UNKNOWN");
                    C(sb, 2, "client_upload_eligibility", H5.G().name());
                    int K5 = H5.K();
                    C(sb, 2, "service_upload_eligibility", K5 != 1 ? K5 != 2 ? K5 != 3 ? K5 != 4 ? K5 != 5 ? "NON_PLAY_MISSING_SGTM_SERVER_URL" : "MISSING_SGTM_PROXY_INFO" : "MISSING_SGTM_SETTINGS" : "NOT_IN_ROLLOUT" : "SERVICE_UPLOAD_ELIGIBLE" : "SERVICE_UPLOAD_ELIGIBILITY_UNKNOWN");
                    x(sb, 2);
                    sb.append("}\n");
                }
                List<C1035o3> d02 = w22.d0();
                if (d02 != null) {
                    for (C1035o3 c1035o3 : d02) {
                        if (c1035o3 != null) {
                            x(sb, 2);
                            sb.append("user_property {\n");
                            C(sb, 2, "set_timestamp_millis", c1035o3.Y() ? Long.valueOf(c1035o3.I()) : null);
                            C(sb, 2, "name", x22.F().f(c1035o3.L()));
                            C(sb, 2, "string_value", c1035o3.M());
                            C(sb, 2, "int_value", c1035o3.X() ? Long.valueOf(c1035o3.H()) : null);
                            C(sb, 2, "double_value", c1035o3.V() ? Double.valueOf(c1035o3.F()) : null);
                            x(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.H2> b02 = w22.b0();
                if (b02 != null) {
                    for (com.google.android.gms.internal.measurement.H2 h22 : b02) {
                        if (h22 != null) {
                            x(sb, 2);
                            sb.append("audience_membership {\n");
                            if (h22.P()) {
                                C(sb, 2, "audience_id", Integer.valueOf(h22.F()));
                            }
                            if (h22.Q()) {
                                C(sb, 2, "new_audience", Boolean.valueOf(h22.O()));
                            }
                            B(sb, 2, "current_data", h22.I());
                            if (h22.R()) {
                                B(sb, 2, "previous_data", h22.J());
                            }
                            x(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.internal.measurement.L2> c02 = w22.c0();
                if (c02 != null) {
                    for (com.google.android.gms.internal.measurement.L2 l22 : c02) {
                        if (l22 != null) {
                            x(sb, 2);
                            sb.append("event {\n");
                            C(sb, 2, "name", x22.F().d(l22.M()));
                            if (l22.Y()) {
                                C(sb, 2, "timestamp_millis", Long.valueOf(l22.I()));
                            }
                            if (l22.X()) {
                                C(sb, 2, "previous_timestamp_millis", Long.valueOf(l22.H()));
                            }
                            if (l22.W()) {
                                C(sb, 2, "count", Integer.valueOf(l22.F()));
                            }
                            if (l22.G() != 0) {
                                v(sb, 2, l22.N());
                            }
                            x(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                x(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("} // End-of-batch\n");
        return sb.toString();
    }

    final String O(com.google.android.gms.internal.measurement.G1 g12) {
        if (g12 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (g12.T()) {
            C(sb, 0, "filter_id", Integer.valueOf(g12.G()));
        }
        C(sb, 0, "event_name", this.f16617a.F().d(g12.L()));
        String z5 = z(g12.P(), g12.Q(), g12.R());
        if (!z5.isEmpty()) {
            C(sb, 0, "filter_type", z5);
        }
        if (g12.S()) {
            D(sb, 1, "event_count_filter", g12.K());
        }
        if (g12.F() > 0) {
            sb.append("  filters {\n");
            Iterator it = g12.M().iterator();
            while (it.hasNext()) {
                w(sb, 2, (com.google.android.gms.internal.measurement.I1) it.next());
            }
        }
        x(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String P(com.google.android.gms.internal.measurement.O1 o12) {
        if (o12 == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (o12.O()) {
            C(sb, 0, "filter_id", Integer.valueOf(o12.F()));
        }
        C(sb, 0, "property_name", this.f16617a.F().f(o12.J()));
        String z5 = z(o12.L(), o12.M(), o12.N());
        if (!z5.isEmpty()) {
            C(sb, 0, "filter_type", z5);
        }
        w(sb, 1, o12.G());
        sb.append("}\n");
        return sb.toString();
    }

    final List Q(List list, List list2) {
        int i5;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f16617a.b().w().b("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    this.f16617a.b().w().c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i6 = size2;
            i5 = size;
            size = i6;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r4 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        r3 = (android.os.Parcelable[]) r3;
        r4 = r3.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r7 >= r4) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r5.add(S((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        r0.put(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        if ((r3 instanceof java.util.ArrayList) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0056, code lost:
    
        r3 = (java.util.ArrayList) r3;
        r4 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r7 >= r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r8 = r3.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0065, code lost:
    
        if ((r8 instanceof android.os.Bundle) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r5.add(S((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if ((r3 instanceof android.os.Bundle) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0077, code lost:
    
        r5.add(S((android.os.Bundle) r3, false));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.Map S(android.os.Bundle r11, boolean r12) {
        /*
            r10 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r11.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r11.get(r2)
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L30
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 != 0) goto L30
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto L2a
            goto L30
        L2a:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L30:
            if (r12 == 0) goto Ld
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            if (r4 == 0) goto L52
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r4 = r3.length
            r7 = 0
        L3e:
            if (r7 >= r4) goto L80
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L4f
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.Map r8 = r10.S(r8, r6)
            r5.add(r8)
        L4f:
            int r7 = r7 + 1
            goto L3e
        L52:
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 == 0) goto L73
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r7 = 0
        L5d:
            if (r7 >= r4) goto L80
            java.lang.Object r8 = r3.get(r7)
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L70
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.Map r8 = r10.S(r8, r6)
            r5.add(r8)
        L70:
            int r7 = r7 + 1
            goto L5d
        L73:
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L80
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.Map r3 = r10.S(r3, r6)
            r5.add(r3)
        L80:
            r0.put(r2, r5)
            goto Ld
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.b6.S(android.os.Bundle, boolean):java.util.Map");
    }

    final void T(com.google.android.gms.internal.measurement.O2 o22, Object obj) {
        AbstractC2546k.l(obj);
        o22.G();
        o22.D();
        o22.B();
        o22.F();
        if (obj instanceof String) {
            o22.K((String) obj);
            return;
        }
        if (obj instanceof Long) {
            o22.I(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            o22.H(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            this.f16617a.b().r().b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.O2 J5 = com.google.android.gms.internal.measurement.P2.J();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.O2 J6 = com.google.android.gms.internal.measurement.P2.J();
                    J6.J(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        J6.I(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        J6.K((String) obj2);
                    } else if (obj2 instanceof Double) {
                        J6.H(((Double) obj2).doubleValue());
                    }
                    J5.A(J6);
                }
                if (J5.x() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.P2) J5.t());
                }
            }
        }
        o22.y(arrayList);
    }

    final void U(C1026n3 c1026n3, Object obj) {
        AbstractC2546k.l(obj);
        c1026n3.A();
        c1026n3.y();
        c1026n3.x();
        if (obj instanceof String) {
            c1026n3.H((String) obj);
            return;
        }
        if (obj instanceof Long) {
            c1026n3.D(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            c1026n3.B(((Double) obj).doubleValue());
        } else {
            this.f16617a.b().r().b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean W(long j5, long j6) {
        return j5 == 0 || j6 <= 0 || Math.abs(this.f16617a.d().a() - j5) > j6;
    }

    @Override // com.google.android.gms.measurement.internal.I5
    protected final boolean l() {
        return false;
    }

    final byte[] n(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e5) {
            this.f16617a.b().r().b("Failed to gzip content", e5);
            throw e5;
        }
    }
}
