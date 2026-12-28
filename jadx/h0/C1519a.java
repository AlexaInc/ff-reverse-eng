package h0;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1519a {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f18993a;

    public C1519a(boolean z5) {
        this.f18993a = new AtomicBoolean(z5);
    }

    public final boolean a() {
        return this.f18993a.get();
    }

    public final void b(boolean z5) {
        this.f18993a.set(z5);
    }
}
