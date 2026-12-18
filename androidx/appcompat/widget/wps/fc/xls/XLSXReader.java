package androidx.appcompat.widget.wps.fc.xls;

import a.a;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipCollection;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.xls.Reader.WorkbookReader;
import androidx.appcompat.widget.wps.fc.xls.Reader.shared.StyleReader;
import androidx.appcompat.widget.wps.fc.xls.Reader.shared.ThemeColorReader;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.StopReaderError;
import androidx.appcompat.widget.wps.system.c;
import androidx.appcompat.widget.wps.system.g;
import com.google.ads.ADRequestList;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import n2.e;
import q2.b;

/* JADX INFO: loaded from: classes.dex */
public class XLSXReader extends SSReader {
    private e book;
    private String filePath;
    private String key;
    private PackagePart packagePart;
    private boolean searched;
    private int sharedStringIndex;
    private ZipPackage zipPackage;

    public class SearchSharedStringSaxHandler implements ElementHandler {
        public SearchSharedStringSaxHandler() {
        }

        /* JADX WARN: Code duplicated, block: B:17:0x006e  */
        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (((c) XLSXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            if (current.getName().equals("si")) {
                Element element = current.element("t");
                if (element == null) {
                    Iterator itElementIterator = current.elementIterator(ADRequestList.ORDER_R);
                    String string = "";
                    while (itElementIterator.hasNext()) {
                        Element element2 = (Element) itElementIterator.next();
                        StringBuilder sbH = a.h(string);
                        sbH.append(element2.element("t").getText());
                        string = sbH.toString();
                    }
                    if (string.toLowerCase().contains(XLSXReader.this.key)) {
                        XLSXReader.this.searched = true;
                    }
                } else if (element.getText().toLowerCase().contains(XLSXReader.this.key)) {
                    XLSXReader.this.searched = true;
                }
            }
            current.detach();
            if (XLSXReader.this.searched) {
                throw new StopReaderError("stop");
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public class SharedStringSaxHandler implements ElementHandler {
        public SharedStringSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (((c) XLSXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            if (current.getName().equals("si")) {
                Element element = current.element("t");
                if (element != null) {
                    e eVar = XLSXReader.this.book;
                    int i10 = XLSXReader.this.sharedStringIndex;
                    eVar.f14702h.put(Integer.valueOf(i10), element.getText());
                } else {
                    XLSXReader.this.book.f14702h.put(Integer.valueOf(XLSXReader.this.sharedStringIndex), current);
                }
                XLSXReader.access$108(XLSXReader.this);
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public XLSXReader(g gVar, String str) {
        this.control = gVar;
        this.filePath = str;
    }

    public static /* synthetic */ int access$108(XLSXReader xLSXReader) {
        int i10 = xLSXReader.sharedStringIndex;
        xLSXReader.sharedStringIndex = i10 + 1;
        return i10;
    }

    private void getPaletteColor() {
        b bVar = new b();
        int i10 = 8;
        byte[] bArrA = bVar.a(8);
        while (bArrA != null) {
            int i11 = i10 + 1;
            this.book.b(i10, a0.b.q(bArrA[0], bArrA[1], bArrA[2]));
            bArrA = bVar.a(i11);
            i10 = i11;
        }
        ArrayList arrayList = bVar.f15386a;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    private void getSharedString(PackagePart packagePart) {
        PackageRelationshipCollection relationshipsByType = packagePart.getRelationshipsByType(PackageRelationshipTypes.SHAREDSTRINGS_PART);
        if (relationshipsByType.size() <= 0) {
            return;
        }
        PackagePart part = this.zipPackage.getPart(relationshipsByType.getRelationship(0).getTargetURI());
        this.sharedStringIndex = 0;
        SAXReader sAXReader = new SAXReader();
        try {
            sAXReader.addHandler("/sst/si", new SharedStringSaxHandler());
            InputStream inputStream = part.getInputStream();
            sAXReader.read(inputStream);
            inputStream.close();
        } finally {
            sAXReader.resetHandlers();
        }
    }

    private void getStyles(PackagePart packagePart) {
        if (packagePart.getRelationshipsByType(PackageRelationshipTypes.STYLE_PART).size() <= 0) {
            return;
        }
        StyleReader.instance().getWorkBookStyle(this.zipPackage.getPart(packagePart.getRelationshipsByType(PackageRelationshipTypes.STYLE_PART).getRelationship(0).getTargetURI()), this.book, this);
    }

    private void getThemeColor(PackagePart packagePart) throws IOException {
        if (packagePart.getRelationshipsByType(PackageRelationshipTypes.THEME_PART).size() <= 0) {
            return;
        }
        ThemeColorReader.instance().getThemeColor(this.zipPackage.getPart(packagePart.getRelationshipsByType(PackageRelationshipTypes.THEME_PART).getRelationship(0).getTargetURI()), this.book);
    }

    private void getWorkBookSharedObjects() throws IOException {
        getPaletteColor();
        getThemeColor(this.packagePart);
        getStyles(this.packagePart);
        getSharedString(this.packagePart);
    }

    private void initPackagePart() throws Exception {
        PackageRelationship relationship = this.zipPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0);
        if (!relationship.getTargetURI().toString().equals("/xl/workbook.xml")) {
            throw new Exception("Format error");
        }
        this.packagePart = this.zipPackage.getPart(relationship);
    }

    private void processWorkbook() throws IOException {
        getWorkBookSharedObjects();
        WorkbookReader.instance().read(this.zipPackage, this.packagePart, this.book, this);
    }

    private boolean searchContent_SharedString(PackagePart packagePart, String str) {
        PackageRelationshipCollection relationshipsByType = packagePart.getRelationshipsByType(PackageRelationshipTypes.SHAREDSTRINGS_PART);
        if (relationshipsByType.size() <= 0) {
            return false;
        }
        PackagePart part = this.zipPackage.getPart(relationshipsByType.getRelationship(0).getTargetURI());
        this.key = str;
        this.searched = false;
        SAXReader sAXReader = new SAXReader();
        try {
            sAXReader.addHandler("/sst/si", new SearchSharedStringSaxHandler());
            InputStream inputStream = part.getInputStream();
            sAXReader.read(inputStream);
            inputStream.close();
            return this.searched;
        } catch (StopReaderError unused) {
            return true;
        } finally {
            sAXReader.resetHandlers();
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        super.dispose();
        this.filePath = null;
        this.book = null;
        this.zipPackage = null;
        this.packagePart = null;
        this.key = null;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() throws Exception {
        this.book = new e(false);
        this.zipPackage = new ZipPackage(this.filePath);
        initPackagePart();
        processWorkbook();
        return this.book;
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) {
        String lowerCase = str.toLowerCase();
        ZipPackage zipPackage = new ZipPackage(file.getAbsolutePath());
        this.zipPackage = zipPackage;
        PackagePart part = this.zipPackage.getPart(zipPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0));
        this.packagePart = part;
        boolean zSearchContent = searchContent_SharedString(part, lowerCase) ? true : WorkbookReader.instance().searchContent(this.zipPackage, this, this.packagePart, lowerCase);
        dispose();
        return zSearchContent;
    }
}
