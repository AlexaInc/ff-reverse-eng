package g4;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s extends w {

    /* renamed from: a, reason: collision with root package name */
    boolean f18969a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f18970b;

    s(Object obj) {
        this.f18970b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f18969a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f18969a) {
            throw new NoSuchElementException();
        }
        this.f18969a = true;
        return this.f18970b;
    }
}
