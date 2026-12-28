package androidx.graphics.path;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class PathIteratorPreApi34Impl extends p0.AbstractC3097a {

    /* renamed from: b, reason: collision with root package name */
    private final long f10218b;

    private final native long createInternalPathIterator(android.graphics.Path path, int i9, float f9);

    private final native void destroyInternalPathIterator(long j9);

    @dalvik.annotation.optimization.FastNative
    private final native boolean internalPathIteratorHasNext(long j9);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorNext(long j9, float[] fArr, int i9);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorPeek(long j9);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorRawSize(long j9);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorSize(long j9);

    protected final void finalize() {
        destroyInternalPathIterator(this.f10218b);
    }
}
