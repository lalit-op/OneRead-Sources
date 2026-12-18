package g7;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a<Data> implements n<Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f11475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0119a<Data> f11476b;

    /* JADX INFO: renamed from: g7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0119a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, InterfaceC0119a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f11477a;

        public b(AssetManager assetManager) {
            this.f11477a = assetManager;
        }

        @Override // g7.a.InterfaceC0119a
        public final com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // g7.o
        public final n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.f11477a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, InterfaceC0119a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f11478a;

        public c(AssetManager assetManager) {
            this.f11478a = assetManager;
        }

        @Override // g7.a.InterfaceC0119a
        public final com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // g7.o
        public final n<Uri, InputStream> b(r rVar) {
            return new a(this.f11478a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0119a<Data> interfaceC0119a) {
        this.f11475a = assetManager;
        this.f11476b = interfaceC0119a;
    }

    @Override // g7.n
    public final boolean a(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }

    @Override // g7.n
    public final n.a b(Uri uri, int i10, int i11, a7.e eVar) {
        Uri uri2 = uri;
        return new n.a(new v7.b(uri2), this.f11476b.a(this.f11475a, uri2.toString().substring(22)));
    }
}
