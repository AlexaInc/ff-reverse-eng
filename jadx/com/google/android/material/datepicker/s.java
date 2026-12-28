package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class s extends Fragment {

    /* renamed from: G1, reason: collision with root package name */
    protected final LinkedHashSet f17527G1 = new LinkedHashSet();

    s() {
    }

    boolean J1(r rVar) {
        return this.f17527G1.add(rVar);
    }

    void K1() {
        this.f17527G1.clear();
    }
}
