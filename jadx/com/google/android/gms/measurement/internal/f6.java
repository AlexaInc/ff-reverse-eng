package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.text.TextUtils;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f6 extends AbstractC1396v3 {

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f16176i = {"firebase_", "google_", "ga_"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f16177j = {"_err"};

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f16178k = 0;

    /* renamed from: c, reason: collision with root package name */
    private SecureRandom f16179c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicLong f16180d;

    /* renamed from: e, reason: collision with root package name */
    private int f16181e;

    /* renamed from: f, reason: collision with root package name */
    private A0.a f16182f;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f16183g;

    /* renamed from: h, reason: collision with root package name */
    private Integer f16184h;

    f6(X2 x22) {
        super(x22);
        this.f16184h = null;
        this.f16180d = new AtomicLong(0L);
    }

    public static void B(C1397v4 c1397v4, Bundle bundle, boolean z5) {
        if (bundle != null && c1397v4 != null) {
            if (!bundle.containsKey("_sc") || z5) {
                String str = c1397v4.f16625a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = c1397v4.f16626b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", c1397v4.f16627c);
                return;
            }
            z5 = false;
        }
        if (bundle != null && c1397v4 == null && z5) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    static long B0(byte[] bArr) {
        AbstractC2546k.l(bArr);
        int length = bArr.length;
        int i5 = 0;
        AbstractC2546k.p(length > 0);
        long j5 = 0;
        for (int i6 = length - 1; i6 >= 0 && i6 >= bArr.length - 8; i6--) {
            j5 += (bArr[i6] & 255) << i5;
            i5 += 8;
        }
        return j5;
    }

    private final int P(String str) {
        if ("_ldl".equals(str)) {
            this.f16617a.B();
            return 2048;
        }
        if ("_id".equals(str)) {
            this.f16617a.B();
            return 256;
        }
        if ("_lgclid".equals(str)) {
            this.f16617a.B();
            return 100;
        }
        this.f16617a.B();
        return 36;
    }

    private final Object Q(int i5, Object obj, boolean z5, boolean z6, String str) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Long) {
            return obj;
        }
        if (obj instanceof Double) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return u(obj.toString(), i5, z5);
        }
        if (!z6 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle F02 = F0((Bundle) parcelable, null);
                if (!F02.isEmpty()) {
                    arrayList.add(F02);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    private static boolean R(String str, String[] strArr) {
        AbstractC2546k.l(strArr);
        for (String str2 : strArr) {
            if (Objects.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    static boolean h0(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static boolean i0(String str) {
        AbstractC2546k.f(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    static boolean j0(Context context) {
        ActivityInfo receiverInfo;
        AbstractC2546k.l(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean k0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean l0(Context context, boolean z5) {
        AbstractC2546k.l(context);
        return Build.VERSION.SDK_INT >= 24 ? k0(context, "com.google.android.gms.measurement.AppMeasurementJobService") : k0(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    public static boolean m0(String str) {
        return !f16177j[0].equals(str);
    }

    static final boolean r0(Bundle bundle, int i5) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i5);
        return true;
    }

    static MessageDigest w() {
        MessageDigest messageDigest;
        for (int i5 = 0; i5 < 2; i5++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static ArrayList y(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzai zzaiVar = (zzai) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzaiVar.f16706a);
            bundle.putString("origin", zzaiVar.f16707b);
            bundle.putLong("creation_timestamp", zzaiVar.f16709d);
            bundle.putString("name", zzaiVar.f16708c.f16736b);
            r4.G.b(bundle, AbstractC2546k.l(zzaiVar.f16708c.I2()));
            bundle.putBoolean("active", zzaiVar.f16710e);
            String str = zzaiVar.f16711f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzbh zzbhVar = zzaiVar.f16712g;
            if (zzbhVar != null) {
                bundle.putString("timed_out_event_name", zzbhVar.f16719a);
                zzbf zzbfVar = zzbhVar.f16720b;
                if (zzbfVar != null) {
                    bundle.putBundle("timed_out_event_params", zzbfVar.J2());
                }
            }
            bundle.putLong("trigger_timeout", zzaiVar.f16713h);
            zzbh zzbhVar2 = zzaiVar.f16714i;
            if (zzbhVar2 != null) {
                bundle.putString("triggered_event_name", zzbhVar2.f16719a);
                zzbf zzbfVar2 = zzbhVar2.f16720b;
                if (zzbfVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzbfVar2.J2());
                }
            }
            bundle.putLong("triggered_timestamp", zzaiVar.f16708c.f16737c);
            bundle.putLong("time_to_live", zzaiVar.f16715j);
            zzbh zzbhVar3 = zzaiVar.f16716k;
            if (zzbhVar3 != null) {
                bundle.putString("expired_event_name", zzbhVar3.f16719a);
                zzbf zzbfVar3 = zzbhVar3.f16720b;
                if (zzbfVar3 != null) {
                    bundle.putBundle("expired_event_params", zzbfVar3.J2());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    final void A(Bundle bundle, int i5, String str, Object obj) {
        if (r0(bundle, i5)) {
            this.f16617a.B();
            bundle.putString("_ev", u(str, 40, true));
            if (obj != null) {
                AbstractC2546k.l(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", obj.toString().length());
                }
            }
        }
    }

    final long A0() {
        int extensionVersion;
        long j5;
        h();
        if (!T(this.f16617a.D().t())) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT < 30) {
            j5 = 4;
        } else {
            extensionVersion = SdkExtensions.getExtensionVersion(30);
            if (extensionVersion < 4) {
                j5 = 8;
            } else {
                X2 x22 = this.f16617a;
                int x02 = x0();
                x22.B();
                j5 = x02 < ((Integer) AbstractC1298h2.f16287l0.a(null)).intValue() ? 16L : 0L;
            }
        }
        if (!b0("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")) {
            j5 |= 2;
        }
        if (j5 == 0 && !a0()) {
            j5 = 64;
        }
        if (j5 == 0) {
            return 1L;
        }
        return j5;
    }

    final void C(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.f16617a.Q().G(bundle, str, bundle2.get(str));
            }
        }
    }

    public final long C0() {
        long andIncrement;
        long j5;
        AtomicLong atomicLong = this.f16180d;
        if (atomicLong.get() != 0) {
            AtomicLong atomicLong2 = this.f16180d;
            synchronized (atomicLong2) {
                atomicLong2.compareAndSet(-1L, 1L);
                andIncrement = atomicLong2.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (atomicLong) {
            long nextLong = new Random(System.nanoTime() ^ this.f16617a.d().a()).nextLong();
            int i5 = this.f16181e + 1;
            this.f16181e = i5;
            j5 = nextLong + i5;
        }
        return j5;
    }

    final void D(Parcelable[] parcelableArr, int i5) {
        AbstractC2546k.l(parcelableArr);
        for (Parcelable parcelable : parcelableArr) {
            Bundle bundle = (Bundle) parcelable;
            int i6 = 0;
            boolean z5 = false;
            for (String str : new TreeSet(bundle.keySet())) {
                if (i0(str) && !R(str, r4.K.f22941d) && (i6 = i6 + 1) > i5) {
                    X2 x22 = this.f16617a;
                    if (!x22.B().P(null, AbstractC1298h2.f16309s1) || !z5) {
                        x22.b().s().c("Param can't contain more than " + i5 + " item-scoped custom parameters", x22.F().e(str), x22.F().b(bundle));
                    }
                    r0(bundle, 28);
                    bundle.remove(str);
                    z5 = true;
                }
            }
        }
    }

    public final long D0(long j5, long j6) {
        return (j5 + (j6 * 60000)) / 86400000;
    }

    final void E(C1388u2 c1388u2, int i5) {
        Bundle bundle = c1388u2.f16616d;
        int i6 = 0;
        boolean z5 = false;
        for (String str : new TreeSet(bundle.keySet())) {
            if (i0(str) && (i6 = i6 + 1) > i5) {
                X2 x22 = this.f16617a;
                if (!x22.B().P(null, AbstractC1298h2.f16309s1) || !z5) {
                    x22.b().s().c("Event can't contain more than " + i5 + " params", x22.F().d(c1388u2.f16613a), x22.F().b(bundle));
                    r0(bundle, 5);
                }
                bundle.remove(str);
                z5 = true;
            }
        }
    }

    final Bundle E0(Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                str = uri.getQueryParameter("utm_campaign");
                str2 = uri.getQueryParameter("utm_source");
                str3 = uri.getQueryParameter("utm_medium");
                str4 = uri.getQueryParameter("gclid");
                str5 = uri.getQueryParameter("gbraid");
                str6 = uri.getQueryParameter("utm_id");
                str7 = uri.getQueryParameter("dclid");
                str8 = uri.getQueryParameter("srsltid");
                str9 = uri.getQueryParameter("sfmc_id");
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
                str7 = null;
                str8 = null;
                str9 = null;
            }
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && TextUtils.isEmpty(str9)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (TextUtils.isEmpty(str)) {
                str10 = "sfmc_id";
            } else {
                str10 = "sfmc_id";
                bundle.putString("campaign", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("source", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString("medium", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("gclid", str4);
            }
            if (!TextUtils.isEmpty(str5)) {
                bundle.putString("gbraid", str5);
            }
            String queryParameter = uri.getQueryParameter("gad_source");
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString("gad_source", queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString("term", queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString("content", queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter("aclid");
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("aclid", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("cp1");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("cp1", queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("anid", queryParameter6);
            }
            if (!TextUtils.isEmpty(str6)) {
                bundle.putString("campaign_id", str6);
            }
            if (!TextUtils.isEmpty(str7)) {
                bundle.putString("dclid", str7);
            }
            String queryParameter7 = uri.getQueryParameter("utm_source_platform");
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString("source_platform", queryParameter7);
            }
            String queryParameter8 = uri.getQueryParameter("utm_creative_format");
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString("creative_format", queryParameter8);
            }
            String queryParameter9 = uri.getQueryParameter("utm_marketing_tactic");
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("marketing_tactic", queryParameter9);
            }
            if (!TextUtils.isEmpty(str8)) {
                bundle.putString("srsltid", str8);
            }
            if (!TextUtils.isEmpty(str9)) {
                bundle.putString(str10, str9);
            }
            return bundle;
        } catch (UnsupportedOperationException e5) {
            this.f16617a.b().w().b("Install referrer url isn't a hierarchical URI", e5);
            return null;
        }
    }

    final void F(e6 e6Var, String str, int i5, String str2, String str3, int i6) {
        Bundle bundle = new Bundle();
        r0(bundle, i5);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i5 == 6 || i5 == 7 || i5 == 2) {
            bundle.putLong("_el", i6);
        }
        e6Var.a(str, "_err", bundle);
    }

    final Bundle F0(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object r5 = r(str2, bundle.get(str2));
                if (r5 == null) {
                    X2 x22 = this.f16617a;
                    x22.b().x().b("Param value can't be null", x22.F().e(str2));
                } else {
                    G(bundle2, str2, r5);
                }
            }
        }
        return bundle2;
    }

    final void G(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            String simpleName = obj != null ? obj.getClass().getSimpleName() : null;
            X2 x22 = this.f16617a;
            x22.b().x().c("Not putting event parameter. Invalid value type. name, type", x22.F().e(str), simpleName);
        }
    }

    public final void H(com.google.android.gms.internal.measurement.B0 b02, boolean z5) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z5);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning boolean value to wrapper", e5);
        }
    }

    public final void I(com.google.android.gms.internal.measurement.B0 b02, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning bundle list to wrapper", e5);
        }
    }

    public final void J(com.google.android.gms.internal.measurement.B0 b02, Bundle bundle) {
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning bundle value to wrapper", e5);
        }
    }

    public final void K(com.google.android.gms.internal.measurement.B0 b02, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning byte array to wrapper", e5);
        }
    }

    public final void L(com.google.android.gms.internal.measurement.B0 b02, int i5) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i5);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning int value to wrapper", e5);
        }
    }

    public final void M(com.google.android.gms.internal.measurement.B0 b02, long j5) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j5);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning long value to wrapper", e5);
        }
    }

    public final void N(com.google.android.gms.internal.measurement.B0 b02, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            b02.d(bundle);
        } catch (RemoteException e5) {
            this.f16617a.b().w().b("Error returning string value to wrapper", e5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int O(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Object r16, android.os.Bundle r17, java.util.List r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.f6.O(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    final void S(String str, String str2, String str3, Bundle bundle, List list, boolean z5) {
        int v02;
        String str4;
        int O5;
        List list2 = list;
        if (bundle == null) {
            return;
        }
        X2 x22 = this.f16617a;
        int i5 = true != x22.B().f16617a.Q().g0(231100000, true) ? 0 : 35;
        int i6 = 0;
        boolean z6 = false;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str5)) {
                v02 = !z5 ? v0(str5) : 0;
                if (v02 == 0) {
                    v02 = u0(str5);
                }
            } else {
                v02 = 0;
            }
            if (v02 != 0) {
                A(bundle, v02, str5, v02 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (d0(bundle.get(str5))) {
                    x22.b().x().d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    O5 = 22;
                    str4 = null;
                } else {
                    str4 = null;
                    O5 = O(str, str2, str5, bundle.get(str5), bundle, list2, z5, false);
                }
                if (O5 != 0 && !"_ev".equals(str5)) {
                    A(bundle, O5, str5, bundle.get(str5));
                    bundle.remove(str5);
                } else if (i0(str5) && !R(str5, r4.K.f22941d)) {
                    i6++;
                    if (!g0(231100000, true)) {
                        x22.b().s().c("Item array not supported on client's version of Google Play Services (Android Only)", x22.F().d(str2), x22.F().b(bundle));
                        r0(bundle, 23);
                        bundle.remove(str5);
                    } else if (i6 > i5) {
                        if (!x22.B().P(str4, AbstractC1298h2.f16309s1) || !z6) {
                            x22.b().s().c("Item can't contain more than " + i5 + " item-scoped custom params", x22.F().d(str2), x22.F().b(bundle));
                        }
                        r0(bundle, 28);
                        bundle.remove(str5);
                        list2 = list;
                        z6 = true;
                    }
                }
            }
            list2 = list;
        }
    }

    final boolean T(String str) {
        String str2 = (String) AbstractC1298h2.f16305r0.a(null);
        return str2.equals("*") || Arrays.asList(str2.split(",")).contains(str);
    }

    final boolean U(String str, String str2) {
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16303q1)) {
            if (TextUtils.isEmpty(str)) {
                if (!this.f16617a.q()) {
                    return false;
                }
                x22.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
                return false;
            }
            if (p0(str)) {
                return true;
            }
            if (!this.f16617a.q()) {
                return false;
            }
            x22.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C1381t2.z(str));
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                if (this.f16617a.q()) {
                    x22.b().s().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
                }
                return false;
            }
            if (!p0(str2)) {
                x22.b().s().b("Invalid admob_app_id. Analytics disabled.", C1381t2.z(str2));
                return false;
            }
        } else if (!p0(str)) {
            if (this.f16617a.q()) {
                x22.b().s().b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C1381t2.z(str));
            }
            return false;
        }
        return true;
    }

    final boolean V(String str, int i5, String str2) {
        if (str2 == null) {
            this.f16617a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i5) {
            return true;
        }
        this.f16617a.b().s().d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i5), str2);
        return false;
    }

    final boolean W(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f16617a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        AbstractC2546k.l(str2);
        String[] strArr3 = f16176i;
        for (int i5 = 0; i5 < 3; i5++) {
            if (str2.startsWith(strArr3[i5])) {
                this.f16617a.b().s().c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !R(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && R(str2, strArr2)) {
            return true;
        }
        this.f16617a.b().s().c("Name is reserved. Type, name", str, str2);
        return false;
    }

    final boolean X(String str, String str2, int i5, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String obj2 = obj.toString();
            if (obj2.codePointCount(0, obj2.length()) > i5) {
                this.f16617a.b().x().d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
                return false;
            }
        }
        return true;
    }

    final boolean Y(String str, String str2) {
        if (str2 == null) {
            this.f16617a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f16617a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            if (codePointAt != 95) {
                this.f16617a.b().s().c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            codePointAt = 95;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                this.f16617a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    final boolean Z(String str, String str2) {
        if (str2 == null) {
            this.f16617a.b().s().b("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.f16617a.b().s().b("Name is required and can't be empty. Type", str);
            return false;
        }
        int codePointAt = str2.codePointAt(0);
        if (!Character.isLetter(codePointAt)) {
            this.f16617a.b().s().c("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int charCount = Character.charCount(codePointAt);
        while (charCount < length) {
            int codePointAt2 = str2.codePointAt(charCount);
            if (codePointAt2 != 95 && !Character.isLetterOrDigit(codePointAt2)) {
                this.f16617a.b().s().c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            charCount += Character.charCount(codePointAt2);
        }
        return true;
    }

    final boolean a0() {
        Object e5;
        Integer num;
        if (this.f16183g == null) {
            A0.a p5 = p();
            boolean z5 = false;
            if (p5 == null) {
                return false;
            }
            try {
                num = (Integer) p5.b().get(10000L, TimeUnit.MILLISECONDS);
                if (num != null) {
                    try {
                        if (num.intValue() == 1) {
                            z5 = true;
                        }
                    } catch (InterruptedException e6) {
                        e5 = e6;
                        this.f16617a.b().w().b("Measurement manager api exception", e5);
                        this.f16183g = Boolean.FALSE;
                        this.f16617a.b().v().b("Measurement manager api status result", num);
                        return this.f16183g.booleanValue();
                    } catch (CancellationException e7) {
                        e5 = e7;
                        this.f16617a.b().w().b("Measurement manager api exception", e5);
                        this.f16183g = Boolean.FALSE;
                        this.f16617a.b().v().b("Measurement manager api status result", num);
                        return this.f16183g.booleanValue();
                    } catch (ExecutionException e8) {
                        e5 = e8;
                        this.f16617a.b().w().b("Measurement manager api exception", e5);
                        this.f16183g = Boolean.FALSE;
                        this.f16617a.b().v().b("Measurement manager api status result", num);
                        return this.f16183g.booleanValue();
                    } catch (TimeoutException e9) {
                        e5 = e9;
                        this.f16617a.b().w().b("Measurement manager api exception", e5);
                        this.f16183g = Boolean.FALSE;
                        this.f16617a.b().v().b("Measurement manager api status result", num);
                        return this.f16183g.booleanValue();
                    }
                }
                this.f16183g = Boolean.valueOf(z5);
            } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException e10) {
                e5 = e10;
                num = null;
            }
            this.f16617a.b().v().b("Measurement manager api status result", num);
        }
        return this.f16183g.booleanValue();
    }

    final boolean b0(String str) {
        h();
        X2 x22 = this.f16617a;
        if (I3.e.a(x22.c()).a(str) == 0) {
            return true;
        }
        x22.b().q().b("Permission not granted", str);
        return false;
    }

    final boolean c0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        X2 x22 = this.f16617a;
        String G5 = x22.B().G();
        x22.a();
        return G5.equals(str);
    }

    final boolean d0(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    final boolean e0(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo e5 = I3.e.a(context).e(str, 64);
            if (e5 == null || (signatureArr = e5.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e6) {
            this.f16617a.b().r().b("Package name not found", e6);
            return true;
        } catch (CertificateException e7) {
            this.f16617a.b().r().b("Error obtaining certificate", e7);
            return true;
        }
    }

    final boolean f0() {
        h();
        return A0() == 1;
    }

    public final boolean g0(int i5, boolean z5) {
        Boolean Z4 = this.f16617a.O().Z();
        if (y0() < i5 / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) {
            return (Z4 == null || Z4.booleanValue()) ? false : true;
        }
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final void i() {
        h();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                this.f16617a.b().w().a("Utils falling back to Random for random id");
            }
        }
        this.f16180d.set(nextLong);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final boolean j() {
        return true;
    }

    final boolean n0(String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            AbstractC2546k.l(str);
            if (!str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    final Bundle o(String str, String str2, Bundle bundle, List list, boolean z5) {
        int v02;
        List list2 = list;
        boolean R5 = R(str2, r4.J.f22937d);
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        X2 x22 = this.f16617a;
        int x5 = x22.B().x();
        int i5 = 0;
        boolean z6 = false;
        for (String str3 : new TreeSet(bundle.keySet())) {
            if (list2 == null || !list2.contains(str3)) {
                v02 = !z5 ? v0(str3) : 0;
                if (v02 == 0) {
                    v02 = u0(str3);
                }
            } else {
                v02 = 0;
            }
            if (v02 != 0) {
                A(bundle2, v02, str3, v02 == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int O5 = O(str, str2, str3, bundle.get(str3), bundle2, list2, z5, R5);
                if (O5 == 17) {
                    A(bundle2, 17, str3, Boolean.FALSE);
                } else if (O5 != 0 && !"_ev".equals(str3)) {
                    A(bundle2, O5, O5 == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (i0(str3) && (i5 = i5 + 1) > x5) {
                    if (!x22.B().P(null, AbstractC1298h2.f16309s1) || !z6) {
                        x22.b().s().c("Event can't contain more than " + x5 + " params", x22.F().d(str2), x22.F().b(bundle));
                    }
                    r0(bundle2, 5);
                    bundle2.remove(str3);
                    z6 = true;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    final boolean o0(String str, String str2, String str3, String str4) {
        if (this.f16617a.B().P(null, AbstractC1298h2.f16303q1)) {
            return n0(str, str2);
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            AbstractC2546k.l(str);
            return !str.equals(str2);
        }
        if (isEmpty && isEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (isEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    final A0.a p() {
        if (this.f16182f == null) {
            this.f16182f = A0.a.a(this.f16617a.c());
        }
        return this.f16182f;
    }

    final boolean p0(String str) {
        AbstractC2546k.l(str);
        return str.matches(true != this.f16617a.B().P(null, AbstractC1298h2.f16303q1) ? "^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$" : "^1:\\d+:android:[a-f0-9]+$");
    }

    final zzbh q(String str, String str2, Bundle bundle, String str3, long j5, boolean z5, boolean z6) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (t0(str2) != 0) {
            X2 x22 = this.f16617a;
            x22.b().r().b("Invalid conditional property event name", x22.F().f(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle o5 = o(str, str2, bundle2, com.google.android.gms.common.util.f.a("_o"), true);
        if (z5) {
            o5 = F0(o5, str);
        }
        AbstractC2546k.l(o5);
        return new zzbh(str2, new zzbf(o5), str3, j5);
    }

    final byte[] q0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    final Object r(String str, Object obj) {
        if ("_ev".equals(str)) {
            return Q(this.f16617a.B().w(null, false), obj, true, true, null);
        }
        return Q(h0(str) ? this.f16617a.B().w(null, false) : this.f16617a.B().v(null, false), obj, false, true, null);
    }

    final Object s(String str, Object obj) {
        return "_ldl".equals(str) ? Q(P(str), obj, true, false, null) : Q(P(str), obj, false, false, null);
    }

    final int s0(String str, Object obj) {
        return "_ldl".equals(str) ? X("user property referrer", str, P(str), obj) : X("user property", str, P(str), obj) ? 0 : 7;
    }

    final String t() {
        byte[] bArr = new byte[16];
        x().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final int t0(String str) {
        if (!Y("event", str)) {
            return 2;
        }
        if (!W("event", r4.J.f22934a, r4.J.f22935b, str)) {
            return 13;
        }
        this.f16617a.B();
        return !V("event", 40, str) ? 2 : 0;
    }

    public final String u(String str, int i5, boolean z5) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i5) {
            return str;
        }
        if (z5) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i5))).concat("...");
        }
        return null;
    }

    final int u0(String str) {
        if (!Y("event param", str)) {
            return 3;
        }
        if (!W("event param", null, null, str)) {
            return 14;
        }
        this.f16617a.B();
        return !V("event param", 40, str) ? 3 : 0;
    }

    public final URL v(long j5, String str, String str2, long j6, String str3) {
        try {
            AbstractC2546k.f(str2);
            AbstractC2546k.f(str);
            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 119002L, Integer.valueOf(y0())), str2, str, Long.valueOf(j6));
            if (str.equals(this.f16617a.B().H())) {
                format = format.concat("&ddl_test=1");
            }
            if (!str3.isEmpty()) {
                if (str3.charAt(0) != '&') {
                    format = format.concat("&");
                }
                format = format.concat(str3);
            }
            return new URL(format);
        } catch (IllegalArgumentException e5) {
            e = e5;
            this.f16617a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        } catch (MalformedURLException e6) {
            e = e6;
            this.f16617a.b().r().b("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    final int v0(String str) {
        if (!Z("event param", str)) {
            return 3;
        }
        if (!W("event param", null, null, str)) {
            return 14;
        }
        this.f16617a.B();
        return !V("event param", 40, str) ? 3 : 0;
    }

    final int w0(String str) {
        if (!Y("user property", str)) {
            return 6;
        }
        if (!W("user property", r4.L.f22942a, null, str)) {
            return 15;
        }
        this.f16617a.B();
        return !V("user property", 24, str) ? 6 : 0;
    }

    final SecureRandom x() {
        h();
        if (this.f16179c == null) {
            this.f16179c = new SecureRandom();
        }
        return this.f16179c;
    }

    final int x0() {
        int extensionVersion;
        int extensionVersion2;
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        extensionVersion = SdkExtensions.getExtensionVersion(30);
        if (extensionVersion <= 3) {
            return 0;
        }
        extensionVersion2 = SdkExtensions.getExtensionVersion(1000000);
        return extensionVersion2;
    }

    public final int y0() {
        if (this.f16184h == null) {
            this.f16184h = Integer.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(this.f16617a.c()) / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        }
        return this.f16184h.intValue();
    }

    final void z(Bundle bundle, long j5) {
        long j6 = bundle.getLong("_et");
        if (j6 != 0) {
            this.f16617a.b().w().b("Params already contained engagement", Long.valueOf(j6));
        } else {
            j6 = 0;
        }
        bundle.putLong("_et", j5 + j6);
    }

    public final int z0(int i5) {
        return GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.f16617a.c(), AbstractC0820j.f12944a);
    }
}
