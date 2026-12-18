package g7;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n<Uri, Data> f11537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f11538b;

    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f11539a;

        public a(Resources resources) {
            this.f11539a = resources;
        }

        @Override // g7.o
        public final n<Integer, AssetFileDescriptor> b(r rVar) {
            return new s(this.f11539a, rVar.c(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f11540a;

        public b(Resources resources) {
            this.f11540a = resources;
        }

        @Override // g7.o
        public final n<Integer, ParcelFileDescriptor> b(r rVar) {
            return new s(this.f11540a, rVar.c(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f11541a;

        public c(Resources resources) {
            this.f11541a = resources;
        }

        @Override // g7.o
        public final n<Integer, InputStream> b(r rVar) {
            return new s(this.f11541a, rVar.c(Uri.class, InputStream.class));
        }
    }

    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f11542a;

        public d(Resources resources) {
            this.f11542a = resources;
        }

        @Override // g7.o
        public final n<Integer, Uri> b(r rVar) {
            return new s(this.f11542a, u.f11544a);
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f11538b = resources;
        this.f11537a = nVar;
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(Integer num) {
        return true;
    }

    @Override // g7.n
    public final n.a b(Integer num, int i10, int i11, a7.e eVar) {
        Uri uri;
        Integer num2 = num;
        Resources resources = this.f11538b;
        try {
            uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e4) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e4);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f11537a.b(uri, i10, i11, eVar);
    }
}
