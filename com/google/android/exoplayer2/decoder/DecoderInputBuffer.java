package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.i0;
import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import w8.a;
import w8.c;

/* JADX INFO: loaded from: classes.dex */
public class DecoderInputBuffer extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer f5991c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f5993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5994g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5990b = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5995h = 0;

    public static final class InsufficientCapacityException extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public InsufficientCapacityException(int i10, int i11) {
            StringBuilder sb2 = new StringBuilder(44);
            sb2.append("Buffer too small (");
            sb2.append(i10);
            sb2.append(" < ");
            sb2.append(i11);
            sb2.append(")");
            super(sb2.toString());
            this.currentCapacity = i10;
            this.requiredCapacity = i11;
        }
    }

    static {
        i0.a("goog.exo.decoder");
    }

    public DecoderInputBuffer(int i10) {
        this.f5994g = i10;
    }

    public void h() {
        this.f17580a = 0;
        ByteBuffer byteBuffer = this.f5991c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f5993f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.d = false;
    }

    public final ByteBuffer i(int i10) {
        int i11 = this.f5994g;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f5991c;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    @EnsuresNonNull({"data"})
    public final void j(int i10) {
        int i11 = i10 + this.f5995h;
        ByteBuffer byteBuffer = this.f5991c;
        if (byteBuffer == null) {
            this.f5991c = i(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f5991c = byteBuffer;
            return;
        }
        ByteBuffer byteBufferI = i(i12);
        byteBufferI.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferI.put(byteBuffer);
        }
        this.f5991c = byteBufferI;
    }

    public final void k() {
        ByteBuffer byteBuffer = this.f5991c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f5993f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
