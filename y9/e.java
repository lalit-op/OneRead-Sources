package y9;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends w8.h<i, j, SubtitleDecoderException> implements g {
    public e() {
        super(new i[2], new j[2]);
        int i10 = this.f17613g;
        DecoderInputBuffer[] decoderInputBufferArr = this.f17611e;
        ka.a.e(i10 == decoderInputBufferArr.length);
        for (DecoderInputBuffer decoderInputBuffer : decoderInputBufferArr) {
            decoderInputBuffer.j(1024);
        }
    }

    @Override // y9.g
    public final void a(long j10) {
    }

    @Override // w8.h
    public final SubtitleDecoderException e(Throwable th2) {
        return new SubtitleDecoderException("Unexpected decode error", th2);
    }

    @Override // w8.h
    public final SubtitleDecoderException f(DecoderInputBuffer decoderInputBuffer, w8.f fVar, boolean z10) {
        i iVar = (i) decoderInputBuffer;
        j jVar = (j) fVar;
        try {
            ByteBuffer byteBuffer = iVar.f5991c;
            byteBuffer.getClass();
            jVar.i(iVar.f5992e, h(byteBuffer.array(), byteBuffer.limit(), z10), iVar.f19090i);
            jVar.f17580a &= com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            return null;
        } catch (SubtitleDecoderException e4) {
            return e4;
        }
    }

    public abstract f h(byte[] bArr, int i10, boolean z10);
}
