package g7;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d<Model, Data> implements n<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<Data> f11483a;

    public interface a<Data> {
    }

    public static final class b<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<Data> f11485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ByteArrayInputStream f11486c;

        public b(String str, a<Data> aVar) {
            this.f11484a = str;
            this.f11485b = aVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            this.f11485b.getClass();
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            try {
                a<Data> aVar = this.f11485b;
                ByteArrayInputStream byteArrayInputStream = this.f11486c;
                ((c.a) aVar).getClass();
                byteArrayInputStream.close();
            } catch (IOException unused) {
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
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                ByteArrayInputStream byteArrayInputStreamA = ((c.a) this.f11485b).a(this.f11484a);
                this.f11486c = byteArrayInputStreamA;
                aVar.f(byteArrayInputStreamA);
            } catch (IllegalArgumentException e4) {
                aVar.c(e4);
            }
        }
    }

    public static final class c<Model> implements o<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f11487a = new a();

        public class a implements a<InputStream> {
            public final ByteArrayInputStream a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // g7.o
        public final n<Model, InputStream> b(r rVar) {
            return new d(this.f11487a);
        }
    }

    public d(c.a aVar) {
        this.f11483a = aVar;
    }

    @Override // g7.n
    public final boolean a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // g7.n
    public final n.a<Data> b(Model model, int i10, int i11, a7.e eVar) {
        return new n.a<>(new v7.b(model), new b(model.toString(), this.f11483a));
    }
}
