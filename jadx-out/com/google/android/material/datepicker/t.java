package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class t extends androidx.recyclerview.widget.LinearLayoutManager {

    class a extends androidx.recyclerview.widget.g {
        a(android.content.Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.g
        protected float v(android.util.DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    t(android.content.Context context, int i9, boolean z9) {
        super(context, i9, z9);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.o
    public void M1(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar, int i9) {
        com.google.android.material.datepicker.t.a aVar = new com.google.android.material.datepicker.t.a(recyclerView.getContext());
        aVar.p(i9);
        N1(aVar);
    }
}
