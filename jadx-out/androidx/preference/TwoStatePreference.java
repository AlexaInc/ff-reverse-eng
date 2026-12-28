package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class TwoStatePreference extends androidx.preference.Preference {

    /* renamed from: g1, reason: collision with root package name */
    protected boolean f10473g1;

    /* renamed from: h1, reason: collision with root package name */
    private java.lang.CharSequence f10474h1;

    /* renamed from: i1, reason: collision with root package name */
    private java.lang.CharSequence f10475i1;

    /* renamed from: j1, reason: collision with root package name */
    private boolean f10476j1;

    /* renamed from: k1, reason: collision with root package name */
    private boolean f10477k1;

    static class SavedState extends androidx.preference.Preference.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.TwoStatePreference.SavedState> CREATOR = new androidx.preference.TwoStatePreference.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        boolean f10478a;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.TwoStatePreference.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.TwoStatePreference.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.TwoStatePreference.SavedState[] newArray(int i9) {
                return new androidx.preference.TwoStatePreference.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel) {
            super(parcel);
            this.f10478a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f10478a ? 1 : 0);
        }
    }

    public TwoStatePreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return (this.f10477k1 ? this.f10473g1 : !this.f10473g1) || super.H();
    }

    public boolean J() {
        return this.f10473g1;
    }

    public void K(boolean z9) {
        boolean z10 = this.f10473g1 != z9;
        if (z10 || !this.f10476j1) {
            this.f10473g1 = z9;
            this.f10476j1 = true;
            D(z9);
            if (z10) {
                w(H());
                v();
            }
        }
    }

    public void L(boolean z9) {
        this.f10477k1 = z9;
    }

    public void M(java.lang.CharSequence charSequence) {
        this.f10475i1 = charSequence;
        if (J()) {
            return;
        }
        v();
    }

    public void N(java.lang.CharSequence charSequence) {
        this.f10474h1 = charSequence;
        if (J()) {
            v();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void O(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            goto L4c
        L5:
            android.widget.TextView r5 = (android.widget.TextView) r5
            boolean r0 = r4.f10473g1
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r4.f10474h1
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r4.f10474h1
            r5.setText(r0)
        L19:
            r0 = 0
            goto L2e
        L1b:
            boolean r0 = r4.f10473g1
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.f10475i1
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.f10475i1
            r5.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r2 = r4.m()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L3e
            r5.setText(r2)
            r0 = 0
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r0 = r5.getVisibility()
            if (r1 == r0) goto L4c
            r5.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.O(android.view.View):void");
    }

    @Override // androidx.preference.Preference
    protected void x() {
        super.x();
        boolean z9 = !J();
        if (a(java.lang.Boolean.valueOf(z9))) {
            K(z9);
        }
    }

    @Override // androidx.preference.Preference
    protected java.lang.Object z(android.content.res.TypedArray typedArray, int i9) {
        return java.lang.Boolean.valueOf(typedArray.getBoolean(i9, false));
    }

    public TwoStatePreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public TwoStatePreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
