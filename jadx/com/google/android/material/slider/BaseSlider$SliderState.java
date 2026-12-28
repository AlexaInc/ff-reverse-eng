package com.google.android.material.slider;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class BaseSlider$SliderState extends View.BaseSavedState {
    public static final Parcelable.Creator<BaseSlider$SliderState> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    float f17729a;

    /* renamed from: b, reason: collision with root package name */
    float f17730b;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f17731c;

    /* renamed from: d, reason: collision with root package name */
    float f17732d;

    /* renamed from: e, reason: collision with root package name */
    boolean f17733e;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState createFromParcel(Parcel parcel) {
            return new BaseSlider$SliderState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseSlider$SliderState[] newArray(int i5) {
            return new BaseSlider$SliderState[i5];
        }
    }

    /* synthetic */ BaseSlider$SliderState(Parcel parcel, com.google.android.material.slider.a aVar) {
        this(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        super.writeToParcel(parcel, i5);
        parcel.writeFloat(this.f17729a);
        parcel.writeFloat(this.f17730b);
        parcel.writeList(this.f17731c);
        parcel.writeFloat(this.f17732d);
        parcel.writeBooleanArray(new boolean[]{this.f17733e});
    }

    private BaseSlider$SliderState(Parcel parcel) {
        super(parcel);
        this.f17729a = parcel.readFloat();
        this.f17730b = parcel.readFloat();
        ArrayList arrayList = new ArrayList();
        this.f17731c = arrayList;
        parcel.readList(arrayList, Float.class.getClassLoader());
        this.f17732d = parcel.readFloat();
        this.f17733e = parcel.createBooleanArray()[0];
    }
}
