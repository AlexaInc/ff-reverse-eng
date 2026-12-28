package k0;

import S.g;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

/* renamed from: k0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C1677c extends AbstractC1675a {

    /* renamed from: b, reason: collision with root package name */
    private Context f19571b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f19572c;

    C1677c(AbstractC1675a abstractC1675a, Context context, Uri uri) {
        super(abstractC1675a);
        this.f19571b = context;
        this.f19572c = uri;
    }

    private static void g(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                g.a(autoCloseable);
            } catch (RuntimeException e5) {
                throw e5;
            } catch (Exception unused) {
            }
        }
    }

    private static Uri h(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // k0.AbstractC1675a
    public AbstractC1675a a(String str, String str2) {
        Uri h5 = h(this.f19571b, this.f19572c, str, str2);
        if (h5 != null) {
            return new C1677c(this, this.f19571b, h5);
        }
        return null;
    }

    @Override // k0.AbstractC1675a
    public String c() {
        return AbstractC1676b.b(this.f19571b, this.f19572c);
    }

    @Override // k0.AbstractC1675a
    public Uri d() {
        return this.f19572c;
    }

    @Override // k0.AbstractC1675a
    public boolean e() {
        return AbstractC1676b.d(this.f19571b, this.f19572c);
    }

    @Override // k0.AbstractC1675a
    public AbstractC1675a[] f() {
        ContentResolver contentResolver = this.f19571b.getContentResolver();
        Uri uri = this.f19572c;
        Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursor.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f19572c, cursor.getString(0)));
                }
            } catch (Exception e5) {
                Log.w("DocumentFile", "Failed query: " + e5);
            }
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[0]);
            AbstractC1675a[] abstractC1675aArr = new AbstractC1675a[uriArr.length];
            for (int i5 = 0; i5 < uriArr.length; i5++) {
                abstractC1675aArr[i5] = new C1677c(this, this.f19571b, uriArr[i5]);
            }
            return abstractC1675aArr;
        } finally {
            g(cursor);
        }
    }
}
