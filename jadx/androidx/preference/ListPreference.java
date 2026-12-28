package androidx.preference;

import L.k;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.preference.Preference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ListPreference extends DialogPreference {

    /* renamed from: m1, reason: collision with root package name */
    private CharSequence[] f7430m1;

    /* renamed from: n1, reason: collision with root package name */
    private CharSequence[] f7431n1;

    /* renamed from: o1, reason: collision with root package name */
    private String f7432o1;

    /* renamed from: p1, reason: collision with root package name */
    private String f7433p1;

    /* renamed from: q1, reason: collision with root package name */
    private boolean f7434q1;

    private static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        String f7435a;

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
            this.f7435a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeString(this.f7435a);
        }
    }

    public static final class a implements Preference.b {

        /* renamed from: a, reason: collision with root package name */
        private static a f7436a;

        private a() {
        }

        public static a b() {
            if (f7436a == null) {
                f7436a = new a();
            }
            return f7436a;
        }

        @Override // androidx.preference.Preference.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence a(ListPreference listPreference) {
            return TextUtils.isEmpty(listPreference.L()) ? listPreference.c().getString(f.f7525a) : listPreference.L();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7629x, i5, i6);
        this.f7430m1 = k.q(obtainStyledAttributes, g.f7526A, g.f7631y);
        this.f7431n1 = k.q(obtainStyledAttributes, g.f7528B, g.f7633z);
        int i7 = g.f7530C;
        if (k.b(obtainStyledAttributes, i7, i7, false)) {
            G(a.b());
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, g.f7542I, i5, i6);
        this.f7433p1 = k.o(obtainStyledAttributes2, g.f7616q0, g.f7558Q);
        obtainStyledAttributes2.recycle();
    }

    private int O() {
        return J(this.f7432o1);
    }

    public int J(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f7431n1) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(this.f7431n1[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence[] K() {
        return this.f7430m1;
    }

    public CharSequence L() {
        CharSequence[] charSequenceArr;
        int O5 = O();
        if (O5 < 0 || (charSequenceArr = this.f7430m1) == null) {
            return null;
        }
        return charSequenceArr[O5];
    }

    public CharSequence[] M() {
        return this.f7431n1;
    }

    public String N() {
        return this.f7432o1;
    }

    public void P(String str) {
        boolean equals = TextUtils.equals(this.f7432o1, str);
        if (equals && this.f7434q1) {
            return;
        }
        this.f7432o1 = str;
        this.f7434q1 = true;
        F(str);
        if (equals) {
            return;
        }
        v();
    }

    @Override // androidx.preference.Preference
    public CharSequence m() {
        if (q() != null) {
            return q().a(this);
        }
        CharSequence L5 = L();
        CharSequence m5 = super.m();
        String str = this.f7433p1;
        if (str != null) {
            if (L5 == null) {
                L5 = "";
            }
            String format = String.format(str, L5);
            if (!TextUtils.equals(format, m5)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return format;
            }
        }
        return m5;
    }

    @Override // androidx.preference.Preference
    protected Object z(TypedArray typedArray, int i5) {
        return typedArray.getString(i5);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public ListPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f7514b, R.attr.dialogPreferenceStyle));
    }
}
