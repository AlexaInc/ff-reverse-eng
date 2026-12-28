package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o<S> extends s {

    /* renamed from: H1, reason: collision with root package name */
    private int f17506H1;

    /* renamed from: I1, reason: collision with root package name */
    private DateSelector f17507I1;

    /* renamed from: J1, reason: collision with root package name */
    private CalendarConstraints f17508J1;

    class a extends r {
        a() {
        }

        @Override // com.google.android.material.datepicker.r
        public void a() {
            Iterator it = o.this.f17527G1.iterator();
            while (it.hasNext()) {
                ((r) it.next()).a();
            }
        }

        @Override // com.google.android.material.datepicker.r
        public void b(Object obj) {
            Iterator it = o.this.f17527G1.iterator();
            while (it.hasNext()) {
                ((r) it.next()).b(obj);
            }
        }
    }

    static o L1(DateSelector dateSelector, int i5, CalendarConstraints calendarConstraints) {
        o oVar = new o();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i5);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        oVar.z1(bundle);
        return oVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f17506H1);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f17507I1);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f17508J1);
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        if (bundle == null) {
            bundle = s();
        }
        this.f17506H1 = bundle.getInt("THEME_RES_ID_KEY");
        this.f17507I1 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f17508J1 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f17507I1.T0(layoutInflater.cloneInContext(new ContextThemeWrapper(u(), this.f17506H1)), viewGroup, bundle, this.f17508J1, new a());
    }
}
