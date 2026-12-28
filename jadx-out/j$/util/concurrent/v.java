package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class v extends java.lang.ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final java.lang.Object initialValue() {
        return new j$.util.concurrent.ThreadLocalRandom(0);
    }
}
