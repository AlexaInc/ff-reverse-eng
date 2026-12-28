package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d extends android.widget.BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    androidx.appcompat.view.menu.e f7479a;

    /* renamed from: b, reason: collision with root package name */
    private int f7480b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7481c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f7482d;

    /* renamed from: e, reason: collision with root package name */
    private final android.view.LayoutInflater f7483e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7484f;

    public d(androidx.appcompat.view.menu.e eVar, android.view.LayoutInflater layoutInflater, boolean z9, int i9) {
        this.f7482d = z9;
        this.f7483e = layoutInflater;
        this.f7479a = eVar;
        this.f7484f = i9;
        a();
    }

    void a() {
        androidx.appcompat.view.menu.g v9 = this.f7479a.v();
        if (v9 != null) {
            java.util.ArrayList z9 = this.f7479a.z();
            int size = z9.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (((androidx.appcompat.view.menu.g) z9.get(i9)) == v9) {
                    this.f7480b = i9;
                    return;
                }
            }
        }
        this.f7480b = -1;
    }

    public androidx.appcompat.view.menu.e b() {
        return this.f7479a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public androidx.appcompat.view.menu.g getItem(int i9) {
        java.util.ArrayList z9 = this.f7482d ? this.f7479a.z() : this.f7479a.E();
        int i10 = this.f7480b;
        if (i10 >= 0 && i9 >= i10) {
            i9++;
        }
        return (androidx.appcompat.view.menu.g) z9.get(i9);
    }

    public void d(boolean z9) {
        this.f7481c = z9;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f7480b < 0 ? (this.f7482d ? this.f7479a.z() : this.f7479a.E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i9) {
        return i9;
    }

    @Override // android.widget.Adapter
    public android.view.View getView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
        if (view == null) {
            view = this.f7483e.inflate(this.f7484f, viewGroup, false);
        }
        int groupId = getItem(i9).getGroupId();
        int i10 = i9 - 1;
        androidx.appcompat.view.menu.ListMenuItemView listMenuItemView = (androidx.appcompat.view.menu.ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f7479a.G() && groupId != (i10 >= 0 ? getItem(i10).getGroupId() : groupId));
        androidx.appcompat.view.menu.k.a aVar = (androidx.appcompat.view.menu.k.a) view;
        if (this.f7481c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.e(getItem(i9), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
