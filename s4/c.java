package s4;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Uri f16007b;

    public c(Context context, Uri uri) {
        this.f16006a = context;
        this.f16007b = uri;
    }

    public static void i(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (RuntimeException e4) {
                throw e4;
            } catch (Exception unused) {
            }
        }
    }

    @Override // s4.a
    public final boolean a() {
        return b.a(this.f16006a, this.f16007b);
    }

    @Override // s4.a
    public final a b(String str) {
        Uri uriCreateDocument;
        Uri uri = this.f16007b;
        Context context = this.f16006a;
        try {
            uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), uri, "vnd.android.document/directory", str);
        } catch (Exception unused) {
            uriCreateDocument = null;
        }
        if (uriCreateDocument != null) {
            return new c(context, uriCreateDocument);
        }
        return null;
    }

    @Override // s4.a
    public final a c(String str, String str2) {
        Uri uriCreateDocument;
        Uri uri = this.f16007b;
        Context context = this.f16006a;
        try {
            uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            uriCreateDocument = null;
        }
        if (uriCreateDocument != null) {
            return new c(context, uriCreateDocument);
        }
        return null;
    }

    @Override // s4.a
    public final boolean d() {
        try {
            return DocumentsContract.deleteDocument(this.f16006a.getContentResolver(), this.f16007b);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // s4.a
    public final String e() {
        return b.d(this.f16006a, this.f16007b, "_display_name");
    }

    @Override // s4.a
    public final Uri f() {
        return this.f16007b;
    }

    @Override // s4.a
    public final a[] g() {
        Context context = this.f16006a;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = this.f16007b;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f16007b, cursorQuery.getString(0)));
                }
            } catch (Exception e4) {
                Log.w("DocumentFile", "Failed query: " + e4);
            }
            i(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            a[] aVarArr = new a[uriArr.length];
            for (int i10 = 0; i10 < uriArr.length; i10++) {
                aVarArr[i10] = new c(context, uriArr[i10]);
            }
            return aVarArr;
        } catch (Throwable th2) {
            i(cursorQuery);
            throw th2;
        }
    }

    @Override // s4.a
    public final boolean h(String str) {
        try {
            Uri uriRenameDocument = DocumentsContract.renameDocument(this.f16006a.getContentResolver(), this.f16007b, str);
            if (uriRenameDocument != null) {
                this.f16007b = uriRenameDocument;
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
