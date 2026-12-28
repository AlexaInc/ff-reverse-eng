package androidx.graphics.path;

import android.graphics.Path;
import dalvik.annotation.optimization.FastNative;
import kotlin.Metadata;
import p0.AbstractC2263a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PathIteratorPreApi34Impl extends AbstractC2263a {

    /* renamed from: b, reason: collision with root package name */
    private final long f7252b;

    private final native long createInternalPathIterator(Path path, int i5, float f5);

    private final native void destroyInternalPathIterator(long j5);

    @FastNative
    private final native boolean internalPathIteratorHasNext(long j5);

    @FastNative
    private final native int internalPathIteratorNext(long j5, float[] fArr, int i5);

    @FastNative
    private final native int internalPathIteratorPeek(long j5);

    @FastNative
    private final native int internalPathIteratorRawSize(long j5);

    @FastNative
    private final native int internalPathIteratorSize(long j5);

    protected final void finalize() {
        destroyInternalPathIterator(this.f7252b);
    }
}
