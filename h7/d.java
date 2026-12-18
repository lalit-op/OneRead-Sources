package h7;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import g7.n;
import g7.o;
import g7.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d<DataT> implements n<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<File, DataT> f11825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n<Uri, DataT> f11826c;
    public final Class<DataT> d;

    public static abstract class a<DataT> implements o<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Class<DataT> f11828b;

        public a(Context context, Class<DataT> cls) {
            this.f11827a = context;
            this.f11828b = cls;
        }

        @Override // g7.o
        public final n<Uri, DataT> b(r rVar) {
            Class<DataT> cls = this.f11828b;
            return new d(this.f11827a, rVar.c(File.class, cls), rVar.c(Uri.class, cls), cls);
        }
    }

    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: h7.d$d, reason: collision with other inner class name */
    public static final class C0128d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String[] f11829k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<File, DataT> f11831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final n<Uri, DataT> f11832c;
        public final Uri d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11833e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f11834f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final a7.e f11835g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Class<DataT> f11836h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f11837i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile com.bumptech.glide.load.data.d<DataT> f11838j;

        public C0128d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i10, int i11, a7.e eVar, Class<DataT> cls) {
            this.f11830a = context.getApplicationContext();
            this.f11831b = nVar;
            this.f11832c = nVar2;
            this.d = uri;
            this.f11833e = i10;
            this.f11834f = i11;
            this.f11835g = eVar;
            this.f11836h = cls;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<DataT> a() {
            return this.f11836h;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f11838j;
            if (dVar != null) {
                dVar.b();
            }
        }

        public final com.bumptech.glide.load.data.d<DataT> c() throws Throwable {
            n.a<DataT> aVarB;
            boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
            Cursor cursor = null;
            a7.e eVar = this.f11835g;
            int i10 = this.f11834f;
            int i11 = this.f11833e;
            Context context = this.f11830a;
            if (zIsExternalStorageLegacy) {
                Uri uri = this.d;
                try {
                    Cursor cursorQuery = context.getContentResolver().query(uri, f11829k, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                if (TextUtils.isEmpty(string)) {
                                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                                }
                                File file = new File(string);
                                cursorQuery.close();
                                aVarB = this.f11831b.b(file, i11, i10, eVar);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                boolean z10 = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
                Uri requireOriginal = this.d;
                if (z10) {
                    requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                }
                aVarB = this.f11832c.b(requireOriginal, i11, i10, eVar);
            }
            if (aVarB != null) {
                return aVarB.f11516c;
            }
            return null;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
            this.f11837i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f11838j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public final DataSource d() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super DataT> aVar) throws Throwable {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarC = c();
                if (dVarC == null) {
                    aVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
                } else {
                    this.f11838j = dVarC;
                    if (this.f11837i) {
                        cancel();
                    } else {
                        dVarC.e(priority, aVar);
                    }
                }
            } catch (FileNotFoundException e4) {
                aVar.c(e4);
            }
        }
    }

    public d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f11824a = context.getApplicationContext();
        this.f11825b = nVar;
        this.f11826c = nVar2;
        this.d = cls;
    }

    @Override // g7.n
    public final boolean a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && alldocumentreader.office.viewer.filereader.utils.o.h(uri);
    }

    @Override // g7.n
    public final n.a b(Uri uri, int i10, int i11, a7.e eVar) {
        Uri uri2 = uri;
        return new n.a(new v7.b(uri2), new C0128d(this.f11824a, this.f11825b, this.f11826c, uri2, i10, i11, eVar, this.d));
    }
}
