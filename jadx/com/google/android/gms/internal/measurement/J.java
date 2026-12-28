package com.google.android.gms.internal.measurement;

import com.FF.voiceengine.FFVoiceConst;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J extends AbstractC1102x {
    protected J() {
        this.f14929a.add(N.FOR_IN);
        this.f14929a.add(N.FOR_IN_CONST);
        this.f14929a.add(N.FOR_IN_LET);
        this.f14929a.add(N.FOR_LET);
        this.f14929a.add(N.FOR_OF);
        this.f14929a.add(N.FOR_OF_CONST);
        this.f14929a.add(N.FOR_OF_LET);
        this.f14929a.add(N.WHILE);
    }

    private static InterfaceC1047q c(H h5, Iterator it, InterfaceC1047q interfaceC1047q) {
        if (it != null) {
            while (it.hasNext()) {
                InterfaceC1047q c5 = h5.a((InterfaceC1047q) it.next()).c((C0950f) interfaceC1047q);
                if (c5 instanceof C0968h) {
                    C0968h c0968h = (C0968h) c5;
                    if ("break".equals(c0968h.b())) {
                        return InterfaceC1047q.f14852r;
                    }
                    if ("return".equals(c0968h.b())) {
                        return c0968h;
                    }
                }
            }
        }
        return InterfaceC1047q.f14852r;
    }

    private static InterfaceC1047q d(H h5, InterfaceC1047q interfaceC1047q, InterfaceC1047q interfaceC1047q2) {
        return c(h5, interfaceC1047q.l(), interfaceC1047q2);
    }

    private static InterfaceC1047q e(H h5, InterfaceC1047q interfaceC1047q, InterfaceC1047q interfaceC1047q2) {
        if (interfaceC1047q instanceof Iterable) {
            return c(h5, ((Iterable) interfaceC1047q).iterator(), interfaceC1047q2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        N n5 = N.ADD;
        int ordinal = AbstractC1113y2.e(str).ordinal();
        if (ordinal == 65) {
            AbstractC1113y2.h(N.WHILE.name(), 4, list);
            InterfaceC1047q interfaceC1047q = (InterfaceC1047q) list.get(0);
            InterfaceC1047q interfaceC1047q2 = (InterfaceC1047q) list.get(1);
            InterfaceC1047q interfaceC1047q3 = (InterfaceC1047q) list.get(2);
            InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(3));
            if (x12.b(interfaceC1047q3).e().booleanValue()) {
                InterfaceC1047q c5 = x12.c((C0950f) b5);
                if (c5 instanceof C0968h) {
                    C0968h c0968h = (C0968h) c5;
                    if ("break".equals(c0968h.b())) {
                        return InterfaceC1047q.f14852r;
                    }
                    if ("return".equals(c0968h.b())) {
                        return c0968h;
                    }
                }
            }
            while (x12.b(interfaceC1047q).e().booleanValue()) {
                InterfaceC1047q c6 = x12.c((C0950f) b5);
                if (c6 instanceof C0968h) {
                    C0968h c0968h2 = (C0968h) c6;
                    if ("break".equals(c0968h2.b())) {
                        return InterfaceC1047q.f14852r;
                    }
                    if ("return".equals(c0968h2.b())) {
                        return c0968h2;
                    }
                }
                x12.b(interfaceC1047q2);
            }
            return InterfaceC1047q.f14852r;
        }
        switch (ordinal) {
            case 26:
                AbstractC1113y2.h(N.FOR_IN.name(), 3, list);
                if (!(list.get(0) instanceof C1078u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String g5 = ((InterfaceC1047q) list.get(0)).g();
                return d(new I(x12, g5), x12.b((InterfaceC1047q) list.get(1)), x12.b((InterfaceC1047q) list.get(2)));
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                AbstractC1113y2.h(N.FOR_IN_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C1078u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String g6 = ((InterfaceC1047q) list.get(0)).g();
                return d(new F(x12, g6), x12.b((InterfaceC1047q) list.get(1)), x12.b((InterfaceC1047q) list.get(2)));
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                AbstractC1113y2.h(N.FOR_IN_LET.name(), 3, list);
                if (!(list.get(0) instanceof C1078u)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String g7 = ((InterfaceC1047q) list.get(0)).g();
                return d(new G(x12, g7), x12.b((InterfaceC1047q) list.get(1)), x12.b((InterfaceC1047q) list.get(2)));
            case 29:
                AbstractC1113y2.h(N.FOR_LET.name(), 4, list);
                InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(0));
                if (!(b6 instanceof C0950f)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                C0950f c0950f = (C0950f) b6;
                InterfaceC1047q interfaceC1047q4 = (InterfaceC1047q) list.get(1);
                InterfaceC1047q interfaceC1047q5 = (InterfaceC1047q) list.get(2);
                InterfaceC1047q b7 = x12.b((InterfaceC1047q) list.get(3));
                X1 a5 = x12.a();
                for (int i5 = 0; i5 < c0950f.m(); i5++) {
                    String g8 = c0950f.n(i5).g();
                    a5.g(g8, x12.d(g8));
                }
                while (x12.b(interfaceC1047q4).e().booleanValue()) {
                    InterfaceC1047q c7 = x12.c((C0950f) b7);
                    if (c7 instanceof C0968h) {
                        C0968h c0968h3 = (C0968h) c7;
                        if ("break".equals(c0968h3.b())) {
                            return InterfaceC1047q.f14852r;
                        }
                        if ("return".equals(c0968h3.b())) {
                            return c0968h3;
                        }
                    }
                    X1 a6 = x12.a();
                    for (int i6 = 0; i6 < c0950f.m(); i6++) {
                        String g9 = c0950f.n(i6).g();
                        a6.g(g9, a5.d(g9));
                    }
                    a6.b(interfaceC1047q5);
                    a5 = a6;
                }
                return InterfaceC1047q.f14852r;
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                AbstractC1113y2.h(N.FOR_OF.name(), 3, list);
                if (!(list.get(0) instanceof C1078u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String g10 = ((InterfaceC1047q) list.get(0)).g();
                return e(new I(x12, g10), x12.b((InterfaceC1047q) list.get(1)), x12.b((InterfaceC1047q) list.get(2)));
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                AbstractC1113y2.h(N.FOR_OF_CONST.name(), 3, list);
                if (!(list.get(0) instanceof C1078u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String g11 = ((InterfaceC1047q) list.get(0)).g();
                return e(new F(x12, g11), x12.b((InterfaceC1047q) list.get(1)), x12.b((InterfaceC1047q) list.get(2)));
            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                AbstractC1113y2.h(N.FOR_OF_LET.name(), 3, list);
                if (!(list.get(0) instanceof C1078u)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String g12 = ((InterfaceC1047q) list.get(0)).g();
                return e(new G(x12, g12), x12.b((InterfaceC1047q) list.get(1)), x12.b((InterfaceC1047q) list.get(2)));
            default:
                return super.b(str);
        }
    }
}
