package com.google.android.material.slider;

/* loaded from: /home/user/ff_apk/classes.dex */
class RangeSlider$RangeSliderState extends android.view.AbsSavedState {
    public static final android.os.Parcelable.Creator<com.google.android.material.slider.RangeSlider$RangeSliderState> CREATOR = new com.google.android.material.slider.RangeSlider$RangeSliderState.a();

    /* renamed from: a, reason: collision with root package name */
    private float f20817a;

    /* renamed from: b, reason: collision with root package name */
    private int f20818b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.slider.RangeSlider$RangeSliderState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.slider.RangeSlider$RangeSliderState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.slider.RangeSlider$RangeSliderState[] newArray(int i9) {
            return new com.google.android.material.slider.RangeSlider$RangeSliderState[i9];
        }
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeFloat(this.f20817a);
        parcel.writeInt(this.f20818b);
    }

    private RangeSlider$RangeSliderState(android.os.Parcel parcel) {
        super(parcel.readParcelable(com.google.android.material.slider.RangeSlider$RangeSliderState.class.getClassLoader()));
        this.f20817a = parcel.readFloat();
        this.f20818b = parcel.readInt();
    }
}
