package a0;

import android.database.Cursor;
import android.widget.Filter;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b extends Filter {

    /* renamed from: a, reason: collision with root package name */
    a f3725a;

    interface a {
        void a(Cursor cursor);

        Cursor b();

        CharSequence c(Cursor cursor);

        Cursor d(CharSequence charSequence);
    }

    b(a aVar) {
        this.f3725a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f3725a.c((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor d5 = this.f3725a.d(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (d5 != null) {
            filterResults.count = d5.getCount();
            filterResults.values = d5;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor b5 = this.f3725a.b();
        Object obj = filterResults.values;
        if (obj == null || obj == b5) {
            return;
        }
        this.f3725a.a((Cursor) obj);
    }
}
