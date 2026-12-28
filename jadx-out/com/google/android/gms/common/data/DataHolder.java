package com.google.android.gms.common.data;

@com.google.android.gms.common.annotation.KeepName
/* loaded from: /home/user/ff_apk/classes.dex */
public final class DataHolder extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements java.io.Closeable, java.lang.AutoCloseable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.data.DataHolder> CREATOR = new com.google.android.gms.common.data.c();

    /* renamed from: k, reason: collision with root package name */
    private static final com.google.android.gms.common.data.DataHolder.a f15848k = new com.google.android.gms.common.data.b(new java.lang.String[0], null);

    /* renamed from: a, reason: collision with root package name */
    final int f15849a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String[] f15850b;

    /* renamed from: c, reason: collision with root package name */
    android.os.Bundle f15851c;

    /* renamed from: d, reason: collision with root package name */
    private final android.database.CursorWindow[] f15852d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15853e;

    /* renamed from: f, reason: collision with root package name */
    private final android.os.Bundle f15854f;

    /* renamed from: g, reason: collision with root package name */
    int[] f15855g;

    /* renamed from: h, reason: collision with root package name */
    int f15856h;

    /* renamed from: i, reason: collision with root package name */
    boolean f15857i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f15858j = true;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String[] f15859a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.ArrayList f15860b = new java.util.ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final java.util.HashMap f15861c = new java.util.HashMap();
    }

    DataHolder(int i9, java.lang.String[] strArr, android.database.CursorWindow[] cursorWindowArr, int i10, android.os.Bundle bundle) {
        this.f15849a = i9;
        this.f15850b = strArr;
        this.f15852d = cursorWindowArr;
        this.f15853e = i10;
        this.f15854f = bundle;
    }

    private final void T2(java.lang.String str, int i9) {
        android.os.Bundle bundle = this.f15851c;
        if (bundle == null || !bundle.containsKey(str)) {
            throw new java.lang.IllegalArgumentException("No such column: ".concat(java.lang.String.valueOf(str)));
        }
        if (isClosed()) {
            throw new java.lang.IllegalArgumentException("Buffer is closed.");
        }
        if (i9 < 0 || i9 >= this.f15856h) {
            throw new android.database.CursorIndexOutOfBoundsException(i9, this.f15856h);
        }
    }

    public boolean I2(java.lang.String str, int i9, int i10) {
        T2(str, i9);
        return this.f15852d[i10].getLong(i9, this.f15851c.getInt(str)) == 1;
    }

    public int J2(java.lang.String str, int i9, int i10) {
        T2(str, i9);
        return this.f15852d[i10].getInt(i9, this.f15851c.getInt(str));
    }

    public long K2(java.lang.String str, int i9, int i10) {
        T2(str, i9);
        return this.f15852d[i10].getLong(i9, this.f15851c.getInt(str));
    }

    public android.os.Bundle L2() {
        return this.f15854f;
    }

    public int M2() {
        return this.f15853e;
    }

    public java.lang.String N2(java.lang.String str, int i9, int i10) {
        T2(str, i9);
        return this.f15852d[i10].getString(i9, this.f15851c.getInt(str));
    }

    public int O2(int i9) {
        int length;
        int i10 = 0;
        z3.AbstractC3519k.p(i9 >= 0 && i9 < this.f15856h);
        while (true) {
            int[] iArr = this.f15855g;
            length = iArr.length;
            if (i10 >= length) {
                break;
            }
            if (i9 < iArr[i10]) {
                i10--;
                break;
            }
            i10++;
        }
        return i10 == length ? i10 - 1 : i10;
    }

    public boolean P2(java.lang.String str) {
        return this.f15851c.containsKey(str);
    }

    public boolean Q2(java.lang.String str, int i9, int i10) {
        T2(str, i9);
        return this.f15852d[i10].isNull(i9, this.f15851c.getInt(str));
    }

    public final float R2(java.lang.String str, int i9, int i10) {
        T2(str, i9);
        return this.f15852d[i10].getFloat(i9, this.f15851c.getInt(str));
    }

    public final void S2() {
        this.f15851c = new android.os.Bundle();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            java.lang.String[] strArr = this.f15850b;
            if (i10 >= strArr.length) {
                break;
            }
            this.f15851c.putInt(strArr[i10], i10);
            i10++;
        }
        this.f15855g = new int[this.f15852d.length];
        int i11 = 0;
        while (true) {
            android.database.CursorWindow[] cursorWindowArr = this.f15852d;
            if (i9 >= cursorWindowArr.length) {
                this.f15856h = i11;
                return;
            }
            this.f15855g[i9] = i11;
            i11 += this.f15852d[i9].getNumRows() - (i11 - cursorWindowArr[i9].getStartPosition());
            i9++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.f15857i) {
                    this.f15857i = true;
                    int i9 = 0;
                    while (true) {
                        android.database.CursorWindow[] cursorWindowArr = this.f15852d;
                        if (i9 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i9].close();
                        i9++;
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    protected final void finalize() {
        try {
            if (this.f15858j && this.f15852d.length > 0 && !isClosed()) {
                close();
                android.util.Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public int getCount() {
        return this.f15856h;
    }

    public boolean isClosed() {
        boolean z9;
        synchronized (this) {
            z9 = this.f15857i;
        }
        return z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String[] strArr = this.f15850b;
        int a9 = A3.b.a(parcel);
        A3.b.x(parcel, 1, strArr, false);
        A3.b.z(parcel, 2, this.f15852d, i9, false);
        A3.b.n(parcel, 3, M2());
        A3.b.f(parcel, 4, L2(), false);
        A3.b.n(parcel, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, this.f15849a);
        A3.b.b(parcel, a9);
        if ((i9 & 1) != 0) {
            close();
        }
    }
}
