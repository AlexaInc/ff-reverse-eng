package S;

import S.l;
import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import com.appff.haptic.base.Utils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final y.h f2306a = new y.h(2);

    /* renamed from: b, reason: collision with root package name */
    private static final Comparator f2307b = new Comparator() { // from class: S.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return f.a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements a {

        /* renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f2308a;

        b(Context context, Uri uri) {
            this.f2308a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // S.f.a
        public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f2308a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e5) {
                Log.w("FontsProvider", "Unable to query the content provider", e5);
                return null;
            }
        }

        @Override // S.f.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f2308a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements a {

        /* renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f2309a;

        c(Context context, Uri uri) {
            this.f2309a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // S.f.a
        public Cursor a(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f2309a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e5) {
                Log.w("FontsProvider", "Unable to query the content provider", e5);
                return null;
            }
        }

        @Override // S.f.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f2309a;
            if (contentProviderClient != null) {
                g.a(contentProviderClient);
            }
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        String f2310a;

        /* renamed from: b, reason: collision with root package name */
        String f2311b;

        /* renamed from: c, reason: collision with root package name */
        List f2312c;

        d(String str, String str2, List list) {
            this.f2310a = str;
            this.f2311b = str2;
            this.f2312c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f2310a, dVar.f2310a) && Objects.equals(this.f2311b, dVar.f2311b) && Objects.equals(this.f2312c, dVar.f2312c);
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.f2310a, this.f2311b, this.f2312c});
        }
    }

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i5 = 0; i5 < bArr.length; i5++) {
            byte b5 = bArr[i5];
            byte b6 = bArr2[i5];
            if (b5 != b6) {
                return b5 - b6;
            }
        }
        return 0;
    }

    private static List b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!Arrays.equals((byte[]) list.get(i5), (byte[]) list2.get(i5))) {
                return false;
            }
        }
        return true;
    }

    private static List d(j jVar, Resources resources) {
        return jVar.b() != null ? jVar.b() : L.e.c(resources, jVar.c());
    }

    static l.a e(Context context, List list, CancellationSignal cancellationSignal) {
        K0.a.c("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < list.size(); i5++) {
                j jVar = (j) list.get(i5);
                ProviderInfo f5 = f(context.getPackageManager(), jVar, context.getResources());
                if (f5 == null) {
                    return l.a.b(1, null);
                }
                arrayList.add(g(context, jVar, f5.authority, cancellationSignal));
            }
            return l.a.a(0, arrayList);
        } finally {
            K0.a.f();
        }
    }

    static ProviderInfo f(PackageManager packageManager, j jVar, Resources resources) {
        K0.a.c("FontProvider.getProvider");
        try {
            List d5 = d(jVar, resources);
            d dVar = new d(jVar.e(), jVar.f(), d5);
            ProviderInfo providerInfo = (ProviderInfo) f2306a.c(dVar);
            if (providerInfo != null) {
                return providerInfo;
            }
            String e5 = jVar.e();
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(e5, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + e5);
            }
            if (!resolveContentProvider.packageName.equals(jVar.f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + e5 + ", but package was not " + jVar.f());
            }
            List b5 = b(packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures);
            Collections.sort(b5, f2307b);
            for (int i5 = 0; i5 < d5.size(); i5++) {
                ArrayList arrayList = new ArrayList((Collection) d5.get(i5));
                Collections.sort(arrayList, f2307b);
                if (c(b5, arrayList)) {
                    f2306a.d(dVar, resolveContentProvider);
                    return resolveContentProvider;
                }
            }
            K0.a.f();
            return null;
        } finally {
            K0.a.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2, types: [S.f$a] */
    static l.b[] g(Context context, j jVar, String str, CancellationSignal cancellationSignal) {
        ?? r16;
        a aVar;
        a aVar2;
        Uri withAppendedId;
        boolean z5;
        K0.a.c("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            a a5 = e.a(context, build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                K0.a.c("ContentQueryWrapper.query");
                try {
                    try {
                        cursor = a5.a(build, strArr, "query = ?", new String[]{jVar.g()}, null, cancellationSignal);
                        if (cursor == null || cursor.getCount() <= 0) {
                            aVar = a5;
                        } else {
                            int columnIndex = cursor.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursor.getColumnIndex("_id");
                            int columnIndex3 = cursor.getColumnIndex("file_id");
                            int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursor.getColumnIndex("font_weight");
                            int columnIndex6 = cursor.getColumnIndex("font_italic");
                            while (cursor.moveToNext()) {
                                int i5 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                                int i6 = columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0;
                                if (columnIndex3 == -1) {
                                    aVar2 = a5;
                                    withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                                } else {
                                    aVar2 = a5;
                                    withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                                }
                                int i7 = columnIndex5 != -1 ? cursor.getInt(columnIndex5) : Utils.HE_DEFAULT_RELATIVE_TIME;
                                if (columnIndex6 != -1) {
                                    z5 = true;
                                    if (cursor.getInt(columnIndex6) == 1) {
                                        arrayList2.add(l.b.a(withAppendedId, i6, i7, z5, i5));
                                        a5 = aVar2;
                                    }
                                }
                                z5 = false;
                                arrayList2.add(l.b.a(withAppendedId, i6, i7, z5, i5));
                                a5 = aVar2;
                            }
                            aVar = a5;
                            arrayList = arrayList2;
                        }
                        if (cursor != null) {
                            cursor.close();
                        }
                        aVar.close();
                        return (l.b[]) arrayList.toArray(new l.b[0]);
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    r16 = context;
                    if (cursor != null) {
                        cursor.close();
                    }
                    r16.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r16 = a5;
            }
        } finally {
            K0.a.f();
        }
    }
}
