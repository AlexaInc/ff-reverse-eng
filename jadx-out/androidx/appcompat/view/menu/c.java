package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c implements android.widget.AdapterView.OnItemClickListener, androidx.appcompat.view.menu.j {

    /* renamed from: a, reason: collision with root package name */
    android.content.Context f7468a;

    /* renamed from: b, reason: collision with root package name */
    android.view.LayoutInflater f7469b;

    /* renamed from: c, reason: collision with root package name */
    androidx.appcompat.view.menu.e f7470c;

    /* renamed from: d, reason: collision with root package name */
    androidx.appcompat.view.menu.ExpandedMenuView f7471d;

    /* renamed from: e, reason: collision with root package name */
    int f7472e;

    /* renamed from: f, reason: collision with root package name */
    int f7473f;

    /* renamed from: g, reason: collision with root package name */
    int f7474g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.appcompat.view.menu.j.a f7475h;

    /* renamed from: i, reason: collision with root package name */
    androidx.appcompat.view.menu.c.a f7476i;

    private class a extends android.widget.BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private int f7477a = -1;

        public a() {
            a();
        }

        void a() {
            androidx.appcompat.view.menu.g v9 = androidx.appcompat.view.menu.c.this.f7470c.v();
            if (v9 != null) {
                java.util.ArrayList z9 = androidx.appcompat.view.menu.c.this.f7470c.z();
                int size = z9.size();
                for (int i9 = 0; i9 < size; i9++) {
                    if (((androidx.appcompat.view.menu.g) z9.get(i9)) == v9) {
                        this.f7477a = i9;
                        return;
                    }
                }
            }
            this.f7477a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.appcompat.view.menu.g getItem(int i9) {
            java.util.ArrayList z9 = androidx.appcompat.view.menu.c.this.f7470c.z();
            int i10 = i9 + androidx.appcompat.view.menu.c.this.f7472e;
            int i11 = this.f7477a;
            if (i11 >= 0 && i10 >= i11) {
                i10++;
            }
            return (androidx.appcompat.view.menu.g) z9.get(i10);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = androidx.appcompat.view.menu.c.this.f7470c.z().size() - androidx.appcompat.view.menu.c.this.f7472e;
            return this.f7477a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i9) {
            return i9;
        }

        @Override // android.widget.Adapter
        public android.view.View getView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
            if (view == null) {
                androidx.appcompat.view.menu.c cVar = androidx.appcompat.view.menu.c.this;
                view = cVar.f7469b.inflate(cVar.f7474g, viewGroup, false);
            }
            ((androidx.appcompat.view.menu.k.a) view).e(getItem(i9), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(android.content.Context context, int i9) {
        this(i9, 0);
        this.f7468a = context;
        this.f7469b = android.view.LayoutInflater.from(context);
    }

    public android.widget.ListAdapter a() {
        if (this.f7476i == null) {
            this.f7476i = new androidx.appcompat.view.menu.c.a();
        }
        return this.f7476i;
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z9) {
        androidx.appcompat.view.menu.j.a aVar = this.f7475h;
        if (aVar != null) {
            aVar.b(eVar, z9);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void c(boolean z9) {
        androidx.appcompat.view.menu.c.a aVar = this.f7476i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        return false;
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
    public void g(androidx.appcompat.view.menu.j.a aVar) {
        this.f7475h = aVar;
    }

    public androidx.appcompat.view.menu.k h(android.view.ViewGroup viewGroup) {
        if (this.f7471d == null) {
            this.f7471d = (androidx.appcompat.view.menu.ExpandedMenuView) this.f7469b.inflate(n.AbstractC2966g.f29067g, viewGroup, false);
            if (this.f7476i == null) {
                this.f7476i = new androidx.appcompat.view.menu.c.a();
            }
            this.f7471d.setAdapter((android.widget.ListAdapter) this.f7476i);
            this.f7471d.setOnItemClickListener(this);
        }
        return this.f7471d;
    }

    @Override // androidx.appcompat.view.menu.j
    public void i(android.content.Context context, androidx.appcompat.view.menu.e eVar) {
        if (this.f7473f != 0) {
            android.view.ContextThemeWrapper contextThemeWrapper = new android.view.ContextThemeWrapper(context, this.f7473f);
            this.f7468a = contextThemeWrapper;
            this.f7469b = android.view.LayoutInflater.from(contextThemeWrapper);
        } else if (this.f7468a != null) {
            this.f7468a = context;
            if (this.f7469b == null) {
                this.f7469b = android.view.LayoutInflater.from(context);
            }
        }
        this.f7470c = eVar;
        androidx.appcompat.view.menu.c.a aVar = this.f7476i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean k(androidx.appcompat.view.menu.m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new androidx.appcompat.view.menu.f(mVar).d(null);
        androidx.appcompat.view.menu.j.a aVar = this.f7475h;
        if (aVar == null) {
            return true;
        }
        aVar.c(mVar);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
        this.f7470c.N(this.f7476i.getItem(i9), this, 0);
    }

    public c(int i9, int i10) {
        this.f7474g = i9;
        this.f7473f = i10;
    }
}
