package g7;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f11547b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<Data> f11548a;

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f11549a;

        public a(ContentResolver contentResolver) {
            this.f11549a = contentResolver;
        }

        @Override // g7.v.c
        public final com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f11549a, uri);
        }

        @Override // g7.o
        public final n<Uri, AssetFileDescriptor> b(r rVar) {
            return new v(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f11550a;

        public b(ContentResolver contentResolver) {
            this.f11550a = contentResolver;
        }

        @Override // g7.v.c
        public final com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f11550a, uri);
        }

        @Override // g7.o
        public final n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new v(this);
        }
    }

    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri uri);
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f11551a;

        public d(ContentResolver contentResolver) {
            this.f11551a = contentResolver;
        }

        @Override // g7.v.c
        public final com.bumptech.glide.load.data.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f11551a, uri);
        }

        @Override // g7.o
        public final n<Uri, InputStream> b(r rVar) {
            return new v(this);
        }
    }

    public v(c<Data> cVar) {
        this.f11548a = cVar;
    }

    @Override // g7.n
    public final boolean a(Uri uri) {
        return f11547b.contains(uri.getScheme());
    }

    @Override // g7.n
    public final n.a b(Uri uri, int i10, int i11, a7.e eVar) {
        Uri uri2 = uri;
        return new n.a(new v7.b(uri2), this.f11548a.a(uri2));
    }
}
