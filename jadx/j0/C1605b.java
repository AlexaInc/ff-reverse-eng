package j0;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1605b {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f19379a;

    public C1605b(boolean z5) {
        this.f19379a = new AtomicBoolean(z5);
    }

    public final boolean a() {
        return this.f19379a.get();
    }

    public final void b(boolean z5) {
        this.f19379a.set(z5);
    }
}
