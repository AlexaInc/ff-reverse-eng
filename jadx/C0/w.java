package C0;

import G0.h;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w implements h.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f311a;

    /* renamed from: b, reason: collision with root package name */
    private final File f312b;

    /* renamed from: c, reason: collision with root package name */
    private final Callable f313c;

    /* renamed from: d, reason: collision with root package name */
    private final h.c f314d;

    public w(String str, File file, Callable callable, h.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "mDelegate");
        this.f311a = str;
        this.f312b = file;
        this.f313c = callable;
        this.f314d = cVar;
    }

    @Override // G0.h.c
    public G0.h a(h.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        return new v(bVar.f756a, this.f311a, this.f312b, this.f313c, bVar.f758c.f754a, this.f314d.a(bVar));
    }
}
