package h7;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import g7.n;
import g7.o;
import g7.r;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c implements n<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11822a;

    public static class a implements o<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f11823a;

        public a(Context context) {
            this.f11823a = context;
        }

        @Override // g7.o
        public final n<Uri, InputStream> b(r rVar) {
            return new c(this.f11823a);
        }
    }

    public c(Context context) {
        this.f11822a = context.getApplicationContext();
    }

    @Override // g7.n
    public final boolean a(Uri uri) {
        Uri uri2 = uri;
        return alldocumentreader.office.viewer.filereader.utils.o.h(uri2) && uri2.getPathSegments().contains("video");
    }

    @Override // g7.n
    public final n.a<InputStream> b(Uri uri, int i10, int i11, a7.e eVar) {
        Uri uri2 = uri;
        if (i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && i10 <= 512 && i11 <= 384) {
            Long l10 = (Long) eVar.c(VideoDecoder.d);
            if (l10 != null && l10.longValue() == -1) {
                v7.b bVar = new v7.b(uri2);
                Context context = this.f11822a;
                return new n.a<>(bVar, b7.a.c(context, uri2, new b7.a.b(context.getContentResolver())));
            }
        }
        return null;
    }
}
