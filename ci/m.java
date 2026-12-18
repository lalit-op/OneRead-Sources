package ci;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5178f;

    public m(File file, boolean z10, int i10) {
        super(file, z10, i10);
        this.f5178f = i10;
    }

    @Override // ci.h
    public final File a(int i10) throws IOException {
        int i11 = this.f5178f;
        File file = this.f5163b;
        if (i10 == i11) {
            return file;
        }
        String canonicalPath = file.getCanonicalPath();
        return new File(canonicalPath.substring(0, canonicalPath.lastIndexOf(".")) + (i10 >= 9 ? ".z" : ".z0") + (i10 + 1));
    }
}
