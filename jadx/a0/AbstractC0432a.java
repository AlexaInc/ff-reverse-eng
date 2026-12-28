package a0;

import a0.b;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* renamed from: a0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0432a extends BaseAdapter implements b.a, Filterable {

    /* renamed from: a, reason: collision with root package name */
    protected boolean f3715a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f3716b;

    /* renamed from: c, reason: collision with root package name */
    protected Cursor f3717c;

    /* renamed from: d, reason: collision with root package name */
    protected Context f3718d;

    /* renamed from: e, reason: collision with root package name */
    protected int f3719e;

    /* renamed from: f, reason: collision with root package name */
    protected C0073a f3720f;

    /* renamed from: g, reason: collision with root package name */
    protected DataSetObserver f3721g;

    /* renamed from: h, reason: collision with root package name */
    protected a0.b f3722h;

    /* renamed from: a0.a$a, reason: collision with other inner class name */
    private class C0073a extends ContentObserver {
        C0073a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z5) {
            AbstractC0432a.this.i();
        }
    }

    /* renamed from: a0.a$b */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC0432a abstractC0432a = AbstractC0432a.this;
            abstractC0432a.f3715a = true;
            abstractC0432a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC0432a abstractC0432a = AbstractC0432a.this;
            abstractC0432a.f3715a = false;
            abstractC0432a.notifyDataSetInvalidated();
        }
    }

    public AbstractC0432a(Context context, Cursor cursor, boolean z5) {
        f(context, cursor, z5 ? 1 : 2);
    }

    @Override // a0.b.a
    public void a(Cursor cursor) {
        Cursor j5 = j(cursor);
        if (j5 != null) {
            j5.close();
        }
    }

    @Override // a0.b.a
    public Cursor b() {
        return this.f3717c;
    }

    @Override // a0.b.a
    public abstract CharSequence c(Cursor cursor);

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i5) {
        if ((i5 & 1) == 1) {
            i5 |= 2;
            this.f3716b = true;
        } else {
            this.f3716b = false;
        }
        boolean z5 = cursor != null;
        this.f3717c = cursor;
        this.f3715a = z5;
        this.f3718d = context;
        this.f3719e = z5 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i5 & 2) == 2) {
            this.f3720f = new C0073a();
            this.f3721g = new b();
        } else {
            this.f3720f = null;
            this.f3721g = null;
        }
        if (z5) {
            C0073a c0073a = this.f3720f;
            if (c0073a != null) {
                cursor.registerContentObserver(c0073a);
            }
            DataSetObserver dataSetObserver = this.f3721g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f3715a || (cursor = this.f3717c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i5, View view, ViewGroup viewGroup) {
        if (!this.f3715a) {
            return null;
        }
        this.f3717c.moveToPosition(i5);
        if (view == null) {
            view = g(this.f3718d, this.f3717c, viewGroup);
        }
        e(view, this.f3718d, this.f3717c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f3722h == null) {
            this.f3722h = new a0.b(this);
        }
        return this.f3722h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        Cursor cursor;
        if (!this.f3715a || (cursor = this.f3717c) == null) {
            return null;
        }
        cursor.moveToPosition(i5);
        return this.f3717c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        Cursor cursor;
        if (this.f3715a && (cursor = this.f3717c) != null && cursor.moveToPosition(i5)) {
            return this.f3717c.getLong(this.f3719e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        if (!this.f3715a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f3717c.moveToPosition(i5)) {
            if (view == null) {
                view = h(this.f3718d, this.f3717c, viewGroup);
            }
            e(view, this.f3718d, this.f3717c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i5);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f3716b || (cursor = this.f3717c) == null || cursor.isClosed()) {
            return;
        }
        this.f3715a = this.f3717c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f3717c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0073a c0073a = this.f3720f;
            if (c0073a != null) {
                cursor2.unregisterContentObserver(c0073a);
            }
            DataSetObserver dataSetObserver = this.f3721g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f3717c = cursor;
        if (cursor == null) {
            this.f3719e = -1;
            this.f3715a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0073a c0073a2 = this.f3720f;
        if (c0073a2 != null) {
            cursor.registerContentObserver(c0073a2);
        }
        DataSetObserver dataSetObserver2 = this.f3721g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f3719e = cursor.getColumnIndexOrThrow("_id");
        this.f3715a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
