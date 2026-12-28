package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;
import n.AbstractC2192g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c implements AdapterView.OnItemClickListener, j {

    /* renamed from: a, reason: collision with root package name */
    Context f4525a;

    /* renamed from: b, reason: collision with root package name */
    LayoutInflater f4526b;

    /* renamed from: c, reason: collision with root package name */
    e f4527c;

    /* renamed from: d, reason: collision with root package name */
    ExpandedMenuView f4528d;

    /* renamed from: e, reason: collision with root package name */
    int f4529e;

    /* renamed from: f, reason: collision with root package name */
    int f4530f;

    /* renamed from: g, reason: collision with root package name */
    int f4531g;

    /* renamed from: h, reason: collision with root package name */
    private j.a f4532h;

    /* renamed from: i, reason: collision with root package name */
    a f4533i;

    private class a extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private int f4534a = -1;

        public a() {
            a();
        }

        void a() {
            g v5 = c.this.f4527c.v();
            if (v5 != null) {
                ArrayList z5 = c.this.f4527c.z();
                int size = z5.size();
                for (int i5 = 0; i5 < size; i5++) {
                    if (((g) z5.get(i5)) == v5) {
                        this.f4534a = i5;
                        return;
                    }
                }
            }
            this.f4534a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i5) {
            ArrayList z5 = c.this.f4527c.z();
            int i6 = i5 + c.this.f4529e;
            int i7 = this.f4534a;
            if (i7 >= 0 && i6 >= i7) {
                i6++;
            }
            return (g) z5.get(i6);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f4527c.z().size() - c.this.f4529e;
            return this.f4534a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i5) {
            return i5;
        }

        @Override // android.widget.Adapter
        public View getView(int i5, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f4526b.inflate(cVar.f4531g, viewGroup, false);
            }
            ((k.a) view).e(getItem(i5), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i5) {
        this(i5, 0);
        this.f4525a = context;
        this.f4526b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f4533i == null) {
            this.f4533i = new a();
        }
        return this.f4533i;
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(e eVar, boolean z5) {
        j.a aVar = this.f4532h;
        if (aVar != null) {
            aVar.b(eVar, z5);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z5) {
        a aVar = this.f4533i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void g(j.a aVar) {
        this.f4532h = aVar;
    }

    public k h(ViewGroup viewGroup) {
        if (this.f4528d == null) {
            this.f4528d = (ExpandedMenuView) this.f4526b.inflate(AbstractC2192g.f22059g, viewGroup, false);
            if (this.f4533i == null) {
                this.f4533i = new a();
            }
            this.f4528d.setAdapter((ListAdapter) this.f4533i);
            this.f4528d.setOnItemClickListener(this);
        }
        return this.f4528d;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(Context context, e eVar) {
        if (this.f4530f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f4530f);
            this.f4525a = contextThemeWrapper;
            this.f4526b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f4525a != null) {
            this.f4525a = context;
            if (this.f4526b == null) {
                this.f4526b = LayoutInflater.from(context);
            }
        }
        this.f4527c = eVar;
        a aVar = this.f4533i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f4532h;
        if (aVar == null) {
            return true;
        }
        aVar.c(mVar);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
        this.f4527c.N(this.f4533i.getItem(i5), this, 0);
    }

    public c(int i5, int i6) {
        this.f4531g = i5;
        this.f4530f = i6;
    }
}
