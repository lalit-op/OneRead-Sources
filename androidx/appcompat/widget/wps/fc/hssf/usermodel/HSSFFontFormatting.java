package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.CFRuleRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFFontFormatting implements FontFormatting {
    public static final byte U_DOUBLE = 2;
    public static final byte U_DOUBLE_ACCOUNTING = 34;
    public static final byte U_NONE = 0;
    public static final byte U_SINGLE = 1;
    public static final byte U_SINGLE_ACCOUNTING = 33;
    private final androidx.appcompat.widget.wps.fc.hssf.record.cf.FontFormatting fontFormatting;

    public HSSFFontFormatting(CFRuleRecord cFRuleRecord) {
        this.fontFormatting = cFRuleRecord.getFontFormatting();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public short getEscapementType() {
        return this.fontFormatting.getEscapementType();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public short getFontColorIndex() {
        return this.fontFormatting.getFontColorIndex();
    }

    public androidx.appcompat.widget.wps.fc.hssf.record.cf.FontFormatting getFontFormattingBlock() {
        return this.fontFormatting;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public int getFontHeight() {
        return this.fontFormatting.getFontHeight();
    }

    public short getFontWeight() {
        return this.fontFormatting.getFontWeight();
    }

    public byte[] getRawRecord() {
        return this.fontFormatting.getRawRecord();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public short getUnderlineType() {
        return this.fontFormatting.getUnderlineType();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public boolean isBold() {
        return this.fontFormatting.isFontWeightModified() && this.fontFormatting.isBold();
    }

    public boolean isEscapementTypeModified() {
        return this.fontFormatting.isEscapementTypeModified();
    }

    public boolean isFontCancellationModified() {
        return this.fontFormatting.isFontCancellationModified();
    }

    public boolean isFontOutlineModified() {
        return this.fontFormatting.isFontOutlineModified();
    }

    public boolean isFontShadowModified() {
        return this.fontFormatting.isFontShadowModified();
    }

    public boolean isFontStyleModified() {
        return this.fontFormatting.isFontStyleModified();
    }

    public boolean isFontWeightModified() {
        return this.fontFormatting.isFontWeightModified();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public boolean isItalic() {
        return this.fontFormatting.isFontStyleModified() && this.fontFormatting.isItalic();
    }

    public boolean isOutlineOn() {
        return this.fontFormatting.isFontOutlineModified() && this.fontFormatting.isOutlineOn();
    }

    public boolean isShadowOn() {
        return this.fontFormatting.isFontOutlineModified() && this.fontFormatting.isShadowOn();
    }

    public boolean isStruckout() {
        return this.fontFormatting.isFontCancellationModified() && this.fontFormatting.isStruckout();
    }

    public boolean isUnderlineTypeModified() {
        return this.fontFormatting.isUnderlineTypeModified();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public void resetFontStyle() {
        setFontStyle(false, false);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public void setEscapementType(short s10) {
        androidx.appcompat.widget.wps.fc.hssf.record.cf.FontFormatting fontFormatting;
        boolean z10;
        if (s10 != 0) {
            z10 = true;
            if (s10 != 1 && s10 != 2) {
                return;
            }
            this.fontFormatting.setEscapementType(s10);
            fontFormatting = this.fontFormatting;
        } else {
            this.fontFormatting.setEscapementType(s10);
            fontFormatting = this.fontFormatting;
            z10 = false;
        }
        fontFormatting.setEscapementTypeModified(z10);
    }

    public void setEscapementTypeModified(boolean z10) {
        this.fontFormatting.setEscapementTypeModified(z10);
    }

    public void setFontCancellationModified(boolean z10) {
        this.fontFormatting.setFontCancellationModified(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public void setFontColorIndex(short s10) {
        this.fontFormatting.setFontColorIndex(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public void setFontHeight(int i10) {
        this.fontFormatting.setFontHeight(i10);
    }

    public void setFontOutlineModified(boolean z10) {
        this.fontFormatting.setFontOutlineModified(z10);
    }

    public void setFontShadowModified(boolean z10) {
        this.fontFormatting.setFontShadowModified(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public void setFontStyle(boolean z10, boolean z11) {
        boolean z12 = z10 || z11;
        this.fontFormatting.setItalic(z10);
        this.fontFormatting.setBold(z11);
        this.fontFormatting.setFontStyleModified(z12);
        this.fontFormatting.setFontWieghtModified(z12);
    }

    public void setFontStyleModified(boolean z10) {
        this.fontFormatting.setFontStyleModified(z10);
    }

    public void setOutline(boolean z10) {
        this.fontFormatting.setOutline(z10);
        this.fontFormatting.setFontOutlineModified(z10);
    }

    public void setShadow(boolean z10) {
        this.fontFormatting.setShadow(z10);
        this.fontFormatting.setFontShadowModified(z10);
    }

    public void setStrikeout(boolean z10) {
        this.fontFormatting.setStrikeout(z10);
        this.fontFormatting.setFontCancellationModified(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.FontFormatting
    public void setUnderlineType(short s10) {
        if (s10 == 0) {
            this.fontFormatting.setUnderlineType(s10);
            setUnderlineTypeModified(false);
        } else if (s10 == 1 || s10 == 2 || s10 == 33 || s10 == 34) {
            this.fontFormatting.setUnderlineType(s10);
            setUnderlineTypeModified(true);
        }
    }

    public void setUnderlineTypeModified(boolean z10) {
        this.fontFormatting.setUnderlineTypeModified(z10);
    }
}
