package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class ExpandedMenuView extends android.widget.ListView implements android.widget.AdapterView.OnItemClickListener, androidx.appcompat.view.menu.e.b, androidx.appcompat.view.menu.k {

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f7401c = {android.R.attr.background, android.R.attr.divider};

    /* renamed from: a, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f7402a;

    /* renamed from: b, reason: collision with root package name */
    private int f7403b;

    public ExpandedMenuView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f7402a.M(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f7402a = eVar;
    }

    public int getWindowAnimations() {
        return this.f7403b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
        a((androidx.appcompat.view.menu.g) getAdapter().getItem(i9));
    }

    public ExpandedMenuView(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(context, attributeSet, f7401c, i9, 0);
        if (v9.s(0)) {
            setBackgroundDrawable(v9.g(0));
        }
        if (v9.s(1)) {
            setDivider(v9.g(1));
        }
        v9.x();
    }
}
