package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.hwpf.model.io.HWPFOutputStream;
import androidx.appcompat.widget.wps.fc.util.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Internal
public class TextPieceTable implements CharIndexTranslator {
    int _cpMin;
    protected ArrayList<TextPiece> _textPieces;
    protected ArrayList<TextPiece> _textPiecesFCOrder;

    public static class FCComparator implements Comparator<TextPiece> {
        private FCComparator() {
        }

        @Override // java.util.Comparator
        public int compare(TextPiece textPiece, TextPiece textPiece2) {
            if (textPiece.getPieceDescriptor().f2524fc > textPiece2.getPieceDescriptor().f2524fc) {
                return 1;
            }
            return textPiece.getPieceDescriptor().f2524fc < textPiece2.getPieceDescriptor().f2524fc ? -1 : 0;
        }
    }

    public TextPieceTable() {
        this._textPieces = new ArrayList<>();
        this._textPiecesFCOrder = new ArrayList<>();
    }

    public TextPieceTable(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        this._textPieces = new ArrayList<>();
        this._textPiecesFCOrder = new ArrayList<>();
        PlexOfCps plexOfCps = new PlexOfCps(bArr2, i10, i11, PieceDescriptor.getSizeInBytes());
        int length = plexOfCps.length();
        PieceDescriptor[] pieceDescriptorArr = new PieceDescriptor[length];
        for (int i13 = 0; i13 < length; i13++) {
            pieceDescriptorArr[i13] = new PieceDescriptor(plexOfCps.getProperty(i13).getBytes(), 0);
        }
        this._cpMin = pieceDescriptorArr[0].getFilePosition() - i12;
        for (int i14 = 0; i14 < length; i14++) {
            int filePosition = pieceDescriptorArr[i14].getFilePosition() - i12;
            if (filePosition < this._cpMin) {
                this._cpMin = filePosition;
            }
        }
        for (int i15 = 0; i15 < length; i15++) {
            int filePosition2 = pieceDescriptorArr[i15].getFilePosition();
            GenericPropertyNode property = plexOfCps.getProperty(i15);
            int start = property.getStart();
            int end = property.getEnd();
            this._textPieces.add(new TextPiece(start, end, bArr, filePosition2, (end - start) * (pieceDescriptorArr[i15].isUnicode() ? 2 : 1), pieceDescriptorArr[i15]));
        }
        Collections.sort(this._textPieces);
        ArrayList<TextPiece> arrayList = new ArrayList<>(this._textPieces);
        this._textPiecesFCOrder = arrayList;
        Collections.sort(arrayList, new FCComparator());
    }

    public void add(TextPiece textPiece) {
        this._textPieces.add(textPiece);
        this._textPiecesFCOrder.add(textPiece);
        Collections.sort(this._textPieces);
        Collections.sort(this._textPiecesFCOrder, new FCComparator());
    }

    public int adjustForInsert(int i10, int i11) {
        int size = this._textPieces.size();
        TextPiece textPiece = this._textPieces.get(i10);
        while (true) {
            textPiece.setEnd(textPiece.getEnd() + i11);
            i10++;
            if (i10 >= size) {
                return i11;
            }
            textPiece = this._textPieces.get(i10);
            textPiece.setStart(textPiece.getStart() + i11);
        }
    }

    public boolean equals(Object obj) {
        TextPieceTable textPieceTable = (TextPieceTable) obj;
        int size = textPieceTable._textPieces.size();
        if (size != this._textPieces.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!textPieceTable._textPieces.get(i10).equals(this._textPieces.get(i10))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.CharIndexTranslator
    public int getByteIndex(int i10) {
        int filePosition = 0;
        for (TextPiece textPiece : this._textPieces) {
            if (i10 >= textPiece.getEnd()) {
                filePosition = textPiece.getPieceDescriptor().getFilePosition() + ((textPiece.getEnd() - textPiece.getStart()) * (textPiece.isUnicode() ? 2 : 1));
                if (i10 == textPiece.getEnd()) {
                    return filePosition;
                }
            } else if (i10 < textPiece.getEnd()) {
                return ((i10 - textPiece.getStart()) * (textPiece.isUnicode() ? 2 : 1)) + textPiece.getPieceDescriptor().getFilePosition();
            }
        }
        return filePosition;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.CharIndexTranslator
    public int getCharIndex(int i10) {
        return getCharIndex(i10, 0);
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.CharIndexTranslator
    public int getCharIndex(int i10, int i11) {
        int iLookIndexForward = lookIndexForward(i10);
        int i12 = 0;
        for (TextPiece textPiece : this._textPieces) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            int iBytesLength = textPiece.bytesLength();
            int i13 = filePosition + iBytesLength;
            if (iLookIndexForward >= filePosition && iLookIndexForward <= i13) {
                iBytesLength = (iLookIndexForward <= filePosition || iLookIndexForward >= i13) ? iBytesLength - (i13 - iLookIndexForward) : iLookIndexForward - filePosition;
            }
            i12 = textPiece.isUnicode() ? (iBytesLength / 2) + i12 : i12 + iBytesLength;
            if (iLookIndexForward >= filePosition && iLookIndexForward <= i13 && i12 >= i11) {
                break;
            }
        }
        return i12;
    }

    public int getCpMin() {
        return this._cpMin;
    }

    public StringBuilder getText() {
        System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        for (TextPiece textPiece : this._textPieces) {
            String string = textPiece.getStringBuilder().toString();
            int length = string.length();
            textPiece.getEnd();
            textPiece.getStart();
            sb2.replace(textPiece.getStart(), textPiece.getStart() + length, string);
        }
        return sb2;
    }

    public List<TextPiece> getTextPieces() {
        return this._textPieces;
    }

    public int hashCode() {
        return this._textPieces.size();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.CharIndexTranslator
    public boolean isIndexInTable(int i10) {
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 <= textPiece.bytesLength() + filePosition) {
                return filePosition <= i10;
            }
        }
        return false;
    }

    public boolean isIndexInTable(int i10, int i11) {
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 < textPiece.bytesLength() + filePosition) {
                return Math.max(i10, filePosition) < Math.min(i11, textPiece.bytesLength() + filePosition);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.CharIndexTranslator
    public int lookIndexBackward(int i10) {
        int iBytesLength = 0;
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 <= textPiece.bytesLength() + filePosition) {
                return filePosition > i10 ? iBytesLength : i10;
            }
            iBytesLength = textPiece.bytesLength() + filePosition;
        }
        return i10;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.model.CharIndexTranslator
    public int lookIndexForward(int i10) {
        for (TextPiece textPiece : this._textPiecesFCOrder) {
            int filePosition = textPiece.getPieceDescriptor().getFilePosition();
            if (i10 < textPiece.bytesLength() + filePosition) {
                return filePosition > i10 ? filePosition : i10;
            }
        }
        return i10;
    }

    public byte[] writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        PlexOfCps plexOfCps = new PlexOfCps(PieceDescriptor.getSizeInBytes());
        int size = this._textPieces.size();
        for (int i10 = 0; i10 < size; i10++) {
            TextPiece textPiece = this._textPieces.get(i10);
            PieceDescriptor pieceDescriptor = textPiece.getPieceDescriptor();
            int offset = hWPFOutputStream.getOffset() % 512;
            if (offset != 0) {
                hWPFOutputStream.write(new byte[512 - offset]);
            }
            pieceDescriptor.setFilePosition(hWPFOutputStream.getOffset());
            hWPFOutputStream.write(textPiece.getRawBytes());
            plexOfCps.addProperty(new GenericPropertyNode(textPiece.getStart(), textPiece.getEnd(), pieceDescriptor.toByteArray()));
        }
        return plexOfCps.toByteArray();
    }
}
