package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Table extends Range {
    private ArrayList<TableRow> _rows;
    private boolean _rowsFound;
    private int _tableLevel;

    public Table(int i10, int i11, Range range, int i12) {
        super(i10, i11, range);
        this._rowsFound = false;
        this._tableLevel = i12;
        initRows();
    }

    private void initRows() {
        if (this._rowsFound) {
            return;
        }
        this._rows = new ArrayList<>();
        int iNumParagraphs = numParagraphs();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iNumParagraphs) {
            Paragraph paragraph = getParagraph(i11);
            Paragraph paragraph2 = getParagraph(i10);
            i10++;
            if (paragraph2.isTableRowEnd() && paragraph2.getTableLevel() == this._tableLevel) {
                this._rows.add(new TableRow(paragraph.getStartOffset(), paragraph2.getEndOffset(), this, this._tableLevel));
                i11 = i10;
            }
        }
        this._rowsFound = true;
    }

    public TableRow getRow(int i10) {
        initRows();
        return this._rows.get(i10);
    }

    public int getTableLevel() {
        return this._tableLevel;
    }

    public int numRows() {
        initRows();
        return this._rows.size();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range
    public void reset() {
        this._rowsFound = false;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range
    public int type() {
        return 5;
    }
}
