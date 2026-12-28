package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class PreferenceGroup extends androidx.preference.Preference {

    /* renamed from: g1, reason: collision with root package name */
    final y.i f10437g1;

    /* renamed from: h1, reason: collision with root package name */
    private final android.os.Handler f10438h1;

    /* renamed from: i1, reason: collision with root package name */
    private final java.util.List f10439i1;

    /* renamed from: j1, reason: collision with root package name */
    private boolean f10440j1;

    /* renamed from: k1, reason: collision with root package name */
    private int f10441k1;

    /* renamed from: l1, reason: collision with root package name */
    private boolean f10442l1;

    /* renamed from: m1, reason: collision with root package name */
    private int f10443m1;

    /* renamed from: n1, reason: collision with root package name */
    private final java.lang.Runnable f10444n1;

    static class SavedState extends androidx.preference.Preference.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.PreferenceGroup.SavedState> CREATOR = new androidx.preference.PreferenceGroup.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        int f10445a;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.PreferenceGroup.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.PreferenceGroup.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.PreferenceGroup.SavedState[] newArray(int i9) {
                return new androidx.preference.PreferenceGroup.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel) {
            super(parcel);
            this.f10445a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f10445a);
        }
    }

    class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                androidx.preference.PreferenceGroup.this.f10437g1.clear();
            }
        }
    }

    public PreferenceGroup(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10437g1 = new y.i();
        this.f10438h1 = new android.os.Handler(android.os.Looper.getMainLooper());
        this.f10440j1 = true;
        this.f10441k1 = 0;
        this.f10442l1 = false;
        this.f10443m1 = com.google.protobuf.Reader.READ_DONE;
        this.f10444n1 = new androidx.preference.PreferenceGroup.a();
        this.f10439i1 = new java.util.ArrayList();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10592v0, i9, i10);
        int i11 = androidx.preference.g.f10596x0;
        this.f10440j1 = L.k.b(obtainStyledAttributes, i11, i11, true);
        if (obtainStyledAttributes.hasValue(androidx.preference.g.f10594w0)) {
            int i12 = androidx.preference.g.f10594w0;
            L(L.k.d(obtainStyledAttributes, i12, i12, com.google.protobuf.Reader.READ_DONE));
        }
        obtainStyledAttributes.recycle();
    }

    public androidx.preference.Preference J(int i9) {
        return (androidx.preference.Preference) this.f10439i1.get(i9);
    }

    public int K() {
        return this.f10439i1.size();
    }

    public void L(int i9) {
        if (i9 != Integer.MAX_VALUE && !s()) {
            android.util.Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f10443m1 = i9;
    }

    @Override // androidx.preference.Preference
    public void w(boolean z9) {
        super.w(z9);
        int K9 = K();
        for (int i9 = 0; i9 < K9; i9++) {
            J(i9).A(this, z9);
        }
    }

    public PreferenceGroup(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public PreferenceGroup(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
