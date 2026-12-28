package com.google.android.gms.internal.measurement;

import com.FF.voiceengine.FFVoiceConst;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M extends AbstractC1102x {
    protected M() {
        this.f14929a.add(N.ASSIGN);
        this.f14929a.add(N.CONST);
        this.f14929a.add(N.CREATE_ARRAY);
        this.f14929a.add(N.CREATE_OBJECT);
        this.f14929a.add(N.EXPRESSION_LIST);
        this.f14929a.add(N.GET);
        this.f14929a.add(N.GET_INDEX);
        this.f14929a.add(N.GET_PROPERTY);
        this.f14929a.add(N.NULL);
        this.f14929a.add(N.SET_PROPERTY);
        this.f14929a.add(N.TYPEOF);
        this.f14929a.add(N.UNDEFINED);
        this.f14929a.add(N.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        String str2;
        int i5 = 0;
        N n5 = N.ADD;
        int ordinal = AbstractC1113y2.e(str).ordinal();
        if (ordinal == 3) {
            AbstractC1113y2.h(N.ASSIGN.name(), 2, list);
            InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
            if (!(b5 instanceof C1078u)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", b5.getClass().getCanonicalName()));
            }
            if (!x12.h(b5.g())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", b5.g()));
            }
            InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(1));
            x12.g(b5.g(), b6);
            return b6;
        }
        if (ordinal == 14) {
            AbstractC1113y2.i(N.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i6 = 0; i6 < list.size() - 1; i6 += 2) {
                InterfaceC1047q b7 = x12.b((InterfaceC1047q) list.get(i6));
                if (!(b7 instanceof C1078u)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", b7.getClass().getCanonicalName()));
                }
                x12.f(b7.g(), x12.b((InterfaceC1047q) list.get(i6 + 1)));
            }
            return InterfaceC1047q.f14852r;
        }
        if (ordinal == 24) {
            AbstractC1113y2.i(N.EXPRESSION_LIST.name(), 1, list);
            InterfaceC1047q interfaceC1047q = InterfaceC1047q.f14852r;
            while (i5 < list.size()) {
                interfaceC1047q = x12.b((InterfaceC1047q) list.get(i5));
                if (interfaceC1047q instanceof C0968h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i5++;
            }
            return interfaceC1047q;
        }
        if (ordinal == 33) {
            AbstractC1113y2.h(N.GET.name(), 1, list);
            InterfaceC1047q b8 = x12.b((InterfaceC1047q) list.get(0));
            if (b8 instanceof C1078u) {
                return x12.d(b8.g());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", b8.getClass().getCanonicalName()));
        }
        if (ordinal == 49) {
            AbstractC1113y2.h(N.NULL.name(), 0, list);
            return InterfaceC1047q.f14853s;
        }
        if (ordinal == 58) {
            AbstractC1113y2.h(N.SET_PROPERTY.name(), 3, list);
            InterfaceC1047q b9 = x12.b((InterfaceC1047q) list.get(0));
            InterfaceC1047q b10 = x12.b((InterfaceC1047q) list.get(1));
            InterfaceC1047q b11 = x12.b((InterfaceC1047q) list.get(2));
            if (b9 == InterfaceC1047q.f14852r || b9 == InterfaceC1047q.f14853s) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", b10.g(), b9.g()));
            }
            if ((b9 instanceof C0950f) && (b10 instanceof C0977i)) {
                ((C0950f) b9).v(b10.d().intValue(), b11);
                return b11;
            }
            if (!(b9 instanceof InterfaceC1013m)) {
                return b11;
            }
            ((InterfaceC1013m) b9).f(b10.g(), b11);
            return b11;
        }
        if (ordinal == 17) {
            if (list.isEmpty()) {
                return new C0950f();
            }
            C0950f c0950f = new C0950f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1047q b12 = x12.b((InterfaceC1047q) it.next());
                if (b12 instanceof C0968h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c0950f.v(i5, b12);
                i5++;
            }
            return c0950f;
        }
        if (ordinal == 18) {
            if (list.isEmpty()) {
                return new C1022n();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C1022n c1022n = new C1022n();
            while (i5 < list.size() - 1) {
                InterfaceC1047q b13 = x12.b((InterfaceC1047q) list.get(i5));
                InterfaceC1047q b14 = x12.b((InterfaceC1047q) list.get(i5 + 1));
                if ((b13 instanceof C0968h) || (b14 instanceof C0968h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c1022n.f(b13.g(), b14);
                i5 += 2;
            }
            return c1022n;
        }
        if (ordinal == 35 || ordinal == 36) {
            AbstractC1113y2.h(N.GET_PROPERTY.name(), 2, list);
            InterfaceC1047q b15 = x12.b((InterfaceC1047q) list.get(0));
            InterfaceC1047q b16 = x12.b((InterfaceC1047q) list.get(1));
            if ((b15 instanceof C0950f) && AbstractC1113y2.k(b16)) {
                return ((C0950f) b15).n(b16.d().intValue());
            }
            if (b15 instanceof InterfaceC1013m) {
                return ((InterfaceC1013m) b15).j(b16.g());
            }
            if (b15 instanceof C1078u) {
                if ("length".equals(b16.g())) {
                    return new C0977i(Double.valueOf(b15.g().length()));
                }
                if (AbstractC1113y2.k(b16) && b16.d().doubleValue() < b15.g().length()) {
                    return new C1078u(String.valueOf(b15.g().charAt(b16.d().intValue())));
                }
            }
            return InterfaceC1047q.f14852r;
        }
        switch (ordinal) {
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                AbstractC1113y2.h(N.TYPEOF.name(), 1, list);
                InterfaceC1047q b17 = x12.b((InterfaceC1047q) list.get(0));
                if (b17 instanceof C1086v) {
                    str2 = "undefined";
                } else if (b17 instanceof C0959g) {
                    str2 = "boolean";
                } else if (b17 instanceof C0977i) {
                    str2 = "number";
                } else if (b17 instanceof C1078u) {
                    str2 = "string";
                } else if (b17 instanceof C1039p) {
                    str2 = "function";
                } else {
                    if ((b17 instanceof r) || (b17 instanceof C0968h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", b17));
                    }
                    str2 = "object";
                }
                return new C1078u(str2);
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                AbstractC1113y2.h(N.UNDEFINED.name(), 0, list);
                return InterfaceC1047q.f14852r;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                AbstractC1113y2.i(N.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC1047q b18 = x12.b((InterfaceC1047q) it2.next());
                    if (!(b18 instanceof C1078u)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", b18.getClass().getCanonicalName()));
                    }
                    x12.e(b18.g(), InterfaceC1047q.f14852r);
                }
                return InterfaceC1047q.f14852r;
            default:
                return super.b(str);
        }
    }
}
