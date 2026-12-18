package ci;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends h {
    public f(File file, int i10) {
        super(file, true, i10);
    }

    @Override // ci.h
    public final File a(int i10) throws IOException {
        String str;
        String canonicalPath = this.f5163b.getCanonicalPath();
        StringBuilder sbH = a.a.h(canonicalPath.substring(0, canonicalPath.lastIndexOf(".")));
        StringBuilder sb2 = new StringBuilder(".");
        if (i10 < 9) {
            str = "00";
        } else {
            str = i10 < 99 ? "0" : "";
        }
        sb2.append(str);
        sb2.append(i10 + 1);
        sbH.append(sb2.toString());
        return new File(sbH.toString());
    }
}
