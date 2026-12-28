package j0;

import androidx.datastore.preferences.protobuf.AbstractC0477f;
import androidx.datastore.preferences.protobuf.AbstractC0490t;
import f0.C1476c;
import h0.InterfaceC1521c;
import i0.f;
import i0.g;
import i0.h;
import j0.f;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import s7.n;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j implements InterfaceC1521c {

    /* renamed from: a, reason: collision with root package name */
    public static final j f19393a = new j();

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19394a;

        static {
            int[] iArr = new int[h.b.values().length];
            try {
                iArr[h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f19394a = iArr;
        }
    }

    private j() {
    }

    private final void c(String str, i0.h hVar, C1606c c1606c) {
        h.b c02 = hVar.c0();
        switch (c02 == null ? -1 : a.f19394a[c02.ordinal()]) {
            case -1:
                throw new C1476c("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new n();
            case 1:
                c1606c.i(h.a(str), Boolean.valueOf(hVar.T()));
                return;
            case 2:
                c1606c.i(h.d(str), Float.valueOf(hVar.X()));
                return;
            case 3:
                c1606c.i(h.c(str), Double.valueOf(hVar.W()));
                return;
            case 4:
                c1606c.i(h.e(str), Integer.valueOf(hVar.Y()));
                return;
            case 5:
                c1606c.i(h.f(str), Long.valueOf(hVar.Z()));
                return;
            case 6:
                f.a g5 = h.g(str);
                String a02 = hVar.a0();
                Intrinsics.checkNotNullExpressionValue(a02, "value.string");
                c1606c.i(g5, a02);
                return;
            case 7:
                f.a h5 = h.h(str);
                List P5 = hVar.b0().P();
                Intrinsics.checkNotNullExpressionValue(P5, "value.stringSet.stringsList");
                c1606c.i(h5, CollectionsKt.q0(P5));
                return;
            case 8:
                f.a b5 = h.b(str);
                byte[] q5 = hVar.U().q();
                Intrinsics.checkNotNullExpressionValue(q5, "value.bytes.toByteArray()");
                c1606c.i(b5, q5);
                return;
            case 9:
                throw new C1476c("Value not set.", null, 2, null);
        }
    }

    private final i0.h e(Object obj) {
        if (obj instanceof Boolean) {
            AbstractC0490t f5 = i0.h.d0().t(((Boolean) obj).booleanValue()).f();
            Intrinsics.checkNotNullExpressionValue(f5, "newBuilder().setBoolean(value).build()");
            return (i0.h) f5;
        }
        if (obj instanceof Float) {
            AbstractC0490t f6 = i0.h.d0().w(((Number) obj).floatValue()).f();
            Intrinsics.checkNotNullExpressionValue(f6, "newBuilder().setFloat(value).build()");
            return (i0.h) f6;
        }
        if (obj instanceof Double) {
            AbstractC0490t f7 = i0.h.d0().v(((Number) obj).doubleValue()).f();
            Intrinsics.checkNotNullExpressionValue(f7, "newBuilder().setDouble(value).build()");
            return (i0.h) f7;
        }
        if (obj instanceof Integer) {
            AbstractC0490t f8 = i0.h.d0().x(((Number) obj).intValue()).f();
            Intrinsics.checkNotNullExpressionValue(f8, "newBuilder().setInteger(value).build()");
            return (i0.h) f8;
        }
        if (obj instanceof Long) {
            AbstractC0490t f9 = i0.h.d0().y(((Number) obj).longValue()).f();
            Intrinsics.checkNotNullExpressionValue(f9, "newBuilder().setLong(value).build()");
            return (i0.h) f9;
        }
        if (obj instanceof String) {
            AbstractC0490t f10 = i0.h.d0().A((String) obj).f();
            Intrinsics.checkNotNullExpressionValue(f10, "newBuilder().setString(value).build()");
            return (i0.h) f10;
        }
        if (obj instanceof Set) {
            h.a d02 = i0.h.d0();
            g.a Q5 = i0.g.Q();
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            AbstractC0490t f11 = d02.B(Q5.t((Set) obj)).f();
            Intrinsics.checkNotNullExpressionValue(f11, "newBuilder().setStringSe…                ).build()");
            return (i0.h) f11;
        }
        if (obj instanceof byte[]) {
            AbstractC0490t f12 = i0.h.d0().u(AbstractC0477f.f((byte[]) obj)).f();
            Intrinsics.checkNotNullExpressionValue(f12, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (i0.h) f12;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // h0.InterfaceC1521c
    public Object a(o8.g gVar, v7.c cVar) {
        i0.f a5 = i0.d.f19266a.a(gVar.F2());
        C1606c b5 = g.b(new f.b[0]);
        Map N5 = a5.N();
        Intrinsics.checkNotNullExpressionValue(N5, "preferencesProto.preferencesMap");
        for (Map.Entry entry : N5.entrySet()) {
            String str = (String) entry.getKey();
            i0.h hVar = (i0.h) entry.getValue();
            j jVar = f19393a;
            Intrinsics.checkNotNullExpressionValue(str, "name");
            Intrinsics.checkNotNullExpressionValue(hVar, "value");
            jVar.c(str, hVar, b5);
        }
        return b5.d();
    }

    @Override // h0.InterfaceC1521c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public f getDefaultValue() {
        return g.a();
    }

    @Override // h0.InterfaceC1521c
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Object b(f fVar, o8.f fVar2, v7.c cVar) {
        Map a5 = fVar.a();
        f.a Q5 = i0.f.Q();
        for (Map.Entry entry : a5.entrySet()) {
            Q5.t(((f.a) entry.getKey()).a(), e(entry.getValue()));
        }
        ((i0.f) Q5.f()).e(fVar2.y2());
        return Unit.a;
    }
}
