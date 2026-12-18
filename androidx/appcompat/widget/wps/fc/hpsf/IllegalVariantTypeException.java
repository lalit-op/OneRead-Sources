package androidx.appcompat.widget.wps.fc.hpsf;

import androidx.appcompat.widget.wps.fc.util.HexDump;

/* JADX INFO: loaded from: classes.dex */
public class IllegalVariantTypeException extends VariantTypeException {
    public IllegalVariantTypeException(long j10, Object obj) {
        this(j10, obj, "The variant type " + j10 + " (" + Variant.getVariantName(j10) + ", " + HexDump.toHex(j10) + ") is illegal in this context.");
    }

    public IllegalVariantTypeException(long j10, Object obj, String str) {
        super(j10, obj, str);
    }
}
