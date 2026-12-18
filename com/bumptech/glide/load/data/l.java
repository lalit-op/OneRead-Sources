package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f5400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f5401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f5402c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f5401b = contentResolver;
        this.f5400a = uri;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        T t = this.f5402c;
        if (t != null) {
            try {
                c(t);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(T t);

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, d.a<? super T> aVar) {
        try {
            ?? r3 = (T) f(this.f5401b, this.f5400a);
            this.f5402c = r3;
            aVar.f(r3);
        } catch (FileNotFoundException e4) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e4);
            }
            aVar.c(e4);
        }
    }

    public abstract Object f(ContentResolver contentResolver, Uri uri);
}
