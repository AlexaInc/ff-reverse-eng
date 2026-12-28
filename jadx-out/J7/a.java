package J7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a extends kotlin.random.a {
    @Override // kotlin.random.c
    public int e(int i9, int i10) {
        return j$.util.concurrent.ThreadLocalRandom.current().nextInt(i9, i10);
    }

    @Override // kotlin.random.a
    public java.util.Random f() {
        j$.util.concurrent.ThreadLocalRandom current = j$.util.concurrent.ThreadLocalRandom.current();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(current, "current(...)");
        return current;
    }
}
