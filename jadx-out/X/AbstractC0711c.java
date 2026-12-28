package X;

/* renamed from: X.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0711c {

    /* renamed from: X.c$a */
    public interface a {
        void onTouchExplorationStateChanged(boolean z9);
    }

    /* renamed from: X.c$b */
    private static final class b implements android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final X.AbstractC0711c.a f5601a;

        b(X.AbstractC0711c.a aVar) {
            this.f5601a = aVar;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof X.AbstractC0711c.b) {
                return this.f5601a.equals(((X.AbstractC0711c.b) obj).f5601a);
            }
            return false;
        }

        public int hashCode() {
            return this.f5601a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z9) {
            this.f5601a.onTouchExplorationStateChanged(z9);
        }
    }

    public static boolean a(android.view.accessibility.AccessibilityManager accessibilityManager, X.AbstractC0711c.a aVar) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new X.AbstractC0711c.b(aVar));
    }

    public static boolean b(android.view.accessibility.AccessibilityManager accessibilityManager, X.AbstractC0711c.a aVar) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new X.AbstractC0711c.b(aVar));
    }
}
