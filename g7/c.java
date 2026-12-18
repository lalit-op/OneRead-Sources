package g7;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class c implements n<File, ByteBuffer> {

    public static final class a implements com.bumptech.glide.load.data.d<ByteBuffer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f11482a;

        public a(File file) {
            this.f11482a = file;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<ByteBuffer> a() {
            return ByteBuffer.class;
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
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(w7.a.a(this.f11482a));
            } catch (IOException e4) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e4);
                }
                aVar.c(e4);
            }
        }
    }

    public static class b implements o<File, ByteBuffer> {
        @Override // g7.o
        public final n<File, ByteBuffer> b(r rVar) {
            return new c();
        }
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(File file) {
        return true;
    }

    @Override // g7.n
    public final n.a<ByteBuffer> b(File file, int i10, int i11, a7.e eVar) {
        File file2 = file;
        return new n.a<>(new v7.b(file2), new a(file2));
    }
}
