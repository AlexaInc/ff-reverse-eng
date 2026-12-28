package com.google.android.gms.internal.measurement;

import com.FF.voiceengine.FFVoiceConst;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1118z extends AbstractC1102x {
    public C1118z() {
        this.f14929a.add(N.EQUALS);
        this.f14929a.add(N.GREATER_THAN);
        this.f14929a.add(N.GREATER_THAN_EQUALS);
        this.f14929a.add(N.IDENTITY_EQUALS);
        this.f14929a.add(N.IDENTITY_NOT_EQUALS);
        this.f14929a.add(N.LESS_THAN);
        this.f14929a.add(N.LESS_THAN_EQUALS);
        this.f14929a.add(N.NOT_EQUALS);
    }

    private static boolean c(InterfaceC1047q interfaceC1047q, InterfaceC1047q interfaceC1047q2) {
        if (interfaceC1047q.getClass().equals(interfaceC1047q2.getClass())) {
            if ((interfaceC1047q instanceof C1086v) || (interfaceC1047q instanceof C1031o)) {
                return true;
            }
            return interfaceC1047q instanceof C0977i ? (Double.isNaN(interfaceC1047q.d().doubleValue()) || Double.isNaN(interfaceC1047q2.d().doubleValue()) || interfaceC1047q.d().doubleValue() != interfaceC1047q2.d().doubleValue()) ? false : true : interfaceC1047q instanceof C1078u ? interfaceC1047q.g().equals(interfaceC1047q2.g()) : interfaceC1047q instanceof C0959g ? interfaceC1047q.e().equals(interfaceC1047q2.e()) : interfaceC1047q == interfaceC1047q2;
        }
        if (((interfaceC1047q instanceof C1086v) || (interfaceC1047q instanceof C1031o)) && ((interfaceC1047q2 instanceof C1086v) || (interfaceC1047q2 instanceof C1031o))) {
            return true;
        }
        boolean z5 = interfaceC1047q instanceof C0977i;
        if (z5 && (interfaceC1047q2 instanceof C1078u)) {
            return c(interfaceC1047q, new C0977i(interfaceC1047q2.d()));
        }
        boolean z6 = interfaceC1047q instanceof C1078u;
        if (z6 && (interfaceC1047q2 instanceof C0977i)) {
            return c(new C0977i(interfaceC1047q.d()), interfaceC1047q2);
        }
        if (interfaceC1047q instanceof C0959g) {
            return c(new C0977i(interfaceC1047q.d()), interfaceC1047q2);
        }
        if (interfaceC1047q2 instanceof C0959g) {
            return c(interfaceC1047q, new C0977i(interfaceC1047q2.d()));
        }
        if ((z6 || z5) && (interfaceC1047q2 instanceof InterfaceC1013m)) {
            return c(interfaceC1047q, new C1078u(interfaceC1047q2.g()));
        }
        if ((interfaceC1047q instanceof InterfaceC1013m) && ((interfaceC1047q2 instanceof C1078u) || (interfaceC1047q2 instanceof C0977i))) {
            return c(new C1078u(interfaceC1047q.g()), interfaceC1047q2);
        }
        return false;
    }

    private static boolean d(InterfaceC1047q interfaceC1047q, InterfaceC1047q interfaceC1047q2) {
        if (interfaceC1047q instanceof InterfaceC1013m) {
            interfaceC1047q = new C1078u(interfaceC1047q.g());
        }
        if (interfaceC1047q2 instanceof InterfaceC1013m) {
            interfaceC1047q2 = new C1078u(interfaceC1047q2.g());
        }
        if ((interfaceC1047q instanceof C1078u) && (interfaceC1047q2 instanceof C1078u)) {
            return interfaceC1047q.g().compareTo(interfaceC1047q2.g()) < 0;
        }
        double doubleValue = interfaceC1047q.d().doubleValue();
        double doubleValue2 = interfaceC1047q2.d().doubleValue();
        return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || (doubleValue == 0.0d && doubleValue2 == 0.0d) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0)) ? false : true;
    }

    private static boolean e(InterfaceC1047q interfaceC1047q, InterfaceC1047q interfaceC1047q2) {
        if (interfaceC1047q instanceof InterfaceC1013m) {
            interfaceC1047q = new C1078u(interfaceC1047q.g());
        }
        if (interfaceC1047q2 instanceof InterfaceC1013m) {
            interfaceC1047q2 = new C1078u(interfaceC1047q2.g());
        }
        return (((interfaceC1047q instanceof C1078u) && (interfaceC1047q2 instanceof C1078u)) || !(Double.isNaN(interfaceC1047q.d().doubleValue()) || Double.isNaN(interfaceC1047q2.d().doubleValue()))) && !d(interfaceC1047q2, interfaceC1047q);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        boolean c5;
        boolean c6;
        AbstractC1113y2.h(AbstractC1113y2.e(str).name(), 2, list);
        InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
        InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(1));
        int ordinal = AbstractC1113y2.e(str).ordinal();
        if (ordinal != 23) {
            if (ordinal == 48) {
                c6 = c(b5, b6);
            } else if (ordinal == 42) {
                c5 = d(b5, b6);
            } else if (ordinal != 43) {
                switch (ordinal) {
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                        c5 = d(b6, b5);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                        c5 = e(b6, b5);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                        c5 = AbstractC1113y2.l(b5, b6);
                        break;
                    case 40:
                        c6 = AbstractC1113y2.l(b5, b6);
                        break;
                    default:
                        return super.b(str);
                }
            } else {
                c5 = e(b5, b6);
            }
            c5 = !c6;
        } else {
            c5 = c(b5, b6);
        }
        return c5 ? InterfaceC1047q.f14849A : InterfaceC1047q.f14850B;
    }
}
