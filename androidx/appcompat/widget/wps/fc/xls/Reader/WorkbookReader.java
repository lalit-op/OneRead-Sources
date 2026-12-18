package androidx.appcompat.widget.wps.fc.xls.Reader;

import android.os.Message;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipCollection;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.xls.SSReader;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.k;
import androidx.appcompat.widget.wps.system.q;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import n2.d;
import n2.e;

/* JADX INFO: loaded from: classes.dex */
public class WorkbookReader {
    private static final int WINDOWWIDTH = 2;
    private static WorkbookReader reader = new WorkbookReader();
    private e book;
    private PackageRelationshipCollection chartsheetRelCollection;
    private SSReader iReader;
    private Map<Integer, String> sheetIndexList;
    private Map<String, String> sheetNameList;
    private int tempIndex;
    private PackageRelationshipCollection worksheetRelCollection;
    private ZipPackage zipPackage;

    public class SheetThread extends Thread {
        private g control;
        private WorkbookReader reader;
        private int sheetIndex;

        public SheetThread(g gVar, WorkbookReader workbookReader, int i10) {
            this.reader = workbookReader;
            this.sheetIndex = i10;
            this.control = gVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            WorkbookReader workbookReader;
            try {
                try {
                    this.reader.readSheetInSlideWindow(this.control, this.sheetIndex);
                } catch (Exception e4) {
                    this.control.c().c().a(true, e4);
                    workbookReader = this.reader;
                    workbookReader.dispose();
                } catch (OutOfMemoryError e10) {
                    this.control.c().c().a(true, e10);
                    workbookReader = this.reader;
                    workbookReader.dispose();
                }
            } finally {
                this.reader = null;
            }
        }
    }

    public class WorkBookSaxHandler implements ElementHandler {
        public WorkBookSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (WorkbookReader.this.iReader.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            String name = current.getName();
            if (name.equals("sheet")) {
                String strAttributeValue = current.attributeValue(FacebookMediationAdapter.KEY_ID);
                String strAttributeValue2 = current.attributeValue("name");
                WorkbookReader.this.sheetIndexList.put(Integer.valueOf(WorkbookReader.this.tempIndex), strAttributeValue);
                WorkbookReader.this.sheetNameList.put(strAttributeValue, strAttributeValue2);
                WorkbookReader.access$208(WorkbookReader.this);
            } else if (name.equals("workbookPr")) {
                String strAttributeValue3 = current.attributeValue("date1904");
                boolean z10 = false;
                if (strAttributeValue3 != null) {
                    try {
                        try {
                            if (Integer.parseInt(strAttributeValue3) != 0) {
                                z10 = true;
                            }
                        } catch (Exception unused) {
                        }
                    } catch (NumberFormatException unused2) {
                        z10 = Boolean.parseBoolean(strAttributeValue3);
                    }
                }
                WorkbookReader.this.book.f14697b = z10;
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public static /* synthetic */ int access$208(WorkbookReader workbookReader) {
        int i10 = workbookReader.tempIndex;
        workbookReader.tempIndex = i10 + 1;
        return i10;
    }

    private void getSheetsProp(PackagePart packagePart) {
        Map<Integer, String> map = this.sheetIndexList;
        if (map != null) {
            map.clear();
        } else {
            this.sheetIndexList = new HashMap(5);
        }
        Map<String, String> map2 = this.sheetNameList;
        if (map2 != null) {
            map2.clear();
        } else {
            this.sheetNameList = new HashMap(5);
        }
        this.tempIndex = 0;
        SAXReader sAXReader = new SAXReader();
        try {
            WorkBookSaxHandler workBookSaxHandler = new WorkBookSaxHandler();
            sAXReader.addHandler("/workbook/workbookPr", workBookSaxHandler);
            sAXReader.addHandler("/workbook/sheets/sheet", workBookSaxHandler);
            InputStream inputStream = packagePart.getInputStream();
            sAXReader.read(inputStream);
            inputStream.close();
        } finally {
            sAXReader.resetHandlers();
        }
    }

    public static WorkbookReader instance() {
        return reader;
    }

    private void readSheet(g gVar, int i10) throws IOException {
        short s10;
        PackagePart part;
        PackageRelationship relationshipByID = this.worksheetRelCollection.getRelationshipByID(this.sheetIndexList.get(Integer.valueOf(i10)));
        if (relationshipByID == null) {
            relationshipByID = this.chartsheetRelCollection.getRelationshipByID(this.sheetIndexList.get(Integer.valueOf(i10)));
            s10 = 1;
        } else {
            s10 = 0;
        }
        if (relationshipByID == null || (part = this.zipPackage.getPart(relationshipByID.getTargetURI())) == null) {
            return;
        }
        this.book.k(i10).f14683j = s10;
        SheetReader.instance().getSheet(gVar, this.zipPackage, this.book.k(i10), part, this.iReader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readSheetInSlideWindow(g gVar, int i10) {
        int i11;
        int i12;
        e eVar = this.book;
        if (eVar == null) {
            return;
        }
        synchronized (eVar) {
            this.iReader.abortCurrentReading();
            Thread.sleep(50L);
            i11 = i10 - 2;
            int i13 = i11;
            while (true) {
                i12 = i10 + 2;
                if (i13 > i12) {
                    break;
                }
                if (i13 >= 0 && this.book.k(i13) != null && !this.book.k(i13).k()) {
                    this.book.k(i13).o((short) 1);
                }
                i13++;
            }
        }
        synchronized (this.book) {
            if (i10 >= 0) {
                try {
                    if (this.book.k(i10) != null && !this.book.k(i10).k()) {
                        readSheet(gVar, i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            while (i11 <= i12) {
                if (i11 >= 0 && this.book.k(i11) != null && !this.book.k(i11).k()) {
                    readSheet(gVar, i11);
                }
                i11++;
            }
        }
    }

    private boolean searchContent_Sheet(k kVar, PackageRelationship packageRelationship, String str) {
        PackagePart part = this.zipPackage.getPart(packageRelationship.getTargetURI());
        if (part != null) {
            return SheetReader.instance().searchContent(this.zipPackage, kVar, part, str);
        }
        return false;
    }

    private boolean searchContent_SheetName(PackagePart packagePart, String str) throws IOException {
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart.getInputStream();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        Iterator itElementIterator = document.getRootElement().element("sheets").elementIterator();
        while (itElementIterator.hasNext()) {
            if (((Element) itElementIterator.next()).attributeValue("name").toLowerCase().contains(str)) {
                return true;
            }
        }
        return false;
    }

    public void dispose() {
        this.zipPackage = null;
        this.book = null;
        this.iReader = null;
        Map<String, String> map = this.sheetNameList;
        if (map != null) {
            map.clear();
            this.sheetNameList = null;
        }
        Map<Integer, String> map2 = this.sheetIndexList;
        if (map2 != null) {
            map2.clear();
            this.sheetIndexList = null;
        }
        PackageRelationshipCollection packageRelationshipCollection = this.worksheetRelCollection;
        if (packageRelationshipCollection != null) {
            packageRelationshipCollection.clear();
            this.worksheetRelCollection = null;
        }
        PackageRelationshipCollection packageRelationshipCollection2 = this.chartsheetRelCollection;
        if (packageRelationshipCollection2 != null) {
            packageRelationshipCollection2.clear();
            this.chartsheetRelCollection = null;
        }
    }

    public void read(ZipPackage zipPackage, PackagePart packagePart, e eVar, SSReader sSReader) {
        this.zipPackage = zipPackage;
        this.book = eVar;
        this.iReader = sSReader;
        getSheetsProp(packagePart);
        for (int i10 = 0; i10 < this.sheetIndexList.size(); i10++) {
            d dVar = new d();
            dVar.f14675a = eVar;
            dVar.f14686m = this.sheetNameList.get(this.sheetIndexList.get(Integer.valueOf(i10)));
            eVar.f14698c.put(Integer.valueOf(i10), dVar);
        }
        this.worksheetRelCollection = packagePart.getRelationshipsByType(PackageRelationshipTypes.WORKSHEET_PART);
        this.chartsheetRelCollection = packagePart.getRelationshipsByType(PackageRelationshipTypes.CHARTSHEET_PART);
        q qVar = new q(sSReader.getControl(), this) { // from class: androidx.appcompat.widget.wps.fc.xls.Reader.WorkbookReader.1WorkbookReaderHandler
            private g control;
            private WorkbookReader reader;

            {
                this.reader = this;
                this.control = gVar;
            }

            @Override // androidx.appcompat.widget.wps.system.q
            public void handleMessage(Message message) {
                int i11 = message.what;
                if (i11 == 0) {
                    WorkbookReader.this.new SheetThread(this.control, this.reader, ((Integer) message.obj).intValue()).start();
                } else if (i11 == 1 || i11 == 4) {
                    WorkbookReader.this.dispose();
                    this.reader = null;
                }
            }
        };
        eVar.f14696a = qVar;
        Message message = new Message();
        message.what = 0;
        message.obj = 0;
        qVar.handleMessage(message);
    }

    public boolean searchContent(ZipPackage zipPackage, k kVar, PackagePart packagePart, String str) {
        if (searchContent_SheetName(packagePart, str)) {
            return true;
        }
        this.zipPackage = zipPackage;
        this.worksheetRelCollection = packagePart.getRelationshipsByType(PackageRelationshipTypes.WORKSHEET_PART);
        for (int i10 = 0; i10 < this.worksheetRelCollection.size(); i10++) {
            if (searchContent_Sheet(kVar, this.worksheetRelCollection.getRelationship(i10), str)) {
                dispose();
                return true;
            }
        }
        return false;
    }
}
