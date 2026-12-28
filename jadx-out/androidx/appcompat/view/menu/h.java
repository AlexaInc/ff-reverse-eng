package androidx.appcompat.view.menu;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h implements android.widget.AdapterView.OnItemClickListener, androidx.appcompat.view.menu.j, s.InterfaceC3211e {

    /* renamed from: a, reason: collision with root package name */
    private android.graphics.Rect f7548a;

    h() {
    }

    protected static int o(android.widget.ListAdapter listAdapter, android.view.ViewGroup viewGroup, android.content.Context context, int i9) {
        int makeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        android.view.View view = null;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < count; i12++) {
            int itemViewType = listAdapter.getItemViewType(i12);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new android.widget.FrameLayout(context);
            }
            view = listAdapter.getView(i12, view, viewGroup);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i9) {
                return i9;
            }
            if (measuredWidth > i10) {
                i10 = measuredWidth;
            }
        }
        return i10;
    }

    protected static boolean x(androidx.appcompat.view.menu.e eVar) {
        int size = eVar.size();
        for (int i9 = 0; i9 < size; i9++) {
            android.view.MenuItem item = eVar.getItem(i9);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    protected static androidx.appcompat.view.menu.d y(android.widget.ListAdapter listAdapter) {
        return listAdapter instanceof android.widget.HeaderViewListAdapter ? (androidx.appcompat.view.menu.d) ((android.widget.HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (androidx.appcompat.view.menu.d) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(android.content.Context context, androidx.appcompat.view.menu.e eVar) {
    }

    public abstract void l(androidx.appcompat.view.menu.e eVar);

    protected boolean m() {
        return true;
    }

    public android.graphics.Rect n() {
        return this.f7548a;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
        android.widget.ListAdapter listAdapter = (android.widget.ListAdapter) adapterView.getAdapter();
        y(listAdapter).f7479a.N((android.view.MenuItem) listAdapter.getItem(i9), this, m() ? 0 : 4);
    }

    public abstract void p(android.view.View view);

    public void q(android.graphics.Rect rect) {
        this.f7548a = rect;
    }

    public abstract void r(boolean z9);

    public abstract void s(int i9);

    public abstract void t(int i9);

    public abstract void u(android.widget.PopupWindow.OnDismissListener onDismissListener);

    public abstract void v(boolean z9);

    public abstract void w(int i9);
}
