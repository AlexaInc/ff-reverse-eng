package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.a;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final boolean f4039a = false;

    /* renamed from: b, reason: collision with root package name */
    final Handler f4040b = null;

    /* renamed from: c, reason: collision with root package name */
    android.support.v4.os.a f4041c;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResultReceiver[] newArray(int i5) {
            return new ResultReceiver[i5];
        }
    }

    class b extends a.AbstractBinderC0077a {
        b() {
        }

        @Override // android.support.v4.os.a
        public void J1(int i5, Bundle bundle) {
            ResultReceiver resultReceiver = ResultReceiver.this;
            Handler handler = resultReceiver.f4040b;
            if (handler != null) {
                handler.post(resultReceiver.new c(i5, bundle));
            } else {
                resultReceiver.i(i5, bundle);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f4043a;

        /* renamed from: b, reason: collision with root package name */
        final Bundle f4044b;

        c(int i5, Bundle bundle) {
            this.f4043a = i5;
            this.f4044b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            ResultReceiver.this.i(this.f4043a, this.f4044b);
        }
    }

    ResultReceiver(Parcel parcel) {
        this.f4041c = a.AbstractBinderC0077a.f(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void i(int i5, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        synchronized (this) {
            try {
                if (this.f4041c == null) {
                    this.f4041c = new b();
                }
                parcel.writeStrongBinder(this.f4041c.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
