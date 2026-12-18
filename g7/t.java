package g7;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class t<Data> implements n<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<Uri, Data> f11543a;

    public static final class a implements o<String, AssetFileDescriptor> {
        @Override // g7.o
        public final n<String, AssetFileDescriptor> b(r rVar) {
            return new t(rVar.c(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<String, ParcelFileDescriptor> {
        @Override // g7.o
        public final n<String, ParcelFileDescriptor> b(r rVar) {
            return new t(rVar.c(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<String, InputStream> {
        @Override // g7.o
        public final n<String, InputStream> b(r rVar) {
            return new t(rVar.c(Uri.class, InputStream.class));
        }
    }

    public t(n<Uri, Data> nVar) {
        this.f11543a = nVar;
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(String str) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    @Override // g7.n
    public final n.a b(String str, int i10, int i11, a7.e eVar) {
        Uri uriFromFile;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uriFromFile = null;
        } else if (str2.charAt(0) == '/') {
            uriFromFile = Uri.fromFile(new File(str2));
        } else {
            uriFromFile = Uri.parse(str2);
            if (uriFromFile.getScheme() == null) {
                uriFromFile = Uri.fromFile(new File(str2));
            }
        }
        if (uriFromFile == null) {
            return null;
        }
        n<Uri, Data> nVar = this.f11543a;
        if (nVar.a(uriFromFile)) {
            return nVar.b(uriFromFile, i10, i11, eVar);
        }
        return null;
    }
}
