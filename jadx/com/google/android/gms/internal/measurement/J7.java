package com.google.android.gms.internal.measurement;

import com.FF.voiceengine.FFVoiceConst;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J7 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    private final N7 f14307c;

    public J7(N7 n7) {
        super("internal.registerCallback");
        this.f14307c = n7;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        AbstractC1113y2.h(this.f14675a, 3, list);
        String g5 = x12.b((InterfaceC1047q) list.get(0)).g();
        InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(1));
        if (!(b5 instanceof C1039p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(2));
        if (!(b6 instanceof C1022n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C1022n c1022n = (C1022n) b6;
        if (!c1022n.b("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f14307c.a(g5, c1022n.b("priority") ? AbstractC1113y2.b(c1022n.j("priority").d().doubleValue()) : FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, (C1039p) b5, c1022n.j("type").g());
        return InterfaceC1047q.f14852r;
    }
}
