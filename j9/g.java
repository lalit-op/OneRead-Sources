package j9;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g extends DecoderInputBuffer {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13017k;

    public g() {
        super(2);
        this.f13017k = 32;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer
    public final void h() {
        super.h();
        this.f13016j = 0;
    }

    public final boolean l(DecoderInputBuffer decoderInputBuffer) {
        boolean z10;
        ByteBuffer byteBuffer;
        ka.a.c(!decoderInputBuffer.f(1073741824));
        ka.a.c(!decoderInputBuffer.f(268435456));
        ka.a.c(!decoderInputBuffer.f(4));
        int i10 = this.f13016j;
        if (i10 > 0) {
            if (i10 < this.f13017k && decoderInputBuffer.g() == g()) {
                ByteBuffer byteBuffer2 = decoderInputBuffer.f5991c;
                if (byteBuffer2 != null && (byteBuffer = this.f5991c) != null) {
                    if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    }
                }
                z10 = true;
            }
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return false;
        }
        int i11 = this.f13016j;
        this.f13016j = i11 + 1;
        if (i11 == 0) {
            this.f5992e = decoderInputBuffer.f5992e;
            if (decoderInputBuffer.f(1)) {
                this.f17580a = 1;
            }
        }
        if (decoderInputBuffer.g()) {
            this.f17580a = Integer.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = decoderInputBuffer.f5991c;
        if (byteBuffer3 != null) {
            j(byteBuffer3.remaining());
            this.f5991c.put(byteBuffer3);
        }
        this.f13015i = decoderInputBuffer.f5992e;
        return true;
    }
}
