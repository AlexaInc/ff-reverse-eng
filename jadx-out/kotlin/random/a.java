package kotlin.random;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a extends kotlin.random.c {
    @Override // kotlin.random.c
    public int b(int i9) {
        return kotlin.random.d.e(f().nextInt(), i9);
    }

    @Override // kotlin.random.c
    public int c() {
        return f().nextInt();
    }

    @Override // kotlin.random.c
    public int d(int i9) {
        return f().nextInt(i9);
    }

    public abstract java.util.Random f();
}
