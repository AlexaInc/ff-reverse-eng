package k4;

import java.util.List;
import java.util.ListIterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class E extends C implements ListIterator {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ F f19673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    E(F f5) {
        super(f5);
        this.f19673d = f5;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i5;
        boolean isEmpty = this.f19673d.isEmpty();
        a();
        ((ListIterator) this.f19654a).add(obj);
        G g5 = this.f19673d.f19678f;
        i5 = g5.f19815d;
        g5.f19815d = i5 + 1;
        if (isEmpty) {
            this.f19673d.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f19654a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f19654a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f19654a).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f19654a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f19654a).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(F f5, int i5) {
        super(f5, ((List) f5.f19663b).listIterator(i5));
        this.f19673d = f5;
    }
}
