package com.google.android.material.slider;

/* loaded from: /home/user/ff_apk/classes.dex */
class BaseSlider$SliderState extends android.view.View.BaseSavedState {
    public static final android.os.Parcelable.Creator<com.google.android.material.slider.BaseSlider$SliderState> CREATOR = new com.google.android.material.slider.BaseSlider$SliderState.a();

    /* renamed from: a, reason: collision with root package name */
    float f20812a;

    /* renamed from: b, reason: collision with root package name */
    float f20813b;

    /* renamed from: c, reason: collision with root package name */
    java.util.ArrayList f20814c;

    /* renamed from: d, reason: collision with root package name */
    float f20815d;

    /* renamed from: e, reason: collision with root package name */
    boolean f20816e;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.slider.BaseSlider$SliderState createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.slider.BaseSlider$SliderState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.slider.BaseSlider$SliderState[] newArray(int i9) {
            return new com.google.android.material.slider.BaseSlider$SliderState[i9];
        }
    }

    /* synthetic */ BaseSlider$SliderState(android.os.Parcel parcel, com.google.android.material.slider.a aVar) {
        this(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeFloat(this.f20812a);
        parcel.writeFloat(this.f20813b);
        parcel.writeList(this.f20814c);
        parcel.writeFloat(this.f20815d);
        parcel.writeBooleanArray(new boolean[]{this.f20816e});
    }

    private BaseSlider$SliderState(android.os.Parcel parcel) {
        super(parcel);
        this.f20812a = parcel.readFloat();
        this.f20813b = parcel.readFloat();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f20814c = arrayList;
        parcel.readList(arrayList, java.lang.Float.class.getClassLoader());
        this.f20815d = parcel.readFloat();
        this.f20816e = parcel.createBooleanArray()[0];
    }
}
