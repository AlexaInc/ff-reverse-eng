package com.google.android.gms.internal.play_billing;

import com.FF.voiceengine.FFVoiceConst;
import com.appff.haptic.base.Utils;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.play_billing.e2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1149e2 implements InterfaceC1184l2 {

    /* renamed from: l, reason: collision with root package name */
    private static final int[] f15468l = new int[0];

    /* renamed from: m, reason: collision with root package name */
    private static final Unsafe f15469m = AbstractC1241y2.l();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f15470a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f15471b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15472c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15473d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1134b2 f15474e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f15475f = false;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f15476g;

    /* renamed from: h, reason: collision with root package name */
    private final int f15477h;

    /* renamed from: i, reason: collision with root package name */
    private final int f15478i;

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC1213r2 f15479j;

    /* renamed from: k, reason: collision with root package name */
    private final AbstractC1232w1 f15480k;

    private C1149e2(int[] iArr, Object[] objArr, int i5, int i6, InterfaceC1134b2 interfaceC1134b2, boolean z5, int[] iArr2, int i7, int i8, C1159g2 c1159g2, P1 p12, AbstractC1213r2 abstractC1213r2, AbstractC1232w1 abstractC1232w1, W1 w12) {
        this.f15470a = iArr;
        this.f15471b = objArr;
        this.f15472c = i5;
        this.f15473d = i6;
        this.f15476g = iArr2;
        this.f15477h = i7;
        this.f15478i = i8;
        this.f15479j = abstractC1213r2;
        this.f15480k = abstractC1232w1;
        this.f15474e = interfaceC1134b2;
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
    static com.google.android.gms.internal.play_billing.C1149e2 A(java.lang.Class r32, com.google.android.gms.internal.play_billing.Y1 r33, com.google.android.gms.internal.play_billing.C1159g2 r34, com.google.android.gms.internal.play_billing.P1 r35, com.google.android.gms.internal.play_billing.AbstractC1213r2 r36, com.google.android.gms.internal.play_billing.AbstractC1232w1 r37, com.google.android.gms.internal.play_billing.W1 r38) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1149e2.A(java.lang.Class, com.google.android.gms.internal.play_billing.Y1, com.google.android.gms.internal.play_billing.g2, com.google.android.gms.internal.play_billing.P1, com.google.android.gms.internal.play_billing.r2, com.google.android.gms.internal.play_billing.w1, com.google.android.gms.internal.play_billing.W1):com.google.android.gms.internal.play_billing.e2");
    }

    private static double B(Object obj, long j5) {
        return ((Double) AbstractC1241y2.k(obj, j5)).doubleValue();
    }

    private static float C(Object obj, long j5) {
        return ((Float) AbstractC1241y2.k(obj, j5)).floatValue();
    }

    private static int D(Object obj, long j5) {
        return ((Integer) AbstractC1241y2.k(obj, j5)).intValue();
    }

    private final int E(int i5) {
        return this.f15470a[i5 + 2];
    }

    private final int F(int i5, int i6) {
        int[] iArr = this.f15470a;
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
        return this.f15470a[i5 + 1];
    }

    private static long I(Object obj, long j5) {
        return ((Long) AbstractC1241y2.k(obj, j5)).longValue();
    }

    private final I1 J(int i5) {
        int i6 = i5 / 3;
        return (I1) this.f15471b[i6 + i6 + 1];
    }

    private final InterfaceC1184l2 K(int i5) {
        Object[] objArr = this.f15471b;
        int i6 = i5 / 3;
        int i7 = i6 + i6;
        InterfaceC1184l2 interfaceC1184l2 = (InterfaceC1184l2) objArr[i7];
        if (interfaceC1184l2 != null) {
            return interfaceC1184l2;
        }
        InterfaceC1184l2 b5 = C1169i2.a().b((Class) objArr[i7 + 1]);
        objArr[i7] = b5;
        return b5;
    }

    private final Object L(int i5) {
        int i6 = i5 / 3;
        return this.f15471b[i6 + i6];
    }

    private final Object M(Object obj, int i5) {
        InterfaceC1184l2 K5 = K(i5);
        int H5 = H(i5) & 1048575;
        if (!r(obj, i5)) {
            return K5.b();
        }
        Object object = f15469m.getObject(obj, H5);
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
        InterfaceC1184l2 K5 = K(i6);
        if (!v(obj, i5, i6)) {
            return K5.b();
        }
        Object object = f15469m.getObject(obj, H(i6) & 1048575);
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
        } catch (NoSuchFieldException e5) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e5);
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
            Unsafe unsafe = f15469m;
            long j5 = H5;
            Object object = unsafe.getObject(obj2, j5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f15470a[i5] + " is present but null: " + obj2.toString());
            }
            InterfaceC1184l2 K5 = K(i5);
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
        int[] iArr = this.f15470a;
        int i6 = iArr[i5];
        if (v(obj2, i6, i5)) {
            int H5 = H(i5) & 1048575;
            Unsafe unsafe = f15469m;
            long j5 = H5;
            Object object = unsafe.getObject(obj2, j5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i5] + " is present but null: " + obj2.toString());
            }
            InterfaceC1184l2 K5 = K(i5);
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
        AbstractC1241y2.v(obj, j5, (1 << (E5 >>> 20)) | AbstractC1241y2.h(obj, j5));
    }

    private final void n(Object obj, int i5, int i6) {
        AbstractC1241y2.v(obj, E(i6) & 1048575, i5);
    }

    private final void o(Object obj, int i5, Object obj2) {
        f15469m.putObject(obj, H(i5) & 1048575, obj2);
        m(obj, i5);
    }

    private final void p(Object obj, int i5, int i6, Object obj2) {
        f15469m.putObject(obj, H(i6) & 1048575, obj2);
        n(obj, i5, i6);
    }

    private final boolean q(Object obj, Object obj2, int i5) {
        return r(obj, i5) == r(obj2, i5);
    }

    private final boolean r(Object obj, int i5) {
        int E5 = E(i5);
        long j5 = E5 & 1048575;
        if (j5 != 1048575) {
            return (AbstractC1241y2.h(obj, j5) & (1 << (E5 >>> 20))) != 0;
        }
        int H5 = H(i5);
        long j6 = H5 & 1048575;
        switch (G(H5)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC1241y2.f(obj, j6)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC1241y2.g(obj, j6)) != 0;
            case 2:
                return AbstractC1241y2.i(obj, j6) != 0;
            case 3:
                return AbstractC1241y2.i(obj, j6) != 0;
            case 4:
                return AbstractC1241y2.h(obj, j6) != 0;
            case 5:
                return AbstractC1241y2.i(obj, j6) != 0;
            case 6:
                return AbstractC1241y2.h(obj, j6) != 0;
            case 7:
                return AbstractC1241y2.B(obj, j6);
            case 8:
                Object k5 = AbstractC1241y2.k(obj, j6);
                if (k5 instanceof String) {
                    return !((String) k5).isEmpty();
                }
                if (k5 instanceof AbstractC1178k1) {
                    return !AbstractC1178k1.f15514b.equals(k5);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC1241y2.k(obj, j6) != null;
            case 10:
                return !AbstractC1178k1.f15514b.equals(AbstractC1241y2.k(obj, j6));
            case 11:
                return AbstractC1241y2.h(obj, j6) != 0;
            case 12:
                return AbstractC1241y2.h(obj, j6) != 0;
            case 13:
                return AbstractC1241y2.h(obj, j6) != 0;
            case 14:
                return AbstractC1241y2.i(obj, j6) != 0;
            case 15:
                return AbstractC1241y2.h(obj, j6) != 0;
            case 16:
                return AbstractC1241y2.i(obj, j6) != 0;
            case 17:
                return AbstractC1241y2.k(obj, j6) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean s(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? r(obj, i5) : (i7 & i8) != 0;
    }

    private static boolean t(Object obj, int i5, InterfaceC1184l2 interfaceC1184l2) {
        return interfaceC1184l2.a(AbstractC1241y2.k(obj, i5 & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof F1) {
            return ((F1) obj).B();
        }
        return true;
    }

    private final boolean v(Object obj, int i5, int i6) {
        return AbstractC1241y2.h(obj, (long) (E(i6) & 1048575)) == i5;
    }

    private static boolean w(Object obj, long j5) {
        return ((Boolean) AbstractC1241y2.k(obj, j5)).booleanValue();
    }

    private static final void x(int i5, Object obj, C2 c22) {
        if (obj instanceof String) {
            c22.h(i5, (String) obj);
        } else {
            c22.I(i5, (AbstractC1178k1) obj);
        }
    }

    static C1217s2 z(Object obj) {
        F1 f12 = (F1) obj;
        C1217s2 c1217s2 = f12.zzc;
        if (c1217s2 != C1217s2.c()) {
            return c1217s2;
        }
        C1217s2 f5 = C1217s2.f();
        f12.zzc = f5;
        return f5;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final boolean a(Object obj) {
        int i5;
        int i6;
        int i7;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < this.f15477h) {
            int[] iArr = this.f15476g;
            int[] iArr2 = this.f15470a;
            int i11 = iArr[i10];
            int i12 = iArr2[i11];
            int H5 = H(i11);
            int i13 = iArr2[i11 + 2];
            int i14 = i13 & 1048575;
            int i15 = 1 << (i13 >>> 20);
            if (i14 != i8) {
                if (i14 != 1048575) {
                    i9 = f15469m.getInt(obj, i14);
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
                        if (G5 == 50 && !((V1) AbstractC1241y2.k(obj, H5 & 1048575)).isEmpty()) {
                            android.support.v4.media.session.b.a(L(i6));
                            throw null;
                        }
                    }
                }
                List list = (List) AbstractC1241y2.k(obj, H5 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    InterfaceC1184l2 K5 = K(i6);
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
        if (!this.f15475f) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final Object b() {
        return ((F1) this.f15474e).r();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final int c(Object obj) {
        int i5;
        long doubleToLongBits;
        int i6;
        int floatToIntBits;
        int i7;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.f15470a;
            if (i8 >= iArr.length) {
                int hashCode = (i9 * 53) + ((F1) obj).zzc.hashCode();
                if (!this.f15475f) {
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
                    doubleToLongBits = Double.doubleToLongBits(AbstractC1241y2.f(obj, j5));
                    byte[] bArr = L1.f15241b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i6 = i9 * 53;
                    floatToIntBits = Float.floatToIntBits(AbstractC1241y2.g(obj, j5));
                    i9 = i6 + floatToIntBits;
                    break;
                case 2:
                    i5 = i9 * 53;
                    doubleToLongBits = AbstractC1241y2.i(obj, j5);
                    byte[] bArr2 = L1.f15241b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i5 = i9 * 53;
                    doubleToLongBits = AbstractC1241y2.i(obj, j5);
                    byte[] bArr3 = L1.f15241b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 5:
                    i5 = i9 * 53;
                    doubleToLongBits = AbstractC1241y2.i(obj, j5);
                    byte[] bArr4 = L1.f15241b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 7:
                    i6 = i9 * 53;
                    floatToIntBits = L1.a(AbstractC1241y2.B(obj, j5));
                    i9 = i6 + floatToIntBits;
                    break;
                case 8:
                    i6 = i9 * 53;
                    floatToIntBits = ((String) AbstractC1241y2.k(obj, j5)).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case 9:
                    i7 = i9 * 53;
                    Object k5 = AbstractC1241y2.k(obj, j5);
                    if (k5 != null) {
                        i12 = k5.hashCode();
                    }
                    i9 = i7 + i12;
                    break;
                case 10:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.k(obj, j5).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case 11:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 12:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 13:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 14:
                    i5 = i9 * 53;
                    doubleToLongBits = AbstractC1241y2.i(obj, j5);
                    byte[] bArr5 = L1.f15241b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.h(obj, j5);
                    i9 = i6 + floatToIntBits;
                    break;
                case 16:
                    i5 = i9 * 53;
                    doubleToLongBits = AbstractC1241y2.i(obj, j5);
                    byte[] bArr6 = L1.f15241b;
                    i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i7 = i9 * 53;
                    Object k6 = AbstractC1241y2.k(obj, j5);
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
                    floatToIntBits = AbstractC1241y2.k(obj, j5).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case 50:
                    i6 = i9 * 53;
                    floatToIntBits = AbstractC1241y2.k(obj, j5).hashCode();
                    i9 = i6 + floatToIntBits;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = Double.doubleToLongBits(B(obj, j5));
                        byte[] bArr7 = L1.f15241b;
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
                        byte[] bArr8 = L1.f15241b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i5 = i9 * 53;
                        doubleToLongBits = I(obj, j5);
                        byte[] bArr9 = L1.f15241b;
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
                        byte[] bArr10 = L1.f15241b;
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
                        floatToIntBits = L1.a(w(obj, j5));
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = ((String) AbstractC1241y2.k(obj, j5)).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case 60:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = AbstractC1241y2.k(obj, j5).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = AbstractC1241y2.k(obj, j5).hashCode();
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
                        byte[] bArr11 = L1.f15241b;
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
                        byte[] bArr12 = L1.f15241b;
                        i9 = i5 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (!v(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        floatToIntBits = AbstractC1241y2.k(obj, j5).hashCode();
                        i9 = i6 + floatToIntBits;
                        break;
                    }
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final int d(Object obj) {
        int i5;
        int c5;
        int c6;
        int d5;
        int c7;
        int c8;
        int c9;
        int d6;
        int c10;
        int m5;
        int l5;
        int size;
        int q5;
        int c11;
        int c12;
        int c13;
        int i6;
        int j5;
        int c14;
        int c15;
        int i7;
        int c16;
        int c17;
        int c18;
        int d7;
        int c19;
        C1149e2 c1149e2 = this;
        Object obj2 = obj;
        Unsafe unsafe = f15469m;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = c1149e2.f15470a;
            if (i9 >= iArr.length) {
                int a5 = i12 + ((F1) obj).zzc.a();
                if (!c1149e2.f15475f) {
                    return a5;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int H5 = c1149e2.H(i9);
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
            if (G5 >= A1.f15176n1.a()) {
                A1.f15140A1.a();
            }
            int i17 = i12;
            long j6 = i16;
            switch (G5) {
                case 0:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        i12 = i17 + AbstractC1212r1.c(i13 << 3) + 8;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 1:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        c5 = AbstractC1212r1.c(i13 << 3);
                        c8 = c5 + 4;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 2:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        long j7 = unsafe.getLong(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.d(j7);
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 3:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        long j8 = unsafe.getLong(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.d(j8);
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 4:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        long j9 = unsafe.getInt(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.d(j9);
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 5:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        c7 = AbstractC1212r1.c(i13 << 3);
                        c8 = c7 + 8;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 6:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        c5 = AbstractC1212r1.c(i13 << 3);
                        c8 = c5 + 4;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 7:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        c8 = AbstractC1212r1.c(i13 << 3) + 1;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 8:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        int i18 = i13 << 3;
                        Object object = unsafe.getObject(obj2, j6);
                        if (object instanceof AbstractC1178k1) {
                            c9 = AbstractC1212r1.c(i18);
                            d6 = ((AbstractC1178k1) object).d();
                            c10 = AbstractC1212r1.c(d6);
                            c8 = c9 + c10 + d6;
                            i12 = i17 + c8;
                            c1149e2 = this;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        } else {
                            c6 = AbstractC1212r1.c(i18);
                            d5 = AbstractC1212r1.b((String) object);
                            c8 = c6 + d5;
                            i12 = i17 + c8;
                            c1149e2 = this;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        }
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 9:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        m5 = AbstractC1194n2.m(i13, unsafe.getObject(obj2, j6), c1149e2.K(i9));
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
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        AbstractC1178k1 abstractC1178k1 = (AbstractC1178k1) unsafe.getObject(obj2, j6);
                        c9 = AbstractC1212r1.c(i13 << 3);
                        d6 = abstractC1178k1.d();
                        c10 = AbstractC1212r1.c(d6);
                        c8 = c9 + c10 + d6;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 11:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        int i19 = unsafe.getInt(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.c(i19);
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 12:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        long j10 = unsafe.getInt(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.d(j10);
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 13:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        c5 = AbstractC1212r1.c(i13 << 3);
                        c8 = c5 + 4;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 14:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        c7 = AbstractC1212r1.c(i13 << 3);
                        c8 = c7 + 8;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 15:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        int i20 = unsafe.getInt(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.c((i20 >> 31) ^ (i20 + i20));
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 16:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        long j11 = unsafe.getLong(obj2, j6);
                        c6 = AbstractC1212r1.c(i13 << 3);
                        d5 = AbstractC1212r1.d((j11 >> 63) ^ (j11 + j11));
                        c8 = c6 + d5;
                        i12 = i17 + c8;
                        c1149e2 = this;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    c1149e2 = this;
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 17:
                    if (c1149e2.s(obj2, i9, i10, i11, i5)) {
                        m5 = AbstractC1212r1.z(i13, (InterfaceC1134b2) unsafe.getObject(obj2, j6), c1149e2.K(i9));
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
                    m5 = AbstractC1194n2.i(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 19:
                    m5 = AbstractC1194n2.g(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j6);
                    int i21 = AbstractC1194n2.f15536b;
                    if (list.size() != 0) {
                        l5 = AbstractC1194n2.l(list) + (list.size() * AbstractC1212r1.c(i13 << 3));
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
                    int i22 = AbstractC1194n2.f15536b;
                    size = list2.size();
                    if (size != 0) {
                        q5 = AbstractC1194n2.q(list2);
                        c11 = AbstractC1212r1.c(i13 << 3);
                        i6 = size * c11;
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
                    int i23 = AbstractC1194n2.f15536b;
                    size = list3.size();
                    if (size != 0) {
                        q5 = AbstractC1194n2.k(list3);
                        c11 = AbstractC1212r1.c(i13 << 3);
                        i6 = size * c11;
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
                    m5 = AbstractC1194n2.i(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    m5 = AbstractC1194n2.g(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    List list4 = (List) unsafe.getObject(obj2, j6);
                    int i24 = AbstractC1194n2.f15536b;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        m5 = size2 * (AbstractC1212r1.c(i13 << 3) + 1);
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
                    int i25 = AbstractC1194n2.f15536b;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        l5 = AbstractC1212r1.c(i13 << 3) * size3;
                        for (int i26 = 0; i26 < size3; i26++) {
                            Object obj3 = list5.get(i26);
                            if (obj3 instanceof AbstractC1178k1) {
                                int d8 = ((AbstractC1178k1) obj3).d();
                                l5 += AbstractC1212r1.c(d8) + d8;
                            } else {
                                l5 += AbstractC1212r1.b((String) obj3);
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
                    InterfaceC1184l2 K5 = c1149e2.K(i9);
                    int i27 = AbstractC1194n2.f15536b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        c12 = 0;
                    } else {
                        c12 = AbstractC1212r1.c(i13 << 3) * size4;
                        for (int i28 = 0; i28 < size4; i28++) {
                            c12 += AbstractC1212r1.a((InterfaceC1134b2) list6.get(i28), K5);
                        }
                    }
                    i12 = c12 + i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    List list7 = (List) unsafe.getObject(obj2, j6);
                    int i29 = AbstractC1194n2.f15536b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        c13 = 0;
                    } else {
                        c13 = size5 * AbstractC1212r1.c(i13 << 3);
                        for (int i30 = 0; i30 < list7.size(); i30++) {
                            int d9 = ((AbstractC1178k1) list7.get(i30)).d();
                            c13 += AbstractC1212r1.c(d9) + d9;
                        }
                    }
                    i12 = i17 + c13;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j6);
                    int i31 = AbstractC1194n2.f15536b;
                    size = list8.size();
                    if (size != 0) {
                        q5 = AbstractC1194n2.p(list8);
                        c11 = AbstractC1212r1.c(i13 << 3);
                        i6 = size * c11;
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
                    int i32 = AbstractC1194n2.f15536b;
                    size = list9.size();
                    if (size != 0) {
                        q5 = AbstractC1194n2.f(list9);
                        c11 = AbstractC1212r1.c(i13 << 3);
                        i6 = size * c11;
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
                    m5 = AbstractC1194n2.g(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    m5 = AbstractC1194n2.i(i13, (List) unsafe.getObject(obj2, j6), false);
                    i12 = i17 + m5;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    List list10 = (List) unsafe.getObject(obj2, j6);
                    int i33 = AbstractC1194n2.f15536b;
                    size = list10.size();
                    if (size != 0) {
                        q5 = AbstractC1194n2.n(list10);
                        c11 = AbstractC1212r1.c(i13 << 3);
                        i6 = size * c11;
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
                    int i34 = AbstractC1194n2.f15536b;
                    size = list11.size();
                    if (size != 0) {
                        q5 = AbstractC1194n2.o(list11);
                        c11 = AbstractC1212r1.c(i13 << 3);
                        i6 = size * c11;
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
                    j5 = AbstractC1194n2.j((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    j5 = AbstractC1194n2.h((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    j5 = AbstractC1194n2.l((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    j5 = AbstractC1194n2.q((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    j5 = AbstractC1194n2.k((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 40:
                    j5 = AbstractC1194n2.j((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 41:
                    j5 = AbstractC1194n2.h((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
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
                    int i35 = AbstractC1194n2.f15536b;
                    j5 = list12.size();
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    j5 = AbstractC1194n2.p((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    j5 = AbstractC1194n2.f((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    j5 = AbstractC1194n2.h((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    j5 = AbstractC1194n2.j((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    j5 = AbstractC1194n2.n((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
                        i9 += 3;
                        obj2 = obj;
                        i8 = 1048575;
                    }
                    i12 = i17;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    j5 = AbstractC1194n2.o((List) unsafe.getObject(obj2, j6));
                    if (j5 > 0) {
                        c14 = AbstractC1212r1.c(i13 << 3);
                        c15 = AbstractC1212r1.c(j5);
                        c13 = c14 + c15 + j5;
                        i12 = i17 + c13;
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
                    InterfaceC1184l2 K6 = c1149e2.K(i9);
                    int i36 = AbstractC1194n2.f15536b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        i7 = 0;
                    } else {
                        i7 = 0;
                        for (int i37 = 0; i37 < size6; i37++) {
                            i7 += AbstractC1212r1.z(i13, (InterfaceC1134b2) list13.get(i37), K6);
                        }
                    }
                    i12 = i17 + i7;
                    i9 += 3;
                    obj2 = obj;
                    i8 = 1048575;
                case 50:
                    V1 v12 = (V1) unsafe.getObject(obj2, j6);
                    android.support.v4.media.session.b.a(c1149e2.L(i9));
                    if (!v12.isEmpty()) {
                        Iterator it = v12.entrySet().iterator();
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        c16 = AbstractC1212r1.c(i13 << 3);
                        m5 = c16 + 8;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        c17 = AbstractC1212r1.c(i13 << 3);
                        m5 = c17 + 4;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        long I5 = I(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.d(I5);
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        long I6 = I(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.d(I6);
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        long D5 = D(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.d(D5);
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        c16 = AbstractC1212r1.c(i13 << 3);
                        m5 = c16 + 8;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        c17 = AbstractC1212r1.c(i13 << 3);
                        m5 = c17 + 4;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        m5 = AbstractC1212r1.c(i13 << 3) + 1;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        int i38 = i13 << 3;
                        Object object2 = unsafe.getObject(obj2, j6);
                        if (object2 instanceof AbstractC1178k1) {
                            c18 = AbstractC1212r1.c(i38);
                            d7 = ((AbstractC1178k1) object2).d();
                            c19 = AbstractC1212r1.c(d7);
                            m5 = c18 + c19 + d7;
                            i12 = i17 + m5;
                            i9 += 3;
                            obj2 = obj;
                            i8 = 1048575;
                        } else {
                            q5 = AbstractC1212r1.c(i38);
                            i6 = AbstractC1212r1.b((String) object2);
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        m5 = AbstractC1194n2.m(i13, unsafe.getObject(obj2, j6), c1149e2.K(i9));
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        AbstractC1178k1 abstractC1178k12 = (AbstractC1178k1) unsafe.getObject(obj2, j6);
                        c18 = AbstractC1212r1.c(i13 << 3);
                        d7 = abstractC1178k12.d();
                        c19 = AbstractC1212r1.c(d7);
                        m5 = c18 + c19 + d7;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        int D6 = D(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.c(D6);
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        long D7 = D(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.d(D7);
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        c17 = AbstractC1212r1.c(i13 << 3);
                        m5 = c17 + 4;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        c16 = AbstractC1212r1.c(i13 << 3);
                        m5 = c16 + 8;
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        int D8 = D(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.c((D8 >> 31) ^ (D8 + D8));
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        long I7 = I(obj2, j6);
                        q5 = AbstractC1212r1.c(i13 << 3);
                        i6 = AbstractC1212r1.d((I7 >> 63) ^ (I7 + I7));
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
                    if (c1149e2.v(obj2, i13, i9)) {
                        m5 = AbstractC1212r1.z(i13, (InterfaceC1134b2) unsafe.getObject(obj2, j6), c1149e2.K(i9));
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

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void e(Object obj) {
        if (u(obj)) {
            if (obj instanceof F1) {
                F1 f12 = (F1) obj;
                f12.A(Integer.MAX_VALUE);
                f12.zza = 0;
                f12.y();
            }
            int[] iArr = this.f15470a;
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
                                ((K1) AbstractC1241y2.k(obj, j5)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = f15469m;
                                Object object = unsafe.getObject(obj, j5);
                                if (object != null) {
                                    ((V1) object).f();
                                    unsafe.putObject(obj, j5, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (v(obj, iArr[i5], i5)) {
                        K(i5).e(f15469m.getObject(obj, j5));
                    }
                }
                if (r(obj, i5)) {
                    K(i5).e(f15469m.getObject(obj, j5));
                }
            }
            this.f15479j.b(obj);
            if (this.f15475f) {
                this.f15480k.a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void f(Object obj, Object obj2) {
        j(obj);
        obj2.getClass();
        int i5 = 0;
        while (true) {
            int[] iArr = this.f15470a;
            if (i5 >= iArr.length) {
                AbstractC1194n2.u(this.f15479j, obj, obj2);
                if (this.f15475f) {
                    AbstractC1194n2.t(this.f15480k, obj, obj2);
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
                        AbstractC1241y2.t(obj, j5, AbstractC1241y2.f(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 1:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.u(obj, j5, AbstractC1241y2.g(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 2:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.w(obj, j5, AbstractC1241y2.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 3:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.w(obj, j5, AbstractC1241y2.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 4:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.v(obj, j5, AbstractC1241y2.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 5:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.w(obj, j5, AbstractC1241y2.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 6:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.v(obj, j5, AbstractC1241y2.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 7:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.r(obj, j5, AbstractC1241y2.B(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 8:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.x(obj, j5, AbstractC1241y2.k(obj2, j5));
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
                        AbstractC1241y2.x(obj, j5, AbstractC1241y2.k(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 11:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.v(obj, j5, AbstractC1241y2.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 12:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.v(obj, j5, AbstractC1241y2.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 13:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.v(obj, j5, AbstractC1241y2.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 14:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.w(obj, j5, AbstractC1241y2.i(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 15:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.v(obj, j5, AbstractC1241y2.h(obj2, j5));
                        m(obj, i5);
                        break;
                    }
                case 16:
                    if (!r(obj2, i5)) {
                        break;
                    } else {
                        AbstractC1241y2.w(obj, j5, AbstractC1241y2.i(obj2, j5));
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
                    K1 k12 = (K1) AbstractC1241y2.k(obj, j5);
                    K1 k13 = (K1) AbstractC1241y2.k(obj2, j5);
                    int size = k12.size();
                    int size2 = k13.size();
                    if (size > 0 && size2 > 0) {
                        if (!k12.a()) {
                            k12 = k12.o(size2 + size);
                        }
                        k12.addAll(k13);
                    }
                    if (size > 0) {
                        k13 = k12;
                    }
                    AbstractC1241y2.x(obj, j5, k13);
                    break;
                case 50:
                    int i8 = AbstractC1194n2.f15536b;
                    AbstractC1241y2.x(obj, j5, W1.a(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5)));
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
                        AbstractC1241y2.x(obj, j5, AbstractC1241y2.k(obj2, j5));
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
                        AbstractC1241y2.x(obj, j5, AbstractC1241y2.k(obj2, j5));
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

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final boolean g(Object obj, Object obj2) {
        boolean e5;
        for (int i5 = 0; i5 < this.f15470a.length; i5 += 3) {
            int H5 = H(i5);
            long j5 = H5 & 1048575;
            switch (G(H5)) {
                case 0:
                    if (q(obj, obj2, i5) && Double.doubleToLongBits(AbstractC1241y2.f(obj, j5)) == Double.doubleToLongBits(AbstractC1241y2.f(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (q(obj, obj2, i5) && Float.floatToIntBits(AbstractC1241y2.g(obj, j5)) == Float.floatToIntBits(AbstractC1241y2.g(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (q(obj, obj2, i5) && AbstractC1241y2.i(obj, j5) == AbstractC1241y2.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (q(obj, obj2, i5) && AbstractC1241y2.i(obj, j5) == AbstractC1241y2.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (q(obj, obj2, i5) && AbstractC1241y2.h(obj, j5) == AbstractC1241y2.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (q(obj, obj2, i5) && AbstractC1241y2.i(obj, j5) == AbstractC1241y2.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (q(obj, obj2, i5) && AbstractC1241y2.h(obj, j5) == AbstractC1241y2.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (q(obj, obj2, i5) && AbstractC1241y2.B(obj, j5) == AbstractC1241y2.B(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (q(obj, obj2, i5) && AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (q(obj, obj2, i5) && AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (q(obj, obj2, i5) && AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (q(obj, obj2, i5) && AbstractC1241y2.h(obj, j5) == AbstractC1241y2.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (q(obj, obj2, i5) && AbstractC1241y2.h(obj, j5) == AbstractC1241y2.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (q(obj, obj2, i5) && AbstractC1241y2.h(obj, j5) == AbstractC1241y2.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (q(obj, obj2, i5) && AbstractC1241y2.i(obj, j5) == AbstractC1241y2.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (q(obj, obj2, i5) && AbstractC1241y2.h(obj, j5) == AbstractC1241y2.h(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (q(obj, obj2, i5) && AbstractC1241y2.i(obj, j5) == AbstractC1241y2.i(obj2, j5)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (q(obj, obj2, i5) && AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5))) {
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
                    e5 = AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5));
                    break;
                case 50:
                    e5 = AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5));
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
                    if (AbstractC1241y2.h(obj, E5) == AbstractC1241y2.h(obj2, E5) && AbstractC1194n2.e(AbstractC1241y2.k(obj, j5), AbstractC1241y2.k(obj2, j5))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!e5) {
                return false;
            }
        }
        if (!((F1) obj).zzc.equals(((F1) obj2).zzc)) {
            return false;
        }
        if (!this.f15475f) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void h(Object obj, C2 c22) {
        Throwable th;
        int i5;
        C1149e2 c1149e2 = this;
        if (c1149e2.f15475f) {
            android.support.v4.media.session.b.a(obj);
            throw null;
        }
        int[] iArr = c1149e2.f15470a;
        Unsafe unsafe = f15469m;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 1048575;
        int i9 = 0;
        while (i7 < iArr.length) {
            int H5 = c1149e2.H(i7);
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
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.t(i10, AbstractC1241y2.f(obj, j5));
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 1:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.w(i10, AbstractC1241y2.g(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 2:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.l(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 3:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.E(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 4:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.r(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 5:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.C(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 6:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.k(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 7:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.a(i10, AbstractC1241y2.B(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 8:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        x(i10, unsafe.getObject(obj, j5), c22);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 9:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.J(i10, unsafe.getObject(obj, j5), c1149e2.K(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 10:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.I(i10, (AbstractC1178k1) unsafe.getObject(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 11:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.i(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 12:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.q(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 13:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.y(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 14:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.p(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 15:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.B(i10, unsafe.getInt(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 16:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.u(i10, unsafe.getLong(obj, j5));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 17:
                    if (c1149e2.s(obj, i7, i8, i9, i5)) {
                        c22.H(i10, unsafe.getObject(obj, j5), c1149e2.K(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 18:
                    AbstractC1194n2.w(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 19:
                    AbstractC1194n2.A(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 20:
                    AbstractC1194n2.C(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 21:
                    AbstractC1194n2.d(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    AbstractC1194n2.B(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    AbstractC1194n2.z(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    AbstractC1194n2.y(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    AbstractC1194n2.v(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case 26:
                    int i13 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j5);
                    int i14 = AbstractC1194n2.f15536b;
                    if (list != null && !list.isEmpty()) {
                        c22.D(i13, list);
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    int i15 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j5);
                    InterfaceC1184l2 K5 = c1149e2.K(i7);
                    int i16 = AbstractC1194n2.f15536b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            ((C1216s1) c22).J(i15, list2.get(i17), K5);
                        }
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    int i18 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j5);
                    int i19 = AbstractC1194n2.f15536b;
                    if (list3 != null && !list3.isEmpty()) {
                        c22.g(i18, list3);
                        break;
                    }
                    break;
                case 29:
                    AbstractC1194n2.c(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    AbstractC1194n2.x(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    AbstractC1194n2.D(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    AbstractC1194n2.E(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    AbstractC1194n2.a(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    AbstractC1194n2.b(iArr[i7], (List) unsafe.getObject(obj, j5), c22, false);
                    continue;
                    i7 += 3;
                    i6 = 1048575;
                    c1149e2 = this;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    AbstractC1194n2.w(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    AbstractC1194n2.A(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    AbstractC1194n2.C(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    AbstractC1194n2.d(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    AbstractC1194n2.B(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case 40:
                    AbstractC1194n2.z(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case 41:
                    AbstractC1194n2.y(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    AbstractC1194n2.v(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    AbstractC1194n2.c(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    AbstractC1194n2.x(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    AbstractC1194n2.D(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    AbstractC1194n2.E(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    AbstractC1194n2.a(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    AbstractC1194n2.b(iArr[i7], (List) unsafe.getObject(obj, j5), c22, true);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    int i20 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j5);
                    InterfaceC1184l2 K6 = c1149e2.K(i7);
                    int i21 = AbstractC1194n2.f15536b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i22 = 0; i22 < list4.size(); i22++) {
                            ((C1216s1) c22).H(i20, list4.get(i22), K6);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j5) != null) {
                        android.support.v4.media.session.b.a(c1149e2.L(i7));
                        throw th;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.t(i10, B(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.w(i10, C(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.l(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.E(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.r(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.C(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.k(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.a(i10, w(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        x(i10, unsafe.getObject(obj, j5), c22);
                        break;
                    }
                    break;
                case 60:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.J(i10, unsafe.getObject(obj, j5), c1149e2.K(i7));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.I(i10, (AbstractC1178k1) unsafe.getObject(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.i(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.q(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.y(i10, D(obj, j5));
                        break;
                    }
                    break;
                case 65:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.p(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.B(i10, D(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.u(i10, I(obj, j5));
                        break;
                    }
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (c1149e2.v(obj, i10, i7)) {
                        c22.H(i10, unsafe.getObject(obj, j5), c1149e2.K(i7));
                        break;
                    }
                    break;
            }
            i7 += 3;
            i6 = 1048575;
            c1149e2 = this;
        }
        ((F1) obj).zzc.k(c22);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1184l2
    public final void i(Object obj, byte[] bArr, int i5, int i6, Z0 z02) {
        y(obj, bArr, i5, i6, 0, z02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0cd9, code lost:
    
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0d2c, code lost:
    
        if (r1 == 1048575) goto L498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0d2e, code lost:
    
        r13.putInt(r8, r1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0d32, code lost:
    
        r1 = r0.f15477h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d36, code lost:
    
        if (r1 >= r0.f15478i) goto L616;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0d38, code lost:
    
        r2 = r0.f15476g;
        r3 = r0.f15470a;
        r2 = r2[r1];
        r3 = r3[r2];
        r3 = com.google.android.gms.internal.play_billing.AbstractC1241y2.k(r8, r0.H(r2) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0d4e, code lost:
    
        if (r3 != null) goto L504;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0d5a, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0d57, code lost:
    
        if (r0.J(r2) != null) goto L617;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0d5d, code lost:
    
        r3 = (com.google.android.gms.internal.play_billing.V1) r3;
        android.support.v4.media.session.b.a(r0.L(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0d66, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0d69, code lost:
    
        if (r14 != 0) goto L516;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d6b, code lost:
    
        if (r7 != r4) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0d73, code lost:
    
        throw new com.google.android.gms.internal.play_billing.N1("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d78, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0d74, code lost:
    
        if (r7 > r4) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d76, code lost:
    
        if (r10 != r14) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0d7e, code lost:
    
        throw new com.google.android.gms.internal.play_billing.N1("Failed to parse the message.");
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0a19 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0cd4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ccb  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0ce3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0a02 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int y(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.play_billing.Z0 r41) {
        /*
            Method dump skipped, instructions count: 3600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1149e2.y(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.Z0):int");
    }
}
