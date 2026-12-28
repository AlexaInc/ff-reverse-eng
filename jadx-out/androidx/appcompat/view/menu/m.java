package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public class m extends androidx.appcompat.view.menu.e implements android.view.SubMenu {

    /* renamed from: B, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f7585B;

    /* renamed from: C, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f7586C;

    public m(android.content.Context context, androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        super(context);
        this.f7585B = eVar;
        this.f7586C = gVar;
    }

    @Override // androidx.appcompat.view.menu.e
    public androidx.appcompat.view.menu.e D() {
        return this.f7585B.D();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean G() {
        return this.f7585B.G();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean H() {
        return this.f7585B.H();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean I() {
        return this.f7585B.I();
    }

    @Override // androidx.appcompat.view.menu.e
    public void S(androidx.appcompat.view.menu.e.a aVar) {
        this.f7585B.S(aVar);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean f(androidx.appcompat.view.menu.g gVar) {
        return this.f7585B.f(gVar);
    }

    public android.view.Menu f0() {
        return this.f7585B;
    }

    @Override // android.view.SubMenu
    public android.view.MenuItem getItem() {
        return this.f7586C;
    }

    @Override // androidx.appcompat.view.menu.e
    boolean h(androidx.appcompat.view.menu.e eVar, android.view.MenuItem menuItem) {
        return super.h(eVar, menuItem) || this.f7585B.h(eVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean k(androidx.appcompat.view.menu.g gVar) {
        return this.f7585B.k(gVar);
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setGroupDividerEnabled(boolean z9) {
        this.f7585B.setGroupDividerEnabled(z9);
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setHeaderIcon(android.graphics.drawable.Drawable drawable) {
        return (android.view.SubMenu) super.W(drawable);
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setHeaderTitle(java.lang.CharSequence charSequence) {
        return (android.view.SubMenu) super.Z(charSequence);
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setHeaderView(android.view.View view) {
        return (android.view.SubMenu) super.a0(view);
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setIcon(android.graphics.drawable.Drawable drawable) {
        this.f7586C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setQwertyMode(boolean z9) {
        this.f7585B.setQwertyMode(z9);
    }

    @Override // androidx.appcompat.view.menu.e
    public java.lang.String t() {
        androidx.appcompat.view.menu.g gVar = this.f7586C;
        int itemId = gVar != null ? gVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setHeaderIcon(int i9) {
        return (android.view.SubMenu) super.V(i9);
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setHeaderTitle(int i9) {
        return (android.view.SubMenu) super.Y(i9);
    }

    @Override // android.view.SubMenu
    public android.view.SubMenu setIcon(int i9) {
        this.f7586C.setIcon(i9);
        return this;
    }
}
