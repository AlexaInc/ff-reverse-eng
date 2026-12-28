package androidx.preference;

import L.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.List;
import y.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class PreferenceGroup extends Preference {

    /* renamed from: g1, reason: collision with root package name */
    final i f7471g1;

    /* renamed from: h1, reason: collision with root package name */
    private final Handler f7472h1;

    /* renamed from: i1, reason: collision with root package name */
    private final List f7473i1;

    /* renamed from: j1, reason: collision with root package name */
    private boolean f7474j1;

    /* renamed from: k1, reason: collision with root package name */
    private int f7475k1;

    /* renamed from: l1, reason: collision with root package name */
    private boolean f7476l1;

    /* renamed from: m1, reason: collision with root package name */
    private int f7477m1;

    /* renamed from: n1, reason: collision with root package name */
    private final Runnable f7478n1;

    static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f7479a;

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
            this.f7479a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f7479a);
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.f7471g1.clear();
            }
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f7471g1 = new i();
        this.f7472h1 = new Handler(Looper.getMainLooper());
        this.f7474j1 = true;
        this.f7475k1 = 0;
        this.f7476l1 = false;
        this.f7477m1 = Integer.MAX_VALUE;
        this.f7478n1 = new a();
        this.f7473i1 = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7626v0, i5, i6);
        int i7 = g.f7630x0;
        this.f7474j1 = k.b(obtainStyledAttributes, i7, i7, true);
        if (obtainStyledAttributes.hasValue(g.f7628w0)) {
            int i8 = g.f7628w0;
            L(k.d(obtainStyledAttributes, i8, i8, Integer.MAX_VALUE));
        }
        obtainStyledAttributes.recycle();
    }

    public Preference J(int i5) {
        return (Preference) this.f7473i1.get(i5);
    }

    public int K() {
        return this.f7473i1.size();
    }

    public void L(int i5) {
        if (i5 != Integer.MAX_VALUE && !s()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f7477m1 = i5;
    }

    @Override // androidx.preference.Preference
    public void w(boolean z5) {
        super.w(z5);
        int K5 = K();
        for (int i5 = 0; i5 < K5; i5++) {
            J(i5).A(this, z5);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public PreferenceGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
