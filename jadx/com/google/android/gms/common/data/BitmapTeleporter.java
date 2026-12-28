package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f12759a;

    /* renamed from: b, reason: collision with root package name */
    ParcelFileDescriptor f12760b;

    /* renamed from: c, reason: collision with root package name */
    final int f12761c;

    /* renamed from: d, reason: collision with root package name */
    private Bitmap f12762d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f12763e = false;

    /* renamed from: f, reason: collision with root package name */
    private File f12764f;

    BitmapTeleporter(int i5, ParcelFileDescriptor parcelFileDescriptor, int i6) {
        this.f12759a = i5;
        this.f12760b = parcelFileDescriptor;
        this.f12761c = i6;
    }

    private static final void I2(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e5) {
            Log.w("BitmapTeleporter", "Could not close stream", e5);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        if (this.f12760b == null) {
            Bitmap bitmap = (Bitmap) AbstractC2546k.l(this.f12762d);
            ByteBuffer allocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(allocate);
            byte[] array = allocate.array();
            File file = this.f12764f;
            if (file == null) {
                throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
            }
            try {
                File createTempFile = File.createTempFile("teleporter", ".tmp", file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                    this.f12760b = ParcelFileDescriptor.open(createTempFile, 268435456);
                    createTempFile.delete();
                    DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        try {
                            dataOutputStream.writeInt(array.length);
                            dataOutputStream.writeInt(bitmap.getWidth());
                            dataOutputStream.writeInt(bitmap.getHeight());
                            dataOutputStream.writeUTF(bitmap.getConfig().toString());
                            dataOutputStream.write(array);
                        } catch (IOException e5) {
                            throw new IllegalStateException("Could not write into unlinked file", e5);
                        }
                    } finally {
                        I2(dataOutputStream);
                    }
                } catch (FileNotFoundException unused) {
                    throw new IllegalStateException("Temporary file is somehow already deleted");
                }
            } catch (IOException e6) {
                throw new IllegalStateException("Could not create temporary file", e6);
            }
        }
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12759a);
        A3.b.u(parcel, 2, this.f12760b, i5 | 1, false);
        A3.b.n(parcel, 3, this.f12761c);
        A3.b.b(parcel, a5);
        this.f12760b = null;
    }
}
