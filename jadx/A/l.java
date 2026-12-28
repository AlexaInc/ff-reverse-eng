package A;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f11a = new AtomicReference(B.b.a());

    /* renamed from: b, reason: collision with root package name */
    private final Object f12b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private Object f13c;

    public final Object a() {
        long id = Thread.currentThread().getId();
        return id == a.a() ? this.f13c : ((B.a) this.f11a.get()).b(id);
    }
}
