package C0;

import G0.h;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements h.c {

    /* renamed from: a, reason: collision with root package name */
    private final h.c f208a;

    /* renamed from: b, reason: collision with root package name */
    private final c f209b;

    public e(h.c cVar, c cVar2) {
        Intrinsics.checkNotNullParameter(cVar, "delegate");
        Intrinsics.checkNotNullParameter(cVar2, "autoCloser");
        this.f208a = cVar;
        this.f209b = cVar2;
    }

    @Override // G0.h.c
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(h.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        return new d(this.f208a.a(bVar), this.f209b);
    }
}
