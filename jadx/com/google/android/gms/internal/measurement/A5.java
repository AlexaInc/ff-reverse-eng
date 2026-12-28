package com.google.android.gms.internal.measurement;

import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A5 implements I5 {

    /* renamed from: l, reason: collision with root package name */
    private static final int[] f14217l = new int[0];

    /* renamed from: m, reason: collision with root package name */
    private static final Unsafe f14218m = V5.l();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f14219a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f14220b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14221c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14222d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1108x5 f14223e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14224f = false;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f14225g;

    /* renamed from: h, reason: collision with root package name */
    private final int f14226h;

    /* renamed from: i, reason: collision with root package name */
    private final int f14227i;

    /* renamed from: j, reason: collision with root package name */
    private final O5 f14228j;

    /* renamed from: k, reason: collision with root package name */
    private final Q4 f14229k;

    private A5(int[] iArr, Object[] objArr, int i5, int i6, InterfaceC1108x5 interfaceC1108x5, boolean z5, int[] iArr2, int i7, int i8, C5 c5, C1001k5 c1001k5, O5 o5, Q4 q42, C1068s5 c1068s5) {
        this.f14219a = iArr;
        this.f14220b = objArr;
        this.f14221c = i5;
        this.f14222d = i6;
        this.f14225g = iArr2;
        this.f14226h = i7;
        this.f14227i = i8;
        this.f14228j = o5;
        this.f14229k = q42;
        this.f14223e = interfaceC1108x5;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.measurement.A5 A(java.lang.Class r32, com.google.android.gms.internal.measurement.InterfaceC1084u5 r33, com.google.android.gms.internal.measurement.C5 r34, com.google.android.gms.internal.measurement.C1001k5 r35, com.google.android.gms.internal.measurement.O5 r36, com.google.android.gms.internal.measurement.Q4 r37, com.google.android.gms.internal.measurement.C1068s5 r38) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.A5.A(java.lang.Class, com.google.android.gms.internal.measurement.u5, com.google.android.gms.internal.measurement.C5, com.google.android.gms.internal.measurement.k5, com.google.android.gms.internal.measurement.O5, com.google.android.gms.internal.measurement.Q4, com.google.android.gms.internal.measurement.s5):com.google.android.gms.internal.measurement.A5");
    }

    private static double B(Object obj, long j5) {
        return ((Double) V5.k(obj, j5)).doubleValue();
    }

    private static float C(Object obj, long j5) {
        return ((Float) V5.k(obj, j5)).floatValue();
    }

    private static int D(Object obj, long j5) {
        return ((Integer) V5.k(obj, j5)).intValue();
    }

    private final int E(int i5) {
        return this.f14219a[i5 + 2];
    }

    private final int F(int i5, int i6) {
        int[] iArr = this.f14219a;
        int length = (iArr.length / 3) - 1;
        while (i6 <= length) {
            int i7 = (length + i6) >>> 1;
            int i8 = i7 * 3;
            int i9 = iArr[i8];
            if (i5 == i9) {
                return i8;
            }
            if (i5 < i9) {
                length = i7 - 1;
            } else {
                i6 = i7 + 1;
            }
        }
        return -1;
    }

    private static int G(int i5) {
        return (i5 >>> 20) & Utils.MAX_STRENGTH_VALUE;
    }

    private final int H(int i5) {
        return this.f14219a[i5 + 1];
    }

    private static long I(Object obj, long j5) {
        return ((Long) V5.k(obj, j5)).longValue();
    }

    private final InterfaceC0929c5 J(int i5) {
        int i6 = i5 / 3;
        return (InterfaceC0929c5) this.f14220b[i6 + i6 + 1];
    }

    private final I5 K(int i5) {
        Object[] objArr = this.f14220b;
        int i6 = i5 / 3;
        int i7 = i6 + i6;
        I5 i52 = (I5) objArr[i7];
        if (i52 != null) {
            return i52;
        }
        I5 b5 = F5.a().b((Class) objArr[i7 + 1]);
        objArr[i7] = b5;
        return b5;
    }

    private final Object L(int i5) {
        int i6 = i5 / 3;
        return this.f14220b[i6 + i6];
    }

    private final Object M(Object obj, int i5) {
        I5 K5 = K(i5);
        int H5 = H(i5) & 1048575;
        if (!r(obj, i5)) {
            return K5.b();
        }
        Object object = f14218m.getObject(obj, H5);
        if (u(object)) {
            return object;
        }
        Object b5 = K5.b();
        if (object != null) {
            K5.f(b5, object);
        }
        return b5;
    }

    private final Object N(Object obj, int i5, int i6) {
        I5 K5 = K(i6);
        if (!v(obj, i5, i6)) {
            return K5.b();
        }
        Object object = f14218m.getObject(obj, H(i6) & 1048575);
        if (u(object)) {
            return object;
        }
        Object b5 = K5.b();
        if (object != null) {
            K5.f(b5, object);
        }
        return b5;
    }

    private static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void j(Object obj) {
        if (!u(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void k(Object obj, Object obj2, int i5) {
        if (r(obj2, i5)) {
            int H5 = H(i5) & 1048575;
            Unsafe unsafe = f14218m;
            long j5 = H5;
            Object object = unsafe.getObject(obj2, j5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f14219a[i5] + " is present but null: " + obj2.toString());
            }
            I5 K5 = K(i5);
            if (!r(obj, i5)) {
                if (u(object)) {
                    Object b5 = K5.b();
                    K5.f(b5, object);
                    unsafe.putObject(obj, j5, b5);
                } else {
                    unsafe.putObject(obj, j5, object);
                }
                m(obj, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, j5);
            if (!u(object2)) {
                Object b6 = K5.b();
                K5.f(b6, object2);
                unsafe.putObject(obj, j5, b6);
                object2 = b6;
            }
            K5.f(object2, object);
        }
    }

    private final void l(Object obj, Object obj2, int i5) {
        int[] iArr = this.f14219a;
        int i6 = iArr[i5];
        if (v(obj2, i6, i5)) {
            int H5 = H(i5) & 1048575;
            Unsafe unsafe = f14218m;
            long j5 = H5;
            Object object = unsafe.getObject(obj2, j5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i5] + " is present but null: " + obj2.toString());
            }
            I5 K5 = K(i5);
            if (!v(obj, i6, i5)) {
                if (u(object)) {
                    Object b5 = K5.b();
                    K5.f(b5, object);
                    unsafe.putObject(obj, j5, b5);
                } else {
                    unsafe.putObject(obj, j5, object);
                }
                n(obj, i6, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, j5);
            if (!u(object2)) {
                Object b6 = K5.b();
                K5.f(b6, object2);
                unsafe.putObject(obj, j5, b6);
                object2 = b6;
            }
            K5.f(object2, object);
        }
    }

    private final void m(Object obj, int i5) {
        int E5 = E(i5);
        long j5 = 1048575 & E5;
        if (j5 == 1048575) {
            return;
        }
        V5.v(obj, j5, (1 << (E5 >>> 20)) | V5.h(obj, j5));
    }

    private final void n(Object obj, int i5, int i6) {
        V5.v(obj, E(i6) & 1048575, i5);
    }

    private final void o(Object obj, int i5, Object obj2) {
        f14218m.putObject(obj, H(i5) & 1048575, obj2);
        m(obj, i5);
    }

    private final void p(Object obj, int i5, int i6, Object obj2) {
        f14218m.putObject(obj, H(i6) & 1048575, obj2);
        n(obj, i5, i6);
    }

    private final boolean q(Object obj, Object obj2, int i5) {
        return r(obj, i5) == r(obj2, i5);
    }

    private final boolean r(Object obj, int i5) {
        int E5 = E(i5);
        long j5 = E5 & 1048575;
        if (j5 != 1048575) {
            return (V5.h(obj, j5) & (1 << (E5 >>> 20))) != 0;
        }
        int H5 = H(i5);
        long j6 = H5 & 1048575;
        switch (G(H5)) {
            case 0:
                return Double.doubleToRawLongBits(V5.f(obj, j6)) != 0;
            case 1:
                return Float.floatToRawIntBits(V5.g(obj, j6)) != 0;
            case 2:
                return V5.i(obj, j6) != 0;
            case 3:
                return V5.i(obj, j6) != 0;
            case 4:
                return V5.h(obj, j6) != 0;
            case 5:
                return V5.i(obj, j6) != 0;
            case 6:
                return V5.h(obj, j6) != 0;
            case 7:
                return V5.B(obj, j6);
            case 8:
                Object k5 = V5.k(obj, j6);
                if (k5 instanceof String) {
                    return !((String) k5).isEmpty();
                }
                if (k5 instanceof E4) {
                    return !E4.f14257b.equals(k5);
                }
                throw new IllegalArgumentException();
            case 9:
                return V5.k(obj, j6) != null;
            case 10:
                return !E4.f14257b.equals(V5.k(obj, j6));
            case 11:
                return V5.h(obj, j6) != 0;
            case 12:
                return V5.h(obj, j6) != 0;
            case 13:
                return V5.h(obj, j6) != 0;
            case 14:
                return V5.i(obj, j6) != 0;
            case 15:
                return V5.h(obj, j6) != 0;
            case 16:
                return V5.i(obj, j6) != 0;
            case 17:
                return V5.k(obj, j6) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean s(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? r(obj, i5) : (i7 & i8) != 0;
    }

    private static boolean t(Object obj, int i5, I5 i52) {
        return i52.a(V5.k(obj, i5 & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Z4) {
            return ((Z4) obj).B();
        }
        return true;
    }

    private final boolean v(Object obj, int i5, int i6) {
        return V5.h(obj, (long) (E(i6) & 1048575)) == i5;
    }

    private static boolean w(Object obj, long j5) {
        return ((Boolean) V5.k(obj, j5)).booleanValue();
    }

    private static final void x(int i5, Object obj, Z5 z5) {
        if (obj instanceof String) {
            z5.h(i5, (String) obj);
        } else {
            z5.J(i5, (E4) obj);
        }
    }

    static P5 z(Object obj) {
        Z4 z42 = (Z4) obj;
        P5 p5 = z42.zzc;
        if (p5 != P5.c()) {
            return p5;
        }
        P5 f5 = P5.f();
        z42.zzc = f5;
        return f5;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean a(Object obj) {
        int i5;
        int i6;
        int i7;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < this.f14226h) {
            int[] iArr = this.f14225g;
            int[] iArr2 = this.f14219a;
            int i11 = iArr[i10];
            int i12 = iArr2[i11];
            int H5 = H(i11);
            int i13 = iArr2[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i8) {
                if (i14 != 1048575) {
                    i9 = f14218m.getInt(obj, i14);
                }
                i5 = i9;
                i8 = i14;
            } else {
                i5 = i9;
            }
            if ((268435456 & H5) != 0) {
                i6 = i11;
                i7 = i8;
                if (!s(obj, i6, i7, i5, i15)) {
                    return false;
                }
            } else {
                i6 = i11;
                i7 = i8;
            }
            int G5 = G(H5);
            if (G5 != 9 && G5 != 17) {
                if (G5 != 27) {
                    if (G5 == 60 || G5 == 68) {
                        if (v(obj, i12, i6) && !t(obj, H5, K(i6))) {
                            return false;
                        }
                    } else if (G5 != 49) {
                        if (G5 == 50 && !((C1060r5) V5.k(obj, H5 & 1048575)).isEmpty()) {
                            android.support.v4.media.session.b.a(L(i6));
                            throw null;
                        }
                    }
                }
                List list = (List) V5.k(obj, H5 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    I5 K5 = K(i6);
                    for (int i16 = 0; i16 < list.size(); i16++) {
                        if (!K5.a(list.get(i16))) {
                            return false;
                        }
                    }
                }
            } else if (s(obj, i6, i7, i5, i15) && !t(obj, H5, K(i6))) {
                return false;
            }
            i10++;
            i8 = i7;
            i9 = i5;
        }
        if (!this.f14224f) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final Object b() {
        return ((Z4) this.f14223e).o();
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final int c(Object obj) {
        int i5;
        long doubleToLongBits;
        int i6;
        int floatToIntBits;
        int i7;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.f14219a;
            if (i8 >= iArr.length) {
                int hashCode = (i9 * 53) + ((Z4) obj).zzc.hashCode();
                if (!this.f14224f) {
                    return hashCode;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int H5 = H(i8);
            int i10 = 1048575 & H5;
            int G5 = G(H5);
            int i11 = iArr[i8];
            long j5 = i10;
            int i12 = 37;
            switch (G5) {
                case 0:
                    i5 = i9 * 53;
                    doubleToLongBits = Double.doubleToLongBits(V5.f(obj, j5));
                    byte[] bArr = AbstractC0965g5.f14634b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i6 = i9 * 53;
                    floatToIntBits = Float.floatToIntBits(V5.g(obj, j5));
                    i9 = i6 + floatToIntBits;
                    break;
                case 2:
                    i5 = i9 * 53;
                    doubleToLongBits = V5.i(obj, j5);
                    byte[] bArr2 = AbstractC0965g5.f14634b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i5 = i9 * 53;
                    doubleToLongBits = V5.i(obj, j5);
                    byte[] bArr3 = AbstractC0965g5.f14634b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i6 = i9 * 53;
                    floatToIntBits = V5.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 5:
                    i5 = i9 * 53;
                    doubleToLongBits = V5.i(obj, j5);
                    byte[] bArr4 = AbstractC0965g5.f14634b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i6 = i9 * 53;
                    floatToIntBits = V5.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 7:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC0965g5.a(V5.B(obj, j5));
                    i9 = i6 + floatToIntBits;
                    break;
                case 8:
                    i6 = i9 * 53;
                    floatToIntBits = ((String) V5.k(obj, j5)).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case 9:
                    i7 = i9 * 53;
                    Object k5 = V5.k(obj, j5);
                    if (k5 != null) {
                        i12 = k5.hashCode();
                    }
                    i9 = i7 + i12;
                    break;
                case 10:
                    i6 = i9 * 53;
                    floatToIntBits = V5.k(obj, j5).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case 11:
                    i6 = i9 * 53;
                    floatToIntBits = V5.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 12:
                    i6 = i9 * 53;
                    floatToIntBits = V5.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 13:
                    i6 = i9 * 53;
                    floatToIntBits = V5.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 14:
                    i5 = i9 * 53;
                    doubleToLongBits = V5.i(obj, j5);
                    byte[] bArr5 = AbstractC0965g5.f14634b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i6 = i9 * 53;
                    floatToIntBits = V5.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 16:
                    i5 = i9 * 53;
                    doubleToLongBits = V5.i(obj, j5);
                    byte[] bArr6 = AbstractC0965g5.f14634b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i7 = i9 * 53;
                    Object k6 = V5.k(obj, j5);
                    if (k6 != null) {
                        i12 = k6.hashCode();
                    }
                    i9 = i7 + i12;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                case 26:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                case 29:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                case 40:
                case 41:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    i6 = i9 * 53;
                    floatToIntBits = V5.k(obj, j5).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case 50:
                    i6 = i9 * 53;
                    floatToIntBits = V5.k(obj, j5).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = Double.doubleToLongBits(B(obj, j5));
                        byte[] bArr7 = AbstractC0965g5.f14634b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = Float.floatToIntBits(C(obj, j5));
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = I(obj, j5);
                        byte[] bArr8 = AbstractC0965g5.f14634b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = I(obj, j5);
                        byte[] bArr9 = AbstractC0965g5.f14634b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = D(obj, j5);
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = I(obj, j5);
                        byte[] bArr10 = AbstractC0965g5.f14634b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = D(obj, j5);
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = AbstractC0965g5.a(w(obj, j5));
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = ((String) V5.k(obj, j5)).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case 60:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = V5.k(obj, j5).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = V5.k(obj, j5).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = D(obj, j5);
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = D(obj, j5);
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = D(obj, j5);
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case 65:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = I(obj, j5);
                        byte[] bArr11 = AbstractC0965g5.f14634b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = D(obj, j5);
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = I(obj, j5);
                        byte[] bArr12 = AbstractC0965g5.f14634b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = V5.k(obj, j5).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.I5
    public final int d(Object obj) {
        int i5;
        int z5;
        int z6;
        int a5;
        int z7;
        int z8;
        int z9;
        int d5;
        int z10;
        int m5;
        int l5;
        int size;
        int q5;
        int z11;
        int z12;
        int z13;
        int i6;
        int j5;
        int z14;
        int z15;
        int i7;
        int z16;
        int z17;
        int z18;
        int d6;
        int z19;
        A5 a52 = this;
        Object obj2 = obj;
        Unsafe unsafe = f14218m;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = a52.f14219a;
            if (i9 >= iArr.length) {
                int a6 = i12 + ((Z4) obj).zzc.a();
                if (!a52.f14224f) {
                    return a6;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int H5 = a52.H(i9);
            int G5 = G(H5);
            int i13 = iArr[i9];
            int i14 = iArr[i9 + 2];
            int i15 = i14 & i8;
            if (G5 <= 17) {
                if (i15 != i10) {
                    i11 = i15 == i8 ? 0 : unsafe.getInt(obj2, i15);
                    i10 = i15;
                }
                i5 = 1 << (i14 >>> 20);
            } else {
                i5 = 0;
            }
            int i16 = H5 & i8;
            if (G5 >= T4.f14493n1.a()) {
                T4.f14457A1.a();
            }
            int i17 = i12;
            long j6 = i16;
            switch (G5) {
                case 0:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        i12 = i17 + L4.z(i13 << 3) + 8;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 1:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        z5 = L4.z(i13 << 3);
                        z8 = z5 + 4;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 2:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        long j7 = unsafe.getLong(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.a(j7);
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 3:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        long j8 = unsafe.getLong(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.a(j8);
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 4:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        long j9 = unsafe.getInt(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.a(j9);
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 5:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        z7 = L4.z(i13 << 3);
                        z8 = z7 + 8;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 6:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        z5 = L4.z(i13 << 3);
                        z8 = z5 + 4;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 7:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        z8 = L4.z(i13 << 3) + 1;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 8:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        int i18 = i13 << 3;
                        Object object = unsafe.getObject(obj2, j6);
                        if (object instanceof E4) {
                            z9 = L4.z(i18);
                            d5 = ((E4) object).d();
                            z10 = L4.z(d5);
                            z8 = z9 + z10 + d5;
                            i12 = i17 + z8;
                            a52 = this;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        } else {
                            z6 = L4.z(i18);
                            a5 = L4.y((String) object);
                            z8 = z6 + a5;
                            i12 = i17 + z8;
                            a52 = this;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        }
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 9:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        m5 = K5.m(i13, unsafe.getObject(obj2, j6), a52.K(i9));
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 10:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        E4 e42 = (E4) unsafe.getObject(obj2, j6);
                        z9 = L4.z(i13 << 3);
                        d5 = e42.d();
                        z10 = L4.z(d5);
                        z8 = z9 + z10 + d5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 11:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        int i19 = unsafe.getInt(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.z(i19);
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 12:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        long j10 = unsafe.getInt(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.a(j10);
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 13:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        z5 = L4.z(i13 << 3);
                        z8 = z5 + 4;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 14:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        z7 = L4.z(i13 << 3);
                        z8 = z7 + 8;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 15:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        int i20 = unsafe.getInt(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.z((i20 >> 31) ^ (i20 + i20));
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 16:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        long j11 = unsafe.getLong(obj2, j6);
                        z6 = L4.z(i13 << 3);
                        a5 = L4.a((j11 >> 63) ^ (j11 + j11));
                        z8 = z6 + a5;
                        i12 = i17 + z8;
                        a52 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    a52 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 17:
                    if (a52.s(obj2, i9, i10, i11, i5)) {
                        m5 = L4.w(i13, (InterfaceC1108x5) unsafe.getObject(obj2, j6), a52.K(i9));
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 18:
                    m5 = K5.i(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 19:
                    m5 = K5.g(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j6);
                    int i21 = K5.f14312b;
                    if (list.size() != 0) {
                        l5 = K5.l(list) + (list.size() * L4.z(i13 << 3));
                        i12 = i17 + l5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    l5 = 0;
                    i12 = i17 + l5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j6);
                    int i22 = K5.f14312b;
                    size = list2.size();
                    if (size != 0) {
                        q5 = K5.q(list2);
                        z11 = L4.z(i13 << 3);
                        i6 = size * z11;
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    List list3 = (List) unsafe.getObject(obj2, j6);
                    int i23 = K5.f14312b;
                    size = list3.size();
                    if (size != 0) {
                        q5 = K5.k(list3);
                        z11 = L4.z(i13 << 3);
                        i6 = size * z11;
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    m5 = K5.i(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    m5 = K5.g(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    List list4 = (List) unsafe.getObject(obj2, j6);
                    int i24 = K5.f14312b;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        m5 = size2 * (L4.z(i13 << 3) + 1);
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j6);
                    int i25 = K5.f14312b;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        l5 = L4.z(i13 << 3) * size3;
                        for (int i26 = 0; i26 < size3; i26++) {
                            Object obj3 = list5.get(i26);
                            if (obj3 instanceof E4) {
                                int d7 = ((E4) obj3).d();
                                l5 += L4.z(d7) + d7;
                            } else {
                                l5 += L4.y((String) obj3);
                            }
                        }
                        i12 = i17 + l5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    l5 = 0;
                    i12 = i17 + l5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    List list6 = (List) unsafe.getObject(obj2, j6);
                    I5 K5 = a52.K(i9);
                    int i27 = K5.f14312b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        z12 = 0;
                    } else {
                        z12 = L4.z(i13 << 3) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            z12 += L4.x((InterfaceC1108x5) list6.get(i28), K5);
                        }
                    }
                    i12 = z12 + i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    List list7 = (List) unsafe.getObject(obj2, j6);
                    int i29 = K5.f14312b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        z13 = 0;
                    } else {
                        z13 = size5 * L4.z(i13 << 3);
                        for (int i30 = 0; i30 < list7.size(); i30++) {
                            int d8 = ((E4) list7.get(i30)).d();
                            z13 += L4.z(d8) + d8;
                        }
                    }
                    i12 = i17 + z13;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j6);
                    int i31 = K5.f14312b;
                    size = list8.size();
                    if (size != 0) {
                        q5 = K5.p(list8);
                        z11 = L4.z(i13 << 3);
                        i6 = size * z11;
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    List list9 = (List) unsafe.getObject(obj2, j6);
                    int i32 = K5.f14312b;
                    size = list9.size();
                    if (size != 0) {
                        q5 = K5.f(list9);
                        z11 = L4.z(i13 << 3);
                        i6 = size * z11;
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    m5 = K5.g(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    m5 = K5.i(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    List list10 = (List) unsafe.getObject(obj2, j6);
                    int i33 = K5.f14312b;
                    size = list10.size();
                    if (size != 0) {
                        q5 = K5.n(list10);
                        z11 = L4.z(i13 << 3);
                        i6 = size * z11;
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    List list11 = (List) unsafe.getObject(obj2, j6);
                    int i34 = K5.f14312b;
                    size = list11.size();
                    if (size != 0) {
                        q5 = K5.o(list11);
                        z11 = L4.z(i13 << 3);
                        i6 = size * z11;
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    m5 = 0;
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    j5 = K5.j((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    j5 = K5.h((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    j5 = K5.l((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    j5 = K5.q((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    j5 = K5.k((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 40:
                    j5 = K5.j((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 41:
                    j5 = K5.h((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    List list12 = (List) unsafe.getObject(obj2, j6);
                    int i35 = K5.f14312b;
                    j5 = list12.size();
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    j5 = K5.p((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    j5 = K5.f((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    j5 = K5.h((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    j5 = K5.j((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    j5 = K5.n((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    j5 = K5.o((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        z14 = L4.z(i13 << 3);
                        z15 = L4.z(j5);
                        z13 = z14 + z15 + j5;
                        i12 = i17 + z13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    List list13 = (List) unsafe.getObject(obj2, j6);
                    I5 K6 = a52.K(i9);
                    int i36 = K5.f14312b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        i7 = 0;
                    } else {
                        i7 = 0;
                        for (int i37 = 0; i37 < size6; i37++) {
                            i7 += L4.w(i13, (InterfaceC1108x5) list13.get(i37), K6);
                        }
                    }
                    i12 = i17 + i7;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 50:
                    C1060r5 c1060r5 = (C1060r5) unsafe.getObject(obj2, j6);
                    android.support.v4.media.session.b.a(a52.L(i9));
                    if (!c1060r5.isEmpty()) {
                        Iterator it = c1060r5.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (a52.v(obj2, i13, i9)) {
                        z16 = L4.z(i13 << 3);
                        m5 = z16 + 8;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (a52.v(obj2, i13, i9)) {
                        z17 = L4.z(i13 << 3);
                        m5 = z17 + 4;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (a52.v(obj2, i13, i9)) {
                        long I5 = I(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.a(I5);
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (a52.v(obj2, i13, i9)) {
                        long I6 = I(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.a(I6);
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (a52.v(obj2, i13, i9)) {
                        long D5 = D(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.a(D5);
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (a52.v(obj2, i13, i9)) {
                        z16 = L4.z(i13 << 3);
                        m5 = z16 + 8;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (a52.v(obj2, i13, i9)) {
                        z17 = L4.z(i13 << 3);
                        m5 = z17 + 4;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (a52.v(obj2, i13, i9)) {
                        m5 = L4.z(i13 << 3) + 1;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (a52.v(obj2, i13, i9)) {
                        int i38 = i13 << 3;
                        Object object2 = unsafe.getObject(obj2, j6);
                        if (object2 instanceof E4) {
                            z18 = L4.z(i38);
                            d6 = ((E4) object2).d();
                            z19 = L4.z(d6);
                            m5 = z18 + z19 + d6;
                            i12 = i17 + m5;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        } else {
                            q5 = L4.z(i38);
                            i6 = L4.y((String) object2);
                            m5 = q5 + i6;
                            i12 = i17 + m5;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        }
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 60:
                    if (a52.v(obj2, i13, i9)) {
                        m5 = K5.m(i13, unsafe.getObject(obj2, j6), a52.K(i9));
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (a52.v(obj2, i13, i9)) {
                        E4 e43 = (E4) unsafe.getObject(obj2, j6);
                        z18 = L4.z(i13 << 3);
                        d6 = e43.d();
                        z19 = L4.z(d6);
                        m5 = z18 + z19 + d6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (a52.v(obj2, i13, i9)) {
                        int D6 = D(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.z(D6);
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (a52.v(obj2, i13, i9)) {
                        long D7 = D(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.a(D7);
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (a52.v(obj2, i13, i9)) {
                        z17 = L4.z(i13 << 3);
                        m5 = z17 + 4;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 65:
                    if (a52.v(obj2, i13, i9)) {
                        z16 = L4.z(i13 << 3);
                        m5 = z16 + 8;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (a52.v(obj2, i13, i9)) {
                        int D8 = D(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.z((D8 >> 31) ^ (D8 + D8));
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (a52.v(obj2, i13, i9)) {
                        long I7 = I(obj2, j6);
                        q5 = L4.z(i13 << 3);
                        i6 = L4.a((I7 >> 63) ^ (I7 + I7));
                        m5 = q5 + i6;
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (a52.v(obj2, i13, i9)) {
                        m5 = L4.w(i13, (InterfaceC1108x5) unsafe.getObject(obj2, j6), a52.K(i9));
                        i12 = i17 + m5;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                default:
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void e(Object obj) {
        if (u(obj)) {
            if (obj instanceof Z4) {
                Z4 z42 = (Z4) obj;
                z42.A(Integer.MAX_VALUE);
                z42.zza = 0;
                z42.y();
            }
            int[] iArr = this.f14219a;
            for (int i5 = 0; i5 < iArr.length; i5 += 3) {
                int H5 = H(i5);
                int i6 = 1048575 & H5;
                int G5 = G(H5);
                long j5 = i6;
                if (G5 != 9) {
                    if (G5 != 60 && G5 != 68) {
                        switch (G5) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                            case 26:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                            case 29:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                            case 40:
                            case 41:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                                ((InterfaceC0956f5) V5.k(obj, j5)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = f14218m;
                                Object object = unsafe.getObject(obj, j5);
                                if (object != null) {
                                    ((C1060r5) object).f();
                                    unsafe.putObject(obj, j5, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (v(obj, iArr[i5], i5)) {
                        K(i5).e(f14218m.getObject(obj, j5));
                    }
                }
                if (r(obj, i5)) {
                    K(i5).e(f14218m.getObject(obj, j5));
                }
            }
            this.f14228j.a(obj);
            if (this.f14224f) {
                this.f14229k.a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void f(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f14219a;
            if (i5 >= iArr.length) {
                K5.u(this.f14228j, obj, obj2);
                if (this.f14224f) {
                    K5.t(this.f14229k, obj, obj2);
                    return;
                }
                return;
            }
            int H5 = H(i5);
            int i6 = 1048575 & H5;
            int G5 = G(H5);
            int i7 = iArr[i5];
            long j5 = i6;
            switch (G5) {
                case 0:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.t(obj, j5, V5.f(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 1:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.u(obj, j5, V5.g(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 2:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.w(obj, j5, V5.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 3:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.w(obj, j5, V5.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 4:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.v(obj, j5, V5.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 5:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.w(obj, j5, V5.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 6:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.v(obj, j5, V5.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 7:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.r(obj, j5, V5.B(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 8:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.x(obj, j5, V5.k(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 9:
                    k(obj, obj2, i5);
                    break;
                case 10:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.x(obj, j5, V5.k(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 11:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.v(obj, j5, V5.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 12:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.v(obj, j5, V5.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 13:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.v(obj, j5, V5.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 14:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.w(obj, j5, V5.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 15:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.v(obj, j5, V5.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 16:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        V5.w(obj, j5, V5.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 17:
                    k(obj, obj2, i5);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                case 26:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                case 29:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                case 40:
                case 41:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    InterfaceC0956f5 interfaceC0956f5 = (InterfaceC0956f5) V5.k(obj, j5);
                    InterfaceC0956f5 interfaceC0956f52 = (InterfaceC0956f5) V5.k(obj2, j5);
                    int size = interfaceC0956f5.size();
                    int size2 = interfaceC0956f52.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC0956f5.a()) {
                            interfaceC0956f5 = interfaceC0956f5.o(size2 + size);
                        }
                        interfaceC0956f5.addAll(interfaceC0956f52);
                    }
                    if (size > 0) {
                        interfaceC0956f52 = interfaceC0956f5;
                    }
                    V5.x(obj, j5, interfaceC0956f52);
                    break;
                case 50:
                    int i8 = K5.f14312b;
                    V5.x(obj, j5, C1068s5.a(V5.k(obj, j5), V5.k(obj2, j5)));
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (!v(obj2, i7, i5)) {
                        break;
                    } else {
                        V5.x(obj, j5, V5.k(obj2, j5));
                        n(obj, i7, i5);
                        break;
                    }
                case 60:
                    l(obj, obj2, i5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                case 65:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (!v(obj2, i7, i5)) {
                        break;
                    } else {
                        V5.x(obj, j5, V5.k(obj2, j5));
                        n(obj, i7, i5);
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    l(obj, obj2, i5);
                    break;
            }
            i5 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final boolean g(Object obj, Object obj2) {
        boolean e5;
        for (int i5 = 0; i5 < this.f14219a.length; i5 += 3) {
            int H5 = H(i5);
            long j5 = H5 & 1048575;
            switch (G(H5)) {
                case 0:
                    if (q(obj, obj2, i5) && Double.doubleToLongBits(V5.f(obj, j5)) == Double.doubleToLongBits(V5.f(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (q(obj, obj2, i5) && Float.floatToIntBits(V5.g(obj, j5)) == Float.floatToIntBits(V5.g(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (q(obj, obj2, i5) && V5.i(obj, j5) == V5.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (q(obj, obj2, i5) && V5.i(obj, j5) == V5.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (q(obj, obj2, i5) && V5.h(obj, j5) == V5.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (q(obj, obj2, i5) && V5.i(obj, j5) == V5.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (q(obj, obj2, i5) && V5.h(obj, j5) == V5.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (q(obj, obj2, i5) && V5.B(obj, j5) == V5.B(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (q(obj, obj2, i5) && K5.e(V5.k(obj, j5), V5.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (q(obj, obj2, i5) && K5.e(V5.k(obj, j5), V5.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (q(obj, obj2, i5) && K5.e(V5.k(obj, j5), V5.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (q(obj, obj2, i5) && V5.h(obj, j5) == V5.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (q(obj, obj2, i5) && V5.h(obj, j5) == V5.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (q(obj, obj2, i5) && V5.h(obj, j5) == V5.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (q(obj, obj2, i5) && V5.i(obj, j5) == V5.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (q(obj, obj2, i5) && V5.h(obj, j5) == V5.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (q(obj, obj2, i5) && V5.i(obj, j5) == V5.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (q(obj, obj2, i5) && K5.e(V5.k(obj, j5), V5.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                case 26:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                case 29:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                case 40:
                case 41:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    e5 = K5.e(V5.k(obj, j5), V5.k(obj2, j5));
                    break;
                case 50:
                    e5 = K5.e(V5.k(obj, j5), V5.k(obj2, j5));
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                case 60:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                case 65:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    long E5 = E(i5) & 1048575;
                    if (V5.h(obj, E5) == V5.h(obj2, E5) && K5.e(V5.k(obj, j5), V5.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!e5) {
                return false;
            }
        }
        if (!((Z4) obj).zzc.equals(((Z4) obj2).zzc)) {
            return false;
        }
        if (!this.f14224f) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void h(Object obj, byte[] bArr, int i5, int i6, C1075t4 c1075t4) {
        y(obj, bArr, i5, i6, 0, c1075t4);
    }

    @Override // com.google.android.gms.internal.measurement.I5
    public final void i(Object obj, Z5 z5) {
        Throwable th;
        int i5;
        A5 a5 = this;
        if (a5.f14224f) {
            android.support.v4.media.session.b.a(obj);
            throw null;
        }
        int[] iArr = a5.f14219a;
        Unsafe unsafe = f14218m;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 1048575;
        int i9 = 0;
        while (i7 < iArr.length) {
            int H5 = a5.H(i7);
            int G5 = G(H5);
            int i10 = iArr[i7];
            if (G5 <= 17) {
                int i11 = iArr[i7 + 2];
                th = null;
                int i12 = i11 & i6;
                if (i12 != i8) {
                    i9 = i12 == i6 ? 0 : unsafe.getInt(obj, i12);
                    i8 = i12;
                }
                i5 = 1 << (i11 >>> 20);
            } else {
                th = null;
                i5 = 0;
            }
            long j5 = H5 & i6;
            switch (G5) {
                case 0:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.t(i10, V5.f(obj, j5));
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 1:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.w(i10, V5.g(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 2:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.l(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 3:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.E(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 4:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.r(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 5:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.C(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 6:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.k(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 7:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.a(i10, V5.B(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 8:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        x(i10, unsafe.getObject(obj, j5), z5);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 9:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.H(i10, unsafe.getObject(obj, j5), a5.K(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 10:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.J(i10, (E4) unsafe.getObject(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 11:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.i(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 12:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.q(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 13:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.y(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 14:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.p(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 15:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.B(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 16:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.u(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 17:
                    if (a5.s(obj, i7, i8, i9, i5)) {
                        z5.I(i10, unsafe.getObject(obj, j5), a5.K(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 18:
                    K5.w(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 19:
                    K5.A(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 20:
                    K5.C(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 21:
                    K5.d(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    K5.B(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    K5.z(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    K5.y(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    K5.v(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case 26:
                    int i13 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j5);
                    int i14 = K5.f14312b;
                    if (list != null && !list.isEmpty()) {
                        z5.D(i13, list);
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    int i15 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j5);
                    I5 K5 = a5.K(i7);
                    int i16 = K5.f14312b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ((M4) z5).H(i15, list2.get(i17), K5);
                        }
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    int i18 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j5);
                    int i19 = K5.f14312b;
                    if (list3 != null && !list3.isEmpty()) {
                        z5.g(i18, list3);
                        break;
                    }
                    break;
                case 29:
                    K5.c(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    K5.x(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    K5.D(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    K5.E(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    K5.a(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    K5.b(iArr[i7], (List) unsafe.getObject(obj, j5), z5, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    a5 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    K5.w(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    K5.A(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    K5.C(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    K5.d(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    K5.B(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case 40:
                    K5.z(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case 41:
                    K5.y(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    K5.v(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    K5.c(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    K5.x(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    K5.D(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    K5.E(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    K5.a(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    K5.b(iArr[i7], (List) unsafe.getObject(obj, j5), z5, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    int i20 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j5);
                    I5 K6 = a5.K(i7);
                    int i21 = K5.f14312b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i22 = 0; i22 < list4.size(); i22++) {
                            ((M4) z5).I(i20, list4.get(i22), K6);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j5) != null) {
                        android.support.v4.media.session.b.a(a5.L(i7));
                        throw th;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.t(i10, B(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.w(i10, C(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.l(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.E(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.r(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.C(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.k(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.a(i10, w(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (a5.v(obj, i10, i7)) {
                        x(i10, unsafe.getObject(obj, j5), z5);
                        break;
                    }
                    break;
                case 60:
                    if (a5.v(obj, i10, i7)) {
                        z5.H(i10, unsafe.getObject(obj, j5), a5.K(i7));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.J(i10, (E4) unsafe.getObject(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.i(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.q(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.y(i10, D(obj, j5));
                        break;
                    }
                    break;
                case 65:
                    if (a5.v(obj, i10, i7)) {
                        z5.p(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.B(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.u(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (a5.v(obj, i10, i7)) {
                        z5.I(i10, unsafe.getObject(obj, j5), a5.K(i7));
                        break;
                    }
                    break;
            }
            i7 += 3;
            i6 = 1048575;
            a5 = this;
        }
        ((Z4) obj).zzc.k(z5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0f1c, code lost:
    
        r1 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0f7a, code lost:
    
        if (r1 == 1048575) goto L564;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0f7c, code lost:
    
        r0.putInt(r13, r1, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0f80, code lost:
    
        r0 = r10.f14226h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0f84, code lost:
    
        if (r0 >= r10.f14227i) goto L689;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0f86, code lost:
    
        r1 = r10.f14225g;
        r2 = r10.f14219a;
        r1 = r1[r0];
        r2 = r2[r1];
        r2 = com.google.android.gms.internal.measurement.V5.k(r13, r10.H(r1) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0f9c, code lost:
    
        if (r2 != null) goto L570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0fa8, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0fa5, code lost:
    
        if (r10.J(r1) != null) goto L690;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0fab, code lost:
    
        r2 = (com.google.android.gms.internal.measurement.C1060r5) r2;
        android.support.v4.media.session.b.a(r10.L(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0fb4, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0fb7, code lost:
    
        if (r11 != 0) goto L582;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0fb9, code lost:
    
        if (r7 != r4) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0fc1, code lost:
    
        throw new com.google.android.gms.internal.measurement.C0983i5("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0fc6, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0fc2, code lost:
    
        if (r7 > r4) goto L585;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0fc4, code lost:
    
        if (r8 != r11) goto L585;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0fcc, code lost:
    
        throw new com.google.android.gms.internal.measurement.C0983i5("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0be2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0bfd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0ef5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0f0e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0f17 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0f27  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x0056 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int y(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.measurement.C1075t4 r43) {
        /*
            Method dump skipped, instructions count: 4190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.A5.y(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.t4):int");
    }
}
