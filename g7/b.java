package g7;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b<Data> implements n<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0121b<Data> f11479a;

    public static class a implements o<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: g7.b$a$a, reason: collision with other inner class name */
        public class C0120a implements InterfaceC0121b<ByteBuffer> {
            @Override // g7.b.InterfaceC0121b
            public final Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // g7.b.InterfaceC0121b
            public final ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // g7.o
        public final n<byte[], ByteBuffer> b(r rVar) {
            return new b(new C0120a());
        }
    }

    /* JADX INFO: renamed from: g7.b$b, reason: collision with other inner class name */
    public interface InterfaceC0121b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f11480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC0121b<Data> f11481b;

        public c(byte[] bArr, InterfaceC0121b<Data> interfaceC0121b) {
            this.f11480a = bArr;
            this.f11481b = interfaceC0121b;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Data> a() {
            return this.f11481b.a();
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
        public final void e(Priority priority, com.bumptech.glide.load.data.d.a<? super Data> aVar) {
            aVar.f(this.f11481b.b(this.f11480a));
        }
    }

    public static class d implements o<byte[], InputStream> {

        public class a implements InterfaceC0121b<InputStream> {
            @Override // g7.b.InterfaceC0121b
            public final Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // g7.b.InterfaceC0121b
            public final InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // g7.o
        public final n<byte[], InputStream> b(r rVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0121b<Data> interfaceC0121b) {
        this.f11479a = interfaceC0121b;
    }

    @Override // g7.n
    public final /* bridge */ /* synthetic */ boolean a(byte[] bArr) {
        return true;
    }

    @Override // g7.n
    public final n.a b(byte[] bArr, int i10, int i11, a7.e eVar) {
        byte[] bArr2 = bArr;
        return new n.a(new v7.b(bArr2), new c(bArr2, this.f11479a));
    }
}
