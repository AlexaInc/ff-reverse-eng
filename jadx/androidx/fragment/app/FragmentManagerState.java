package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    ArrayList f7076a;

    /* renamed from: b, reason: collision with root package name */
    ArrayList f7077b;

    /* renamed from: c, reason: collision with root package name */
    BackStackRecordState[] f7078c;

    /* renamed from: d, reason: collision with root package name */
    int f7079d;

    /* renamed from: e, reason: collision with root package name */
    String f7080e;

    /* renamed from: f, reason: collision with root package name */
    ArrayList f7081f;

    /* renamed from: g, reason: collision with root package name */
    ArrayList f7082g;

    /* renamed from: h, reason: collision with root package name */
    ArrayList f7083h;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i5) {
            return new FragmentManagerState[i5];
        }
    }

    public FragmentManagerState() {
        this.f7080e = null;
        this.f7081f = new ArrayList();
        this.f7082g = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeStringList(this.f7076a);
        parcel.writeStringList(this.f7077b);
        parcel.writeTypedArray(this.f7078c, i5);
        parcel.writeInt(this.f7079d);
        parcel.writeString(this.f7080e);
        parcel.writeStringList(this.f7081f);
        parcel.writeTypedList(this.f7082g);
        parcel.writeTypedList(this.f7083h);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f7080e = null;
        this.f7081f = new ArrayList();
        this.f7082g = new ArrayList();
        this.f7076a = parcel.createStringArrayList();
        this.f7077b = parcel.createStringArrayList();
        this.f7078c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f7079d = parcel.readInt();
        this.f7080e = parcel.readString();
        this.f7081f = parcel.createStringArrayList();
        this.f7082g = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f7083h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
