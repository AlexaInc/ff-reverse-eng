package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class P extends j$.util.p0 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.SortedSet f25311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(java.util.SortedSet sortedSet, java.util.Collection collection) {
        super(collection, 21);
        this.f25311f = sortedSet;
    }

    @Override // j$.util.p0, j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        return this.f25311f.comparator();
    }
}
