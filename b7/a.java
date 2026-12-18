package b7;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.g;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f4718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f4720c;

    /* JADX INFO: renamed from: b7.a$a, reason: collision with other inner class name */
    public static class C0039a implements b7.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f4721b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f4722a;

        public C0039a(ContentResolver contentResolver) {
            this.f4722a = contentResolver;
        }

        @Override // b7.b
        public final Cursor a(Uri uri) {
            return this.f4722a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f4721b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class b implements b7.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f4723b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f4724a;

        public b(ContentResolver contentResolver) {
            this.f4724a = contentResolver;
        }

        @Override // b7.b
        public final Cursor a(Uri uri) {
            return this.f4724a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f4723b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public a(Uri uri, c cVar) {
        this.f4718a = uri;
        this.f4719b = cVar;
    }

    public static a c(Context context, Uri uri, b7.b bVar) {
        return new a(uri, new c(com.bumptech.glide.b.b(context).d.f(), bVar, com.bumptech.glide.b.b(context).f5345e, context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        InputStream inputStream = this.f4720c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamF = f();
            this.f4720c = inputStreamF;
            aVar.f(inputStreamF);
        } catch (FileNotFoundException e4) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e4);
            }
            aVar.c(e4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a A[PHI: r7
  0x004a: PHI (r7v4 android.database.Cursor) = (r7v3 android.database.Cursor), (r7v9 android.database.Cursor) binds: [B:22:0x0048, B:13:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:73:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0025: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:38), block:B:10:0x0025 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.NullPointerException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final InputStream f() throws Throwable {
        SecurityException e4;
        Cursor cursorA;
        ?? r10;
        String string;
        File file;
        Uri uriFromFile;
        InputStream inputStreamOpenInputStream;
        int iA;
        Uri uri = this.f4718a;
        c cVar = this.f4719b;
        cVar.getClass();
        ?? r11 = 0;
        InputStream inputStreamOpenInputStream2 = null;
        boolean z10 = false;
        try {
            try {
                cursorA = cVar.f4725a.a(uri);
                if (cursorA != null) {
                    try {
                        if (cursorA.moveToFirst()) {
                            string = cursorA.getString(0);
                            cursorA.close();
                        }
                    } catch (SecurityException e10) {
                        e4 = e10;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e4);
                        }
                        if (cursorA != null) {
                            cursorA.close();
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        inputStreamOpenInputStream = null;
                    } else {
                        file = new File(string);
                        if (file.exists() && 0 < file.length()) {
                            z10 = true;
                        }
                        if (z10) {
                            uriFromFile = Uri.fromFile(file);
                            try {
                                inputStreamOpenInputStream = cVar.f4727c.openInputStream(uriFromFile);
                            } catch (NullPointerException e11) {
                                throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e11));
                            }
                        } else {
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        cVar.getClass();
                        try {
                            try {
                                inputStreamOpenInputStream2 = cVar.f4727c.openInputStream(uri);
                                iA = com.bumptech.glide.load.a.a(cVar.f4726b, inputStreamOpenInputStream2, cVar.d);
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused) {
                                    }
                                }
                            } catch (IOException | NullPointerException e12) {
                                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                    Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e12);
                                }
                                if (inputStreamOpenInputStream2 != null) {
                                    try {
                                        inputStreamOpenInputStream2.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                iA = -1;
                            }
                        } catch (Throwable th2) {
                            if (0 != 0) {
                                try {
                                    r11.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th2;
                        }
                    } else {
                        iA = -1;
                    }
                    if (iA != -1) {
                        return new g(inputStreamOpenInputStream, iA);
                    }
                    return inputStreamOpenInputStream;
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            } catch (SecurityException e13) {
                e4 = e13;
                cursorA = null;
            } catch (Throwable th3) {
                th = th3;
                if (r11 != 0) {
                    r11.close();
                }
                throw th;
            }
            string = null;
            if (TextUtils.isEmpty(string)) {
                inputStreamOpenInputStream = null;
            } else {
                file = new File(string);
                if (file.exists()) {
                    z10 = true;
                }
                if (z10) {
                    inputStreamOpenInputStream = null;
                } else {
                    uriFromFile = Uri.fromFile(file);
                    inputStreamOpenInputStream = cVar.f4727c.openInputStream(uriFromFile);
                }
            }
            if (inputStreamOpenInputStream != null) {
                cVar.getClass();
                inputStreamOpenInputStream2 = cVar.f4727c.openInputStream(uri);
                iA = com.bumptech.glide.load.a.a(cVar.f4726b, inputStreamOpenInputStream2, cVar.d);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
            } else {
                iA = -1;
            }
            if (iA != -1) {
                return new g(inputStreamOpenInputStream, iA);
            }
            return inputStreamOpenInputStream;
        } catch (Throwable th4) {
            th = th4;
            r11 = r10;
            if (r11 != 0) {
                r11.close();
            }
            throw th;
        }
    }
}
