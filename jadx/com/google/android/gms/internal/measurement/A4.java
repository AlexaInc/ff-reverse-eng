package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class A4 extends C1022n {

    /* renamed from: b, reason: collision with root package name */
    private final C0923c f14216b;

    public A4(C0923c c0923c) {
        this.f14216b = c0923c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.C1022n, com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        char c5;
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        if (c5 == 0) {
            AbstractC1113y2.h("getEventName", 0, list);
            return new C1078u(this.f14216b.b().e());
        }
        if (c5 == 1) {
            AbstractC1113y2.h("getParamValue", 1, list);
            return Z2.b(this.f14216b.b().c(x12.b((InterfaceC1047q) list.get(0)).g()));
        }
        if (c5 == 2) {
            AbstractC1113y2.h("getParams", 0, list);
            Map f5 = this.f14216b.b().f();
            C1022n c1022n = new C1022n();
            for (String str2 : f5.keySet()) {
                c1022n.f(str2, Z2.b(f5.get(str2)));
            }
            return c1022n;
        }
        if (c5 == 3) {
            AbstractC1113y2.h("getTimestamp", 0, list);
            return new C0977i(Double.valueOf(this.f14216b.b().a()));
        }
        if (c5 != 4) {
            if (c5 != 5) {
                return super.h(str, x12, list);
            }
            AbstractC1113y2.h("setParamValue", 2, list);
            String g5 = x12.b((InterfaceC1047q) list.get(0)).g();
            InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(1));
            this.f14216b.b().h(g5, AbstractC1113y2.f(b5));
            return b5;
        }
        AbstractC1113y2.h("setEventName", 1, list);
        InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(0));
        if (InterfaceC1047q.f14852r.equals(b6) || InterfaceC1047q.f14853s.equals(b6)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.f14216b.b().g(b6.g());
        return new C1078u(b6.g());
    }
}
