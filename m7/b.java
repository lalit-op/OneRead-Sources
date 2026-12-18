package m7;

import a.m;
import c7.l;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l<File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f14388a;

    public b(File file) {
        m.q(file);
        this.f14388a = file;
    }

    @Override // c7.l
    public final /* bridge */ /* synthetic */ void b() {
    }

    @Override // c7.l
    public final Class<File> c() {
        return this.f14388a.getClass();
    }

    @Override // c7.l
    public final File get() {
        return this.f14388a;
    }

    @Override // c7.l
    public final /* bridge */ /* synthetic */ int getSize() {
        return 1;
    }
}
