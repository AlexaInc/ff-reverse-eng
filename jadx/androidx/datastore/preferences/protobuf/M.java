package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0491u;
import androidx.datastore.preferences.protobuf.k0;
import androidx.datastore.preferences.protobuf.l0;
import com.FF.voiceengine.FFVoiceConst;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M implements Y {

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f6432r = new int[0];

    /* renamed from: s, reason: collision with root package name */
    private static final Unsafe f6433s = i0.A();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f6434a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f6435b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6436c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6437d;

    /* renamed from: e, reason: collision with root package name */
    private final J f6438e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f6439f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6440g;

    /* renamed from: h, reason: collision with root package name */
    private final T f6441h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f6442i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f6443j;

    /* renamed from: k, reason: collision with root package name */
    private final int f6444k;

    /* renamed from: l, reason: collision with root package name */
    private final int f6445l;

    /* renamed from: m, reason: collision with root package name */
    private final O f6446m;

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC0495y f6447n;

    /* renamed from: o, reason: collision with root package name */
    private final f0 f6448o;

    /* renamed from: p, reason: collision with root package name */
    private final AbstractC0485n f6449p;

    /* renamed from: q, reason: collision with root package name */
    private final E f6450q;

    private M(int[] iArr, Object[] objArr, int i5, int i6, J j5, T t5, boolean z5, int[] iArr2, int i7, int i8, O o5, InterfaceC0495y interfaceC0495y, f0 f0Var, AbstractC0485n abstractC0485n, E e5) {
        this.f6434a = iArr;
        this.f6435b = objArr;
        this.f6436c = i5;
        this.f6437d = i6;
        this.f6440g = j5 instanceof AbstractC0490t;
        this.f6441h = t5;
        this.f6439f = abstractC0485n != null && abstractC0485n.e(j5);
        this.f6442i = z5;
        this.f6443j = iArr2;
        this.f6444k = i7;
        this.f6445l = i8;
        this.f6446m = o5;
        this.f6447n = interfaceC0495y;
        this.f6448o = f0Var;
        this.f6449p = abstractC0485n;
        this.f6438e = j5;
        this.f6450q = e5;
    }

    private final void A(Object obj, int i5, Object obj2, C0484m c0484m, X x5) {
        long K5 = K(d0(i5));
        Object z5 = i0.z(obj, K5);
        if (z5 == null) {
            z5 = this.f6450q.newMapField(obj2);
            i0.O(obj, K5, z5);
        } else if (this.f6450q.isImmutable(z5)) {
            Object newMapField = this.f6450q.newMapField(obj2);
            this.f6450q.mergeFrom(newMapField, z5);
            i0.O(obj, K5, newMapField);
            z5 = newMapField;
        }
        x5.b(this.f6450q.forMutableMapData(z5), this.f6450q.forMapMetadata(obj2), c0484m);
    }

    private void B(Object obj, Object obj2, int i5) {
        if (p(obj2, i5)) {
            long K5 = K(d0(i5));
            Unsafe unsafe = f6433s;
            Object object = unsafe.getObject(obj2, K5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + J(i5) + " is present but null: " + obj2);
            }
            Y l5 = l(i5);
            if (!p(obj, i5)) {
                if (u(object)) {
                    Object newInstance = l5.newInstance();
                    l5.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, K5, newInstance);
                } else {
                    unsafe.putObject(obj, K5, object);
                }
                X(obj, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, K5);
            if (!u(object2)) {
                Object newInstance2 = l5.newInstance();
                l5.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, K5, newInstance2);
                object2 = newInstance2;
            }
            l5.mergeFrom(object2, object);
        }
    }

    private void C(Object obj, Object obj2, int i5) {
        int J5 = J(i5);
        if (w(obj2, J5, i5)) {
            long K5 = K(d0(i5));
            Unsafe unsafe = f6433s;
            Object object = unsafe.getObject(obj2, K5);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + J(i5) + " is present but null: " + obj2);
            }
            Y l5 = l(i5);
            if (!w(obj, J5, i5)) {
                if (u(object)) {
                    Object newInstance = l5.newInstance();
                    l5.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, K5, newInstance);
                } else {
                    unsafe.putObject(obj, K5, object);
                }
                Y(obj, J5, i5);
                return;
            }
            Object object2 = unsafe.getObject(obj, K5);
            if (!u(object2)) {
                Object newInstance2 = l5.newInstance();
                l5.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, K5, newInstance2);
                object2 = newInstance2;
            }
            l5.mergeFrom(object2, object);
        }
    }

    private void D(Object obj, Object obj2, int i5) {
        int d02 = d0(i5);
        long K5 = K(d02);
        int J5 = J(i5);
        switch (c0(d02)) {
            case 0:
                if (p(obj2, i5)) {
                    i0.K(obj, K5, i0.u(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 1:
                if (p(obj2, i5)) {
                    i0.L(obj, K5, i0.v(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 2:
                if (p(obj2, i5)) {
                    i0.N(obj, K5, i0.x(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 3:
                if (p(obj2, i5)) {
                    i0.N(obj, K5, i0.x(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 4:
                if (p(obj2, i5)) {
                    i0.M(obj, K5, i0.w(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 5:
                if (p(obj2, i5)) {
                    i0.N(obj, K5, i0.x(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 6:
                if (p(obj2, i5)) {
                    i0.M(obj, K5, i0.w(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 7:
                if (p(obj2, i5)) {
                    i0.E(obj, K5, i0.p(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 8:
                if (p(obj2, i5)) {
                    i0.O(obj, K5, i0.z(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 9:
                B(obj, obj2, i5);
                break;
            case 10:
                if (p(obj2, i5)) {
                    i0.O(obj, K5, i0.z(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 11:
                if (p(obj2, i5)) {
                    i0.M(obj, K5, i0.w(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 12:
                if (p(obj2, i5)) {
                    i0.M(obj, K5, i0.w(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 13:
                if (p(obj2, i5)) {
                    i0.M(obj, K5, i0.w(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 14:
                if (p(obj2, i5)) {
                    i0.N(obj, K5, i0.x(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 15:
                if (p(obj2, i5)) {
                    i0.M(obj, K5, i0.w(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 16:
                if (p(obj2, i5)) {
                    i0.N(obj, K5, i0.x(obj2, K5));
                    X(obj, i5);
                    break;
                }
                break;
            case 17:
                B(obj, obj2, i5);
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
                this.f6447n.a(obj, obj2, K5);
                break;
            case 50:
                a0.E(this.f6450q, obj, obj2, K5);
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
                if (w(obj2, J5, i5)) {
                    i0.O(obj, K5, i0.z(obj2, K5));
                    Y(obj, J5, i5);
                    break;
                }
                break;
            case 60:
                C(obj, obj2, i5);
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
            case 65:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                if (w(obj2, J5, i5)) {
                    i0.O(obj, K5, i0.z(obj2, K5));
                    Y(obj, J5, i5);
                    break;
                }
                break;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                C(obj, obj2, i5);
                break;
        }
    }

    private Object E(Object obj, int i5) {
        Y l5 = l(i5);
        long K5 = K(d0(i5));
        if (!p(obj, i5)) {
            return l5.newInstance();
        }
        Object object = f6433s.getObject(obj, K5);
        if (u(object)) {
            return object;
        }
        Object newInstance = l5.newInstance();
        if (object != null) {
            l5.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    private Object F(Object obj, int i5, int i6) {
        Y l5 = l(i6);
        if (!w(obj, i5, i6)) {
            return l5.newInstance();
        }
        Object object = f6433s.getObject(obj, K(d0(i6)));
        if (u(object)) {
            return object;
        }
        Object newInstance = l5.newInstance();
        if (object != null) {
            l5.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    static M G(Class cls, H h5, O o5, InterfaceC0495y interfaceC0495y, f0 f0Var, AbstractC0485n abstractC0485n, E e5) {
        if (h5 instanceof W) {
            return I((W) h5, o5, interfaceC0495y, f0Var, abstractC0485n, e5);
        }
        android.support.v4.media.session.b.a(h5);
        return H(null, o5, interfaceC0495y, f0Var, abstractC0485n, e5);
    }

    static M H(c0 c0Var, O o5, InterfaceC0495y interfaceC0495y, f0 f0Var, AbstractC0485n abstractC0485n, E e5) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.datastore.preferences.protobuf.M I(androidx.datastore.preferences.protobuf.W r33, androidx.datastore.preferences.protobuf.O r34, androidx.datastore.preferences.protobuf.InterfaceC0495y r35, androidx.datastore.preferences.protobuf.f0 r36, androidx.datastore.preferences.protobuf.AbstractC0485n r37, androidx.datastore.preferences.protobuf.E r38) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.I(androidx.datastore.preferences.protobuf.W, androidx.datastore.preferences.protobuf.O, androidx.datastore.preferences.protobuf.y, androidx.datastore.preferences.protobuf.f0, androidx.datastore.preferences.protobuf.n, androidx.datastore.preferences.protobuf.E):androidx.datastore.preferences.protobuf.M");
    }

    private int J(int i5) {
        return this.f6434a[i5];
    }

    private static long K(int i5) {
        return i5 & 1048575;
    }

    private static boolean L(Object obj, long j5) {
        return ((Boolean) i0.z(obj, j5)).booleanValue();
    }

    private static double M(Object obj, long j5) {
        return ((Double) i0.z(obj, j5)).doubleValue();
    }

    private static float N(Object obj, long j5) {
        return ((Float) i0.z(obj, j5)).floatValue();
    }

    private static int O(Object obj, long j5) {
        return ((Integer) i0.z(obj, j5)).intValue();
    }

    private static long P(Object obj, long j5) {
        return ((Long) i0.z(obj, j5)).longValue();
    }

    private int Q(int i5) {
        if (i5 < this.f6436c || i5 > this.f6437d) {
            return -1;
        }
        return Z(i5, 0);
    }

    private int R(int i5) {
        return this.f6434a[i5 + 2];
    }

    private void S(Object obj, long j5, X x5, Y y5, C0484m c0484m) {
        x5.d(this.f6447n.c(obj, j5), y5, c0484m);
    }

    private void T(Object obj, int i5, X x5, Y y5, C0484m c0484m) {
        x5.e(this.f6447n.c(obj, K(i5)), y5, c0484m);
    }

    private void U(Object obj, int i5, X x5) {
        if (o(i5)) {
            i0.O(obj, K(i5), x5.readStringRequireUtf8());
        } else if (this.f6440g) {
            i0.O(obj, K(i5), x5.readString());
        } else {
            i0.O(obj, K(i5), x5.readBytes());
        }
    }

    private void V(Object obj, int i5, X x5) {
        if (o(i5)) {
            x5.readStringListRequireUtf8(this.f6447n.c(obj, K(i5)));
        } else {
            x5.readStringList(this.f6447n.c(obj, K(i5)));
        }
    }

    private static Field W(Class cls, String str) {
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

    private void X(Object obj, int i5) {
        int R5 = R(i5);
        long j5 = 1048575 & R5;
        if (j5 == 1048575) {
            return;
        }
        i0.M(obj, j5, (1 << (R5 >>> 20)) | i0.w(obj, j5));
    }

    private void Y(Object obj, int i5, int i6) {
        i0.M(obj, R(i6) & 1048575, i5);
    }

    private int Z(int i5, int i6) {
        int length = (this.f6434a.length / 3) - 1;
        while (i6 <= length) {
            int i7 = (length + i6) >>> 1;
            int i8 = i7 * 3;
            int J5 = J(i8);
            if (i5 == J5) {
                return i8;
            }
            if (i5 < J5) {
                length = i7 - 1;
            } else {
                i6 = i7 + 1;
            }
        }
        return -1;
    }

    private void a0(Object obj, int i5, Object obj2) {
        f6433s.putObject(obj, K(d0(i5)), obj2);
        X(obj, i5);
    }

    private void b0(Object obj, int i5, int i6, Object obj2) {
        f6433s.putObject(obj, K(d0(i6)), obj2);
        Y(obj, i5, i6);
    }

    private boolean c(Object obj, Object obj2, int i5) {
        return p(obj, i5) == p(obj2, i5);
    }

    private static int c0(int i5) {
        return (i5 & 267386880) >>> 20;
    }

    private static boolean d(Object obj, long j5) {
        return i0.p(obj, j5);
    }

    private int d0(int i5) {
        return this.f6434a[i5 + 1];
    }

    private static void e(Object obj) {
        if (u(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e0(java.lang.Object r19, androidx.datastore.preferences.protobuf.l0 r20) {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.e0(java.lang.Object, androidx.datastore.preferences.protobuf.l0):void");
    }

    private static double f(Object obj, long j5) {
        return i0.u(obj, j5);
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0(java.lang.Object r11, androidx.datastore.preferences.protobuf.l0 r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.f0(java.lang.Object, androidx.datastore.preferences.protobuf.l0):void");
    }

    private boolean g(Object obj, Object obj2, int i5) {
        int d02 = d0(i5);
        long K5 = K(d02);
        switch (c0(d02)) {
            case 0:
                if (!c(obj, obj2, i5) || Double.doubleToLongBits(i0.u(obj, K5)) != Double.doubleToLongBits(i0.u(obj2, K5))) {
                }
                break;
            case 1:
                if (!c(obj, obj2, i5) || Float.floatToIntBits(i0.v(obj, K5)) != Float.floatToIntBits(i0.v(obj2, K5))) {
                }
                break;
            case 2:
                if (!c(obj, obj2, i5) || i0.x(obj, K5) != i0.x(obj2, K5)) {
                }
                break;
            case 3:
                if (!c(obj, obj2, i5) || i0.x(obj, K5) != i0.x(obj2, K5)) {
                }
                break;
            case 4:
                if (!c(obj, obj2, i5) || i0.w(obj, K5) != i0.w(obj2, K5)) {
                }
                break;
            case 5:
                if (!c(obj, obj2, i5) || i0.x(obj, K5) != i0.x(obj2, K5)) {
                }
                break;
            case 6:
                if (!c(obj, obj2, i5) || i0.w(obj, K5) != i0.w(obj2, K5)) {
                }
                break;
            case 7:
                if (!c(obj, obj2, i5) || i0.p(obj, K5) != i0.p(obj2, K5)) {
                }
                break;
            case 8:
                if (!c(obj, obj2, i5) || !a0.H(i0.z(obj, K5), i0.z(obj2, K5))) {
                }
                break;
            case 9:
                if (!c(obj, obj2, i5) || !a0.H(i0.z(obj, K5), i0.z(obj2, K5))) {
                }
                break;
            case 10:
                if (!c(obj, obj2, i5) || !a0.H(i0.z(obj, K5), i0.z(obj2, K5))) {
                }
                break;
            case 11:
                if (!c(obj, obj2, i5) || i0.w(obj, K5) != i0.w(obj2, K5)) {
                }
                break;
            case 12:
                if (!c(obj, obj2, i5) || i0.w(obj, K5) != i0.w(obj2, K5)) {
                }
                break;
            case 13:
                if (!c(obj, obj2, i5) || i0.w(obj, K5) != i0.w(obj2, K5)) {
                }
                break;
            case 14:
                if (!c(obj, obj2, i5) || i0.x(obj, K5) != i0.x(obj2, K5)) {
                }
                break;
            case 15:
                if (!c(obj, obj2, i5) || i0.w(obj, K5) != i0.w(obj2, K5)) {
                }
                break;
            case 16:
                if (!c(obj, obj2, i5) || i0.x(obj, K5) != i0.x(obj2, K5)) {
                }
                break;
            case 17:
                if (!c(obj, obj2, i5) || !a0.H(i0.z(obj, K5), i0.z(obj2, K5))) {
                }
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
                if (!v(obj, obj2, i5) || !a0.H(i0.z(obj, K5), i0.z(obj2, K5))) {
                }
                break;
        }
        return true;
    }

    private void g0(l0 l0Var, int i5, Object obj, int i6) {
        if (obj != null) {
            l0Var.e(i5, this.f6450q.forMapMetadata(k(i6)), this.f6450q.forMapData(obj));
        }
    }

    private Object h(Object obj, int i5, Object obj2, f0 f0Var, Object obj3) {
        J(i5);
        if (i0.z(obj, K(d0(i5))) == null) {
            return obj2;
        }
        j(i5);
        return obj2;
    }

    private void h0(int i5, Object obj, l0 l0Var) {
        if (obj instanceof String) {
            l0Var.writeString(i5, (String) obj);
        } else {
            l0Var.c(i5, (AbstractC0477f) obj);
        }
    }

    private static float i(Object obj, long j5) {
        return i0.v(obj, j5);
    }

    private void i0(f0 f0Var, Object obj, l0 l0Var) {
        f0Var.t(f0Var.g(obj), l0Var);
    }

    private AbstractC0491u.a j(int i5) {
        android.support.v4.media.session.b.a(this.f6435b[((i5 / 3) * 2) + 1]);
        return null;
    }

    private Object k(int i5) {
        return this.f6435b[(i5 / 3) * 2];
    }

    private Y l(int i5) {
        int i6 = (i5 / 3) * 2;
        Y y5 = (Y) this.f6435b[i6];
        if (y5 != null) {
            return y5;
        }
        Y c5 = U.a().c((Class) this.f6435b[i6 + 1]);
        this.f6435b[i6] = c5;
        return c5;
    }

    private int m(f0 f0Var, Object obj) {
        return f0Var.h(f0Var.g(obj));
    }

    private static int n(Object obj, long j5) {
        return i0.w(obj, j5);
    }

    private static boolean o(int i5) {
        return (i5 & 536870912) != 0;
    }

    private boolean p(Object obj, int i5) {
        int R5 = R(i5);
        long j5 = 1048575 & R5;
        if (j5 != 1048575) {
            return (i0.w(obj, j5) & (1 << (R5 >>> 20))) != 0;
        }
        int d02 = d0(i5);
        long K5 = K(d02);
        switch (c0(d02)) {
            case 0:
                return Double.doubleToRawLongBits(i0.u(obj, K5)) != 0;
            case 1:
                return Float.floatToRawIntBits(i0.v(obj, K5)) != 0;
            case 2:
                return i0.x(obj, K5) != 0;
            case 3:
                return i0.x(obj, K5) != 0;
            case 4:
                return i0.w(obj, K5) != 0;
            case 5:
                return i0.x(obj, K5) != 0;
            case 6:
                return i0.w(obj, K5) != 0;
            case 7:
                return i0.p(obj, K5);
            case 8:
                Object z5 = i0.z(obj, K5);
                if (z5 instanceof String) {
                    return !((String) z5).isEmpty();
                }
                if (z5 instanceof AbstractC0477f) {
                    return !AbstractC0477f.f6500b.equals(z5);
                }
                throw new IllegalArgumentException();
            case 9:
                return i0.z(obj, K5) != null;
            case 10:
                return !AbstractC0477f.f6500b.equals(i0.z(obj, K5));
            case 11:
                return i0.w(obj, K5) != 0;
            case 12:
                return i0.w(obj, K5) != 0;
            case 13:
                return i0.w(obj, K5) != 0;
            case 14:
                return i0.x(obj, K5) != 0;
            case 15:
                return i0.w(obj, K5) != 0;
            case 16:
                return i0.x(obj, K5) != 0;
            case 17:
                return i0.z(obj, K5) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean q(Object obj, int i5, int i6, int i7, int i8) {
        return i6 == 1048575 ? p(obj, i5) : (i7 & i8) != 0;
    }

    private static boolean r(Object obj, int i5, Y y5) {
        return y5.isInitialized(i0.z(obj, K(i5)));
    }

    private boolean s(Object obj, int i5, int i6) {
        List list = (List) i0.z(obj, K(i5));
        if (list.isEmpty()) {
            return true;
        }
        Y l5 = l(i6);
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (!l5.isInitialized(list.get(i7))) {
                return false;
            }
        }
        return true;
    }

    private boolean t(Object obj, int i5, int i6) {
        Map forMapData = this.f6450q.forMapData(i0.z(obj, K(i5)));
        if (forMapData.isEmpty()) {
            return true;
        }
        if (this.f6450q.forMapMetadata(k(i6)).f6425c.a() != k0.c.MESSAGE) {
            return true;
        }
        Y y5 = null;
        for (Object obj2 : forMapData.values()) {
            if (y5 == null) {
                y5 = U.a().c(obj2.getClass());
            }
            if (!y5.isInitialized(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0490t) {
            return ((AbstractC0490t) obj).y();
        }
        return true;
    }

    private boolean v(Object obj, Object obj2, int i5) {
        long R5 = R(i5) & 1048575;
        return i0.w(obj, R5) == i0.w(obj2, R5);
    }

    private boolean w(Object obj, int i5, int i6) {
        return i0.w(obj, (long) (R(i6) & 1048575)) == i5;
    }

    private static boolean x(int i5) {
        return (i5 & 268435456) != 0;
    }

    private static long y(Object obj, long j5) {
        return i0.x(obj, j5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:277:0x00a8, code lost:
    
        r0 = r10.f6444k;
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x00ad, code lost:
    
        if (r0 >= r10.f6445l) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x00af, code lost:
    
        r4 = r10.h(r2, r10.f6443j[r0], r4, r5, r20);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x00c0, code lost:
    
        if (r4 == null) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x00c2, code lost:
    
        r5.o(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x06d8 A[Catch: all -> 0x06f9, TRY_LEAVE, TryCatch #13 {all -> 0x06f9, blocks: (B:43:0x06d2, B:45:0x06d8, B:58:0x06fd, B:59:0x0702), top: B:42:0x06d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0733 A[LOOP:4: B:72:0x072f->B:74:0x0733, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0746  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void z(androidx.datastore.preferences.protobuf.f0 r18, androidx.datastore.preferences.protobuf.AbstractC0485n r19, java.lang.Object r20, androidx.datastore.preferences.protobuf.X r21, androidx.datastore.preferences.protobuf.C0484m r22) {
        /*
            Method dump skipped, instructions count: 2008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.M.z(androidx.datastore.preferences.protobuf.f0, androidx.datastore.preferences.protobuf.n, java.lang.Object, androidx.datastore.preferences.protobuf.X, androidx.datastore.preferences.protobuf.m):void");
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void a(Object obj, X x5, C0484m c0484m) {
        c0484m.getClass();
        e(obj);
        z(this.f6448o, this.f6449p, obj, x5, c0484m);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void b(Object obj, l0 l0Var) {
        if (l0Var.fieldOrder() == l0.a.DESCENDING) {
            f0(obj, l0Var);
        } else {
            e0(obj, l0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public boolean equals(Object obj, Object obj2) {
        int length = this.f6434a.length;
        for (int i5 = 0; i5 < length; i5 += 3) {
            if (!g(obj, obj2, i5)) {
                return false;
            }
        }
        if (!this.f6448o.g(obj).equals(this.f6448o.g(obj2))) {
            return false;
        }
        if (this.f6439f) {
            return this.f6449p.c(obj).equals(this.f6449p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.Y
    public int getSerializedSize(Object obj) {
        int i5;
        int h5;
        int p5;
        int w5;
        int i6;
        int O5;
        int Q5;
        M m5 = this;
        Object obj2 = obj;
        Unsafe unsafe = f6433s;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i8 < m5.f6434a.length) {
            int d02 = m5.d0(i8);
            int c02 = c0(d02);
            int J5 = m5.J(i8);
            int i12 = m5.f6434a[i8 + 2];
            int i13 = i12 & i7;
            if (c02 <= 17) {
                if (i13 != i9) {
                    i10 = i13 == i7 ? 0 : unsafe.getInt(obj2, i13);
                    i9 = i13;
                }
                i5 = 1 << (i12 >>> 20);
            } else {
                i5 = 0;
            }
            int i14 = i11;
            long K5 = K(d02);
            if (c02 < r.f6675r1.a() || c02 > r.f6638E1.a()) {
                i13 = 0;
            }
            switch (c02) {
                case 0:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        h5 = AbstractC0480i.h(J5, 0.0d);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case 1:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        p5 = AbstractC0480i.p(J5, 0.0f);
                        i11 = i14 + p5;
                        m5 = this;
                        obj2 = obj;
                        break;
                    }
                    m5 = this;
                    obj2 = obj;
                    i11 = i14;
                    break;
                case 2:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.w(J5, unsafe.getLong(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 3:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.R(J5, unsafe.getLong(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 4:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.u(J5, unsafe.getInt(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 5:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        p5 = AbstractC0480i.n(J5, 0L);
                        i11 = i14 + p5;
                        m5 = this;
                        obj2 = obj;
                        break;
                    }
                    m5 = this;
                    obj2 = obj;
                    i11 = i14;
                    break;
                case 6:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        p5 = AbstractC0480i.l(J5, 0);
                        i11 = i14 + p5;
                        m5 = this;
                        obj2 = obj;
                        break;
                    }
                    m5 = this;
                    obj2 = obj;
                    i11 = i14;
                    break;
                case 7:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        p5 = AbstractC0480i.c(J5, true);
                        i11 = i14 + p5;
                        m5 = this;
                        obj2 = obj;
                        break;
                    }
                    m5 = this;
                    obj2 = obj;
                    i11 = i14;
                    break;
                case 8:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        Object object = unsafe.getObject(obj2, K5);
                        w5 = object instanceof AbstractC0477f ? AbstractC0480i.f(J5, (AbstractC0477f) object) : AbstractC0480i.M(J5, (String) object);
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 9:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        h5 = a0.o(J5, unsafe.getObject(obj2, K5), m5.l(i8));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case 10:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.f(J5, (AbstractC0477f) unsafe.getObject(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 11:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.P(J5, unsafe.getInt(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 12:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.j(J5, unsafe.getInt(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 13:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        p5 = AbstractC0480i.E(J5, 0);
                        i11 = i14 + p5;
                        m5 = this;
                        obj2 = obj;
                        break;
                    }
                    m5 = this;
                    obj2 = obj;
                    i11 = i14;
                    break;
                case 14:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        p5 = AbstractC0480i.G(J5, 0L);
                        i11 = i14 + p5;
                        m5 = this;
                        obj2 = obj;
                        break;
                    }
                    m5 = this;
                    obj2 = obj;
                    i11 = i14;
                    break;
                case 15:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.I(J5, unsafe.getInt(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 16:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        w5 = AbstractC0480i.K(J5, unsafe.getLong(obj2, K5));
                        i11 = i14 + w5;
                        m5 = this;
                        break;
                    }
                    m5 = this;
                    i11 = i14;
                    break;
                case 17:
                    if (m5.q(obj2, i8, i9, i10, i5)) {
                        h5 = AbstractC0480i.r(J5, (J) unsafe.getObject(obj2, K5), m5.l(i8));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case 18:
                    h5 = a0.h(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case 19:
                    h5 = a0.f(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case 20:
                    h5 = a0.m(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case 21:
                    h5 = a0.x(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    h5 = a0.k(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    h5 = a0.h(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    h5 = a0.f(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    h5 = a0.a(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case 26:
                    h5 = a0.u(J5, (List) unsafe.getObject(obj2, K5));
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    h5 = a0.p(J5, (List) unsafe.getObject(obj2, K5), m5.l(i8));
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    h5 = a0.c(J5, (List) unsafe.getObject(obj2, K5));
                    i11 = i14 + h5;
                    break;
                case 29:
                    h5 = a0.v(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    h5 = a0.d(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    h5 = a0.f(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                    h5 = a0.h(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    h5 = a0.q(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    h5 = a0.s(J5, (List) unsafe.getObject(obj2, K5), false);
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    i6 = a0.i((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    i6 = a0.g((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    i6 = a0.n((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    i6 = a0.y((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    i6 = a0.l((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case 40:
                    i6 = a0.i((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case 41:
                    i6 = a0.g((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    i6 = a0.b((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    i6 = a0.w((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    i6 = a0.e((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    i6 = a0.g((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    i6 = a0.i((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    i6 = a0.r((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    i6 = a0.t((List) unsafe.getObject(obj2, K5));
                    if (i6 > 0) {
                        if (m5.f6442i) {
                            unsafe.putInt(obj2, i13, i6);
                        }
                        O5 = AbstractC0480i.O(J5);
                        Q5 = AbstractC0480i.Q(i6);
                        i11 = i14 + O5 + Q5 + i6;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    h5 = a0.j(J5, (List) unsafe.getObject(obj2, K5), m5.l(i8));
                    i11 = i14 + h5;
                    break;
                case 50:
                    h5 = m5.f6450q.getSerializedSize(J5, unsafe.getObject(obj2, K5), m5.k(i8));
                    i11 = i14 + h5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.h(J5, 0.0d);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.p(J5, 0.0f);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.w(J5, P(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.R(J5, P(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.u(J5, O(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.n(J5, 0L);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.l(J5, 0);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.c(J5, true);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (m5.w(obj2, J5, i8)) {
                        Object object2 = unsafe.getObject(obj2, K5);
                        h5 = object2 instanceof AbstractC0477f ? AbstractC0480i.f(J5, (AbstractC0477f) object2) : AbstractC0480i.M(J5, (String) object2);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case 60:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = a0.o(J5, unsafe.getObject(obj2, K5), m5.l(i8));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.f(J5, (AbstractC0477f) unsafe.getObject(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.P(J5, O(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.j(J5, O(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.E(J5, 0);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case 65:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.G(J5, 0L);
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.I(J5, O(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.K(J5, P(obj2, K5));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (m5.w(obj2, J5, i8)) {
                        h5 = AbstractC0480i.r(J5, (J) unsafe.getObject(obj2, K5), m5.l(i8));
                        i11 = i14 + h5;
                        break;
                    }
                    i11 = i14;
                    break;
                default:
                    i11 = i14;
                    break;
            }
            i8 += 3;
            i7 = 1048575;
        }
        int m6 = i11 + m5.m(m5.f6448o, obj2);
        return m5.f6439f ? m6 + m5.f6449p.c(obj2).h() : m6;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int hashCode(Object obj) {
        int i5;
        int f5;
        int length = this.f6434a.length;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int d02 = d0(i7);
            int J5 = J(i7);
            long K5 = K(d02);
            int i8 = 37;
            switch (c0(d02)) {
                case 0:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.f(Double.doubleToLongBits(i0.u(obj, K5)));
                    i6 = i5 + f5;
                    break;
                case 1:
                    i5 = i6 * 53;
                    f5 = Float.floatToIntBits(i0.v(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 2:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.f(i0.x(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 3:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.f(i0.x(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 4:
                    i5 = i6 * 53;
                    f5 = i0.w(obj, K5);
                    i6 = i5 + f5;
                    break;
                case 5:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.f(i0.x(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 6:
                    i5 = i6 * 53;
                    f5 = i0.w(obj, K5);
                    i6 = i5 + f5;
                    break;
                case 7:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.c(i0.p(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 8:
                    i5 = i6 * 53;
                    f5 = ((String) i0.z(obj, K5)).hashCode();
                    i6 = i5 + f5;
                    break;
                case 9:
                    Object z5 = i0.z(obj, K5);
                    if (z5 != null) {
                        i8 = z5.hashCode();
                    }
                    i6 = (i6 * 53) + i8;
                    break;
                case 10:
                    i5 = i6 * 53;
                    f5 = i0.z(obj, K5).hashCode();
                    i6 = i5 + f5;
                    break;
                case 11:
                    i5 = i6 * 53;
                    f5 = i0.w(obj, K5);
                    i6 = i5 + f5;
                    break;
                case 12:
                    i5 = i6 * 53;
                    f5 = i0.w(obj, K5);
                    i6 = i5 + f5;
                    break;
                case 13:
                    i5 = i6 * 53;
                    f5 = i0.w(obj, K5);
                    i6 = i5 + f5;
                    break;
                case 14:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.f(i0.x(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 15:
                    i5 = i6 * 53;
                    f5 = i0.w(obj, K5);
                    i6 = i5 + f5;
                    break;
                case 16:
                    i5 = i6 * 53;
                    f5 = AbstractC0491u.f(i0.x(obj, K5));
                    i6 = i5 + f5;
                    break;
                case 17:
                    Object z6 = i0.z(obj, K5);
                    if (z6 != null) {
                        i8 = z6.hashCode();
                    }
                    i6 = (i6 * 53) + i8;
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
                    i5 = i6 * 53;
                    f5 = i0.z(obj, K5).hashCode();
                    i6 = i5 + f5;
                    break;
                case 50:
                    i5 = i6 * 53;
                    f5 = i0.z(obj, K5).hashCode();
                    i6 = i5 + f5;
                    break;
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.f(Double.doubleToLongBits(M(obj, K5)));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = Float.floatToIntBits(N(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.f(P(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.f(P(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = O(obj, K5);
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.f(P(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = O(obj, K5);
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.c(L(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = ((String) i0.z(obj, K5)).hashCode();
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = i0.z(obj, K5).hashCode();
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = i0.z(obj, K5).hashCode();
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = O(obj, K5);
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = O(obj, K5);
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = O(obj, K5);
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.f(P(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = O(obj, K5);
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = AbstractC0491u.f(P(obj, K5));
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
                case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    if (w(obj, J5, i7)) {
                        i5 = i6 * 53;
                        f5 = i0.z(obj, K5).hashCode();
                        i6 = i5 + f5;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i6 * 53) + this.f6448o.g(obj).hashCode();
        return this.f6439f ? (hashCode * 53) + this.f6449p.c(obj).hashCode() : hashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean isInitialized(Object obj) {
        int i5;
        int i6;
        int i7 = 0;
        int i8 = 1048575;
        int i9 = 0;
        while (i7 < this.f6444k) {
            int i10 = this.f6443j[i7];
            int J5 = J(i10);
            int d02 = d0(i10);
            int i11 = this.f6434a[i10 + 2];
            int i12 = i11 & 1048575;
            int i13 = 1 << (i11 >>> 20);
            if (i12 != i8) {
                if (i12 != 1048575) {
                    i9 = f6433s.getInt(obj, i12);
                }
                i6 = i9;
                i5 = i12;
            } else {
                i5 = i8;
                i6 = i9;
            }
            Object obj2 = obj;
            if (x(d02) && !q(obj2, i10, i5, i6, i13)) {
                return false;
            }
            int c02 = c0(d02);
            if (c02 != 9 && c02 != 17) {
                if (c02 != 27) {
                    if (c02 == 60 || c02 == 68) {
                        if (w(obj2, J5, i10) && !r(obj2, d02, l(i10))) {
                            return false;
                        }
                    } else if (c02 != 49) {
                        if (c02 == 50 && !t(obj2, d02, i10)) {
                            return false;
                        }
                    }
                }
                if (!s(obj2, d02, i10)) {
                    return false;
                }
            } else if (q(obj2, i10, i5, i6, i13) && !r(obj2, d02, l(i10))) {
                return false;
            }
            i7++;
            obj = obj2;
            i8 = i5;
            i9 = i6;
        }
        return !this.f6439f || this.f6449p.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void makeImmutable(Object obj) {
        if (u(obj)) {
            if (obj instanceof AbstractC0490t) {
                AbstractC0490t abstractC0490t = (AbstractC0490t) obj;
                abstractC0490t.i();
                abstractC0490t.h();
                abstractC0490t.A();
            }
            int length = this.f6434a.length;
            for (int i5 = 0; i5 < length; i5 += 3) {
                int d02 = d0(i5);
                long K5 = K(d02);
                int c02 = c0(d02);
                if (c02 != 9) {
                    if (c02 != 60 && c02 != 68) {
                        switch (c02) {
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
                                this.f6447n.b(obj, K5);
                                break;
                            case 50:
                                Unsafe unsafe = f6433s;
                                Object object = unsafe.getObject(obj, K5);
                                if (object != null) {
                                    unsafe.putObject(obj, K5, this.f6450q.toImmutable(object));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (w(obj, J(i5), i5)) {
                        l(i5).makeImmutable(f6433s.getObject(obj, K5));
                    }
                }
                if (p(obj, i5)) {
                    l(i5).makeImmutable(f6433s.getObject(obj, K5));
                }
            }
            this.f6448o.j(obj);
            if (this.f6439f) {
                this.f6449p.f(obj);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void mergeFrom(Object obj, Object obj2) {
        e(obj);
        obj2.getClass();
        for (int i5 = 0; i5 < this.f6434a.length; i5 += 3) {
            D(obj, obj2, i5);
        }
        a0.F(this.f6448o, obj, obj2);
        if (this.f6439f) {
            a0.D(this.f6449p, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public Object newInstance() {
        return this.f6446m.newInstance(this.f6438e);
    }
}
