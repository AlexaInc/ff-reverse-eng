package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class A extends AbstractC1102x {
    protected A() {
        this.f14929a.add(N.APPLY);
        this.f14929a.add(N.BLOCK);
        this.f14929a.add(N.BREAK);
        this.f14929a.add(N.CASE);
        this.f14929a.add(N.DEFAULT);
        this.f14929a.add(N.CONTINUE);
        this.f14929a.add(N.DEFINE_FUNCTION);
        this.f14929a.add(N.FN);
        this.f14929a.add(N.IF);
        this.f14929a.add(N.QUOTE);
        this.f14929a.add(N.RETURN);
        this.f14929a.add(N.SWITCH);
        this.f14929a.add(N.TERNARY);
    }

    private static InterfaceC1047q c(X1 x12, List list) {
        AbstractC1113y2.i(N.FN.name(), 2, list);
        InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
        InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(1));
        if (!(b6 instanceof C0950f)) {
            throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", b6.getClass().getCanonicalName()));
        }
        List r5 = ((C0950f) b6).r();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new C1039p(b5.g(), r5, arrayList, x12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        N n5 = N.ADD;
        int ordinal = AbstractC1113y2.e(str).ordinal();
        if (ordinal == 2) {
            AbstractC1113y2.h(N.APPLY.name(), 3, list);
            InterfaceC1047q b5 = x12.b((InterfaceC1047q) list.get(0));
            String g5 = x12.b((InterfaceC1047q) list.get(1)).g();
            InterfaceC1047q b6 = x12.b((InterfaceC1047q) list.get(2));
            if (!(b6 instanceof C0950f)) {
                throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", b6.getClass().getCanonicalName()));
            }
            if (g5.isEmpty()) {
                throw new IllegalArgumentException("Function name for apply is undefined");
            }
            return b5.h(g5, x12, ((C0950f) b6).r());
        }
        if (ordinal == 15) {
            AbstractC1113y2.h(N.BREAK.name(), 0, list);
            return InterfaceC1047q.f14854t;
        }
        if (ordinal == 25) {
            return c(x12, list);
        }
        if (ordinal != 41) {
            if (ordinal == 54) {
                return new C0950f(list);
            }
            if (ordinal == 57) {
                if (list.isEmpty()) {
                    return InterfaceC1047q.f14856z;
                }
                AbstractC1113y2.h(N.RETURN.name(), 1, list);
                return new C0968h("return", x12.b((InterfaceC1047q) list.get(0)));
            }
            if (ordinal != 19) {
                if (ordinal == 20) {
                    AbstractC1113y2.i(N.DEFINE_FUNCTION.name(), 2, list);
                    C1039p c1039p = (C1039p) c(x12, list);
                    if (c1039p.i() == null) {
                        x12.g("", c1039p);
                        return c1039p;
                    }
                    x12.g(c1039p.i(), c1039p);
                    return c1039p;
                }
                if (ordinal == 60) {
                    AbstractC1113y2.h(N.SWITCH.name(), 3, list);
                    InterfaceC1047q b7 = x12.b((InterfaceC1047q) list.get(0));
                    InterfaceC1047q b8 = x12.b((InterfaceC1047q) list.get(1));
                    InterfaceC1047q b9 = x12.b((InterfaceC1047q) list.get(2));
                    if (!(b8 instanceof C0950f)) {
                        throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
                    }
                    if (!(b9 instanceof C0950f)) {
                        throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
                    }
                    C0950f c0950f = (C0950f) b8;
                    C0950f c0950f2 = (C0950f) b9;
                    int i5 = 0;
                    boolean z5 = false;
                    while (true) {
                        if (i5 < c0950f.m()) {
                            if (z5 || b7.equals(x12.b(c0950f.n(i5)))) {
                                InterfaceC1047q b10 = x12.b(c0950f2.n(i5));
                                if (!(b10 instanceof C0968h)) {
                                    z5 = true;
                                } else if (!((C0968h) b10).b().equals("break")) {
                                    return b10;
                                }
                            } else {
                                z5 = false;
                            }
                            i5++;
                        } else if (c0950f.m() + 1 == c0950f2.m()) {
                            InterfaceC1047q b11 = x12.b(c0950f2.n(c0950f.m()));
                            if (b11 instanceof C0968h) {
                                String b12 = ((C0968h) b11).b();
                                if (b12.equals("return") || b12.equals("continue")) {
                                    return b11;
                                }
                            }
                        }
                    }
                } else {
                    if (ordinal == 61) {
                        AbstractC1113y2.h(N.TERNARY.name(), 3, list);
                        return x12.b((InterfaceC1047q) list.get(0)).e().booleanValue() ? x12.b((InterfaceC1047q) list.get(1)) : x12.b((InterfaceC1047q) list.get(2));
                    }
                    switch (ordinal) {
                        case 11:
                            return x12.a().c(new C0950f(list));
                        case 12:
                            AbstractC1113y2.h(N.BREAK.name(), 0, list);
                            return InterfaceC1047q.f14855u;
                        case 13:
                            break;
                        default:
                            return super.b(str);
                    }
                }
            }
            if (list.isEmpty()) {
                return InterfaceC1047q.f14852r;
            }
            InterfaceC1047q b13 = x12.b((InterfaceC1047q) list.get(0));
            return b13 instanceof C0950f ? x12.c((C0950f) b13) : InterfaceC1047q.f14852r;
        }
        AbstractC1113y2.i(N.IF.name(), 2, list);
        InterfaceC1047q b14 = x12.b((InterfaceC1047q) list.get(0));
        InterfaceC1047q b15 = x12.b((InterfaceC1047q) list.get(1));
        InterfaceC1047q b16 = list.size() > 2 ? x12.b((InterfaceC1047q) list.get(2)) : null;
        InterfaceC1047q interfaceC1047q = InterfaceC1047q.f14852r;
        if (b14.e().booleanValue()) {
            interfaceC1047q = x12.c((C0950f) b15);
        } else if (b16 != null) {
            interfaceC1047q = x12.c((C0950f) b16);
        }
        if (interfaceC1047q instanceof C0968h) {
            return interfaceC1047q;
        }
        return InterfaceC1047q.f14852r;
    }
}
