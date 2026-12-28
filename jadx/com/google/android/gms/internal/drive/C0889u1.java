package com.google.android.gms.internal.drive;

import com.FF.voiceengine.FFVoiceConst;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.drive.u1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0889u1 implements C1 {

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f14038r = new int[0];

    /* renamed from: s, reason: collision with root package name */
    private static final Unsafe f14039s = a2.t();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f14040a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f14041b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14042c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14043d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC0878q1 f14044e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f14045f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f14046g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f14047h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f14048i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f14049j;

    /* renamed from: k, reason: collision with root package name */
    private final int f14050k;

    /* renamed from: l, reason: collision with root package name */
    private final int f14051l;

    /* renamed from: m, reason: collision with root package name */
    private final InterfaceC0895w1 f14052m;

    /* renamed from: n, reason: collision with root package name */
    private final AbstractC0836c1 f14053n;

    /* renamed from: o, reason: collision with root package name */
    private final T1 f14054o;

    /* renamed from: p, reason: collision with root package name */
    private final I0 f14055p;

    /* renamed from: q, reason: collision with root package name */
    private final InterfaceC0863l1 f14056q;

    private C0889u1(int[] iArr, Object[] objArr, int i5, int i6, InterfaceC0878q1 interfaceC0878q1, boolean z5, boolean z6, int[] iArr2, int i7, int i8, InterfaceC0895w1 interfaceC0895w1, AbstractC0836c1 abstractC0836c1, T1 t12, I0 i02, InterfaceC0863l1 interfaceC0863l1) {
        this.f14040a = iArr;
        this.f14041b = objArr;
        this.f14042c = i5;
        this.f14043d = i6;
        this.f14046g = interfaceC0878q1 instanceof T0;
        this.f14047h = z5;
        this.f14045f = i02 != null && i02.f(interfaceC0878q1);
        this.f14048i = false;
        this.f14049j = iArr2;
        this.f14050k = i7;
        this.f14051l = i8;
        this.f14052m = interfaceC0895w1;
        this.f14053n = abstractC0836c1;
        this.f14054o = t12;
        this.f14055p = i02;
        this.f14044e = interfaceC0878q1;
        this.f14056q = interfaceC0863l1;
    }

    private static double A(Object obj, long j5) {
        return ((Double) a2.G(obj, j5)).doubleValue();
    }

    private static float B(Object obj, long j5) {
        return ((Float) a2.G(obj, j5)).floatValue();
    }

    private static int C(Object obj, long j5) {
        return ((Integer) a2.G(obj, j5)).intValue();
    }

    private static long D(Object obj, long j5) {
        return ((Long) a2.G(obj, j5)).longValue();
    }

    private static boolean E(Object obj, long j5) {
        return ((Boolean) a2.G(obj, j5)).booleanValue();
    }

    private static int f(T1 t12, Object obj) {
        return t12.f(t12.g(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.drive.C0889u1 g(java.lang.Class r34, com.google.android.gms.internal.drive.InterfaceC0872o1 r35, com.google.android.gms.internal.drive.InterfaceC0895w1 r36, com.google.android.gms.internal.drive.AbstractC0836c1 r37, com.google.android.gms.internal.drive.T1 r38, com.google.android.gms.internal.drive.I0 r39, com.google.android.gms.internal.drive.InterfaceC0863l1 r40) {
        /*
            Method dump skipped, instructions count: 1079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.C0889u1.g(java.lang.Class, com.google.android.gms.internal.drive.o1, com.google.android.gms.internal.drive.w1, com.google.android.gms.internal.drive.c1, com.google.android.gms.internal.drive.T1, com.google.android.gms.internal.drive.I0, com.google.android.gms.internal.drive.l1):com.google.android.gms.internal.drive.u1");
    }

    private static Field h(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    private static void i(int i5, Object obj, o2 o2Var) {
        if (obj instanceof String) {
            o2Var.s(i5, (String) obj);
        } else {
            o2Var.E(i5, (AbstractC0874p0) obj);
        }
    }

    private static void j(T1 t12, Object obj, o2 o2Var) {
        t12.a(t12.g(obj), o2Var);
    }

    private final void k(o2 o2Var, int i5, Object obj, int i6) {
        if (obj != null) {
            this.f14056q.b(r(i6));
            o2Var.p(i5, null, this.f14056q.d(obj));
        }
    }

    private final void l(Object obj, Object obj2, int i5) {
        long s5 = s(i5) & 1048575;
        if (m(obj2, i5)) {
            Object G5 = a2.G(obj, s5);
            Object G6 = a2.G(obj2, s5);
            if (G5 != null && G6 != null) {
                a2.g(obj, s5, U0.c(G5, G6));
                u(obj, i5);
            } else if (G6 != null) {
                a2.g(obj, s5, G6);
                u(obj, i5);
            }
        }
    }

    private final boolean m(Object obj, int i5) {
        if (!this.f14047h) {
            int t5 = t(i5);
            return (a2.A(obj, (long) (t5 & 1048575)) & (1 << (t5 >>> 20))) != 0;
        }
        int s5 = s(i5);
        long j5 = s5 & 1048575;
        switch ((s5 & 267386880) >>> 20) {
            case 0:
                return a2.F(obj, j5) != 0.0d;
            case 1:
                return a2.E(obj, j5) != 0.0f;
            case 2:
                return a2.B(obj, j5) != 0;
            case 3:
                return a2.B(obj, j5) != 0;
            case 4:
                return a2.A(obj, j5) != 0;
            case 5:
                return a2.B(obj, j5) != 0;
            case 6:
                return a2.A(obj, j5) != 0;
            case 7:
                return a2.D(obj, j5);
            case 8:
                Object G5 = a2.G(obj, j5);
                if (G5 instanceof String) {
                    return !((String) G5).isEmpty();
                }
                if (G5 instanceof AbstractC0874p0) {
                    return !AbstractC0874p0.f14029b.equals(G5);
                }
                throw new IllegalArgumentException();
            case 9:
                return a2.G(obj, j5) != null;
            case 10:
                return !AbstractC0874p0.f14029b.equals(a2.G(obj, j5));
            case 11:
                return a2.A(obj, j5) != 0;
            case 12:
                return a2.A(obj, j5) != 0;
            case 13:
                return a2.A(obj, j5) != 0;
            case 14:
                return a2.B(obj, j5) != 0;
            case 15:
                return a2.A(obj, j5) != 0;
            case 16:
                return a2.B(obj, j5) != 0;
            case 17:
                return a2.G(obj, j5) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean n(Object obj, int i5, int i6) {
        return a2.A(obj, (long) (t(i6) & 1048575)) == i5;
    }

    private final boolean o(Object obj, int i5, int i6, int i7) {
        return this.f14047h ? m(obj, i5) : (i6 & i7) != 0;
    }

    private static boolean p(Object obj, int i5, C1 c12) {
        return c12.e(a2.G(obj, i5 & 1048575));
    }

    private final C1 q(int i5) {
        int i6 = (i5 / 3) << 1;
        C1 c12 = (C1) this.f14041b[i6];
        if (c12 != null) {
            return c12;
        }
        C1 b5 = A1.a().b((Class) this.f14041b[i6 + 1]);
        this.f14041b[i6] = b5;
        return b5;
    }

    private final Object r(int i5) {
        return this.f14041b[(i5 / 3) << 1];
    }

    private final int s(int i5) {
        return this.f14040a[i5 + 1];
    }

    private final int t(int i5) {
        return this.f14040a[i5 + 2];
    }

    private final void u(Object obj, int i5) {
        if (this.f14047h) {
            return;
        }
        int t5 = t(i5);
        long j5 = t5 & 1048575;
        a2.e(obj, j5, a2.A(obj, j5) | (1 << (t5 >>> 20)));
    }

    private final void v(Object obj, int i5, int i6) {
        a2.e(obj, t(i6) & 1048575, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void w(java.lang.Object r19, com.google.android.gms.internal.drive.o2 r20) {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.C0889u1.w(java.lang.Object, com.google.android.gms.internal.drive.o2):void");
    }

    private final void x(Object obj, Object obj2, int i5) {
        int s5 = s(i5);
        int i6 = this.f14040a[i5];
        long j5 = s5 & 1048575;
        if (n(obj2, i6, i5)) {
            Object G5 = a2.G(obj, j5);
            Object G6 = a2.G(obj2, j5);
            if (G5 != null && G6 != null) {
                a2.g(obj, j5, U0.c(G5, G6));
                v(obj, i6, i5);
            } else if (G6 != null) {
                a2.g(obj, j5, G6);
                v(obj, i6, i5);
            }
        }
    }

    private final boolean y(Object obj, Object obj2, int i5) {
        return m(obj, i5) == m(obj2, i5);
    }

    private static List z(Object obj, long j5) {
        return (List) a2.G(obj, j5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.drive.C1
    public final int a(Object obj) {
        int i5;
        int i6;
        int W5;
        int M5;
        int l02;
        int K5;
        int o5;
        int q5;
        int z5;
        int K6;
        int o6;
        int q6;
        int i7 = 267386880;
        if (!this.f14047h) {
            Unsafe unsafe = f14039s;
            int i8 = -1;
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < this.f14040a.length; i11 += 3) {
                int s5 = s(i11);
                int[] iArr = this.f14040a;
                int i12 = iArr[i11];
                int i13 = (s5 & 267386880) >>> 20;
                if (i13 <= 17) {
                    i5 = iArr[i11 + 2];
                    int i14 = i5 & 1048575;
                    i6 = 1 << (i5 >>> 20);
                    if (i14 != i8) {
                        i10 = unsafe.getInt(obj, i14);
                        i8 = i14;
                    }
                } else {
                    i5 = (!this.f14048i || i13 < P0.f13864r1.a() || i13 > P0.f13827E1.a()) ? 0 : this.f14040a[i11 + 2] & 1048575;
                    i6 = 0;
                }
                long j5 = s5 & 1048575;
                switch (i13) {
                    case 0:
                        if ((i10 & i6) != 0) {
                            i9 += D0.z(i12, 0.0d);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if ((i10 & i6) != 0) {
                            i9 += D0.A(i12, 0.0f);
                            break;
                        }
                    case 2:
                        if ((i10 & i6) != 0) {
                            W5 = D0.W(i12, unsafe.getLong(obj, j5));
                            i9 += W5;
                        }
                        break;
                    case 3:
                        if ((i10 & i6) != 0) {
                            W5 = D0.b0(i12, unsafe.getLong(obj, j5));
                            i9 += W5;
                        }
                        break;
                    case 4:
                        if ((i10 & i6) != 0) {
                            W5 = D0.f0(i12, unsafe.getInt(obj, j5));
                            i9 += W5;
                        }
                        break;
                    case 5:
                        if ((i10 & i6) != 0) {
                            W5 = D0.g0(i12, 0L);
                            i9 += W5;
                        }
                        break;
                    case 6:
                        if ((i10 & i6) != 0) {
                            W5 = D0.k0(i12, 0);
                            i9 += W5;
                            break;
                        }
                    case 7:
                        if ((i10 & i6) != 0) {
                            M5 = D0.M(i12, true);
                            i9 += M5;
                        }
                        break;
                    case 8:
                        if ((i10 & i6) != 0) {
                            Object object = unsafe.getObject(obj, j5);
                            M5 = object instanceof AbstractC0874p0 ? D0.K(i12, (AbstractC0874p0) object) : D0.C(i12, (String) object);
                            i9 += M5;
                        }
                        break;
                    case 9:
                        if ((i10 & i6) != 0) {
                            M5 = E1.l(i12, unsafe.getObject(obj, j5), q(i11));
                            i9 += M5;
                        }
                        break;
                    case 10:
                        if ((i10 & i6) != 0) {
                            M5 = D0.K(i12, (AbstractC0874p0) unsafe.getObject(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case 11:
                        if ((i10 & i6) != 0) {
                            M5 = D0.h0(i12, unsafe.getInt(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case 12:
                        if ((i10 & i6) != 0) {
                            M5 = D0.m0(i12, unsafe.getInt(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case 13:
                        if ((i10 & i6) != 0) {
                            l02 = D0.l0(i12, 0);
                            i9 += l02;
                        }
                        break;
                    case 14:
                        if ((i10 & i6) != 0) {
                            M5 = D0.i0(i12, 0L);
                            i9 += M5;
                        }
                        break;
                    case 15:
                        if ((i10 & i6) != 0) {
                            M5 = D0.j0(i12, unsafe.getInt(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case 16:
                        if ((i10 & i6) != 0) {
                            M5 = D0.d0(i12, unsafe.getLong(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case 17:
                        if ((i10 & i6) != 0) {
                            M5 = D0.L(i12, (InterfaceC0878q1) unsafe.getObject(obj, j5), q(i11));
                            i9 += M5;
                        }
                        break;
                    case 18:
                        M5 = E1.a0(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case 19:
                        M5 = E1.Z(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case 20:
                        M5 = E1.S(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case 21:
                        M5 = E1.T(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        M5 = E1.W(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        M5 = E1.a0(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        M5 = E1.Z(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        M5 = E1.b0(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case 26:
                        M5 = E1.m(i12, (List) unsafe.getObject(obj, j5));
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                        M5 = E1.n(i12, (List) unsafe.getObject(obj, j5), q(i11));
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                        M5 = E1.q(i12, (List) unsafe.getObject(obj, j5));
                        i9 += M5;
                        break;
                    case 29:
                        M5 = E1.X(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                        M5 = E1.V(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                        M5 = E1.Z(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                        M5 = E1.a0(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                        M5 = E1.Y(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                        M5 = E1.U(i12, (List) unsafe.getObject(obj, j5), false);
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                        K5 = E1.K((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                        K5 = E1.I((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                        K5 = E1.a((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                        K5 = E1.h((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                        K5 = E1.v((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case 40:
                        K5 = E1.K((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case 41:
                        K5 = E1.I((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                        K5 = E1.M((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                        K5 = E1.C((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                        K5 = E1.s((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                        K5 = E1.I((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                        K5 = E1.K((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                        K5 = E1.F((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                        K5 = E1.o((List) unsafe.getObject(obj, j5));
                        if (K5 > 0) {
                            if (this.f14048i) {
                                unsafe.putInt(obj, i5, K5);
                            }
                            o5 = D0.o(i12);
                            q5 = D0.q(K5);
                            M5 = o5 + q5 + K5;
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                        M5 = E1.r(i12, (List) unsafe.getObject(obj, j5), q(i11));
                        i9 += M5;
                        break;
                    case 50:
                        M5 = this.f14056q.c(i12, unsafe.getObject(obj, j5), r(i11));
                        i9 += M5;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                        if (n(obj, i12, i11)) {
                            i9 += D0.z(i12, 0.0d);
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                        if (n(obj, i12, i11)) {
                            l02 = D0.A(i12, 0.0f);
                            i9 += l02;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.W(i12, D(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.b0(i12, D(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.f0(i12, C(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.g0(i12, 0L);
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                        if (n(obj, i12, i11)) {
                            l02 = D0.k0(i12, 0);
                            i9 += l02;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.M(i12, true);
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                        if (n(obj, i12, i11)) {
                            Object object2 = unsafe.getObject(obj, j5);
                            M5 = object2 instanceof AbstractC0874p0 ? D0.K(i12, (AbstractC0874p0) object2) : D0.C(i12, (String) object2);
                            i9 += M5;
                        }
                        break;
                    case 60:
                        if (n(obj, i12, i11)) {
                            M5 = E1.l(i12, unsafe.getObject(obj, j5), q(i11));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.K(i12, (AbstractC0874p0) unsafe.getObject(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.h0(i12, C(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.m0(i12, C(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                        if (n(obj, i12, i11)) {
                            l02 = D0.l0(i12, 0);
                            i9 += l02;
                        }
                        break;
                    case 65:
                        if (n(obj, i12, i11)) {
                            M5 = D0.i0(i12, 0L);
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.j0(i12, C(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.d0(i12, D(obj, j5));
                            i9 += M5;
                        }
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                        if (n(obj, i12, i11)) {
                            M5 = D0.L(i12, (InterfaceC0878q1) unsafe.getObject(obj, j5), q(i11));
                            i9 += M5;
                        }
                        break;
                }
            }
            int i15 = 0;
            int f5 = i9 + f(this.f14054o, obj);
            if (!this.f14045f) {
                return f5;
            }
            M0 c5 = this.f14055p.c(obj);
            for (int i16 = 0; i16 < c5.f13810a.o(); i16++) {
                Map.Entry i17 = c5.f13810a.i(i16);
                android.support.v4.media.session.b.a(i17.getKey());
                i15 += M0.h(null, i17.getValue());
            }
            for (Map.Entry entry : c5.f13810a.p()) {
                android.support.v4.media.session.b.a(entry.getKey());
                i15 += M0.h(null, entry.getValue());
            }
            return f5 + i15;
        }
        Unsafe unsafe2 = f14039s;
        int i18 = 0;
        int i19 = 0;
        while (i18 < this.f14040a.length) {
            int s6 = s(i18);
            int i20 = (s6 & i7) >>> 20;
            int i21 = this.f14040a[i18];
            long j6 = s6 & 1048575;
            int i22 = (i20 < P0.f13864r1.a() || i20 > P0.f13827E1.a()) ? 0 : this.f14040a[i18 + 2] & 1048575;
            switch (i20) {
                case 0:
                    if (m(obj, i18)) {
                        z5 = D0.z(i21, 0.0d);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m(obj, i18)) {
                        z5 = D0.A(i21, 0.0f);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m(obj, i18)) {
                        z5 = D0.W(i21, a2.B(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m(obj, i18)) {
                        z5 = D0.b0(i21, a2.B(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m(obj, i18)) {
                        z5 = D0.f0(i21, a2.A(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m(obj, i18)) {
                        z5 = D0.g0(i21, 0L);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m(obj, i18)) {
                        z5 = D0.k0(i21, 0);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m(obj, i18)) {
                        z5 = D0.M(i21, true);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m(obj, i18)) {
                        Object G5 = a2.G(obj, j6);
                        z5 = G5 instanceof AbstractC0874p0 ? D0.K(i21, (AbstractC0874p0) G5) : D0.C(i21, (String) G5);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (m(obj, i18)) {
                        z5 = E1.l(i21, a2.G(obj, j6), q(i18));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (m(obj, i18)) {
                        z5 = D0.K(i21, (AbstractC0874p0) a2.G(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m(obj, i18)) {
                        z5 = D0.h0(i21, a2.A(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m(obj, i18)) {
                        z5 = D0.m0(i21, a2.A(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m(obj, i18)) {
                        z5 = D0.l0(i21, 0);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m(obj, i18)) {
                        z5 = D0.i0(i21, 0L);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m(obj, i18)) {
                        z5 = D0.j0(i21, a2.A(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m(obj, i18)) {
                        z5 = D0.d0(i21, a2.B(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (m(obj, i18)) {
                        z5 = D0.L(i21, (InterfaceC0878q1) a2.G(obj, j6), q(i18));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    z5 = E1.a0(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case 19:
                    z5 = E1.Z(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case 20:
                    z5 = E1.S(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case 21:
                    z5 = E1.T(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    z5 = E1.W(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    z5 = E1.a0(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    z5 = E1.Z(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    z5 = E1.b0(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case 26:
                    z5 = E1.m(i21, z(obj, j6));
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    z5 = E1.n(i21, z(obj, j6), q(i18));
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    z5 = E1.q(i21, z(obj, j6));
                    i19 += z5;
                    break;
                case 29:
                    z5 = E1.X(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    z5 = E1.V(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    z5 = E1.Z(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    z5 = E1.a0(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    z5 = E1.Y(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    z5 = E1.U(i21, z(obj, j6), false);
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    K6 = E1.K((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    K6 = E1.I((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    K6 = E1.a((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    K6 = E1.h((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    K6 = E1.v((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case 40:
                    K6 = E1.K((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case 41:
                    K6 = E1.I((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    K6 = E1.M((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    K6 = E1.C((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    K6 = E1.s((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    K6 = E1.I((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    K6 = E1.K((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    K6 = E1.F((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    K6 = E1.o((List) unsafe2.getObject(obj, j6));
                    if (K6 <= 0) {
                        break;
                    } else {
                        if (this.f14048i) {
                            unsafe2.putInt(obj, i22, K6);
                        }
                        o6 = D0.o(i21);
                        q6 = D0.q(K6);
                        z5 = o6 + q6 + K6;
                        i19 += z5;
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    z5 = E1.r(i21, z(obj, j6), q(i18));
                    i19 += z5;
                    break;
                case 50:
                    z5 = this.f14056q.c(i21, a2.G(obj, j6), r(i18));
                    i19 += z5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.z(i21, 0.0d);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.A(i21, 0.0f);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.W(i21, D(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.b0(i21, D(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.f0(i21, C(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.g0(i21, 0L);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.k0(i21, 0);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.M(i21, true);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (n(obj, i21, i18)) {
                        Object G6 = a2.G(obj, j6);
                        z5 = G6 instanceof AbstractC0874p0 ? D0.K(i21, (AbstractC0874p0) G6) : D0.C(i21, (String) G6);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (n(obj, i21, i18)) {
                        z5 = E1.l(i21, a2.G(obj, j6), q(i18));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.K(i21, (AbstractC0874p0) a2.G(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.h0(i21, C(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.m0(i21, C(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.l0(i21, 0);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (n(obj, i21, i18)) {
                        z5 = D0.i0(i21, 0L);
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.j0(i21, C(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.d0(i21, D(obj, j6));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (n(obj, i21, i18)) {
                        z5 = D0.L(i21, (InterfaceC0878q1) a2.G(obj, j6), q(i18));
                        i19 += z5;
                        break;
                    } else {
                        break;
                    }
            }
            i18 += 3;
            i7 = 267386880;
        }
        return i19 + f(this.f14054o, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0a2a  */
    @Override // com.google.android.gms.internal.drive.C1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.Object r14, com.google.android.gms.internal.drive.o2 r15) {
        /*
            Method dump skipped, instructions count: 2916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.C0889u1.b(java.lang.Object, com.google.android.gms.internal.drive.o2):void");
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final void c(Object obj, Object obj2) {
        obj2.getClass();
        for (int i5 = 0; i5 < this.f14040a.length; i5 += 3) {
            int s5 = s(i5);
            long j5 = 1048575 & s5;
            int i6 = this.f14040a[i5];
            switch ((s5 & 267386880) >>> 20) {
                case 0:
                    if (m(obj2, i5)) {
                        a2.c(obj, j5, a2.F(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m(obj2, i5)) {
                        a2.d(obj, j5, a2.E(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m(obj2, i5)) {
                        a2.f(obj, j5, a2.B(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m(obj2, i5)) {
                        a2.f(obj, j5, a2.B(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m(obj2, i5)) {
                        a2.e(obj, j5, a2.A(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m(obj2, i5)) {
                        a2.f(obj, j5, a2.B(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m(obj2, i5)) {
                        a2.e(obj, j5, a2.A(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m(obj2, i5)) {
                        a2.h(obj, j5, a2.D(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m(obj2, i5)) {
                        a2.g(obj, j5, a2.G(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    l(obj, obj2, i5);
                    break;
                case 10:
                    if (m(obj2, i5)) {
                        a2.g(obj, j5, a2.G(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m(obj2, i5)) {
                        a2.e(obj, j5, a2.A(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m(obj2, i5)) {
                        a2.e(obj, j5, a2.A(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m(obj2, i5)) {
                        a2.e(obj, j5, a2.A(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m(obj2, i5)) {
                        a2.f(obj, j5, a2.B(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m(obj2, i5)) {
                        a2.e(obj, j5, a2.A(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m(obj2, i5)) {
                        a2.f(obj, j5, a2.B(obj2, j5));
                        u(obj, i5);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    l(obj, obj2, i5);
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
                    this.f14053n.b(obj, obj2, j5);
                    break;
                case 50:
                    E1.f(this.f14056q, obj, obj2, j5);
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
                    if (n(obj2, i6, i5)) {
                        a2.g(obj, j5, a2.G(obj2, j5));
                        v(obj, i6, i5);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    x(obj, obj2, i5);
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                case 65:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (n(obj2, i6, i5)) {
                        a2.g(obj, j5, a2.G(obj2, j5));
                        v(obj, i6, i5);
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    x(obj, obj2, i5);
                    break;
            }
        }
        if (this.f14047h) {
            return;
        }
        E1.g(this.f14054o, obj, obj2);
        if (this.f14045f) {
            E1.e(this.f14055p, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final void d(Object obj) {
        int i5;
        int i6 = this.f14050k;
        while (true) {
            i5 = this.f14051l;
            if (i6 >= i5) {
                break;
            }
            long s5 = s(this.f14049j[i6]) & 1048575;
            Object G5 = a2.G(obj, s5);
            if (G5 != null) {
                a2.g(obj, s5, this.f14056q.a(G5));
            }
            i6++;
        }
        int length = this.f14049j.length;
        while (i5 < length) {
            this.f14053n.a(obj, this.f14049j[i5]);
            i5++;
        }
        this.f14054o.c(obj);
        if (this.f14045f) {
            this.f14055p.e(obj);
        }
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final boolean e(Object obj) {
        int i5;
        int i6 = -1;
        int i7 = 0;
        for (int i8 = 0; i8 < this.f14050k; i8++) {
            int i9 = this.f14049j[i8];
            int i10 = this.f14040a[i9];
            int s5 = s(i9);
            if (this.f14047h) {
                i5 = 0;
            } else {
                int i11 = this.f14040a[i9 + 2];
                int i12 = i11 & 1048575;
                i5 = 1 << (i11 >>> 20);
                if (i12 != i6) {
                    i7 = f14039s.getInt(obj, i12);
                    i6 = i12;
                }
            }
            if ((268435456 & s5) != 0 && !o(obj, i9, i7, i5)) {
                return false;
            }
            int i13 = (267386880 & s5) >>> 20;
            if (i13 != 9 && i13 != 17) {
                if (i13 != 27) {
                    if (i13 == 60 || i13 == 68) {
                        if (n(obj, i10, i9) && !p(obj, s5, q(i9))) {
                            return false;
                        }
                    } else if (i13 != 49) {
                        if (i13 == 50 && !this.f14056q.d(a2.G(obj, s5 & 1048575)).isEmpty()) {
                            this.f14056q.b(r(i9));
                            throw null;
                        }
                    }
                }
                List list = (List) a2.G(obj, s5 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    C1 q5 = q(i9);
                    for (int i14 = 0; i14 < list.size(); i14++) {
                        if (!q5.e(list.get(i14))) {
                            return false;
                        }
                    }
                }
            } else if (o(obj, i9, i7, i5) && !p(obj, s5, q(i9))) {
                return false;
            }
        }
        return !this.f14045f || this.f14055p.c(obj).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (com.google.android.gms.internal.drive.E1.u(com.google.android.gms.internal.drive.a2.G(r10, r6), com.google.android.gms.internal.drive.a2.G(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.drive.a2.B(r10, r6) == com.google.android.gms.internal.drive.a2.B(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008f, code lost:
    
        if (com.google.android.gms.internal.drive.a2.A(r10, r6) == com.google.android.gms.internal.drive.a2.A(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a2, code lost:
    
        if (com.google.android.gms.internal.drive.a2.B(r10, r6) == com.google.android.gms.internal.drive.a2.B(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b3, code lost:
    
        if (com.google.android.gms.internal.drive.a2.A(r10, r6) == com.google.android.gms.internal.drive.a2.A(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c4, code lost:
    
        if (com.google.android.gms.internal.drive.a2.A(r10, r6) == com.google.android.gms.internal.drive.a2.A(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        if (com.google.android.gms.internal.drive.a2.A(r10, r6) == com.google.android.gms.internal.drive.a2.A(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ec, code lost:
    
        if (com.google.android.gms.internal.drive.E1.u(com.google.android.gms.internal.drive.a2.G(r10, r6), com.google.android.gms.internal.drive.a2.G(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0102, code lost:
    
        if (com.google.android.gms.internal.drive.E1.u(com.google.android.gms.internal.drive.a2.G(r10, r6), com.google.android.gms.internal.drive.a2.G(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
    
        if (com.google.android.gms.internal.drive.E1.u(com.google.android.gms.internal.drive.a2.G(r10, r6), com.google.android.gms.internal.drive.a2.G(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012a, code lost:
    
        if (com.google.android.gms.internal.drive.a2.D(r10, r6) == com.google.android.gms.internal.drive.a2.D(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013c, code lost:
    
        if (com.google.android.gms.internal.drive.a2.A(r10, r6) == com.google.android.gms.internal.drive.a2.A(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (com.google.android.gms.internal.drive.a2.B(r10, r6) == com.google.android.gms.internal.drive.a2.B(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0162, code lost:
    
        if (com.google.android.gms.internal.drive.a2.A(r10, r6) == com.google.android.gms.internal.drive.a2.A(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0176, code lost:
    
        if (com.google.android.gms.internal.drive.a2.B(r10, r6) == com.google.android.gms.internal.drive.a2.B(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018a, code lost:
    
        if (com.google.android.gms.internal.drive.a2.B(r10, r6) == com.google.android.gms.internal.drive.a2.B(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.drive.a2.E(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.drive.a2.E(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c0, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.drive.a2.F(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.drive.a2.F(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.drive.E1.u(com.google.android.gms.internal.drive.a2.G(r10, r6), com.google.android.gms.internal.drive.a2.G(r11, r6)) != false) goto L105;
     */
    @Override // com.google.android.gms.internal.drive.C1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.C0889u1.equals(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final int hashCode(Object obj) {
        int i5;
        int i6;
        int length = this.f14040a.length;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8 += 3) {
            int s5 = s(i8);
            int i9 = this.f14040a[i8];
            long j5 = 1048575 & s5;
            int i10 = 37;
            switch ((s5 & 267386880) >>> 20) {
                case 0:
                    i5 = i7 * 53;
                    i6 = U0.i(Double.doubleToLongBits(a2.F(obj, j5)));
                    i7 = i5 + i6;
                    break;
                case 1:
                    i5 = i7 * 53;
                    i6 = Float.floatToIntBits(a2.E(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 2:
                    i5 = i7 * 53;
                    i6 = U0.i(a2.B(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 3:
                    i5 = i7 * 53;
                    i6 = U0.i(a2.B(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 4:
                    i5 = i7 * 53;
                    i6 = a2.A(obj, j5);
                    i7 = i5 + i6;
                    break;
                case 5:
                    i5 = i7 * 53;
                    i6 = U0.i(a2.B(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 6:
                    i5 = i7 * 53;
                    i6 = a2.A(obj, j5);
                    i7 = i5 + i6;
                    break;
                case 7:
                    i5 = i7 * 53;
                    i6 = U0.f(a2.D(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 8:
                    i5 = i7 * 53;
                    i6 = ((String) a2.G(obj, j5)).hashCode();
                    i7 = i5 + i6;
                    break;
                case 9:
                    Object G5 = a2.G(obj, j5);
                    if (G5 != null) {
                        i10 = G5.hashCode();
                    }
                    i7 = (i7 * 53) + i10;
                    break;
                case 10:
                    i5 = i7 * 53;
                    i6 = a2.G(obj, j5).hashCode();
                    i7 = i5 + i6;
                    break;
                case 11:
                    i5 = i7 * 53;
                    i6 = a2.A(obj, j5);
                    i7 = i5 + i6;
                    break;
                case 12:
                    i5 = i7 * 53;
                    i6 = a2.A(obj, j5);
                    i7 = i5 + i6;
                    break;
                case 13:
                    i5 = i7 * 53;
                    i6 = a2.A(obj, j5);
                    i7 = i5 + i6;
                    break;
                case 14:
                    i5 = i7 * 53;
                    i6 = U0.i(a2.B(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 15:
                    i5 = i7 * 53;
                    i6 = a2.A(obj, j5);
                    i7 = i5 + i6;
                    break;
                case 16:
                    i5 = i7 * 53;
                    i6 = U0.i(a2.B(obj, j5));
                    i7 = i5 + i6;
                    break;
                case 17:
                    Object G6 = a2.G(obj, j5);
                    if (G6 != null) {
                        i10 = G6.hashCode();
                    }
                    i7 = (i7 * 53) + i10;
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
                    i5 = i7 * 53;
                    i6 = a2.G(obj, j5).hashCode();
                    i7 = i5 + i6;
                    break;
                case 50:
                    i5 = i7 * 53;
                    i6 = a2.G(obj, j5).hashCode();
                    i7 = i5 + i6;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.i(Double.doubleToLongBits(A(obj, j5)));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = Float.floatToIntBits(B(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.i(D(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.i(D(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = C(obj, j5);
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.i(D(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = C(obj, j5);
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.f(E(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = ((String) a2.G(obj, j5)).hashCode();
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = a2.G(obj, j5).hashCode();
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = a2.G(obj, j5).hashCode();
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = C(obj, j5);
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = C(obj, j5);
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = C(obj, j5);
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.i(D(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = C(obj, j5);
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = U0.i(D(obj, j5));
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (n(obj, i9, i8)) {
                        i5 = i7 * 53;
                        i6 = a2.G(obj, j5).hashCode();
                        i7 = i5 + i6;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i7 * 53) + this.f14054o.g(obj).hashCode();
        return this.f14045f ? (hashCode * 53) + this.f14055p.c(obj).hashCode() : hashCode;
    }
}
