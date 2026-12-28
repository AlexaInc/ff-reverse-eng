package g0;

import f0.C1476c;
import f0.InterfaceC1477d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v7.c;

/* renamed from: g0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1503b implements InterfaceC1477d {

    /* renamed from: a, reason: collision with root package name */
    private final Function1 f18845a;

    public C1503b(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "produceNewData");
        this.f18845a = function1;
    }

    @Override // f0.InterfaceC1477d
    public Object a(C1476c c1476c, c cVar) {
        return this.f18845a.invoke(c1476c);
    }
}
