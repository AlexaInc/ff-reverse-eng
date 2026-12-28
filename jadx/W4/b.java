package W4;

import android.view.Choreographer;
import com.google.androidgamesdk.ChoreographerCallback;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChoreographerCallback f3318a;

    public b(ChoreographerCallback choreographerCallback) {
        this.f3318a = choreographerCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Choreographer.getInstance().postFrameCallback(this.f3318a);
    }
}
