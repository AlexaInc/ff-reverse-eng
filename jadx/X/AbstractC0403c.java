package X;

import android.view.accessibility.AccessibilityManager;

/* renamed from: X.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0403c {

    /* renamed from: X.c$a */
    public interface a {
        void onTouchExplorationStateChanged(boolean z5);
    }

    /* renamed from: X.c$b */
    private static final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final a f3382a;

        b(a aVar) {
            this.f3382a = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f3382a.equals(((b) obj).f3382a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3382a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z5) {
            this.f3382a.onTouchExplorationStateChanged(z5);
        }
    }

    public static boolean a(AccessibilityManager accessibilityManager, a aVar) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new b(aVar));
    }

    public static boolean b(AccessibilityManager accessibilityManager, a aVar) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new b(aVar));
    }
}
