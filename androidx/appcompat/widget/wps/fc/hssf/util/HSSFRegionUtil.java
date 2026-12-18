package androidx.appcompat.widget.wps.fc.hssf.util;

import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFSheet;
import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFWorkbook;
import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;
import androidx.appcompat.widget.wps.fc.ss.util.RegionUtil;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFRegionUtil {
    private HSSFRegionUtil() {
    }

    public static void setBorderBottom(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderBottom(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderBottom(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderBottom(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderLeft(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderLeft(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderLeft(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderLeft(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderRight(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderRight(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderRight(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderRight(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderTop(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBorderTop(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setBorderTop(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBorderTop(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setBottomBorderColor(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setBottomBorderColor(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setBottomBorderColor(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setBottomBorderColor(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setLeftBorderColor(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setLeftBorderColor(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setLeftBorderColor(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setLeftBorderColor(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setRightBorderColor(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setRightBorderColor(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setRightBorderColor(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setRightBorderColor(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    public static void setTopBorderColor(int i10, HSSFCellRangeAddress hSSFCellRangeAddress, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        RegionUtil.setTopBorderColor(i10, hSSFCellRangeAddress, hSSFSheet, hSSFWorkbook);
    }

    public static void setTopBorderColor(short s10, androidx.appcompat.widget.wps.fc.ss.util.Region region, HSSFSheet hSSFSheet, HSSFWorkbook hSSFWorkbook) {
        setTopBorderColor(s10, toCRA(region), hSSFSheet, hSSFWorkbook);
    }

    private static HSSFCellRangeAddress toCRA(androidx.appcompat.widget.wps.fc.ss.util.Region region) {
        return androidx.appcompat.widget.wps.fc.ss.util.Region.convertToCellRangeAddress(region);
    }
}
