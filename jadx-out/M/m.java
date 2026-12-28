package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public class m extends M.n {
    private android.graphics.fonts.Font i(android.graphics.fonts.FontFamily fontFamily, int i9) {
        android.graphics.fonts.FontStyle fontStyle = new android.graphics.fonts.FontStyle((i9 & 1) != 0 ? 700 : com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME, (i9 & 2) != 0 ? 1 : 0);
        android.graphics.fonts.Font font = fontFamily.getFont(0);
        int k9 = k(fontStyle, font.getStyle());
        for (int i10 = 1; i10 < fontFamily.getSize(); i10++) {
            android.graphics.fonts.Font font2 = fontFamily.getFont(i10);
            int k10 = k(fontStyle, font2.getStyle());
            if (k10 < k9) {
                font = font2;
                k9 = k10;
            }
        }
        return font;
    }

    private static android.graphics.fonts.FontFamily j(android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr, android.content.ContentResolver contentResolver) {
        int i9;
        android.os.ParcelFileDescriptor openFileDescriptor;
        int length = bVarArr.length;
        android.graphics.fonts.FontFamily.Builder builder = null;
        while (i9 < length) {
            S.l.b bVar = bVarArr[i9];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(bVar.d(), "r", cancellationSignal);
            } catch (java.io.IOException e9) {
                android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            }
            if (openFileDescriptor == null) {
                i9 = openFileDescriptor == null ? i9 + 1 : 0;
            } else {
                try {
                    android.graphics.fonts.Font build = new android.graphics.fonts.Font.Builder(openFileDescriptor).setWeight(bVar.e()).setSlant(bVar.f() ? 1 : 0).setTtcIndex(bVar.c()).build();
                    if (builder == null) {
                        builder = new android.graphics.fonts.FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        openFileDescriptor.close();
                    } catch (java.lang.Throwable th2) {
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

    private static int k(android.graphics.fonts.FontStyle fontStyle, android.graphics.fonts.FontStyle fontStyle2) {
        return (java.lang.Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // M.n
    public android.graphics.Typeface a(android.content.Context context, L.e.c cVar, android.content.res.Resources resources, int i9) {
        try {
            android.graphics.fonts.FontFamily.Builder builder = null;
            for (L.e.d dVar : cVar.a()) {
                try {
                    android.graphics.fonts.Font build = new android.graphics.fonts.Font.Builder(resources, dVar.b()).setWeight(dVar.e()).setSlant(dVar.f() ? 1 : 0).setTtcIndex(dVar.c()).setFontVariationSettings(dVar.d()).build();
                    if (builder == null) {
                        builder = new android.graphics.fonts.FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (java.io.IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            android.graphics.fonts.FontFamily build2 = builder.build();
            return new android.graphics.Typeface.CustomFallbackBuilder(build2).setStyle(i(build2, i9).getStyle()).build();
        } catch (java.lang.Exception e9) {
            android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // M.n
    public android.graphics.Typeface b(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr, int i9) {
        try {
            android.graphics.fonts.FontFamily j9 = j(cancellationSignal, bVarArr, context.getContentResolver());
            if (j9 == null) {
                return null;
            }
            return new android.graphics.Typeface.CustomFallbackBuilder(j9).setStyle(i(j9, i9).getStyle()).build();
        } catch (java.lang.Exception e9) {
            android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // M.n
    public android.graphics.Typeface c(android.content.Context context, android.os.CancellationSignal cancellationSignal, java.util.List list, int i9) {
        android.content.ContentResolver contentResolver = context.getContentResolver();
        try {
            android.graphics.fonts.FontFamily j9 = j(cancellationSignal, (S.l.b[]) list.get(0), contentResolver);
            if (j9 == null) {
                return null;
            }
            android.graphics.Typeface.CustomFallbackBuilder customFallbackBuilder = new android.graphics.Typeface.CustomFallbackBuilder(j9);
            for (int i10 = 1; i10 < list.size(); i10++) {
                android.graphics.fonts.FontFamily j10 = j(cancellationSignal, (S.l.b[]) list.get(i10), contentResolver);
                if (j10 != null) {
                    customFallbackBuilder.addCustomFallback(j10);
                }
            }
            return customFallbackBuilder.setStyle(i(j9, i9).getStyle()).build();
        } catch (java.lang.Exception e9) {
            android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // M.n
    public android.graphics.Typeface e(android.content.Context context, android.content.res.Resources resources, int i9, java.lang.String str, int i10) {
        try {
            android.graphics.fonts.Font build = new android.graphics.fonts.Font.Builder(resources, i9).build();
            return new android.graphics.Typeface.CustomFallbackBuilder(new android.graphics.fonts.FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (java.lang.Exception e9) {
            android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // M.n
    protected S.l.b h(S.l.b[] bVarArr, int i9) {
        throw new java.lang.RuntimeException("Do not use this function in API 29 or later.");
    }
}
