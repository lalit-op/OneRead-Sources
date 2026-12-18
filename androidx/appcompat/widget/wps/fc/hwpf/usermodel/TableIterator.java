package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

/* JADX INFO: loaded from: classes.dex */
public final class TableIterator {
    int _index;
    int _levelNum;
    Range _range;

    public TableIterator(Range range) {
        this(range, 1);
    }

    public TableIterator(Range range, int i10) {
        this._range = range;
        this._index = 0;
        this._levelNum = i10;
    }

    public boolean hasNext() {
        int iNumParagraphs = this._range.numParagraphs();
        while (true) {
            int i10 = this._index;
            if (i10 >= iNumParagraphs) {
                return false;
            }
            Paragraph paragraph = this._range.getParagraph(i10);
            if (paragraph.isInTable() && paragraph.getTableLevel() == this._levelNum) {
                return true;
            }
            this._index++;
        }
    }

    public Table next() {
        int i10;
        int iNumParagraphs = this._range.numParagraphs();
        int i11 = this._index;
        while (true) {
            int i12 = this._index;
            if (i12 >= iNumParagraphs) {
                i10 = i11;
                break;
            }
            Paragraph paragraph = this._range.getParagraph(i12);
            if (!paragraph.isInTable() || paragraph.getTableLevel() < this._levelNum) {
                i10 = this._index;
                break;
            }
            this._index++;
        }
        return new Table(this._range.getParagraph(i11).getStartOffset(), this._range.getParagraph(i10 - 1).getEndOffset(), this._range, this._levelNum);
    }
}
