package w9;

import a.m;
import com.google.android.exoplayer2.j0;
import com.google.android.exoplayer2.source.hls.f;
import ja.h;
import ja.j;
import java.util.Arrays;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f17630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f17631k;

    public c(h hVar, j jVar, j0 j0Var, int i10, Object obj, byte[] bArr) {
        super(hVar, jVar, 3, j0Var, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f17630j = bArr == null ? z.f13460f : bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public final void a() {
        this.f17631k = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public final void load() {
        try {
            this.f17629i.m(this.f17623b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f17631k) {
                byte[] bArr = this.f17630j;
                if (bArr.length < i11 + 16384) {
                    this.f17630j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i10 = this.f17629i.read(this.f17630j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f17631k) {
                ((f.a) this).f6553l = Arrays.copyOf(this.f17630j, i11);
            }
        } finally {
            m.t(this.f17629i);
        }
    }
}
