package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class L implements InterfaceC0519o, Closeable, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final String f7279a;

    /* renamed from: b, reason: collision with root package name */
    private final J f7280b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7281c;

    public L(String str, J j5) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(j5, "handle");
        this.f7279a = str;
        this.f7280b = j5;
    }

    public final void c(F0.d dVar, AbstractC0515k abstractC0515k) {
        Intrinsics.checkNotNullParameter(dVar, "registry");
        Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
        if (this.f7281c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f7281c = true;
        abstractC0515k.a(this);
        dVar.h(this.f7279a, this.f7280b.c());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.lifecycle.InterfaceC0519o
    public void d(r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(rVar, "source");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == AbstractC0515k.a.ON_DESTROY) {
            this.f7281c = false;
            rVar.getLifecycle().d(this);
        }
    }

    public final J i() {
        return this.f7280b;
    }

    public final boolean j() {
        return this.f7281c;
    }
}
