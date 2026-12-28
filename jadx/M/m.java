package M;

import L.e;
import S.l;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.appff.haptic.base.Utils;
import java.io.IOException;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class m extends n {
    private Font i(FontFamily fontFamily, int i5) {
        FontStyle fontStyle = new FontStyle((i5 & 1) != 0 ? 700 : Utils.HE_DEFAULT_RELATIVE_TIME, (i5 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int k5 = k(fontStyle, font.getStyle());
        for (int i6 = 1; i6 < fontFamily.getSize(); i6++) {
            Font font2 = fontFamily.getFont(i6);
            int k6 = k(fontStyle, font2.getStyle());
            if (k6 < k5) {
                font = font2;
                k5 = k6;
            }
        }
        return font;
    }

    private static FontFamily j(CancellationSignal cancellationSignal, l.b[] bVarArr, ContentResolver contentResolver) {
        int i5;
        ParcelFileDescriptor openFileDescriptor;
        int length = bVarArr.length;
        FontFamily.Builder builder = null;
        while (i5 < length) {
            l.b bVar = bVarArr[i5];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(bVar.d(), "r", cancellationSignal);
            } catch (IOException e5) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            }
            if (openFileDescriptor == null) {
                i5 = openFileDescriptor == null ? i5 + 1 : 0;
            } else {
                try {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(bVar.e()).setSlant(bVar.f() ? 1 : 0).setTtcIndex(bVar.c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (Throwable th) {
                    try {
                        openFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            openFileDescriptor.close();
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    private static int k(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // M.n
    public Typeface a(Context context, e.c cVar, Resources resources, int i5) {
        try {
            FontFamily.Builder builder = null;
            for (e.d dVar : cVar.a()) {
                try {
                    Font build = new Font.Builder(resources, dVar.b()).setWeight(dVar.e()).setSlant(dVar.f() ? 1 : 0).setTtcIndex(dVar.c()).setFontVariationSettings(dVar.d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(i(build2, i5).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // M.n
    public Typeface b(Context context, CancellationSignal cancellationSignal, l.b[] bVarArr, int i5) {
        try {
            FontFamily j5 = j(cancellationSignal, bVarArr, context.getContentResolver());
            if (j5 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(j5).setStyle(i(j5, i5).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // M.n
    public Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i5) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily j5 = j(cancellationSignal, (l.b[]) list.get(0), contentResolver);
            if (j5 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(j5);
            for (int i6 = 1; i6 < list.size(); i6++) {
                FontFamily j6 = j(cancellationSignal, (l.b[]) list.get(i6), contentResolver);
                if (j6 != null) {
                    customFallbackBuilder.addCustomFallback(j6);
                }
            }
            return customFallbackBuilder.setStyle(i(j5, i5).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // M.n
    public Typeface e(Context context, Resources resources, int i5, String str, int i6) {
        try {
            Font build = new Font.Builder(resources, i5).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // M.n
    protected l.b h(l.b[] bVarArr, int i5) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
