package s;

/* renamed from: s.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class MenuC3210d extends s.AbstractC3208b implements android.view.Menu {

    /* renamed from: d, reason: collision with root package name */
    private final O.a f30620d;

    public MenuC3210d(android.content.Context context, O.a aVar) {
        super(context);
        if (aVar == null) {
            throw new java.lang.IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f30620d = aVar;
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(java.lang.CharSequence charSequence) {
        return c(this.f30620d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i9, int i10, int i11, android.content.ComponentName componentName, android.content.Intent[] intentArr, android.content.Intent intent, int i12, android.view.MenuItem[] menuItemArr) {
        android.view.MenuItem[] menuItemArr2 = menuItemArr != null ? new android.view.MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f30620d.addIntentOptions(i9, i10, i11, componentName, intentArr, intent, i12, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i13 = 0; i13 < length; i13++) {
                menuItemArr[i13] = c(menuItemArr2[i13]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(java.lang.CharSequence charSequence) {
        return d(this.f30620d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        e();
        this.f30620d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f30620d.close();
    }

    @Override // android.view.Menu
    public android.view.MenuItem findItem(int i9) {
        return c(this.f30620d.findItem(i9));
    }

    @Override // android.view.Menu
    public android.view.MenuItem getItem(int i9) {
        return c(this.f30620d.getItem(i9));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f30620d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i9, android.view.KeyEvent keyEvent) {
        return this.f30620d.isShortcutKey(i9, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i9, int i10) {
        return this.f30620d.performIdentifierAction(i9, i10);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i9, android.view.KeyEvent keyEvent, int i10) {
        return this.f30620d.performShortcut(i9, keyEvent, i10);
    }

    @Override // android.view.Menu
    public void removeGroup(int i9) {
        f(i9);
        this.f30620d.removeGroup(i9);
    }

    @Override // android.view.Menu
    public void removeItem(int i9) {
        g(i9);
        this.f30620d.removeItem(i9);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i9, boolean z9, boolean z10) {
        this.f30620d.setGroupCheckable(i9, z9, z10);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i9, boolean z9) {
        this.f30620d.setGroupEnabled(i9, z9);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i9, boolean z9) {
        this.f30620d.setGroupVisible(i9, z9);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z9) {
        this.f30620d.setQwertyMode(z9);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f30620d.size();
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(int i9) {
        return c(this.f30620d.add(i9));
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int i9) {
        return d(this.f30620d.addSubMenu(i9));
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(int i9, int i10, int i11, java.lang.CharSequence charSequence) {
        return c(this.f30620d.add(i9, i10, i11, charSequence));
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int i9, int i10, int i11, java.lang.CharSequence charSequence) {
        return d(this.f30620d.addSubMenu(i9, i10, i11, charSequence));
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(int i9, int i10, int i11, int i12) {
        return c(this.f30620d.add(i9, i10, i11, i12));
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int i9, int i10, int i11, int i12) {
        return d(this.f30620d.addSubMenu(i9, i10, i11, i12));
    }
}
