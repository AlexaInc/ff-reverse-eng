package androidx.core.graphics.drawable;

/* loaded from: /home/user/ff_apk/classes.dex */
public class IconCompatParcelizer {
    public static androidx.core.graphics.drawable.IconCompat read(androidx.versionedparcelable.a aVar) {
        androidx.core.graphics.drawable.IconCompat iconCompat = new androidx.core.graphics.drawable.IconCompat();
        iconCompat.f9218a = aVar.p(iconCompat.f9218a, 1);
        iconCompat.f9220c = aVar.j(iconCompat.f9220c, 2);
        iconCompat.f9221d = aVar.r(iconCompat.f9221d, 3);
        iconCompat.f9222e = aVar.p(iconCompat.f9222e, 4);
        iconCompat.f9223f = aVar.p(iconCompat.f9223f, 5);
        iconCompat.f9224g = (android.content.res.ColorStateList) aVar.r(iconCompat.f9224g, 6);
        iconCompat.f9226i = aVar.t(iconCompat.f9226i, 7);
        iconCompat.f9227j = aVar.t(iconCompat.f9227j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(androidx.core.graphics.drawable.IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(true, true);
        iconCompat.k(aVar.f());
        int i9 = iconCompat.f9218a;
        if (-1 != i9) {
            aVar.F(i9, 1);
        }
        byte[] bArr = iconCompat.f9220c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        android.os.Parcelable parcelable = iconCompat.f9221d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i10 = iconCompat.f9222e;
        if (i10 != 0) {
            aVar.F(i10, 4);
        }
        int i11 = iconCompat.f9223f;
        if (i11 != 0) {
            aVar.F(i11, 5);
        }
        android.content.res.ColorStateList colorStateList = iconCompat.f9224g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        java.lang.String str = iconCompat.f9226i;
        if (str != null) {
            aVar.J(str, 7);
        }
        java.lang.String str2 = iconCompat.f9227j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
