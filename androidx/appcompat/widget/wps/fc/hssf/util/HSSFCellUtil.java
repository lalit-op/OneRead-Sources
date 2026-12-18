package androidx.appcompat.widget.wps.fc.hssf.util;

import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFCell;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFCellStyle;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFFont;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFRow;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFSheet;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFWorkbook;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFCellUtil {
    private HSSFCellUtil() {
    }

    public static HSSFCell createCell(HSSFRow hSSFRow, int i10, String str) {
        return createCell(hSSFRow, i10, str, null);
    }

    public static HSSFCell createCell(HSSFRow hSSFRow, int i10, String str, HSSFCellStyle hSSFCellStyle) {
        return (HSSFCell) CellUtil.createCell(hSSFRow, i10, str, hSSFCellStyle);
    }

    public static HSSFCell getCell(HSSFRow hSSFRow, int i10) {
        return (HSSFCell) CellUtil.getCell(hSSFRow, i10);
    }

    public static HSSFRow getRow(int i10, HSSFSheet hSSFSheet) {
        return (HSSFRow) CellUtil.getRow(i10, hSSFSheet);
    }

    public static void setAlignment(HSSFCell hSSFCell, HSSFWorkbook hSSFWorkbook, short s10) {
        CellUtil.setAlignment(hSSFCell, hSSFWorkbook, s10);
    }

    public static void setCellStyleProperty(HSSFCell hSSFCell, HSSFWorkbook hSSFWorkbook, String str, Object obj) {
        CellUtil.setCellStyleProperty(hSSFCell, hSSFWorkbook, str, obj);
    }

    public static void setFont(HSSFCell hSSFCell, HSSFWorkbook hSSFWorkbook, HSSFFont hSSFFont) {
        CellUtil.setFont(hSSFCell, hSSFWorkbook, hSSFFont);
    }

    public static HSSFCell translateUnicodeValues(HSSFCell hSSFCell) {
        CellUtil.translateUnicodeValues(hSSFCell);
        return hSSFCell;
    }
}
