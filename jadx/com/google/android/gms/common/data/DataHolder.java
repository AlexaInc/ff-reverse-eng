package com.google.android.gms.common.data;

import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import z3.AbstractC2546k;

@KeepName
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable, AutoCloseable {

    @NonNull
    public static final Parcelable.Creator<DataHolder> CREATOR = new c();

    /* renamed from: k, reason: collision with root package name */
    private static final a f12765k = new b(new String[0], null);

    /* renamed from: a, reason: collision with root package name */
    final int f12766a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f12767b;

    /* renamed from: c, reason: collision with root package name */
    Bundle f12768c;

    /* renamed from: d, reason: collision with root package name */
    private final CursorWindow[] f12769d;

    /* renamed from: e, reason: collision with root package name */
    private final int f12770e;

    /* renamed from: f, reason: collision with root package name */
    private final Bundle f12771f;

    /* renamed from: g, reason: collision with root package name */
    int[] f12772g;

    /* renamed from: h, reason: collision with root package name */
    int f12773h;

    /* renamed from: i, reason: collision with root package name */
    boolean f12774i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f12775j = true;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final String[] f12776a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList f12777b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final HashMap f12778c = new HashMap();
    }

    DataHolder(int i5, String[] strArr, CursorWindow[] cursorWindowArr, int i6, Bundle bundle) {
        this.f12766a = i5;
        this.f12767b = strArr;
        this.f12769d = cursorWindowArr;
        this.f12770e = i6;
        this.f12771f = bundle;
    }

    private final void T2(String str, int i5) {
        Bundle bundle = this.f12768c;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new IllegalArgumentException("No such column: ".concat(String.valueOf(str)));
        }
        if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        }
        if (i5 < 0 || i5 >= this.f12773h) {
            throw new CursorIndexOutOfBoundsException(i5, this.f12773h);
        }
    }

    public boolean I2(String str, int i5, int i6) {
        T2(str, i5);
        return this.f12769d[i6].getLong(i5, this.f12768c.getInt(str)) == 1;
    }

    public int J2(String str, int i5, int i6) {
        T2(str, i5);
        return this.f12769d[i6].getInt(i5, this.f12768c.getInt(str));
    }

    public long K2(String str, int i5, int i6) {
        T2(str, i5);
        return this.f12769d[i6].getLong(i5, this.f12768c.getInt(str));
    }

    public Bundle L2() {
        return this.f12771f;
    }

    public int M2() {
        return this.f12770e;
    }

    public String N2(String str, int i5, int i6) {
        T2(str, i5);
        return this.f12769d[i6].getString(i5, this.f12768c.getInt(str));
    }

    public int O2(int i5) {
        int length;
        int i6 = 0;
        AbstractC2546k.p(i5 >= 0 && i5 < this.f12773h);
        while (true) {
            int[] iArr = this.f12772g;
            length = iArr.length;
            if (i6 >= length) {
                break;
            }
            if (i5 < iArr[i6]) {
                i6--;
                break;
            }
            i6++;
        }
        return i6 == length ? i6 - 1 : i6;
    }

    public boolean P2(String str) {
        return this.f12768c.containsKey(str);
    }

    public boolean Q2(String str, int i5, int i6) {
        T2(str, i5);
        return this.f12769d[i6].isNull(i5, this.f12768c.getInt(str));
    }

    public final float R2(String str, int i5, int i6) {
        T2(str, i5);
        return this.f12769d[i6].getFloat(i5, this.f12768c.getInt(str));
    }

    public final void S2() {
        this.f12768c = new Bundle();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            String[] strArr = this.f12767b;
            if (i6 >= strArr.length) {
                break;
            }
            this.f12768c.putInt(strArr[i6], i6);
            i6++;
        }
        this.f12772g = new int[this.f12769d.length];
        int i7 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f12769d;
            if (i5 >= cursorWindowArr.length) {
                this.f12773h = i7;
                return;
            }
            this.f12772g[i5] = i7;
            i7 += this.f12769d[i5].getNumRows() - (i7 - cursorWindowArr[i5].getStartPosition());
            i5++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.f12774i) {
                    this.f12774i = true;
                    int i5 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f12769d;
                        if (i5 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i5].close();
                        i5++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void finalize() {
        try {
            if (this.f12775j && this.f12769d.length > 0 && !isClosed()) {
                close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.f12773h;
    }

    public boolean isClosed() {
        boolean z5;
        synchronized (this) {
            z5 = this.f12774i;
        }
        return z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String[] strArr = this.f12767b;
        int a5 = A3.b.a(parcel);
        A3.b.x(parcel, 1, strArr, false);
        A3.b.z(parcel, 2, this.f12769d, i5, false);
        A3.b.n(parcel, 3, M2());
        A3.b.f(parcel, 4, L2(), false);
        A3.b.n(parcel, FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f12766a);
        A3.b.b(parcel, a5);
        if ((i5 & 1) != 0) {
            close();
        }
    }
}
