package S;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    private static class a {
        static android.net.Uri a(android.net.Uri uri, java.lang.String str) {
            return android.provider.DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        static java.lang.String b(android.net.Uri uri) {
            return android.provider.DocumentsContract.getTreeDocumentId(uri);
        }
    }

    public static android.net.Uri a(android.net.Uri uri, java.lang.String str) {
        return S.c.a.a(uri, str);
    }

    public static java.lang.String b(android.net.Uri uri) {
        return android.provider.DocumentsContract.getDocumentId(uri);
    }

    public static java.lang.String c(android.net.Uri uri) {
        return S.c.a.b(uri);
    }

    public static boolean d(android.content.Context context, android.net.Uri uri) {
        return android.provider.DocumentsContract.isDocumentUri(context, uri);
    }
}
