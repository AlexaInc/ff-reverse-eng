package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SeekBarPreference extends androidx.preference.Preference {

    /* renamed from: g1, reason: collision with root package name */
    int f10448g1;

    /* renamed from: h1, reason: collision with root package name */
    int f10449h1;

    /* renamed from: i1, reason: collision with root package name */
    private int f10450i1;

    /* renamed from: j1, reason: collision with root package name */
    private int f10451j1;

    /* renamed from: k1, reason: collision with root package name */
    boolean f10452k1;

    /* renamed from: l1, reason: collision with root package name */
    android.widget.SeekBar f10453l1;

    /* renamed from: m1, reason: collision with root package name */
    private android.widget.TextView f10454m1;

    /* renamed from: n1, reason: collision with root package name */
    boolean f10455n1;

    /* renamed from: o1, reason: collision with root package name */
    private boolean f10456o1;

    /* renamed from: p1, reason: collision with root package name */
    boolean f10457p1;

    /* renamed from: q1, reason: collision with root package name */
    private final android.widget.SeekBar.OnSeekBarChangeListener f10458q1;

    /* renamed from: r1, reason: collision with root package name */
    private final android.view.View.OnKeyListener f10459r1;

    private static class SavedState extends androidx.preference.Preference.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.SeekBarPreference.SavedState> CREATOR = new androidx.preference.SeekBarPreference.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        int f10460a;

        /* renamed from: b, reason: collision with root package name */
        int f10461b;

        /* renamed from: c, reason: collision with root package name */
        int f10462c;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.SeekBarPreference.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.SeekBarPreference.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.SeekBarPreference.SavedState[] newArray(int i9) {
                return new androidx.preference.SeekBarPreference.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel) {
            super(parcel);
            this.f10460a = parcel.readInt();
            this.f10461b = parcel.readInt();
            this.f10462c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f10460a);
            parcel.writeInt(this.f10461b);
            parcel.writeInt(this.f10462c);
        }
    }

    class a implements android.widget.SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(android.widget.SeekBar seekBar, int i9, boolean z9) {
            if (z9) {
                androidx.preference.SeekBarPreference seekBarPreference = androidx.preference.SeekBarPreference.this;
                if (seekBarPreference.f10457p1 || !seekBarPreference.f10452k1) {
                    seekBarPreference.M(seekBar);
                    return;
                }
            }
            androidx.preference.SeekBarPreference seekBarPreference2 = androidx.preference.SeekBarPreference.this;
            seekBarPreference2.N(i9 + seekBarPreference2.f10449h1);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(android.widget.SeekBar seekBar) {
            androidx.preference.SeekBarPreference.this.f10452k1 = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(android.widget.SeekBar seekBar) {
            androidx.preference.SeekBarPreference.this.f10452k1 = false;
            int progress = seekBar.getProgress();
            androidx.preference.SeekBarPreference seekBarPreference = androidx.preference.SeekBarPreference.this;
            if (progress + seekBarPreference.f10449h1 != seekBarPreference.f10448g1) {
                seekBarPreference.M(seekBar);
            }
        }
    }

    class b implements android.view.View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(android.view.View view, int i9, android.view.KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            androidx.preference.SeekBarPreference seekBarPreference = androidx.preference.SeekBarPreference.this;
            if ((!seekBarPreference.f10455n1 && (i9 == 21 || i9 == 22)) || i9 == 23 || i9 == 66) {
                return false;
            }
            android.widget.SeekBar seekBar = seekBarPreference.f10453l1;
            if (seekBar != null) {
                return seekBar.onKeyDown(i9, keyEvent);
            }
            android.util.Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10458q1 = new androidx.preference.SeekBarPreference.a();
        this.f10459r1 = new androidx.preference.SeekBarPreference.b();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10497C0, i9, i10);
        this.f10449h1 = obtainStyledAttributes.getInt(androidx.preference.g.f10503F0, 0);
        J(obtainStyledAttributes.getInt(androidx.preference.g.f10499D0, 100));
        K(obtainStyledAttributes.getInt(androidx.preference.g.f10505G0, 0));
        this.f10455n1 = obtainStyledAttributes.getBoolean(androidx.preference.g.f10501E0, true);
        this.f10456o1 = obtainStyledAttributes.getBoolean(androidx.preference.g.f10507H0, false);
        this.f10457p1 = obtainStyledAttributes.getBoolean(androidx.preference.g.f10509I0, false);
        obtainStyledAttributes.recycle();
    }

    private void L(int i9, boolean z9) {
        int i10 = this.f10449h1;
        if (i9 < i10) {
            i9 = i10;
        }
        int i11 = this.f10450i1;
        if (i9 > i11) {
            i9 = i11;
        }
        if (i9 != this.f10448g1) {
            this.f10448g1 = i9;
            N(i9);
            E(i9);
            if (z9) {
                v();
            }
        }
    }

    public final void J(int i9) {
        int i10 = this.f10449h1;
        if (i9 < i10) {
            i9 = i10;
        }
        if (i9 != this.f10450i1) {
            this.f10450i1 = i9;
            v();
        }
    }

    public final void K(int i9) {
        if (i9 != this.f10451j1) {
            this.f10451j1 = java.lang.Math.min(this.f10450i1 - this.f10449h1, java.lang.Math.abs(i9));
            v();
        }
    }

    void M(android.widget.SeekBar seekBar) {
        int progress = this.f10449h1 + seekBar.getProgress();
        if (progress != this.f10448g1) {
            if (a(java.lang.Integer.valueOf(progress))) {
                L(progress, false);
            } else {
                seekBar.setProgress(this.f10448g1 - this.f10449h1);
                N(this.f10448g1);
            }
        }
    }

    void N(int i9) {
        android.widget.TextView textView = this.f10454m1;
        if (textView != null) {
            textView.setText(java.lang.String.valueOf(i9));
        }
    }

    @Override // androidx.preference.Preference
    protected java.lang.Object z(android.content.res.TypedArray typedArray, int i9) {
        return java.lang.Integer.valueOf(typedArray.getInt(i9, 0));
    }

    public SeekBarPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public SeekBarPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, androidx.preference.c.f10486h);
    }
}
