package com.bumptech.glide.load.resource.bitmap;

import a7.e;
import a7.f;
import android.graphics.Bitmap;
import c7.l;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import w7.h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.bitmap.a f5587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.b f5588b;

    public static class a implements com.bumptech.glide.load.resource.bitmap.a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RecyclableBufferedInputStream f5589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w7.d f5590b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, w7.d dVar) {
            this.f5589a = recyclableBufferedInputStream;
            this.f5590b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void a(Bitmap bitmap, d7.c cVar) throws IOException {
            IOException iOException = this.f5590b.f17562b;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                cVar.d(bitmap);
                throw iOException;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void b() {
            RecyclableBufferedInputStream recyclableBufferedInputStream = this.f5589a;
            synchronized (recyclableBufferedInputStream) {
                recyclableBufferedInputStream.f5560c = recyclableBufferedInputStream.f5558a.length;
            }
        }
    }

    public c(com.bumptech.glide.load.resource.bitmap.a aVar, d7.b bVar) {
        this.f5587a = aVar;
        this.f5588b = bVar;
    }

    @Override // a7.f
    public final boolean a(InputStream inputStream, e eVar) {
        this.f5587a.getClass();
        return true;
    }

    @Override // a7.f
    public final l<Bitmap> b(InputStream inputStream, int i10, int i11, e eVar) {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z10;
        w7.d dVar;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream2;
            z10 = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream2, this.f5588b);
            z10 = true;
        }
        ArrayDeque arrayDeque = w7.d.f17560c;
        synchronized (arrayDeque) {
            dVar = (w7.d) arrayDeque.poll();
        }
        if (dVar == null) {
            dVar = new w7.d();
        }
        dVar.f17561a = recyclableBufferedInputStream;
        h hVar = new h(dVar);
        a aVar = new a(recyclableBufferedInputStream, dVar);
        try {
            com.bumptech.glide.load.resource.bitmap.a aVar2 = this.f5587a;
            return aVar2.a(new b.a(aVar2.f5579c, hVar, aVar2.d), i10, i11, eVar, aVar);
        } finally {
            dVar.a();
            if (z10) {
                recyclableBufferedInputStream.b();
            }
        }
    }
}
