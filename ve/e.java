package ve;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f17301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f17302b;

    public e(Uri uri) {
        this.f17302b = uri;
        Uri uri2 = we.a.f18633j;
        this.f17301a = uri2;
        Uri.Builder builderAppendEncodedPath = uri2.buildUpon().appendPath("b").appendEncodedPath(uri.getAuthority());
        String strU = rb.a.U(uri.getPath());
        if (strU.length() > 0 && !PackagingURIHelper.FORWARD_SLASH_STRING.equals(strU)) {
            builderAppendEncodedPath = builderAppendEncodedPath.appendPath("o").appendPath(strU);
        }
        builderAppendEncodedPath.build();
    }
}
