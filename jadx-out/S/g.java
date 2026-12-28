package S;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class g {
    public static /* synthetic */ void a(java.lang.Object obj) {
        if (obj instanceof java.lang.AutoCloseable) {
            ((java.lang.AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof java.util.concurrent.ExecutorService) {
            S.h.a((java.util.concurrent.ExecutorService) obj);
            return;
        }
        if (obj instanceof android.content.res.TypedArray) {
            ((android.content.res.TypedArray) obj).recycle();
            return;
        }
        if (obj instanceof android.media.MediaMetadataRetriever) {
            ((android.media.MediaMetadataRetriever) obj).release();
            return;
        }
        if (obj instanceof android.media.MediaDrm) {
            ((android.media.MediaDrm) obj).release();
            return;
        }
        if (obj instanceof android.drm.DrmManagerClient) {
            ((android.drm.DrmManagerClient) obj).release();
        } else if (obj instanceof android.content.ContentProviderClient) {
            ((android.content.ContentProviderClient) obj).release();
        } else {
            S.i.a(obj);
        }
    }
}
