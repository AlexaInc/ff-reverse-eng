package androidx.core.graphics.drawable;

/* loaded from: /home/user/ff_apk/classes.dex */
public class IconCompat extends androidx.versionedparcelable.CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final android.graphics.PorterDuff.Mode f9217k = android.graphics.PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f9218a;

    /* renamed from: b, reason: collision with root package name */
    java.lang.Object f9219b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f9220c;

    /* renamed from: d, reason: collision with root package name */
    public android.os.Parcelable f9221d;

    /* renamed from: e, reason: collision with root package name */
    public int f9222e;

    /* renamed from: f, reason: collision with root package name */
    public int f9223f;

    /* renamed from: g, reason: collision with root package name */
    public android.content.res.ColorStateList f9224g;

    /* renamed from: h, reason: collision with root package name */
    android.graphics.PorterDuff.Mode f9225h;

    /* renamed from: i, reason: collision with root package name */
    public java.lang.String f9226i;

    /* renamed from: j, reason: collision with root package name */
    public java.lang.String f9227j;

    static class a {
        static int a(java.lang.Object obj) {
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                return androidx.core.graphics.drawable.IconCompat.c.a(obj);
            }
            try {
                return ((java.lang.Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (java.lang.IllegalAccessException e9) {
                android.util.Log.e("IconCompat", "Unable to get icon resource", e9);
                return 0;
            } catch (java.lang.NoSuchMethodException e10) {
                android.util.Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (java.lang.reflect.InvocationTargetException e11) {
                android.util.Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            }
        }

        static java.lang.String b(java.lang.Object obj) {
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                return androidx.core.graphics.drawable.IconCompat.c.b(obj);
            }
            try {
                return (java.lang.String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (java.lang.IllegalAccessException e9) {
                android.util.Log.e("IconCompat", "Unable to get icon package", e9);
                return null;
            } catch (java.lang.NoSuchMethodException e10) {
                android.util.Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (java.lang.reflect.InvocationTargetException e11) {
                android.util.Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            }
        }

        static int c(java.lang.Object obj) {
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                return androidx.core.graphics.drawable.IconCompat.c.c(obj);
            }
            try {
                return ((java.lang.Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (java.lang.IllegalAccessException e9) {
                android.util.Log.e("IconCompat", "Unable to get icon type " + obj, e9);
                return -1;
            } catch (java.lang.NoSuchMethodException e10) {
                android.util.Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (java.lang.reflect.InvocationTargetException e11) {
                android.util.Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            }
        }

        static android.net.Uri d(java.lang.Object obj) {
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                return androidx.core.graphics.drawable.IconCompat.c.d(obj);
            }
            try {
                return (android.net.Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (java.lang.IllegalAccessException e9) {
                android.util.Log.e("IconCompat", "Unable to get icon uri", e9);
                return null;
            } catch (java.lang.NoSuchMethodException e10) {
                android.util.Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (java.lang.reflect.InvocationTargetException e11) {
                android.util.Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            }
        }

        static android.graphics.drawable.Icon e(androidx.core.graphics.drawable.IconCompat iconCompat, android.content.Context context) {
            android.graphics.drawable.Icon createWithBitmap;
            switch (iconCompat.f9218a) {
                case -1:
                    return (android.graphics.drawable.Icon) iconCompat.f9219b;
                case 0:
                default:
                    throw new java.lang.IllegalArgumentException("Unknown type");
                case 1:
                    createWithBitmap = android.graphics.drawable.Icon.createWithBitmap((android.graphics.Bitmap) iconCompat.f9219b);
                    break;
                case 2:
                    createWithBitmap = android.graphics.drawable.Icon.createWithResource(iconCompat.f(), iconCompat.f9222e);
                    break;
                case 3:
                    createWithBitmap = android.graphics.drawable.Icon.createWithData((byte[]) iconCompat.f9219b, iconCompat.f9222e, iconCompat.f9223f);
                    break;
                case 4:
                    createWithBitmap = android.graphics.drawable.Icon.createWithContentUri((java.lang.String) iconCompat.f9219b);
                    break;
                case 5:
                    if (android.os.Build.VERSION.SDK_INT < 26) {
                        createWithBitmap = android.graphics.drawable.Icon.createWithBitmap(androidx.core.graphics.drawable.IconCompat.a((android.graphics.Bitmap) iconCompat.f9219b, false));
                        break;
                    } else {
                        createWithBitmap = androidx.core.graphics.drawable.IconCompat.b.a((android.graphics.Bitmap) iconCompat.f9219b);
                        break;
                    }
                case 6:
                    int i9 = android.os.Build.VERSION.SDK_INT;
                    if (i9 >= 30) {
                        createWithBitmap = androidx.core.graphics.drawable.IconCompat.d.a(iconCompat.h());
                        break;
                    } else {
                        if (context == null) {
                            throw new java.lang.IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                        }
                        java.io.InputStream i10 = iconCompat.i(context);
                        if (i10 == null) {
                            throw new java.lang.IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                        }
                        if (i9 < 26) {
                            createWithBitmap = android.graphics.drawable.Icon.createWithBitmap(androidx.core.graphics.drawable.IconCompat.a(android.graphics.BitmapFactory.decodeStream(i10), false));
                            break;
                        } else {
                            createWithBitmap = androidx.core.graphics.drawable.IconCompat.b.a(android.graphics.BitmapFactory.decodeStream(i10));
                            break;
                        }
                    }
            }
            android.content.res.ColorStateList colorStateList = iconCompat.f9224g;
            if (colorStateList != null) {
                createWithBitmap.setTintList(colorStateList);
            }
            android.graphics.PorterDuff.Mode mode = iconCompat.f9225h;
            if (mode != androidx.core.graphics.drawable.IconCompat.f9217k) {
                createWithBitmap.setTintMode(mode);
            }
            return createWithBitmap;
        }
    }

    static class b {
        static android.graphics.drawable.Icon a(android.graphics.Bitmap bitmap) {
            return android.graphics.drawable.Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    static class c {
        static int a(java.lang.Object obj) {
            return ((android.graphics.drawable.Icon) obj).getResId();
        }

        static java.lang.String b(java.lang.Object obj) {
            return ((android.graphics.drawable.Icon) obj).getResPackage();
        }

        static int c(java.lang.Object obj) {
            return ((android.graphics.drawable.Icon) obj).getType();
        }

        static android.net.Uri d(java.lang.Object obj) {
            return ((android.graphics.drawable.Icon) obj).getUri();
        }
    }

    static class d {
        static android.graphics.drawable.Icon a(android.net.Uri uri) {
            return android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f9218a = -1;
        this.f9220c = null;
        this.f9221d = null;
        this.f9222e = 0;
        this.f9223f = 0;
        this.f9224g = null;
        this.f9225h = f9217k;
        this.f9226i = null;
    }

    static android.graphics.Bitmap a(android.graphics.Bitmap bitmap, boolean z9) {
        int min = (int) (java.lang.Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(min, min, android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Canvas canvas = new android.graphics.Canvas(createBitmap);
        android.graphics.Paint paint = new android.graphics.Paint(3);
        float f9 = min;
        float f10 = 0.5f * f9;
        float f11 = 0.9166667f * f10;
        if (z9) {
            float f12 = 0.010416667f * f9;
            paint.setColor(0);
            paint.setShadowLayer(f12, 0.0f, f9 * 0.020833334f, 1023410176);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.setShadowLayer(f12, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
        android.graphics.BitmapShader bitmapShader = new android.graphics.BitmapShader(bitmap, tileMode, tileMode);
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f10, f10, f11, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static androidx.core.graphics.drawable.IconCompat b(android.graphics.Bitmap bitmap) {
        V.b.c(bitmap);
        androidx.core.graphics.drawable.IconCompat iconCompat = new androidx.core.graphics.drawable.IconCompat(1);
        iconCompat.f9219b = bitmap;
        return iconCompat;
    }

    public static androidx.core.graphics.drawable.IconCompat c(android.content.res.Resources resources, java.lang.String str, int i9) {
        V.b.c(str);
        if (i9 == 0) {
            throw new java.lang.IllegalArgumentException("Drawable resource ID must not be 0");
        }
        androidx.core.graphics.drawable.IconCompat iconCompat = new androidx.core.graphics.drawable.IconCompat(2);
        iconCompat.f9222e = i9;
        if (resources != null) {
            try {
                iconCompat.f9219b = resources.getResourceName(i9);
            } catch (android.content.res.Resources.NotFoundException unused) {
                throw new java.lang.IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f9219b = str;
        }
        iconCompat.f9227j = str;
        return iconCompat;
    }

    private static java.lang.String n(int i9) {
        switch (i9) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public android.graphics.Bitmap d() {
        int i9 = this.f9218a;
        if (i9 == -1 && android.os.Build.VERSION.SDK_INT >= 23) {
            java.lang.Object obj = this.f9219b;
            if (obj instanceof android.graphics.Bitmap) {
                return (android.graphics.Bitmap) obj;
            }
            return null;
        }
        if (i9 == 1) {
            return (android.graphics.Bitmap) this.f9219b;
        }
        if (i9 == 5) {
            return a((android.graphics.Bitmap) this.f9219b, true);
        }
        throw new java.lang.IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i9 = this.f9218a;
        if (i9 == -1 && android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.graphics.drawable.IconCompat.a.a(this.f9219b);
        }
        if (i9 == 2) {
            return this.f9222e;
        }
        throw new java.lang.IllegalStateException("called getResId() on " + this);
    }

    public java.lang.String f() {
        int i9 = this.f9218a;
        if (i9 == -1 && android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.graphics.drawable.IconCompat.a.b(this.f9219b);
        }
        if (i9 == 2) {
            java.lang.String str = this.f9227j;
            return (str == null || android.text.TextUtils.isEmpty(str)) ? ((java.lang.String) this.f9219b).split(":", -1)[0] : this.f9227j;
        }
        throw new java.lang.IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i9 = this.f9218a;
        return (i9 != -1 || android.os.Build.VERSION.SDK_INT < 23) ? i9 : androidx.core.graphics.drawable.IconCompat.a.c(this.f9219b);
    }

    public android.net.Uri h() {
        int i9 = this.f9218a;
        if (i9 == -1 && android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.graphics.drawable.IconCompat.a.d(this.f9219b);
        }
        if (i9 == 4 || i9 == 6) {
            return android.net.Uri.parse((java.lang.String) this.f9219b);
        }
        throw new java.lang.IllegalStateException("called getUri() on " + this);
    }

    public java.io.InputStream i(android.content.Context context) {
        android.net.Uri h9 = h();
        java.lang.String scheme = h9.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(h9);
            } catch (java.lang.Exception e9) {
                android.util.Log.w("IconCompat", "Unable to load image from URI: " + h9, e9);
                return null;
            }
        }
        try {
            return new java.io.FileInputStream(new java.io.File((java.lang.String) this.f9219b));
        } catch (java.io.FileNotFoundException e10) {
            android.util.Log.w("IconCompat", "Unable to load image from path: " + h9, e10);
            return null;
        }
    }

    public void j() {
        this.f9225h = android.graphics.PorterDuff.Mode.valueOf(this.f9226i);
        switch (this.f9218a) {
            case -1:
                android.os.Parcelable parcelable = this.f9221d;
                if (parcelable == null) {
                    throw new java.lang.IllegalArgumentException("Invalid icon");
                }
                this.f9219b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                android.os.Parcelable parcelable2 = this.f9221d;
                if (parcelable2 != null) {
                    this.f9219b = parcelable2;
                    return;
                }
                byte[] bArr = this.f9220c;
                this.f9219b = bArr;
                this.f9218a = 3;
                this.f9222e = 0;
                this.f9223f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                java.lang.String str = new java.lang.String(this.f9220c, java.nio.charset.Charset.forName("UTF-16"));
                this.f9219b = str;
                if (this.f9218a == 2 && this.f9227j == null) {
                    this.f9227j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f9219b = this.f9220c;
                return;
        }
    }

    public void k(boolean z9) {
        this.f9226i = this.f9225h.name();
        switch (this.f9218a) {
            case -1:
                if (z9) {
                    throw new java.lang.IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f9221d = (android.os.Parcelable) this.f9219b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z9) {
                    this.f9221d = (android.os.Parcelable) this.f9219b;
                    return;
                }
                android.graphics.Bitmap bitmap = (android.graphics.Bitmap) this.f9219b;
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f9220c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f9220c = ((java.lang.String) this.f9219b).getBytes(java.nio.charset.Charset.forName("UTF-16"));
                return;
            case 3:
                this.f9220c = (byte[]) this.f9219b;
                return;
            case 4:
            case 6:
                this.f9220c = this.f9219b.toString().getBytes(java.nio.charset.Charset.forName("UTF-16"));
                return;
        }
    }

    public android.graphics.drawable.Icon l() {
        return m(null);
    }

    public android.graphics.drawable.Icon m(android.content.Context context) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.graphics.drawable.IconCompat.a.e(this, context);
        }
        throw new java.lang.UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public java.lang.String toString() {
        if (this.f9218a == -1) {
            return java.lang.String.valueOf(this.f9219b);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Icon(typ=");
        sb.append(n(this.f9218a));
        switch (this.f9218a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((android.graphics.Bitmap) this.f9219b).getWidth());
                sb.append("x");
                sb.append(((android.graphics.Bitmap) this.f9219b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f9227j);
                sb.append(" id=");
                sb.append(java.lang.String.format("0x%08x", java.lang.Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f9222e);
                if (this.f9223f != 0) {
                    sb.append(" off=");
                    sb.append(this.f9223f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f9219b);
                break;
        }
        if (this.f9224g != null) {
            sb.append(" tint=");
            sb.append(this.f9224g);
        }
        if (this.f9225h != f9217k) {
            sb.append(" mode=");
            sb.append(this.f9225h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i9) {
        this.f9220c = null;
        this.f9221d = null;
        this.f9222e = 0;
        this.f9223f = 0;
        this.f9224g = null;
        this.f9225h = f9217k;
        this.f9226i = null;
        this.f9218a = i9;
    }
}
