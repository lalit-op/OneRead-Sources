package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements AudioProcessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AudioProcessor.a f5833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AudioProcessor.a f5834c;
    public AudioProcessor.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AudioProcessor.a f5835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f5836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f5837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5838h;

    public c() {
        ByteBuffer byteBuffer = AudioProcessor.f5803a;
        this.f5836f = byteBuffer;
        this.f5837g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f5804e;
        this.d = aVar;
        this.f5835e = aVar;
        this.f5833b = aVar;
        this.f5834c = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        return this.f5835e != AudioProcessor.a.f5804e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.f5837g;
        this.f5837g = AudioProcessor.f5803a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean c() {
        return this.f5838h && this.f5837g == AudioProcessor.f5803a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final AudioProcessor.a e(AudioProcessor.a aVar) {
        this.d = aVar;
        this.f5835e = g(aVar);
        return a() ? this.f5835e : AudioProcessor.a.f5804e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void f() {
        this.f5838h = true;
        i();
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void flush() {
        this.f5837g = AudioProcessor.f5803a;
        this.f5838h = false;
        this.f5833b = this.d;
        this.f5834c = this.f5835e;
        h();
    }

    public abstract AudioProcessor.a g(AudioProcessor.a aVar);

    public void h() {
    }

    public void i() {
    }

    public void j() {
    }

    public final ByteBuffer k(int i10) {
        if (this.f5836f.capacity() < i10) {
            this.f5836f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f5836f.clear();
        }
        ByteBuffer byteBuffer = this.f5836f;
        this.f5837g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f5836f = AudioProcessor.f5803a;
        AudioProcessor.a aVar = AudioProcessor.a.f5804e;
        this.d = aVar;
        this.f5835e = aVar;
        this.f5833b = aVar;
        this.f5834c = aVar;
        j();
    }
}
