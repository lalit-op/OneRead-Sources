package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.PrintSetupRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup;

/* JADX INFO: loaded from: classes.dex */
public class HSSFPrintSetup implements PrintSetup {
    PrintSetupRecord printSetupRecord;

    public HSSFPrintSetup(PrintSetupRecord printSetupRecord) {
        this.printSetupRecord = printSetupRecord;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getCopies() {
        return this.printSetupRecord.getCopies();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getDraft() {
        return this.printSetupRecord.getDraft();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getFitHeight() {
        return this.printSetupRecord.getFitHeight();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getFitWidth() {
        return this.printSetupRecord.getFitWidth();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public double getFooterMargin() {
        return this.printSetupRecord.getFooterMargin();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getHResolution() {
        return this.printSetupRecord.getHResolution();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public double getHeaderMargin() {
        return this.printSetupRecord.getHeaderMargin();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getLandscape() {
        return !this.printSetupRecord.getLandscape();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getLeftToRight() {
        return this.printSetupRecord.getLeftToRight();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getNoColor() {
        return this.printSetupRecord.getNoColor();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getNoOrientation() {
        return this.printSetupRecord.getNoOrientation();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getNotes() {
        return this.printSetupRecord.getNotes();
    }

    public short getOptions() {
        return this.printSetupRecord.getOptions();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getPageStart() {
        return this.printSetupRecord.getPageStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getPaperSize() {
        return this.printSetupRecord.getPaperSize();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getScale() {
        return this.printSetupRecord.getScale();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getUsePage() {
        return this.printSetupRecord.getUsePage();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public short getVResolution() {
        return this.printSetupRecord.getVResolution();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public boolean getValidSettings() {
        return this.printSetupRecord.getValidSettings();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setCopies(short s10) {
        this.printSetupRecord.setCopies(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setDraft(boolean z10) {
        this.printSetupRecord.setDraft(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setFitHeight(short s10) {
        this.printSetupRecord.setFitHeight(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setFitWidth(short s10) {
        this.printSetupRecord.setFitWidth(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setFooterMargin(double d) {
        this.printSetupRecord.setFooterMargin(d);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setHResolution(short s10) {
        this.printSetupRecord.setHResolution(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setHeaderMargin(double d) {
        this.printSetupRecord.setHeaderMargin(d);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setLandscape(boolean z10) {
        this.printSetupRecord.setLandscape(!z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setLeftToRight(boolean z10) {
        this.printSetupRecord.setLeftToRight(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setNoColor(boolean z10) {
        this.printSetupRecord.setNoColor(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setNoOrientation(boolean z10) {
        this.printSetupRecord.setNoOrientation(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setNotes(boolean z10) {
        this.printSetupRecord.setNotes(z10);
    }

    public void setOptions(short s10) {
        this.printSetupRecord.setOptions(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setPageStart(short s10) {
        this.printSetupRecord.setPageStart(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setPaperSize(short s10) {
        this.printSetupRecord.setPaperSize(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setScale(short s10) {
        this.printSetupRecord.setScale(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setUsePage(boolean z10) {
        this.printSetupRecord.setUsePage(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setVResolution(short s10) {
        this.printSetupRecord.setVResolution(s10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.PrintSetup
    public void setValidSettings(boolean z10) {
        this.printSetupRecord.setValidSettings(z10);
    }
}
