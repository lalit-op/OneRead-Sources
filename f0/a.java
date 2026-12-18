package f0;

import a.m;
import android.content.Context;
import android.content.UriPermission;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import com.drojian.pdfscanner.baselib.utils.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.text.i;
import kotlin.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10833a;

    public a(Context context) {
        f.f(context, "context");
        this.f10833a = context;
    }

    public static boolean c(String path, String str) {
        f.f(path, "path");
        return (str.length() > 0) && i.b0(path, str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    public static boolean d(Uri uri) {
        boolean z10;
        if (!f.a("com.android.externalstorage.documents", uri.getAuthority())) {
            return false;
        }
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        f.e(treeDocumentId, "getTreeDocumentId(uri)");
        if (!treeDocumentId.endsWith(":")) {
            return false;
        }
        if (f.a("com.android.externalstorage.documents", uri.getAuthority())) {
            String treeDocumentId2 = DocumentsContract.getTreeDocumentId(uri);
            f.e(treeDocumentId2, "getTreeDocumentId(uri)");
            if (j.c0(treeDocumentId2, "primary")) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return !z10;
    }

    public static boolean e(String str) {
        return (str.length() > 0) && i.W(Environment.getExternalStorageDirectory().getAbsolutePath(), str, true);
    }

    public static boolean f() {
        return Build.VERSION.SDK_INT < 30;
    }

    public final String a() {
        String strT = m.T(this.f10833a);
        return strT == null ? "" : strT;
    }

    public final boolean b() {
        boolean z10;
        d.a aVar = d.f5680b;
        Context context = this.f10833a;
        String strD = aVar.a(context).d("tree_uri_all_reader", "");
        List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
        f.e(persistedUriPermissions, "context.contentResolver.persistedUriPermissions");
        List<UriPermission> list = persistedUriPermissions;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (f.a(((UriPermission) it.next()).getUri().toString(), strD)) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!z10) {
            g("");
        }
        return z10;
    }

    public final void g(String str) {
        d.h(d.f5680b.a(this.f10833a), "tree_uri_all_reader", str);
    }
}
