package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public void extraCallback(@NonNull String str, Bundle bundle) {
    }

    public Bundle extraCallbackWithResult(@NonNull String str, Bundle bundle) {
        return null;
    }

    public void onActivityLayout(int i5, int i6, int i7, int i8, int i9, @NonNull Bundle bundle) {
    }

    public void onActivityResized(int i5, int i6, @NonNull Bundle bundle) {
    }

    public void onMessageChannelReady(Bundle bundle) {
    }

    public void onMinimized(@NonNull Bundle bundle) {
    }

    public void onNavigationEvent(int i5, Bundle bundle) {
    }

    public void onPostMessage(@NonNull String str, Bundle bundle) {
    }

    public void onRelationshipValidationResult(int i5, @NonNull Uri uri, boolean z5, Bundle bundle) {
    }

    public void onUnminimized(@NonNull Bundle bundle) {
    }

    public void onWarmupCompleted(@NonNull Bundle bundle) {
    }
}
