package androidx.appcompat.widget.wps.fc.util;

import androidx.appcompat.widget.wps.fc.hssf.usermodel.HSSFWorkbook;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public class DrawingDump {
    public static void main(String[] strArr) {
        HSSFWorkbook hSSFWorkbook = new HSSFWorkbook(new POIFSFileSystem(new FileInputStream(strArr[0])));
        System.out.println("Drawing group:");
        hSSFWorkbook.dumpDrawingGroupRecords(true);
        for (int i10 = 1; i10 <= hSSFWorkbook.getNumberOfSheets(); i10++) {
            System.out.println("Sheet " + i10 + ":");
            hSSFWorkbook.getSheetAt(i10 + (-1)).dumpDrawingRecords(true);
        }
    }
}
