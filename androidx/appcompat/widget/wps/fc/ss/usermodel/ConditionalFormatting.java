package androidx.appcompat.widget.wps.fc.ss.usermodel;

import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;

/* JADX INFO: loaded from: classes.dex */
public interface ConditionalFormatting {
    void addRule(ConditionalFormattingRule conditionalFormattingRule);

    HSSFCellRangeAddress[] getFormattingRanges();

    int getNumberOfRules();

    ConditionalFormattingRule getRule(int i10);

    void setRule(int i10, ConditionalFormattingRule conditionalFormattingRule);
}
