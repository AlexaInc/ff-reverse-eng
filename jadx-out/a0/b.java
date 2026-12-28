package a0;

/* loaded from: /home/user/ff_apk/classes.dex */
class b extends android.widget.Filter {

    /* renamed from: a, reason: collision with root package name */
    a0.b.a f6524a;

    interface a {
        void a(android.database.Cursor cursor);

        android.database.Cursor b();

        java.lang.CharSequence c(android.database.Cursor cursor);

        android.database.Cursor d(java.lang.CharSequence charSequence);
    }

    b(a0.b.a aVar) {
        this.f6524a = aVar;
    }

    @Override // android.widget.Filter
    public java.lang.CharSequence convertResultToString(java.lang.Object obj) {
        return this.f6524a.c((android.database.Cursor) obj);
    }

    @Override // android.widget.Filter
    protected android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence charSequence) {
        android.database.Cursor d9 = this.f6524a.d(charSequence);
        android.widget.Filter.FilterResults filterResults = new android.widget.Filter.FilterResults();
        if (d9 != null) {
            filterResults.count = d9.getCount();
            filterResults.values = d9;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(java.lang.CharSequence charSequence, android.widget.Filter.FilterResults filterResults) {
        android.database.Cursor b9 = this.f6524a.b();
        java.lang.Object obj = filterResults.values;
        if (obj == null || obj == b9) {
            return;
        }
        this.f6524a.a((android.database.Cursor) obj);
    }
}
