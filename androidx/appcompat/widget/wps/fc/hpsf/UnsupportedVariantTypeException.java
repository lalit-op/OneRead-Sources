package androidx.appcompat.widget.wps.fc.hpsf;

import androidx.appcompat.widget.wps.fc.util.HexDump;

/* JADX INFO: loaded from: classes.dex */
public abstract class UnsupportedVariantTypeException extends VariantTypeException {
    public UnsupportedVariantTypeException(long j10, Object obj) {
        super(j10, obj, "HPSF does not yet support the variant type " + j10 + " (" + Variant.getVariantName(j10) + ", " + HexDump.toHex(j10) + "). If you want support for this variant type in one of the next POI releases please submit a request for enhancement (RFE) to <http://issues.apache.org/bugzilla/>! Thank you!");
    }
}
