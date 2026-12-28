package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f6252a = aVar.p(iconCompat.f6252a, 1);
        iconCompat.f6254c = aVar.j(iconCompat.f6254c, 2);
        iconCompat.f6255d = aVar.r(iconCompat.f6255d, 3);
        iconCompat.f6256e = aVar.p(iconCompat.f6256e, 4);
        iconCompat.f6257f = aVar.p(iconCompat.f6257f, 5);
        iconCompat.f6258g = (ColorStateList) aVar.r(iconCompat.f6258g, 6);
        iconCompat.f6260i = aVar.t(iconCompat.f6260i, 7);
        iconCompat.f6261j = aVar.t(iconCompat.f6261j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.k(aVar.f());
        int i5 = iconCompat.f6252a;
        if (-1 != i5) {
            aVar.F(i5, 1);
        }
        byte[] bArr = iconCompat.f6254c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f6255d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i6 = iconCompat.f6256e;
        if (i6 != 0) {
            aVar.F(i6, 4);
        }
        int i7 = iconCompat.f6257f;
        if (i7 != 0) {
            aVar.F(i7, 5);
        }
        ColorStateList colorStateList = iconCompat.f6258g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f6260i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f6261j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
