package androidx.appcompat.widget.wps.fc.hwpf.model;

import a.a;
import a.i;
import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import androidx.appcompat.widget.wps.fc.util.Internal;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
@Internal
public class TextPiece extends PropertyNode<TextPiece> {
    private PieceDescriptor _pd;
    private boolean _usesUnicode;

    public TextPiece(int i10, int i11, byte[] bArr, int i12, int i13, PieceDescriptor pieceDescriptor) {
        super(i10, i11, buildInitSB(bArr, i12, i13, pieceDescriptor));
        this._usesUnicode = pieceDescriptor.isUnicode();
        this._pd = pieceDescriptor;
        int length = ((CharSequence) this._buf).length();
        if (i11 - i10 != length) {
            throw new IllegalStateException(j.j(a.j("Told we're for characters ", i10, " -> ", i11, ", but actually covers "), length, " characters!"));
        }
        if (i11 < i10) {
            throw new IllegalStateException(d.c("Told we're of negative size! start=", i10, " end=", i11));
        }
    }

    public TextPiece(int i10, int i11, byte[] bArr, PieceDescriptor pieceDescriptor, int i12) {
        this(i10, i11, bArr, 0, bArr.length, pieceDescriptor);
    }

    private static StringBuilder buildInitSB(byte[] bArr, int i10, int i11, PieceDescriptor pieceDescriptor) {
        try {
            return new StringBuilder(pieceDescriptor.isUnicode() ? new String(bArr, i10, i11, CharEncoding.UTF_16LE) : new String(bArr, i10, i11, "Cp1252"));
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("Your Java is broken! It doesn't know about basic, required character encodings!");
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.PropertyNode
    @Deprecated
    public void adjustForDelete(int i10, int i11) {
        int start = getStart();
        int end = getEnd();
        int i12 = i10 + i11;
        if (i10 <= end && i12 >= start) {
            ((StringBuilder) this._buf).delete(Math.max(start, i10) - start, Math.min(end, i12) - start);
        }
        super.adjustForDelete(i10, i11);
    }

    public int bytesLength() {
        return (getEnd() - getStart()) * (this._usesUnicode ? 2 : 1);
    }

    @Deprecated
    public int characterLength() {
        return getEnd() - getStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.PropertyNode
    public boolean equals(Object obj) {
        if (!limitsAreEqual(obj)) {
            return false;
        }
        TextPiece textPiece = (TextPiece) obj;
        return getStringBuilder().toString().equals(textPiece.getStringBuilder().toString()) && textPiece._usesUnicode == this._usesUnicode && this._pd.equals(textPiece._pd);
    }

    public int getCP() {
        return getStart();
    }

    public PieceDescriptor getPieceDescriptor() {
        return this._pd;
    }

    public byte[] getRawBytes() {
        try {
            return ((CharSequence) this._buf).toString().getBytes(this._usesUnicode ? CharEncoding.UTF_16LE : "Cp1252");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("Your Java is broken! It doesn't know about basic, required character encodings!");
        }
    }

    @Deprecated
    public StringBuffer getStringBuffer() {
        return new StringBuffer(getStringBuilder());
    }

    public StringBuilder getStringBuilder() {
        return (StringBuilder) this._buf;
    }

    public boolean isUnicode() {
        return this._usesUnicode;
    }

    @Deprecated
    public String substring(int i10, int i11) {
        StringBuilder sb2 = (StringBuilder) this._buf;
        if (i10 < 0) {
            throw new StringIndexOutOfBoundsException(d.b("Can't request a substring before 0 - asked for ", i10));
        }
        if (i11 <= sb2.length()) {
            if (i11 >= i10) {
                return sb2.substring(i10, i11);
            }
            throw new StringIndexOutOfBoundsException(i.h("Asked for text from ", i10, " to ", i11, ", which has an end before the start!"));
        }
        StringBuilder sbI = a.i("Index ", i11, " out of range 0 -> ");
        sbI.append(sb2.length());
        throw new StringIndexOutOfBoundsException(sbI.toString());
    }

    public String toString() {
        return "TextPiece from " + getStart() + " to " + getEnd() + " (" + getPieceDescriptor() + ")";
    }
}
