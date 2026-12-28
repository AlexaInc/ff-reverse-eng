package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    e f4536a;

    /* renamed from: b, reason: collision with root package name */
    private int f4537b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4538c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f4539d;

    /* renamed from: e, reason: collision with root package name */
    private final LayoutInflater f4540e;

    /* renamed from: f, reason: collision with root package name */
    private final int f4541f;

    public d(e eVar, LayoutInflater layoutInflater, boolean z5, int i5) {
        this.f4539d = z5;
        this.f4540e = layoutInflater;
        this.f4536a = eVar;
        this.f4541f = i5;
        a();
    }

    void a() {
        g v5 = this.f4536a.v();
        if (v5 != null) {
            ArrayList z5 = this.f4536a.z();
            int size = z5.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (((g) z5.get(i5)) == v5) {
                    this.f4537b = i5;
                    return;
                }
            }
        }
        this.f4537b = -1;
    }

    public e b() {
        return this.f4536a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i5) {
        ArrayList z5 = this.f4539d ? this.f4536a.z() : this.f4536a.E();
        int i6 = this.f4537b;
        if (i6 >= 0 && i5 >= i6) {
            i5++;
        }
        return (g) z5.get(i5);
    }

    public void d(boolean z5) {
        this.f4538c = z5;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f4537b < 0 ? (this.f4539d ? this.f4536a.z() : this.f4536a.E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return i5;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f4540e.inflate(this.f4541f, viewGroup, false);
        }
        int groupId = getItem(i5).getGroupId();
        int i6 = i5 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f4536a.G() && groupId != (i6 >= 0 ? getItem(i6).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f4538c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.e(getItem(i5), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
