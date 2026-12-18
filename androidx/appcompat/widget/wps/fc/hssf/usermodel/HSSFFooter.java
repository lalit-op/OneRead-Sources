package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.FooterRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.PageSettingsBlock;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Footer;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFFooter extends HeaderFooter implements Footer {
    private final PageSettingsBlock _psb;

    public HSSFFooter(PageSettingsBlock pageSettingsBlock) {
        this._psb = pageSettingsBlock;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HeaderFooter
    public String getRawText() {
        FooterRecord footer = this._psb.getFooter();
        return footer == null ? "" : footer.getText();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.usermodel.HeaderFooter
    public void setHeaderFooterText(String str) {
        FooterRecord footer = this._psb.getFooter();
        if (footer != null) {
            footer.setText(str);
        } else {
            this._psb.setFooter(new FooterRecord(str));
        }
    }
}
