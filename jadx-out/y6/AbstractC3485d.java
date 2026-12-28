package y6;

/* renamed from: y6.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3485d {
    public static java.util.Date a(android.os.Parcel parcel) {
        long readLong = parcel.readLong();
        if (readLong != -1) {
            return new java.util.Date(readLong);
        }
        return null;
    }

    public static java.lang.Enum b(android.os.Parcel parcel, java.lang.Class cls) {
        java.lang.String readString = parcel.readString();
        if (readString != null) {
            return java.lang.Enum.valueOf(cls, readString);
        }
        return null;
    }

    public static void c(android.os.Parcel parcel, java.util.Date date) {
        parcel.writeLong(date != null ? date.getTime() : -1L);
    }

    public static void d(android.os.Parcel parcel, java.lang.Enum r12) {
        parcel.writeString(r12 != null ? r12.name() : null);
    }
}
