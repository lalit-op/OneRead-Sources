package com.bumptech.glide.load.resource.bitmap;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MediaDataSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f5591a;

    public d(ByteBuffer byteBuffer) {
        this.f5591a = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f5591a.limit();
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j10, byte[] bArr, int i10, int i11) {
        if (j10 >= this.f5591a.limit()) {
            return -1;
        }
        this.f5591a.position((int) j10);
        int iMin = Math.min(i11, this.f5591a.remaining());
        this.f5591a.get(bArr, i10, iMin);
        return iMin;
    }
}
