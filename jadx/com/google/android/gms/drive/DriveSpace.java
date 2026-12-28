package com.google.android.gms.drive;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.f;
import java.util.Set;
import java.util.regex.Pattern;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DriveSpace extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<DriveSpace> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final DriveSpace f13091b;

    /* renamed from: c, reason: collision with root package name */
    public static final DriveSpace f13092c;

    /* renamed from: d, reason: collision with root package name */
    public static final DriveSpace f13093d;

    /* renamed from: e, reason: collision with root package name */
    private static final Set f13094e;

    /* renamed from: f, reason: collision with root package name */
    private static final String f13095f;

    /* renamed from: g, reason: collision with root package name */
    private static final Pattern f13096g;

    /* renamed from: a, reason: collision with root package name */
    private final String f13097a;

    static {
        DriveSpace driveSpace = new DriveSpace("DRIVE");
        f13091b = driveSpace;
        DriveSpace driveSpace2 = new DriveSpace("APP_DATA_FOLDER");
        f13092c = driveSpace2;
        DriveSpace driveSpace3 = new DriveSpace("PHOTOS");
        f13093d = driveSpace3;
        Set c5 = f.c(driveSpace, driveSpace2, driveSpace3);
        f13094e = c5;
        f13095f = TextUtils.join(",", c5.toArray());
        f13096g = Pattern.compile("[A-Z0-9_]*");
    }

    DriveSpace(String str) {
        this.f13097a = (String) AbstractC2546k.l(str);
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != DriveSpace.class) {
            return false;
        }
        return this.f13097a.equals(((DriveSpace) obj).f13097a);
    }

    public int hashCode() {
        return this.f13097a.hashCode() ^ 1247068382;
    }

    public String toString() {
        return this.f13097a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, this.f13097a, false);
        b.b(parcel, a5);
    }
}
