package c6;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Callable<q<e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f4929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4930b = null;

    public j(ByteArrayInputStream byteArrayInputStream) {
        this.f4929a = byteArrayInputStream;
    }

    @Override // java.util.concurrent.Callable
    public final q<e> call() {
        return f.c(this.f4929a, this.f4930b);
    }
}
