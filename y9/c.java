package y9;

import android.os.Bundle;
import android.os.Parcel;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y9.b f19081a = new y9.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f19082b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f19083c = new ArrayDeque();
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19084e;

    public class a extends j {
        public a() {
        }

        @Override // w8.f
        public final void h() {
            ArrayDeque arrayDeque = c.this.f19083c;
            ka.a.e(arrayDeque.size() < 2);
            ka.a.c(!arrayDeque.contains(this));
            this.f17580a = 0;
            this.f19091c = null;
            arrayDeque.addFirst(this);
        }
    }

    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ImmutableList<y9.a> f19087b;

        public b(long j10, ImmutableList<y9.a> immutableList) {
            this.f19086a = j10;
            this.f19087b = immutableList;
        }

        @Override // y9.f
        public final int a(long j10) {
            return this.f19086a > j10 ? 0 : -1;
        }

        @Override // y9.f
        public final long b(int i10) {
            ka.a.c(i10 == 0);
            return this.f19086a;
        }

        @Override // y9.f
        public final List<y9.a> c(long j10) {
            return j10 >= this.f19086a ? this.f19087b : ImmutableList.of();
        }

        @Override // y9.f
        public final int d() {
            return 1;
        }
    }

    public c() {
        for (int i10 = 0; i10 < 2; i10++) {
            this.f19083c.addFirst(new a());
        }
        this.d = 0;
    }

    @Override // y9.g
    public final void a(long j10) {
    }

    @Override // w8.d
    public final j b() {
        ka.a.e(!this.f19084e);
        if (this.d == 2) {
            ArrayDeque arrayDeque = this.f19083c;
            if (!arrayDeque.isEmpty()) {
                j jVar = (j) arrayDeque.removeFirst();
                i iVar = this.f19082b;
                if (iVar.f(4)) {
                    jVar.e(4);
                } else {
                    long j10 = iVar.f5992e;
                    ByteBuffer byteBuffer = iVar.f5991c;
                    byteBuffer.getClass();
                    byte[] bArrArray = byteBuffer.array();
                    this.f19081a.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArrArray, 0, bArrArray.length);
                    parcelObtain.setDataPosition(0);
                    Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                    parcelObtain.recycle();
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                    parcelableArrayList.getClass();
                    jVar.i(iVar.f5992e, new b(j10, ka.b.a(y9.a.f19048s, parcelableArrayList)), 0L);
                }
                iVar.h();
                this.d = 0;
                return jVar;
            }
        }
        return null;
    }

    @Override // w8.d
    public final i c() {
        ka.a.e(!this.f19084e);
        if (this.d != 0) {
            return null;
        }
        this.d = 1;
        return this.f19082b;
    }

    @Override // w8.d
    public final void d(i iVar) {
        ka.a.e(!this.f19084e);
        ka.a.e(this.d == 1);
        ka.a.c(this.f19082b == iVar);
        this.d = 2;
    }

    @Override // w8.d
    public final void flush() {
        ka.a.e(!this.f19084e);
        this.f19082b.h();
        this.d = 0;
    }

    @Override // w8.d
    public final void release() {
        this.f19084e = true;
    }
}
