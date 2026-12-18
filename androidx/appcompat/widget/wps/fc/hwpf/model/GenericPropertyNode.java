package androidx.appcompat.widget.wps.fc.hwpf.model;

import a.j;
import androidx.appcompat.widget.wps.fc.util.Internal;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class GenericPropertyNode extends PropertyNode<GenericPropertyNode> {
    public GenericPropertyNode(int i10, int i11, byte[] bArr) {
        super(i10, i11, bArr);
    }

    public byte[] getBytes() {
        return (byte[]) this._buf;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GenericPropertyNode [");
        sb2.append(getStart());
        sb2.append("; ");
        sb2.append(getEnd());
        sb2.append(") ");
        sb2.append(getBytes() != null ? j.j(new StringBuilder(), getBytes().length, " byte(s)") : "null");
        return sb2.toString();
    }
}
