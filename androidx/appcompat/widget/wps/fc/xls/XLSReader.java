package androidx.appcompat.widget.wps.fc.xls;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalSheet;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.model.RecordStream;
import androidx.appcompat.widget.wps.fc.hssf.record.BoolErrRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.NumberRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordFactory;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryNode;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.g;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import m2.a;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public class XLSReader extends SSReader {
    private String filePath;

    public XLSReader(g gVar, String str) {
        this.control = gVar;
        this.filePath = str;
    }

    private void checkAbortReader() {
        if (this.abortReader) {
            throw new AbortReaderError("abort Reader");
        }
    }

    private boolean search_Cell(CellValueRecordInterface cellValueRecordInterface, String str) {
        String strValueOf;
        String strValueOf2;
        short sL = (short) a.l(cellValueRecordInterface);
        if (sL != 0) {
            if (sL == 4) {
                strValueOf2 = String.valueOf(((BoolErrRecord) cellValueRecordInterface).getBooleanValue());
            } else {
                if (sL != 5) {
                    return false;
                }
                strValueOf2 = ErrorEval.getText(((BoolErrRecord) cellValueRecordInterface).getErrorValue());
            }
            strValueOf = strValueOf2.toLowerCase();
        } else {
            strValueOf = String.valueOf(((NumberRecord) cellValueRecordInterface).getValue());
        }
        return strValueOf.contains(str);
    }

    private boolean search_Sheet(InternalSheet internalSheet, String str) {
        Iterator<CellValueRecordInterface> cellValueIterator = internalSheet.getCellValueIterator();
        while (cellValueIterator.hasNext()) {
            CellValueRecordInterface next = cellValueIterator.next();
            checkAbortReader();
            if (search_Cell(next, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        super.dispose();
        this.filePath = null;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() {
        return new e(new FileInputStream(this.filePath), this);
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) {
        try {
            String lowerCase = str.toLowerCase();
            DirectoryNode root = new POIFSFileSystem(new FileInputStream(file.getAbsolutePath())).getRoot();
            List<Record> listCreateRecords = RecordFactory.createRecords(root.createDocumentInputStream(e.q(root)), this);
            InternalWorkbook internalWorkbookCreateWorkbook = InternalWorkbook.createWorkbook(listCreateRecords, this);
            int numSheets = internalWorkbookCreateWorkbook.getNumSheets();
            int i10 = 0;
            while (i10 < numSheets) {
                int i11 = i10 + 1;
                if (internalWorkbookCreateWorkbook.getSheetName(i10).toLowerCase().contains(lowerCase)) {
                    return true;
                }
                i10 = i11;
            }
            int sSTUniqueStringSize = internalWorkbookCreateWorkbook.getSSTUniqueStringSize();
            for (int i12 = 0; i12 < sSTUniqueStringSize; i12++) {
                checkAbortReader();
                if (internalWorkbookCreateWorkbook.getSSTString(i12).getString().toLowerCase().contains(lowerCase)) {
                    return true;
                }
            }
            RecordStream recordStream = new RecordStream(listCreateRecords, internalWorkbookCreateWorkbook.getNumRecords());
            while (recordStream.hasNext()) {
                if (search_Sheet(InternalSheet.createSheet(recordStream, this), lowerCase)) {
                    return true;
                }
            }
            for (int i13 = 0; i13 < internalWorkbookCreateWorkbook.getNumNames(); i13++) {
                if (internalWorkbookCreateWorkbook.getNameRecord(i13).getNameText().toLowerCase().contains(lowerCase)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }
}
