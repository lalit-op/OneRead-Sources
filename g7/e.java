package g7;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e<Data> implements n<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Data> f11488a;

    public static class a<Data> implements o<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d<Data> f11489a;

        public a(d<Data> dVar) {
            this.f11489a = dVar;
        }

        @Override // g7.o
        public final n<File, Data> b(r rVar) {
            return new e(this.f11489a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // g7.e.d
            public final Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // g7.e.d
            public final ParcelFileDescriptor b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // g7.e.d
            public final void c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f11490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d<Data> f11491b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Data f11492c;

        public c(File file, d<Data> dVar) {
            this.f11490a = file;
            this.f11491b = dVar;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return this.f11491b.a();
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
            Data data = this.f11492c;
            if (data != null) {
                try {
                    this.f11491b.c(data);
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

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.d
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            try {
                Data dataB = this.f11491b.b(this.f11490a);
                this.f11492c = dataB;
                aVar.f(dataB);
            } catch (FileNotFoundException e4) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e4);
                }
                aVar.c(e4);
            }
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data b(File file);

        void c(Data data);
    }

    /* JADX INFO: renamed from: g7.e$e, reason: collision with other inner class name */
    public static class C0122e extends a<InputStream> {

        /* JADX INFO: renamed from: g7.e$e$a */
        public class a implements d<InputStream> {
            @Override // g7.e.d
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // g7.e.d
            public final InputStream b(File file) {
                return new FileInputStream(file);
            }

            @Override // g7.e.d
            public final void c(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public C0122e() {
            super(new a());
        }
    }

    public e(d<Data> dVar) {
        this.f11488a = dVar;
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(File file) {
        return true;
    }

    @Override // g7.n
    public final n.a b(File file, int i10, int i11, a7.e eVar) {
        File file2 = file;
        return new n.a(new v7.b(file2), new c(file2, this.f11488a));
    }
}
