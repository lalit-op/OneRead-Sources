package g7;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements n<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11505a;

    public static final class a implements o<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11506a;

        public a(Context context) {
            this.f11506a = context;
        }

        @Override // g7.o
        public final n<Uri, File> b(r rVar) {
            return new j(this.f11506a);
        }
    }

    public static class b implements com.bumptech.glide.load.data.d<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String[] f11507c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f11509b;

        public b(Context context, Uri uri) {
            this.f11508a = context;
            this.f11509b = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super File> aVar) {
            Cursor cursorQuery = this.f11508a.getContentResolver().query(this.f11509b, f11507c, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f11509b));
        }
    }

    public j(Context context) {
        this.f11505a = context;
    }

    @Override // g7.n
    public final boolean a(Uri uri) {
        return alldocumentreader.office.viewer.filereader.utils.o.h(uri);
    }

    @Override // g7.n
    public final n.a<File> b(Uri uri, int i10, int i11, a7.e eVar) {
        Uri uri2 = uri;
        return new n.a<>(new v7.b(uri2), new b(this.f11505a, uri2));
    }
}
