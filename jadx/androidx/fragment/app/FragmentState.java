package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC0515k;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final String f7084a;

    /* renamed from: b, reason: collision with root package name */
    final String f7085b;

    /* renamed from: c, reason: collision with root package name */
    final boolean f7086c;

    /* renamed from: d, reason: collision with root package name */
    final int f7087d;

    /* renamed from: e, reason: collision with root package name */
    final int f7088e;

    /* renamed from: f, reason: collision with root package name */
    final String f7089f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f7090g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f7091h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f7092i;

    /* renamed from: j, reason: collision with root package name */
    final Bundle f7093j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f7094k;

    /* renamed from: l, reason: collision with root package name */
    final int f7095l;

    /* renamed from: v, reason: collision with root package name */
    Bundle f7096v;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i5) {
            return new FragmentState[i5];
        }
    }

    FragmentState(Fragment fragment) {
        this.f7084a = fragment.getClass().getName();
        this.f7085b = fragment.f6941f;
        this.f7086c = fragment.f6968x;
        this.f7087d = fragment.f6932a1;
        this.f7088e = fragment.f6934b1;
        this.f7089f = fragment.f6936c1;
        this.f7090g = fragment.f6942f1;
        this.f7091h = fragment.f6964v;
        this.f7092i = fragment.f6940e1;
        this.f7093j = fragment.f6943g;
        this.f7094k = fragment.f6938d1;
        this.f7095l = fragment.f6965v1.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    Fragment i(l lVar, ClassLoader classLoader) {
        Fragment a5 = lVar.a(classLoader, this.f7084a);
        Bundle bundle = this.f7093j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a5.z1(this.f7093j);
        a5.f6941f = this.f7085b;
        a5.f6968x = this.f7086c;
        a5.f6925X = true;
        a5.f6932a1 = this.f7087d;
        a5.f6934b1 = this.f7088e;
        a5.f6936c1 = this.f7089f;
        a5.f6942f1 = this.f7090g;
        a5.f6964v = this.f7091h;
        a5.f6940e1 = this.f7092i;
        a5.f6938d1 = this.f7094k;
        a5.f6965v1 = AbstractC0515k.b.values()[this.f7095l];
        Bundle bundle2 = this.f7096v;
        if (bundle2 != null) {
            a5.f6933b = bundle2;
            return a5;
        }
        a5.f6933b = new Bundle();
        return a5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f7084a);
        sb.append(" (");
        sb.append(this.f7085b);
        sb.append(")}:");
        if (this.f7086c) {
            sb.append(" fromLayout");
        }
        if (this.f7088e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f7088e));
        }
        String str = this.f7089f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f7089f);
        }
        if (this.f7090g) {
            sb.append(" retainInstance");
        }
        if (this.f7091h) {
            sb.append(" removing");
        }
        if (this.f7092i) {
            sb.append(" detached");
        }
        if (this.f7094k) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f7084a);
        parcel.writeString(this.f7085b);
        parcel.writeInt(this.f7086c ? 1 : 0);
        parcel.writeInt(this.f7087d);
        parcel.writeInt(this.f7088e);
        parcel.writeString(this.f7089f);
        parcel.writeInt(this.f7090g ? 1 : 0);
        parcel.writeInt(this.f7091h ? 1 : 0);
        parcel.writeInt(this.f7092i ? 1 : 0);
        parcel.writeBundle(this.f7093j);
        parcel.writeInt(this.f7094k ? 1 : 0);
        parcel.writeBundle(this.f7096v);
        parcel.writeInt(this.f7095l);
    }

    FragmentState(Parcel parcel) {
        this.f7084a = parcel.readString();
        this.f7085b = parcel.readString();
        this.f7086c = parcel.readInt() != 0;
        this.f7087d = parcel.readInt();
        this.f7088e = parcel.readInt();
        this.f7089f = parcel.readString();
        this.f7090g = parcel.readInt() != 0;
        this.f7091h = parcel.readInt() != 0;
        this.f7092i = parcel.readInt() != 0;
        this.f7093j = parcel.readBundle();
        this.f7094k = parcel.readInt() != 0;
        this.f7096v = parcel.readBundle();
        this.f7095l = parcel.readInt();
    }
}
