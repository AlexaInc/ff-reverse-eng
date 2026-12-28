package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i implements android.view.Window.Callback {

    /* renamed from: a, reason: collision with root package name */
    final android.view.Window.Callback f7388a;

    static class a {
        static boolean a(android.view.Window.Callback callback, android.view.SearchEvent searchEvent) {
            return callback.onSearchRequested(searchEvent);
        }

        static android.view.ActionMode b(android.view.Window.Callback callback, android.view.ActionMode.Callback callback2, int i9) {
            return callback.onWindowStartingActionMode(callback2, i9);
        }
    }

    static class b {
        static void a(android.view.Window.Callback callback, java.util.List<android.view.KeyboardShortcutGroup> list, android.view.Menu menu, int i9) {
            callback.onProvideKeyboardShortcuts(list, menu, i9);
        }
    }

    static class c {
        static void a(android.view.Window.Callback callback, boolean z9) {
            callback.onPointerCaptureChanged(z9);
        }
    }

    public i(android.view.Window.Callback callback) {
        if (callback == null) {
            throw new java.lang.IllegalArgumentException("Window callback may not be null");
        }
        this.f7388a = callback;
    }

    public final android.view.Window.Callback a() {
        return this.f7388a;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(android.view.MotionEvent motionEvent) {
        return this.f7388a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(android.view.KeyEvent keyEvent) {
        return this.f7388a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(android.view.KeyEvent keyEvent) {
        return this.f7388a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        return this.f7388a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(android.view.MotionEvent motionEvent) {
        return this.f7388a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(android.view.MotionEvent motionEvent) {
        return this.f7388a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(android.view.ActionMode actionMode) {
        this.f7388a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(android.view.ActionMode actionMode) {
        this.f7388a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f7388a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i9, android.view.Menu menu) {
        return this.f7388a.onCreatePanelMenu(i9, menu);
    }

    @Override // android.view.Window.Callback
    public android.view.View onCreatePanelView(int i9) {
        return this.f7388a.onCreatePanelView(i9);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f7388a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i9, android.view.MenuItem menuItem) {
        return this.f7388a.onMenuItemSelected(i9, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i9, android.view.Menu menu) {
        return this.f7388a.onMenuOpened(i9, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i9, android.view.Menu menu) {
        this.f7388a.onPanelClosed(i9, menu);
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z9) {
        androidx.appcompat.view.i.c.a(this.f7388a, z9);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i9, android.view.View view, android.view.Menu menu) {
        return this.f7388a.onPreparePanel(i9, view, menu);
    }

    @Override // android.view.Window.Callback
    public void onProvideKeyboardShortcuts(java.util.List list, android.view.Menu menu, int i9) {
        androidx.appcompat.view.i.b.a(this.f7388a, list, menu, i9);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(android.view.SearchEvent searchEvent) {
        return androidx.appcompat.view.i.a.a(this.f7388a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams layoutParams) {
        this.f7388a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z9) {
        this.f7388a.onWindowFocusChanged(z9);
    }

    @Override // android.view.Window.Callback
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) {
        return this.f7388a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f7388a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int i9) {
        return androidx.appcompat.view.i.a.b(this.f7388a, callback, i9);
    }
}
