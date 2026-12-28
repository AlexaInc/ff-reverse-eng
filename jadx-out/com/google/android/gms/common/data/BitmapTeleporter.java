package com.google.android.gms.common.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BitmapTeleporter extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.data.BitmapTeleporter> CREATOR = new com.google.android.gms.common.data.a();

    /* renamed from: a, reason: collision with root package name */
    final int f15842a;

    /* renamed from: b, reason: collision with root package name */
    android.os.ParcelFileDescriptor f15843b;

    /* renamed from: c, reason: collision with root package name */
    final int f15844c;

    /* renamed from: d, reason: collision with root package name */
    private android.graphics.Bitmap f15845d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f15846e = false;

    /* renamed from: f, reason: collision with root package name */
    private java.io.File f15847f;

    BitmapTeleporter(int i9, android.os.ParcelFileDescriptor parcelFileDescriptor, int i10) {
        this.f15842a = i9;
        this.f15843b = parcelFileDescriptor;
        this.f15844c = i10;
    }

    private static final void I2(java.io.Closeable closeable) {
        try {
            closeable.close();
        } catch (java.io.IOException e9) {
            android.util.Log.w("BitmapTeleporter", "Could not close stream", e9);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        if (this.f15843b == null) {
            android.graphics.Bitmap bitmap = (android.graphics.Bitmap) z3.AbstractC3519k.l(this.f15845d);
            java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(allocate);
            byte[] array = allocate.array();
            java.io.File file = this.f15847f;
            if (file == null) {
                throw new java.lang.IllegalStateException("setTempDir() must be called before writing this object to a parcel");
            }
            try {
                java.io.File createTempFile = java.io.File.createTempFile("teleporter", ".tmp", file);
                try {
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(createTempFile);
                    this.f15843b = android.os.ParcelFileDescriptor.open(createTempFile, 268435456);
                    createTempFile.delete();
                    java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(new java.io.BufferedOutputStream(fileOutputStream));
                    try {
                        try {
                            dataOutputStream.writeInt(array.length);
                            dataOutputStream.writeInt(bitmap.getWidth());
                            dataOutputStream.writeInt(bitmap.getHeight());
                            dataOutputStream.writeUTF(bitmap.getConfig().toString());
                            dataOutputStream.write(array);
                        } catch (java.io.IOException e9) {
                            throw new java.lang.IllegalStateException("Could not write into unlinked file", e9);
                        }
                    } finally {
                        I2(dataOutputStream);
                    }
                } catch (java.io.FileNotFoundException unused) {
                    throw new java.lang.IllegalStateException("Temporary file is somehow already deleted");
                }
            } catch (java.io.IOException e10) {
                throw new java.lang.IllegalStateException("Could not create temporary file", e10);
            }
        }
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15842a);
        A3.b.u(parcel, 2, this.f15843b, i9 | 1, false);
        A3.b.n(parcel, 3, this.f15844c);
        A3.b.b(parcel, a9);
        this.f15843b = null;
    }
}
