package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.z;
import androidx.lifecycle.AbstractC0515k;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int[] f6860a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f6861b;

    /* renamed from: c, reason: collision with root package name */
    final int[] f6862c;

    /* renamed from: d, reason: collision with root package name */
    final int[] f6863d;

    /* renamed from: e, reason: collision with root package name */
    final int f6864e;

    /* renamed from: f, reason: collision with root package name */
    final String f6865f;

    /* renamed from: g, reason: collision with root package name */
    final int f6866g;

    /* renamed from: h, reason: collision with root package name */
    final int f6867h;

    /* renamed from: i, reason: collision with root package name */
    final CharSequence f6868i;

    /* renamed from: j, reason: collision with root package name */
    final int f6869j;

    /* renamed from: k, reason: collision with root package name */
    final CharSequence f6870k;

    /* renamed from: l, reason: collision with root package name */
    final ArrayList f6871l;

    /* renamed from: v, reason: collision with root package name */
    final ArrayList f6872v;

    /* renamed from: w, reason: collision with root package name */
    final boolean f6873w;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i5) {
            return new BackStackRecordState[i5];
        }
    }

    BackStackRecordState(C0497a c0497a) {
        int size = c0497a.f7226c.size();
        this.f6860a = new int[size * 6];
        if (!c0497a.f7232i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f6861b = new ArrayList(size);
        this.f6862c = new int[size];
        this.f6863d = new int[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            z.a aVar = (z.a) c0497a.f7226c.get(i6);
            int i7 = i5 + 1;
            this.f6860a[i5] = aVar.f7243a;
            ArrayList arrayList = this.f6861b;
            Fragment fragment = aVar.f7244b;
            arrayList.add(fragment != null ? fragment.f6941f : null);
            int[] iArr = this.f6860a;
            iArr[i7] = aVar.f7245c ? 1 : 0;
            iArr[i5 + 2] = aVar.f7246d;
            iArr[i5 + 3] = aVar.f7247e;
            int i8 = i5 + 5;
            iArr[i5 + 4] = aVar.f7248f;
            i5 += 6;
            iArr[i8] = aVar.f7249g;
            this.f6862c[i6] = aVar.f7250h.ordinal();
            this.f6863d[i6] = aVar.f7251i.ordinal();
        }
        this.f6864e = c0497a.f7231h;
        this.f6865f = c0497a.f7234k;
        this.f6866g = c0497a.f7100v;
        this.f6867h = c0497a.f7235l;
        this.f6868i = c0497a.f7236m;
        this.f6869j = c0497a.f7237n;
        this.f6870k = c0497a.f7238o;
        this.f6871l = c0497a.f7239p;
        this.f6872v = c0497a.f7240q;
        this.f6873w = c0497a.f7241r;
    }

    private void i(C0497a c0497a) {
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z5 = true;
            if (i5 >= this.f6860a.length) {
                c0497a.f7231h = this.f6864e;
                c0497a.f7234k = this.f6865f;
                c0497a.f7232i = true;
                c0497a.f7235l = this.f6867h;
                c0497a.f7236m = this.f6868i;
                c0497a.f7237n = this.f6869j;
                c0497a.f7238o = this.f6870k;
                c0497a.f7239p = this.f6871l;
                c0497a.f7240q = this.f6872v;
                c0497a.f7241r = this.f6873w;
                return;
            }
            z.a aVar = new z.a();
            int i7 = i5 + 1;
            aVar.f7243a = this.f6860a[i5];
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0497a + " op #" + i6 + " base fragment #" + this.f6860a[i7]);
            }
            aVar.f7250h = AbstractC0515k.b.values()[this.f6862c[i6]];
            aVar.f7251i = AbstractC0515k.b.values()[this.f6863d[i6]];
            int[] iArr = this.f6860a;
            int i8 = i5 + 2;
            if (iArr[i7] == 0) {
                z5 = false;
            }
            aVar.f7245c = z5;
            int i9 = iArr[i8];
            aVar.f7246d = i9;
            int i10 = iArr[i5 + 3];
            aVar.f7247e = i10;
            int i11 = i5 + 5;
            int i12 = iArr[i5 + 4];
            aVar.f7248f = i12;
            i5 += 6;
            int i13 = iArr[i11];
            aVar.f7249g = i13;
            c0497a.f7227d = i9;
            c0497a.f7228e = i10;
            c0497a.f7229f = i12;
            c0497a.f7230g = i13;
            c0497a.e(aVar);
            i6++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public C0497a l(FragmentManager fragmentManager) {
        C0497a c0497a = new C0497a(fragmentManager);
        i(c0497a);
        c0497a.f7100v = this.f6866g;
        for (int i5 = 0; i5 < this.f6861b.size(); i5++) {
            String str = (String) this.f6861b.get(i5);
            if (str != null) {
                ((z.a) c0497a.f7226c.get(i5)).f7244b = fragmentManager.d0(str);
            }
        }
        c0497a.q(1);
        return c0497a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeIntArray(this.f6860a);
        parcel.writeStringList(this.f6861b);
        parcel.writeIntArray(this.f6862c);
        parcel.writeIntArray(this.f6863d);
        parcel.writeInt(this.f6864e);
        parcel.writeString(this.f6865f);
        parcel.writeInt(this.f6866g);
        parcel.writeInt(this.f6867h);
        TextUtils.writeToParcel(this.f6868i, parcel, 0);
        parcel.writeInt(this.f6869j);
        TextUtils.writeToParcel(this.f6870k, parcel, 0);
        parcel.writeStringList(this.f6871l);
        parcel.writeStringList(this.f6872v);
        parcel.writeInt(this.f6873w ? 1 : 0);
    }

    BackStackRecordState(Parcel parcel) {
        this.f6860a = parcel.createIntArray();
        this.f6861b = parcel.createStringArrayList();
        this.f6862c = parcel.createIntArray();
        this.f6863d = parcel.createIntArray();
        this.f6864e = parcel.readInt();
        this.f6865f = parcel.readString();
        this.f6866g = parcel.readInt();
        this.f6867h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f6868i = (CharSequence) creator.createFromParcel(parcel);
        this.f6869j = parcel.readInt();
        this.f6870k = (CharSequence) creator.createFromParcel(parcel);
        this.f6871l = parcel.createStringArrayList();
        this.f6872v = parcel.createStringArrayList();
        this.f6873w = parcel.readInt() != 0;
    }
}
