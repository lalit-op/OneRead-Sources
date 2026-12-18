package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.CFRecordsAggregate;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormatting;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormattingRule;
import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;
import androidx.appcompat.widget.wps.fc.ss.util.Region;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFConditionalFormatting implements ConditionalFormatting {
    private final HSSFWorkbook _workbook;
    private final CFRecordsAggregate cfAggregate;

    public HSSFConditionalFormatting(HSSFWorkbook hSSFWorkbook, CFRecordsAggregate cFRecordsAggregate) {
        if (hSSFWorkbook == null) {
            throw new IllegalArgumentException("workbook must not be null");
        }
        if (cFRecordsAggregate == null) {
            throw new IllegalArgumentException("cfAggregate must not be null");
        }
        this._workbook = hSSFWorkbook;
        this.cfAggregate = cFRecordsAggregate;
    }

    public void addRule(HSSFConditionalFormattingRule hSSFConditionalFormattingRule) {
        this.cfAggregate.addRule(hSSFConditionalFormattingRule.getCfRuleRecord());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormatting
    public void addRule(ConditionalFormattingRule conditionalFormattingRule) {
        addRule((HSSFConditionalFormattingRule) conditionalFormattingRule);
    }

    public CFRecordsAggregate getCFRecordsAggregate() {
        return this.cfAggregate;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormatting
    public HSSFCellRangeAddress[] getFormattingRanges() {
        return this.cfAggregate.getHeader().getCellRanges();
    }

    public Region[] getFormattingRegions() {
        return Region.convertCellRangesToRegions(getFormattingRanges());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormatting
    public int getNumberOfRules() {
        return this.cfAggregate.getNumberOfRules();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormatting
    public HSSFConditionalFormattingRule getRule(int i10) {
        return new HSSFConditionalFormattingRule(this._workbook, this.cfAggregate.getRule(i10));
    }

    public void setRule(int i10, HSSFConditionalFormattingRule hSSFConditionalFormattingRule) {
        this.cfAggregate.setRule(i10, hSSFConditionalFormattingRule.getCfRuleRecord());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.ConditionalFormatting
    public void setRule(int i10, ConditionalFormattingRule conditionalFormattingRule) {
        setRule(i10, (HSSFConditionalFormattingRule) conditionalFormattingRule);
    }

    public String toString() {
        return this.cfAggregate.toString();
    }
}
