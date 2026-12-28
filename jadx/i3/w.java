package i3;

import d3.InterfaceC1456b;
import j3.InterfaceC1619d;
import java.util.concurrent.Executor;
import k3.InterfaceC1686b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19358a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.a f19359b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.a f19360c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.a f19361d;

    public w(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4) {
        this.f19358a = aVar;
        this.f19359b = aVar2;
        this.f19360c = aVar3;
        this.f19361d = aVar4;
    }

    public static w a(r7.a aVar, r7.a aVar2, r7.a aVar3, r7.a aVar4) {
        return new w(aVar, aVar2, aVar3, aVar4);
    }

    public static v c(Executor executor, InterfaceC1619d interfaceC1619d, x xVar, InterfaceC1686b interfaceC1686b) {
        return new v(executor, interfaceC1619d, xVar, interfaceC1686b);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f19358a.get(), (InterfaceC1619d) this.f19359b.get(), (x) this.f19360c.get(), (InterfaceC1686b) this.f19361d.get());
    }
}
