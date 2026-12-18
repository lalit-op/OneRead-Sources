package androidx.appcompat.widget.wps.fc.hwpf.model;

import a.i;
import androidx.appcompat.widget.wps.fc.hwpf.model.BytePropertyNode;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class BytePropertyNode<T extends BytePropertyNode<T>> extends PropertyNode<T> {
    private final int endBytes;
    private final int startBytes;

    public BytePropertyNode(int i10, int i11, CharIndexTranslator charIndexTranslator, Object obj) {
        super(charIndexTranslator.getCharIndex(i10), charIndexTranslator.getCharIndex(i11, charIndexTranslator.getCharIndex(i10)), obj);
        if (i10 > i11) {
            throw new IllegalArgumentException(i.h("fcStart (", i10, ") > fcEnd (", i11, ")"));
        }
        this.startBytes = i10;
        this.endBytes = i11;
    }

    @Deprecated
    public int getEndBytes() {
        return this.endBytes;
    }

    @Deprecated
    public int getStartBytes() {
        return this.startBytes;
    }

    public BytePropertyNode(int i10, int i11, Object obj) {
        super(i10, i11, obj);
        if (i10 > i11) {
            throw new IllegalArgumentException(i.h("charStart (", i10, ") > charEnd (", i11, ")"));
        }
        this.startBytes = -1;
        this.endBytes = -1;
    }
}
