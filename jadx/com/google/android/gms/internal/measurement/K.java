package com.google.android.gms.internal.measurement;

import com.FF.voiceengine.FFVoiceConst;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K extends AbstractC1102x {
    protected K() {
        this.f14929a.add(N.ADD);
        this.f14929a.add(N.DIVIDE);
        this.f14929a.add(N.MODULUS);
        this.f14929a.add(N.MULTIPLY);
        this.f14929a.add(N.NEGATE);
        this.f14929a.add(N.POST_DECREMENT);
        this.f14929a.add(N.POST_INCREMENT);
        this.f14929a.add(N.PRE_DECREMENT);
        this.f14929a.add(N.PRE_INCREMENT);
        this.f14929a.add(N.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        N n5 = N.ADD;
        int ordinal = AbstractC1113y2.e(str).ordinal();
        if (ordinal == 0) {
            AbstractC1113y2.h(N.ADD.name(), 2, list);
            InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
            InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(1));
            if (!(b5 instanceof InterfaceC1013m) && !(b5 instanceof C1078u) && !(b6 instanceof InterfaceC1013m) && !(b6 instanceof C1078u)) {
                return new C0977i(Double.valueOf(b5.d().doubleValue() + b6.d().doubleValue()));
            }
            return new C1078u(String.valueOf(b5.g()).concat(String.valueOf(b6.g())));
        }
        if (ordinal == 21) {
            AbstractC1113y2.h(N.DIVIDE.name(), 2, list);
            return new C0977i(Double.valueOf(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue() / x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()));
        }
        if (ordinal == 59) {
            AbstractC1113y2.h(N.SUBTRACT.name(), 2, list);
            return new C0977i(Double.valueOf(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue() + new C0977i(Double.valueOf(-x12.b((InterfaceC1047q) list.get(1)).d().doubleValue())).d().doubleValue()));
        }
        if (ordinal == 52 || ordinal == 53) {
            AbstractC1113y2.h(str, 2, list);
            InterfaceC1047q b7 = x12.b((InterfaceC1047q) list.get(0));
            x12.b((InterfaceC1047q) list.get(1));
            return b7;
        }
        if (ordinal == 55 || ordinal == 56) {
            AbstractC1113y2.h(str, 1, list);
            return x12.b((InterfaceC1047q) list.get(0));
        }
        switch (ordinal) {
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                AbstractC1113y2.h(N.MODULUS.name(), 2, list);
                return new C0977i(Double.valueOf(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue() % x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()));
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                AbstractC1113y2.h(N.MULTIPLY.name(), 2, list);
                return new C0977i(Double.valueOf(x12.b((InterfaceC1047q) list.get(0)).d().doubleValue() * x12.b((InterfaceC1047q) list.get(1)).d().doubleValue()));
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                AbstractC1113y2.h(N.NEGATE.name(), 1, list);
                return new C0977i(Double.valueOf(-x12.b((InterfaceC1047q) list.get(0)).d().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
