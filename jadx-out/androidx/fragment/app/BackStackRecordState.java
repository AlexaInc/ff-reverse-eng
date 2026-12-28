package androidx.fragment.app;

@android.annotation.SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_apk/classes.dex */
final class BackStackRecordState implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.fragment.app.BackStackRecordState> CREATOR = new androidx.fragment.app.BackStackRecordState.a();

    /* renamed from: a, reason: collision with root package name */
    final int[] f9826a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.ArrayList f9827b;

    /* renamed from: c, reason: collision with root package name */
    final int[] f9828c;

    /* renamed from: d, reason: collision with root package name */
    final int[] f9829d;

    /* renamed from: e, reason: collision with root package name */
    final int f9830e;

    /* renamed from: f, reason: collision with root package name */
    final java.lang.String f9831f;

    /* renamed from: g, reason: collision with root package name */
    final int f9832g;

    /* renamed from: h, reason: collision with root package name */
    final int f9833h;

    /* renamed from: i, reason: collision with root package name */
    final java.lang.CharSequence f9834i;

    /* renamed from: j, reason: collision with root package name */
    final int f9835j;

    /* renamed from: k, reason: collision with root package name */
    final java.lang.CharSequence f9836k;

    /* renamed from: l, reason: collision with root package name */
    final java.util.ArrayList f9837l;

    /* renamed from: v, reason: collision with root package name */
    final java.util.ArrayList f9838v;

    /* renamed from: w, reason: collision with root package name */
    final boolean f9839w;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.BackStackRecordState createFromParcel(android.os.Parcel parcel) {
            return new androidx.fragment.app.BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public androidx.fragment.app.BackStackRecordState[] newArray(int i9) {
            return new androidx.fragment.app.BackStackRecordState[i9];
        }
    }

    BackStackRecordState(androidx.fragment.app.C0835a c0835a) {
        int size = c0835a.f10192c.size();
        this.f9826a = new int[size * 6];
        if (!c0835a.f10198i) {
            throw new java.lang.IllegalStateException("Not on back stack");
        }
        this.f9827b = new java.util.ArrayList(size);
        this.f9828c = new int[size];
        this.f9829d = new int[size];
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.z.a aVar = (androidx.fragment.app.z.a) c0835a.f10192c.get(i10);
            int i11 = i9 + 1;
            this.f9826a[i9] = aVar.f10209a;
            java.util.ArrayList arrayList = this.f9827b;
            androidx.fragment.app.Fragment fragment = aVar.f10210b;
            arrayList.add(fragment != null ? fragment.f9907f : null);
            int[] iArr = this.f9826a;
            iArr[i11] = aVar.f10211c ? 1 : 0;
            iArr[i9 + 2] = aVar.f10212d;
            iArr[i9 + 3] = aVar.f10213e;
            int i12 = i9 + 5;
            iArr[i9 + 4] = aVar.f10214f;
            i9 += 6;
            iArr[i12] = aVar.f10215g;
            this.f9828c[i10] = aVar.f10216h.ordinal();
            this.f9829d[i10] = aVar.f10217i.ordinal();
        }
        this.f9830e = c0835a.f10197h;
        this.f9831f = c0835a.f10200k;
        this.f9832g = c0835a.f10066v;
        this.f9833h = c0835a.f10201l;
        this.f9834i = c0835a.f10202m;
        this.f9835j = c0835a.f10203n;
        this.f9836k = c0835a.f10204o;
        this.f9837l = c0835a.f10205p;
        this.f9838v = c0835a.f10206q;
        this.f9839w = c0835a.f10207r;
    }

    private void i(androidx.fragment.app.C0835a c0835a) {
        int i9 = 0;
        int i10 = 0;
        while (true) {
            boolean z9 = true;
            if (i9 >= this.f9826a.length) {
                c0835a.f10197h = this.f9830e;
                c0835a.f10200k = this.f9831f;
                c0835a.f10198i = true;
                c0835a.f10201l = this.f9833h;
                c0835a.f10202m = this.f9834i;
                c0835a.f10203n = this.f9835j;
                c0835a.f10204o = this.f9836k;
                c0835a.f10205p = this.f9837l;
                c0835a.f10206q = this.f9838v;
                c0835a.f10207r = this.f9839w;
                return;
            }
            androidx.fragment.app.z.a aVar = new androidx.fragment.app.z.a();
            int i11 = i9 + 1;
            aVar.f10209a = this.f9826a[i9];
            if (androidx.fragment.app.FragmentManager.F0(2)) {
                android.util.Log.v("FragmentManager", "Instantiate " + c0835a + " op #" + i10 + " base fragment #" + this.f9826a[i11]);
            }
            aVar.f10216h = androidx.lifecycle.AbstractC0853k.b.values()[this.f9828c[i10]];
            aVar.f10217i = androidx.lifecycle.AbstractC0853k.b.values()[this.f9829d[i10]];
            int[] iArr = this.f9826a;
            int i12 = i9 + 2;
            if (iArr[i11] == 0) {
                z9 = false;
            }
            aVar.f10211c = z9;
            int i13 = iArr[i12];
            aVar.f10212d = i13;
            int i14 = iArr[i9 + 3];
            aVar.f10213e = i14;
            int i15 = i9 + 5;
            int i16 = iArr[i9 + 4];
            aVar.f10214f = i16;
            i9 += 6;
            int i17 = iArr[i15];
            aVar.f10215g = i17;
            c0835a.f10193d = i13;
            c0835a.f10194e = i14;
            c0835a.f10195f = i16;
            c0835a.f10196g = i17;
            c0835a.e(aVar);
            i10++;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public androidx.fragment.app.C0835a l(androidx.fragment.app.FragmentManager fragmentManager) {
        androidx.fragment.app.C0835a c0835a = new androidx.fragment.app.C0835a(fragmentManager);
        i(c0835a);
        c0835a.f10066v = this.f9832g;
        for (int i9 = 0; i9 < this.f9827b.size(); i9++) {
            java.lang.String str = (java.lang.String) this.f9827b.get(i9);
            if (str != null) {
                ((androidx.fragment.app.z.a) c0835a.f10192c.get(i9)).f10210b = fragmentManager.d0(str);
            }
        }
        c0835a.q(1);
        return c0835a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeIntArray(this.f9826a);
        parcel.writeStringList(this.f9827b);
        parcel.writeIntArray(this.f9828c);
        parcel.writeIntArray(this.f9829d);
        parcel.writeInt(this.f9830e);
        parcel.writeString(this.f9831f);
        parcel.writeInt(this.f9832g);
        parcel.writeInt(this.f9833h);
        android.text.TextUtils.writeToParcel(this.f9834i, parcel, 0);
        parcel.writeInt(this.f9835j);
        android.text.TextUtils.writeToParcel(this.f9836k, parcel, 0);
        parcel.writeStringList(this.f9837l);
        parcel.writeStringList(this.f9838v);
        parcel.writeInt(this.f9839w ? 1 : 0);
    }

    BackStackRecordState(android.os.Parcel parcel) {
        this.f9826a = parcel.createIntArray();
        this.f9827b = parcel.createStringArrayList();
        this.f9828c = parcel.createIntArray();
        this.f9829d = parcel.createIntArray();
        this.f9830e = parcel.readInt();
        this.f9831f = parcel.readString();
        this.f9832g = parcel.readInt();
        this.f9833h = parcel.readInt();
        android.os.Parcelable.Creator creator = android.text.TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f9834i = (java.lang.CharSequence) creator.createFromParcel(parcel);
        this.f9835j = parcel.readInt();
        this.f9836k = (java.lang.CharSequence) creator.createFromParcel(parcel);
        this.f9837l = parcel.createStringArrayList();
        this.f9838v = parcel.createStringArrayList();
        this.f9839w = parcel.readInt() != 0;
    }
}
