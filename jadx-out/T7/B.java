package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class B {

    @org.jetbrains.annotations.NotNull
    private volatile java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> array;

    public B(int i9) {
        this.array = new java.util.concurrent.atomic.AtomicReferenceArray<>(i9);
    }

    public final int a() {
        return this.array.length();
    }

    public final java.lang.Object b(int i9) {
        java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> atomicReferenceArray = this.array;
        if (i9 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i9);
        }
        return null;
    }

    public final void c(int i9, java.lang.Object obj) {
        java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i9 < length) {
            atomicReferenceArray.set(i9, obj);
            return;
        }
        java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> atomicReferenceArray2 = new java.util.concurrent.atomic.AtomicReferenceArray<>(kotlin.ranges.d.b(i9 + 1, length * 2));
        for (int i10 = 0; i10 < length; i10++) {
            atomicReferenceArray2.set(i10, atomicReferenceArray.get(i10));
        }
        atomicReferenceArray2.set(i9, obj);
        this.array = atomicReferenceArray2;
    }
}
