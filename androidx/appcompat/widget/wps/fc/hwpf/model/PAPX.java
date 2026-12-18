package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.sprm.ParagraphSprmUncompressor;
import androidx.appcompat.widget.wps.fc.hwpf.sprm.SprmBuffer;
import androidx.appcompat.widget.wps.fc.hwpf.sprm.SprmOperation;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.ParagraphProperties;
import androidx.appcompat.widget.wps.fc.util.Internal;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
@Internal
public final class PAPX extends BytePropertyNode<PAPX> {
    private ParagraphHeight _phe;

    @Deprecated
    public PAPX(int i10, int i11, CharIndexTranslator charIndexTranslator, SprmBuffer sprmBuffer, byte[] bArr) {
        super(i10, i11, charIndexTranslator, sprmBuffer);
        this._phe = new ParagraphHeight();
        SprmBuffer sprmBufferFindHuge = findHuge(sprmBuffer, bArr);
        if (sprmBufferFindHuge != null) {
            this._buf = sprmBufferFindHuge;
        }
    }

    public PAPX(int i10, int i11, CharIndexTranslator charIndexTranslator, byte[] bArr, ParagraphHeight paragraphHeight, byte[] bArr2) {
        super(i10, i11, charIndexTranslator, new SprmBuffer(bArr, 2));
        this._phe = paragraphHeight;
        SprmBuffer sprmBufferFindHuge = findHuge(new SprmBuffer(bArr, 2), bArr2);
        if (sprmBufferFindHuge != null) {
            this._buf = sprmBufferFindHuge;
        }
    }

    public PAPX(int i10, int i11, SprmBuffer sprmBuffer) {
        super(i10, i11, sprmBuffer);
        this._phe = new ParagraphHeight();
    }

    public PAPX(int i10, int i11, byte[] bArr, ParagraphHeight paragraphHeight, byte[] bArr2) {
        super(i10, i11, new SprmBuffer(bArr, 2));
        this._phe = paragraphHeight;
        SprmBuffer sprmBufferFindHuge = findHuge(new SprmBuffer(bArr, 2), bArr2);
        if (sprmBufferFindHuge != null) {
            this._buf = sprmBufferFindHuge;
        }
    }

    private SprmBuffer findHuge(SprmBuffer sprmBuffer, byte[] bArr) {
        byte[] byteArray = sprmBuffer.toByteArray();
        if (byteArray.length != 8 || bArr == null) {
            return null;
        }
        SprmOperation sprmOperation = new SprmOperation(byteArray, 2);
        if ((sprmOperation.getOperation() != 69 && sprmOperation.getOperation() != 70) || sprmOperation.getSizeCode() != 3) {
            return null;
        }
        int operand = sprmOperation.getOperand();
        if (operand + 1 >= bArr.length) {
            return null;
        }
        short s10 = LittleEndian.getShort(bArr, operand);
        if (operand + s10 >= bArr.length) {
            return null;
        }
        byte[] bArr2 = new byte[s10 + 2];
        bArr2[0] = byteArray[0];
        bArr2[1] = byteArray[1];
        System.arraycopy(bArr, operand + 2, bArr2, 2, s10);
        return new SprmBuffer(bArr2, 2);
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.PropertyNode
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return this._phe.equals(((PAPX) obj)._phe);
        }
        return false;
    }

    public byte[] getGrpprl() {
        return ((SprmBuffer) this._buf).toByteArray();
    }

    public short getIstd() {
        byte[] grpprl = getGrpprl();
        if (grpprl.length == 0) {
            return (short) 0;
        }
        return grpprl.length == 1 ? (short) LittleEndian.getUnsignedByte(grpprl, 0) : LittleEndian.getShort(grpprl);
    }

    public ParagraphHeight getParagraphHeight() {
        return this._phe;
    }

    public ParagraphProperties getParagraphProperties(StyleSheet styleSheet) {
        return styleSheet == null ? new ParagraphProperties() : ParagraphSprmUncompressor.uncompressPAP(styleSheet.getParagraphStyle(getIstd()), getGrpprl(), 2);
    }

    public SprmBuffer getSprmBuf() {
        return (SprmBuffer) this._buf;
    }

    public String toString() {
        return "PAPX from " + getStart() + " to " + getEnd() + " (in bytes " + getStartBytes() + " to " + getEndBytes() + ")";
    }
}
