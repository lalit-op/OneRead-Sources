package androidx.appcompat.widget.wps.thirdpart.emf.io;

import a.j;
import g3.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class IncompleteTagException extends IOException {
    private static final long serialVersionUID = -7808675150856818588L;
    private byte[] rest;
    private c tag;

    public IncompleteTagException(c cVar, byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("Tag ");
        sb2.append(cVar);
        sb2.append(" contains ");
        super(j.j(sb2, bArr.length, " unread bytes"));
        this.tag = cVar;
        this.rest = bArr;
    }

    public byte[] getBytes() {
        return this.rest;
    }

    public c getTag() {
        return this.tag;
    }
}
