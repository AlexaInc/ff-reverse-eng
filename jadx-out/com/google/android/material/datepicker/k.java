package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
class k extends android.widget.BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    private static final int f20505d;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Calendar f20506a;

    /* renamed from: b, reason: collision with root package name */
    private final int f20507b;

    /* renamed from: c, reason: collision with root package name */
    private final int f20508c;

    static {
        f20505d = android.os.Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public k() {
        java.util.Calendar r9 = com.google.android.material.datepicker.A.r();
        this.f20506a = r9;
        this.f20507b = r9.getMaximum(7);
        this.f20508c = r9.getFirstDayOfWeek();
    }

    private int b(int i9) {
        int i10 = i9 + this.f20508c;
        int i11 = this.f20507b;
        return i10 > i11 ? i10 - i11 : i10;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public java.lang.Integer getItem(int i9) {
        if (i9 >= this.f20507b) {
            return null;
        }
        return java.lang.Integer.valueOf(b(i9));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f20507b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i9) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public android.view.View getView(int i9, android.view.View view, android.view.ViewGroup viewGroup) {
        android.widget.TextView textView = (android.widget.TextView) view;
        if (view == null) {
            textView = (android.widget.TextView) android.view.LayoutInflater.from(viewGroup.getContext()).inflate(w4.g.f31371l, viewGroup, false);
        }
        this.f20506a.set(7, b(i9));
        textView.setText(this.f20506a.getDisplayName(7, f20505d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(java.lang.String.format(viewGroup.getContext().getString(w4.h.f31410q), this.f20506a.getDisplayName(7, 2, java.util.Locale.getDefault())));
        return textView;
    }

    public k(int i9) {
        java.util.Calendar r9 = com.google.android.material.datepicker.A.r();
        this.f20506a = r9;
        this.f20507b = r9.getMaximum(7);
        this.f20508c = i9;
    }
}
