package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.CFRuleRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFBorderFormatting implements BorderFormatting {
    private final androidx.appcompat.widget.wps.fc.hssf.record.cf.BorderFormatting borderFormatting;
    private final CFRuleRecord cfRuleRecord;

    public HSSFBorderFormatting(CFRuleRecord cFRuleRecord) {
        this.cfRuleRecord = cFRuleRecord;
        this.borderFormatting = cFRuleRecord.getBorderFormatting();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getBorderBottom() {
        return (short) this.borderFormatting.getBorderBottom();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getBorderDiagonal() {
        return (short) this.borderFormatting.getBorderDiagonal();
    }

    public androidx.appcompat.widget.wps.fc.hssf.record.cf.BorderFormatting getBorderFormattingBlock() {
        return this.borderFormatting;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getBorderLeft() {
        return (short) this.borderFormatting.getBorderLeft();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getBorderRight() {
        return (short) this.borderFormatting.getBorderRight();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getBorderTop() {
        return (short) this.borderFormatting.getBorderTop();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getBottomBorderColor() {
        return (short) this.borderFormatting.getBottomBorderColor();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getDiagonalBorderColor() {
        return (short) this.borderFormatting.getDiagonalBorderColor();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getLeftBorderColor() {
        return (short) this.borderFormatting.getLeftBorderColor();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getRightBorderColor() {
        return (short) this.borderFormatting.getRightBorderColor();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public short getTopBorderColor() {
        return (short) this.borderFormatting.getTopBorderColor();
    }

    public boolean isBackwardDiagonalOn() {
        return this.borderFormatting.isBackwardDiagonalOn();
    }

    public boolean isForwardDiagonalOn() {
        return this.borderFormatting.isForwardDiagonalOn();
    }

    public void setBackwardDiagonalOn(boolean z10) {
        this.borderFormatting.setBackwardDiagonalOn(z10);
        if (z10) {
            this.cfRuleRecord.setTopLeftBottomRightBorderModified(z10);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setBorderBottom(short s10) {
        this.borderFormatting.setBorderBottom(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setBottomBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setBorderDiagonal(short s10) {
        this.borderFormatting.setBorderDiagonal(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setBottomLeftTopRightBorderModified(true);
            this.cfRuleRecord.setTopLeftBottomRightBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setBorderLeft(short s10) {
        this.borderFormatting.setBorderLeft(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setLeftBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setBorderRight(short s10) {
        this.borderFormatting.setBorderRight(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setRightBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setBorderTop(short s10) {
        this.borderFormatting.setBorderTop(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setTopBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setBottomBorderColor(short s10) {
        this.borderFormatting.setBottomBorderColor(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setBottomBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setDiagonalBorderColor(short s10) {
        this.borderFormatting.setDiagonalBorderColor(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setBottomLeftTopRightBorderModified(true);
            this.cfRuleRecord.setTopLeftBottomRightBorderModified(true);
        }
    }

    public void setForwardDiagonalOn(boolean z10) {
        this.borderFormatting.setForwardDiagonalOn(z10);
        if (z10) {
            this.cfRuleRecord.setBottomLeftTopRightBorderModified(z10);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setLeftBorderColor(short s10) {
        this.borderFormatting.setLeftBorderColor(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setLeftBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setRightBorderColor(short s10) {
        this.borderFormatting.setRightBorderColor(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setRightBorderModified(true);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.BorderFormatting
    public void setTopBorderColor(short s10) {
        this.borderFormatting.setTopBorderColor(s10);
        if (s10 != 0) {
            this.cfRuleRecord.setTopBorderModified(true);
        }
    }
}
