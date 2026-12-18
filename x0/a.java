package x0;

import android.net.Uri;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f18663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f18664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18665c;

    public a(int i10) {
        this.f18663a = null;
        this.f18664b = Integer.valueOf(i10);
        this.f18665c = true;
    }

    public a(Uri uri) {
        String string = uri.toString();
        if (string.startsWith("file:///") && !new File(string.substring(7)).exists()) {
            try {
                uri = Uri.parse(URLDecoder.decode(string, "UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        this.f18663a = uri;
        this.f18664b = null;
        this.f18665c = true;
    }
}
