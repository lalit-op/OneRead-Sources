package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.HyperlinkRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink;

/* JADX INFO: loaded from: classes.dex */
public class HSSFHyperlink implements IHyperlink {
    public static final int LINK_DOCUMENT = 2;
    public static final int LINK_EMAIL = 3;
    public static final int LINK_FILE = 4;
    public static final int LINK_URL = 1;
    protected int link_type;
    protected HyperlinkRecord record;

    public HSSFHyperlink(int i10) {
        this.record = null;
        this.link_type = i10;
        HyperlinkRecord hyperlinkRecord = new HyperlinkRecord();
        this.record = hyperlinkRecord;
        if (i10 != 1) {
            if (i10 == 2) {
                hyperlinkRecord.newDocumentLink();
                return;
            } else if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                hyperlinkRecord.newFileLink();
                return;
            }
        }
        hyperlinkRecord.newUrlLink();
    }

    public HSSFHyperlink(HyperlinkRecord hyperlinkRecord) {
        this.record = hyperlinkRecord;
        this.link_type = hyperlinkRecord.isFileLink() ? 4 : hyperlinkRecord.isDocumentLink() ? 2 : (hyperlinkRecord.getAddress() == null || !hyperlinkRecord.getAddress().startsWith("mailto:")) ? 1 : 3;
    }

    @Override // androidx.appcompat.widget.wps.fc.usermodel.Hyperlink
    public String getAddress() {
        return this.record.getAddress();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public int getFirstColumn() {
        return this.record.getFirstColumn();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public int getFirstRow() {
        return this.record.getFirstRow();
    }

    @Override // androidx.appcompat.widget.wps.fc.usermodel.Hyperlink
    public String getLabel() {
        return this.record.getLabel();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public int getLastColumn() {
        return this.record.getLastColumn();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public int getLastRow() {
        return this.record.getLastRow();
    }

    public String getShortFilename() {
        return this.record.getShortFilename();
    }

    public String getTextMark() {
        return this.record.getTextMark();
    }

    @Override // androidx.appcompat.widget.wps.fc.usermodel.Hyperlink
    public int getType() {
        return this.link_type;
    }

    @Override // androidx.appcompat.widget.wps.fc.usermodel.Hyperlink
    public void setAddress(String str) {
        this.record.setAddress(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public void setFirstColumn(int i10) {
        this.record.setFirstColumn((short) i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public void setFirstRow(int i10) {
        this.record.setFirstRow(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.usermodel.Hyperlink
    public void setLabel(String str) {
        this.record.setLabel(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public void setLastColumn(int i10) {
        this.record.setLastColumn((short) i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.IHyperlink
    public void setLastRow(int i10) {
        this.record.setLastRow(i10);
    }

    public void setShortFilename(String str) {
        this.record.setShortFilename(str);
    }

    public void setTextMark(String str) {
        this.record.setTextMark(str);
    }
}
