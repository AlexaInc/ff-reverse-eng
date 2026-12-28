package a0;

/* renamed from: a0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0747a extends android.widget.BaseAdapter implements a0.b.a, android.widget.Filterable {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f6514a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f6515b;

    /* renamed from: c, reason: collision with root package name */
    protected android.database.Cursor f6516c;

    /* renamed from: d, reason: collision with root package name */
    protected android.content.Context f6517d;

    /* renamed from: e, reason: collision with root package name */
    protected int f6518e;

    /* renamed from: f, reason: collision with root package name */
    protected a0.AbstractC0747a.C0137a f6519f;

    /* renamed from: g, reason: collision with root package name */
    protected android.database.DataSetObserver f6520g;

    /* renamed from: h, reason: collision with root package name */
    protected a0.b f6521h;

    /* renamed from: a0.a$a, reason: collision with other inner class name */
    private class C0137a extends android.database.ContentObserver {
        C0137a() {
            super(new android.os.Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z9) {
            a0.AbstractC0747a.this.i();
        }
    }

    /* renamed from: a0.a$b */
    private class b extends android.database.DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a0.AbstractC0747a abstractC0747a = a0.AbstractC0747a.this;
            abstractC0747a.f6514a = true;
            abstractC0747a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a0.AbstractC0747a abstractC0747a = a0.AbstractC0747a.this;
            abstractC0747a.f6514a = false;
            abstractC0747a.notifyDataSetInvalidated();
        }
    }

    public AbstractC0747a(android.content.Context context, android.database.Cursor cursor, boolean z9) {
        f(context, cursor, z9 ? 1 : 2);
    }

    @Override // a0.b.a
    public void a(android.database.Cursor cursor) {
        android.database.Cursor j9 = j(cursor);
        if (j9 != null) {
            j9.close();
        }
    }

    @Override // a0.b.a
    public android.database.Cursor b() {
        return this.f6516c;
    }

    @Override // a0.b.a
    public abstract java.lang.CharSequence c(android.database.Cursor cursor);

    public abstract void e(android.view.View view, android.content.Context context, android.database.Cursor cursor);

    void f(android.content.Context context, android.database.Cursor cursor, int i9) {
        if ((i9 & 1) == 1) {
            i9 |= 2;
            this.f6515b = true;
        } else {
            this.f6515b = false;
        }
        boolean z9 = cursor != null;
        this.f6516c = cursor;
        this.f6514a = z9;
        this.f6517d = context;
        this.f6518e = z9 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i9 & 2) == 2) {
            this.f6519f = new a0.AbstractC0747a.C0137a();
            this.f6520g = new a0.AbstractC0747a.b();
        } else {
            this.f6519f = null;
            this.f6520g = null;
        }
        if (z9) {
            a0.AbstractC0747a.C0137a c0137a = this.f6519f;
            if (c0137a != null) {
                cursor.registerContentObserver(c0137a);
            }
            android.database.DataSetObserver dataSetObserver = this.f6520g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract android.view.View g(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        android.database.Cursor cursor;
        if (!this.f6514a || (cursor = this.f6516c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public android.view.View getDropDownView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
        if (!this.f6514a) {
            return null;
        }
        this.f6516c.moveToPosition(i9);
        if (view == null) {
            view = g(this.f6517d, this.f6516c, viewGroup);
        }
        e(view, this.f6517d, this.f6516c);
        return view;
    }

    @Override // android.widget.Filterable
    public android.widget.Filter getFilter() {
        if (this.f6521h == null) {
            this.f6521h = new a0.b(this);
        }
        return this.f6521h;
    }

    @Override // android.widget.Adapter
    public java.lang.Object getItem(int i9) {
        android.database.Cursor cursor;
        if (!this.f6514a || (cursor = this.f6516c) == null) {
            return null;
        }
        cursor.moveToPosition(i9);
        return this.f6516c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i9) {
        android.database.Cursor cursor;
        if (this.f6514a && (cursor = this.f6516c) != null && cursor.moveToPosition(i9)) {
            return this.f6516c.getLong(this.f6518e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public android.view.View getView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
        if (!this.f6514a) {
            throw new java.lang.IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f6516c.moveToPosition(i9)) {
            if (view == null) {
                view = h(this.f6517d, this.f6516c, viewGroup);
            }
            e(view, this.f6517d, this.f6516c);
            return view;
        }
        throw new java.lang.IllegalStateException("couldn't move cursor to position " + i9);
    }

    public abstract android.view.View h(android.content.Context context, android.database.Cursor cursor, android.view.ViewGroup viewGroup);

    protected void i() {
        android.database.Cursor cursor;
        if (!this.f6515b || (cursor = this.f6516c) == null || cursor.isClosed()) {
            return;
        }
        this.f6514a = this.f6516c.requery();
    }

    public android.database.Cursor j(android.database.Cursor cursor) {
        android.database.Cursor cursor2 = this.f6516c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a0.AbstractC0747a.C0137a c0137a = this.f6519f;
            if (c0137a != null) {
                cursor2.unregisterContentObserver(c0137a);
            }
            android.database.DataSetObserver dataSetObserver = this.f6520g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f6516c = cursor;
        if (cursor == null) {
            this.f6518e = -1;
            this.f6514a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        a0.AbstractC0747a.C0137a c0137a2 = this.f6519f;
        if (c0137a2 != null) {
            cursor.registerContentObserver(c0137a2);
        }
        android.database.DataSetObserver dataSetObserver2 = this.f6520g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f6518e = cursor.getColumnIndexOrThrow("_id");
        this.f6514a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
