package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface DateSelector<S> extends Parcelable {
    String L(Context context);

    Collection M1();

    Collection Q();

    View T0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, r rVar);

    Object W1();

    String k1(Context context);

    int p1(Context context);

    void p2(long j5);

    boolean z1();
}
