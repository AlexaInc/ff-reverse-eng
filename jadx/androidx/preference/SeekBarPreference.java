package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.preference.Preference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: g1, reason: collision with root package name */
    int f7482g1;

    /* renamed from: h1, reason: collision with root package name */
    int f7483h1;

    /* renamed from: i1, reason: collision with root package name */
    private int f7484i1;

    /* renamed from: j1, reason: collision with root package name */
    private int f7485j1;

    /* renamed from: k1, reason: collision with root package name */
    boolean f7486k1;

    /* renamed from: l1, reason: collision with root package name */
    SeekBar f7487l1;

    /* renamed from: m1, reason: collision with root package name */
    private TextView f7488m1;

    /* renamed from: n1, reason: collision with root package name */
    boolean f7489n1;

    /* renamed from: o1, reason: collision with root package name */
    private boolean f7490o1;

    /* renamed from: p1, reason: collision with root package name */
    boolean f7491p1;

    /* renamed from: q1, reason: collision with root package name */
    private final SeekBar.OnSeekBarChangeListener f7492q1;

    /* renamed from: r1, reason: collision with root package name */
    private final View.OnKeyListener f7493r1;

    private static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f7494a;

        /* renamed from: b, reason: collision with root package name */
        int f7495b;

        /* renamed from: c, reason: collision with root package name */
        int f7496c;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f7494a = parcel.readInt();
            this.f7495b = parcel.readInt();
            this.f7496c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f7494a);
            parcel.writeInt(this.f7495b);
            parcel.writeInt(this.f7496c);
        }
    }

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i5, boolean z5) {
            if (z5) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.f7491p1 || !seekBarPreference.f7486k1) {
                    seekBarPreference.M(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.N(i5 + seekBarPreference2.f7483h1);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f7486k1 = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f7486k1 = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.f7483h1 != seekBarPreference.f7482g1) {
                seekBarPreference.M(seekBar);
            }
        }
    }

    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i5, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f7489n1 && (i5 == 21 || i5 == 22)) || i5 == 23 || i5 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.f7487l1;
            if (seekBar != null) {
                return seekBar.onKeyDown(i5, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f7492q1 = new a();
        this.f7493r1 = new b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7531C0, i5, i6);
        this.f7483h1 = obtainStyledAttributes.getInt(g.f7537F0, 0);
        J(obtainStyledAttributes.getInt(g.f7533D0, 100));
        K(obtainStyledAttributes.getInt(g.f7539G0, 0));
        this.f7489n1 = obtainStyledAttributes.getBoolean(g.f7535E0, true);
        this.f7490o1 = obtainStyledAttributes.getBoolean(g.f7541H0, false);
        this.f7491p1 = obtainStyledAttributes.getBoolean(g.f7543I0, false);
        obtainStyledAttributes.recycle();
    }

    private void L(int i5, boolean z5) {
        int i6 = this.f7483h1;
        if (i5 < i6) {
            i5 = i6;
        }
        int i7 = this.f7484i1;
        if (i5 > i7) {
            i5 = i7;
        }
        if (i5 != this.f7482g1) {
            this.f7482g1 = i5;
            N(i5);
            E(i5);
            if (z5) {
                v();
            }
        }
    }

    public final void J(int i5) {
        int i6 = this.f7483h1;
        if (i5 < i6) {
            i5 = i6;
        }
        if (i5 != this.f7484i1) {
            this.f7484i1 = i5;
            v();
        }
    }

    public final void K(int i5) {
        if (i5 != this.f7485j1) {
            this.f7485j1 = Math.min(this.f7484i1 - this.f7483h1, Math.abs(i5));
            v();
        }
    }

    void M(SeekBar seekBar) {
        int progress = this.f7483h1 + seekBar.getProgress();
        if (progress != this.f7482g1) {
            if (a(Integer.valueOf(progress))) {
                L(progress, false);
            } else {
                seekBar.setProgress(this.f7482g1 - this.f7483h1);
                N(this.f7482g1);
            }
        }
    }

    void N(int i5) {
        TextView textView = this.f7488m1;
        if (textView != null) {
            textView.setText(String.valueOf(i5));
        }
    }

    @Override // androidx.preference.Preference
    protected Object z(TypedArray typedArray, int i5) {
        return Integer.valueOf(typedArray.getInt(i5, 0));
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f7520h);
    }
}
