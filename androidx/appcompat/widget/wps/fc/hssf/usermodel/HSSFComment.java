package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.hssf.record.NoteRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.TextObjectRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Comment;
import androidx.appcompat.widget.wps.fc.ss.usermodel.RichTextString;

/* JADX INFO: loaded from: classes.dex */
public class HSSFComment extends HSSFTextbox implements Comment {
    private String _author;
    private int _col;
    private NoteRecord _note;
    private int _row;
    private TextObjectRecord _txo;
    private boolean _visible;

    public HSSFComment(EscherContainerRecord escherContainerRecord, HSSFShape hSSFShape, HSSFAnchor hSSFAnchor) {
        super(escherContainerRecord, hSSFShape, hSSFAnchor);
        setShapeType(25);
        setFillColor(134217808, FunctionEval.FunctionID.EXTERNAL_FUNC);
        this._visible = false;
        this._author = "";
    }

    public HSSFComment(NoteRecord noteRecord, TextObjectRecord textObjectRecord) {
        this(null, null, null);
        this._txo = textObjectRecord;
        this._note = noteRecord;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public String getAuthor() {
        return this._author;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public int getColumn() {
        return this._col;
    }

    public NoteRecord getNoteRecord() {
        return this._note;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public int getRow() {
        return this._row;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public /* bridge */ /* synthetic */ RichTextString getString() {
        return super.getString();
    }

    public TextObjectRecord getTextObjectRecord() {
        return this._txo;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public boolean isVisible() {
        return this._visible;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public void setAuthor(String str) {
        NoteRecord noteRecord = this._note;
        if (noteRecord != null) {
            noteRecord.setAuthor(str);
        }
        this._author = str;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public void setColumn(int i10) {
        NoteRecord noteRecord = this._note;
        if (noteRecord != null) {
            noteRecord.setColumn(i10);
        }
        this._col = i10;
    }

    @Deprecated
    public void setColumn(short s10) {
        setColumn((int) s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public void setRow(int i10) {
        NoteRecord noteRecord = this._note;
        if (noteRecord != null) {
            noteRecord.setRow(i10);
        }
        this._row = i10;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFTextbox, androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public void setString(RichTextString richTextString) {
        HSSFRichTextString hSSFRichTextString = (HSSFRichTextString) richTextString;
        if (hSSFRichTextString.numFormattingRuns() == 0) {
            hSSFRichTextString.applyFont((short) 0);
        }
        TextObjectRecord textObjectRecord = this._txo;
        if (textObjectRecord != null) {
            textObjectRecord.setStr(hSSFRichTextString);
        }
        super.setString(richTextString);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Comment
    public void setVisible(boolean z10) {
        NoteRecord noteRecord = this._note;
        if (noteRecord != null) {
            noteRecord.setFlags(z10 ? (short) 2 : (short) 0);
        }
        this._visible = z10;
    }
}
