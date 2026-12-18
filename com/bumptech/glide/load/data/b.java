package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AssetManager f5383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f5384c;

    public b(AssetManager assetManager, String str) {
        this.f5383b = assetManager;
        this.f5382a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        T t = this.f5384c;
        if (t == null) {
            return;
        }
        try {
            c(t);
        } catch (IOException unused) {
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

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, d.a<? super T> aVar) {
        try {
            T tF = f(this.f5383b, this.f5382a);
            this.f5384c = tF;
            aVar.f(tF);
        } catch (IOException e4) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e4);
            }
            aVar.c(e4);
        }
    }

    public abstract T f(AssetManager assetManager, String str);
}
