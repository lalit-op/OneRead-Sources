package androidx.appcompat.widget.wps.fc.xls.Reader;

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
import androidx.appcompat.widget.wps.fc.ppt.reader.PictureReader;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.appcompat.widget.wps.fc.xls.Reader.drawing.DrawingReader;
import androidx.appcompat.widget.wps.fc.xls.Reader.table.TableReader;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.StopReaderError;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.k;
import com.google.ads.ADRequestList;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import n2.a;
import n2.b;
import n2.d;
import n2.e;

/* JADX INFO: loaded from: classes.dex */
public class SheetReader {
    private static SheetReader reader = new SheetReader();
    private int defaultColWidth;
    private int defaultRowHeight;
    private k iReader;
    private String key;
    private boolean searched;
    private d sheet;

    public class XLSXSaxHandler implements ElementHandler {
        public XLSXSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            a cell;
            if (SheetReader.this.iReader.isAborted()) {
                return;
            }
            Element current = elementPath.getCurrent();
            String name = current.getName();
            if (name.equals("sheetFormatPr")) {
                if (current.attributeValue("defaultRowHeight") != null) {
                    SheetReader.this.defaultRowHeight = (int) (Double.parseDouble(current.attributeValue("defaultRowHeight")) * ((double) x1.a.f18670f));
                    SheetReader.this.sheet.f14692s = SheetReader.this.defaultRowHeight;
                }
                if (current.attributeValue("defaultColWidth") != null) {
                    SheetReader.this.defaultColWidth = (int) (Double.parseDouble(current.attributeValue("defaultColWidth")) * 6.0d * ((double) x1.a.f18670f));
                    SheetReader.this.sheet.t = SheetReader.this.defaultColWidth;
                }
            } else if (name.equals("col")) {
                SheetReader.this.setColumnProperty(current);
            } else if (name.equals("row")) {
                int i10 = Integer.parseInt(current.attributeValue(ADRequestList.ORDER_R)) - 1;
                if (SheetReader.this.sheet.h(i10) == null) {
                    d dVar = SheetReader.this.sheet;
                    SheetReader sheetReader = SheetReader.this;
                    dVar.a(sheetReader.createRow(current, sheetReader.defaultRowHeight));
                } else {
                    SheetReader sheetReader2 = SheetReader.this;
                    sheetReader2.modifyRow(sheetReader2.sheet.h(i10), current, SheetReader.this.defaultRowHeight);
                }
            } else if (name.equals("c")) {
                String strAttributeValue = current.attributeValue(ADRequestList.ORDER_R);
                int iJ = rb.a.J(strAttributeValue);
                int iB = rb.a.B(strAttributeValue);
                b bVarH = SheetReader.this.sheet.h(iJ);
                if (bVarH != null) {
                    cell = bVarH.e(iB, false);
                } else {
                    bVarH = new b(iB);
                    bVarH.d = iJ;
                    bVarH.f14666a = SheetReader.this.sheet;
                    SheetReader.this.sheet.a(bVarH);
                    cell = null;
                }
                if (cell == null) {
                    cell = CellReader.instance().getCell(SheetReader.this.sheet, current);
                }
                if (cell != null) {
                    cell.f14660a = SheetReader.this.sheet;
                    bVarH.a(cell);
                }
            } else if (name.equals("mergeCell")) {
                SheetReader.this.getSheetMergerdCells(current);
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public class XLSXSearchSaxHandler implements ElementHandler {
        public XLSXSearchSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (SheetReader.this.iReader.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            if (current.getName().equals("c") && CellReader.instance().searchContent(current, SheetReader.this.key)) {
                SheetReader.this.searched = true;
            }
            current.detach();
            if (SheetReader.this.searched) {
                throw new StopReaderError("stop");
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    private void checkTableCell(d dVar) {
        ArrayList arrayList = dVar.x;
        s2.a[] aVarArr = arrayList != null ? (s2.a[]) arrayList.toArray(new s2.a[arrayList.size()]) : null;
        if (aVarArr == null) {
            return;
        }
        for (s2.a aVar : aVarArr) {
            l2.a aVar2 = aVar.f15960a;
            for (int i10 = aVar2.f13709a; i10 <= aVar2.f13711c; i10++) {
                b bVarH = dVar.h(i10);
                if (bVarH == null) {
                    bVarH = new b((aVar2.d - aVar2.f13710b) + 1);
                    bVarH.f14666a = dVar;
                    bVarH.d = i10;
                    bVarH.f14667b = aVar2.f13710b;
                    bVarH.f14668c = aVar2.d;
                    bVarH.f(true);
                    dVar.a(bVarH);
                }
                for (int i11 = aVar2.f13710b; i11 <= aVar2.d; i11++) {
                    a aVarE = bVarH.e(i11, true);
                    if (aVarE == null) {
                        aVarE = new a((short) 3);
                        aVarE.d = i11;
                        aVarE.f14662c = bVarH.d;
                        aVarE.f14660a = dVar;
                        aVarE.f14663e = bVarH.f14669e;
                        bVarH.a(aVarE);
                    }
                    aVarE.f14665g.b((short) 5, aVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b createRow(Element element, int i10) {
        if (!isValidateRow(element)) {
            return null;
        }
        int i11 = Integer.parseInt(element.attributeValue(ADRequestList.ORDER_R)) - 1;
        String strAttributeValue = element.attributeValue("spans");
        float f10 = i10;
        if (element.attributeValue("ht") != null) {
            f10 = Float.parseFloat(element.attributeValue("ht")) * x1.a.f18670f;
        }
        boolean z10 = (element.attributeValue(CellUtil.HIDDEN) == null || Integer.parseInt(element.attributeValue(CellUtil.HIDDEN)) == 0) ? false : true;
        int i12 = element.attributeValue(ADRequestList.SELF) != null ? Integer.parseInt(element.attributeValue(ADRequestList.SELF)) : 0;
        b bVar = new b(getEndBySpans(strAttributeValue));
        bVar.d = i11;
        bVar.f14670f = f10;
        bVar.f14671g.c((short) 0, Boolean.valueOf(z10));
        bVar.f14666a = this.sheet;
        bVar.f14669e = i12;
        bVar.f14671g.c((short) 1, Boolean.TRUE);
        return bVar;
    }

    private void dispose() {
        this.sheet = null;
        this.iReader = null;
        this.key = null;
    }

    private l2.a getCellRangeAddress(String str) {
        String[] strArrSplit = str.split(":");
        return new l2.a(rb.a.J(strArrSplit[0]), rb.a.B(strArrSplit[0]), rb.a.J(strArrSplit[1]), rb.a.B(strArrSplit[1]));
    }

    private int getEndBySpans(String str) {
        if (str == null) {
            return 0;
        }
        String[] strArrSplit = str.split(" ");
        return Integer.parseInt(strArrSplit[strArrSplit.length - 1].split(":")[1], 16) - 1;
    }

    private void getSheetHyperlink(d dVar, Map<String, String> map, Element element) {
        a aVarE;
        int i10;
        if (element == null) {
            return;
        }
        Iterator itElementIterator = element.elementIterator();
        while (itElementIterator.hasNext()) {
            Element element2 = (Element) itElementIterator.next();
            String strAttributeValue = element2.attributeValue(FacebookMediationAdapter.KEY_ID);
            String strAttributeValue2 = element2.attributeValue("ref");
            if (!strAttributeValue2.contains(":")) {
                strAttributeValue2 = alldocumentreader.office.viewer.filereader.utils.d.d(strAttributeValue2, ":", strAttributeValue2);
            }
            String[] strArrSplit = strAttributeValue2.split(":");
            if (strArrSplit != null) {
                int i11 = 2;
                if (strArrSplit.length == 2) {
                    int iJ = rb.a.J(strArrSplit[0]);
                    int iB = rb.a.B(strArrSplit[0]);
                    int iJ2 = rb.a.J(strArrSplit[1]);
                    int iB2 = rb.a.B(strArrSplit[1]);
                    while (iJ <= iJ2) {
                        int i12 = iB;
                        while (i12 <= iB2) {
                            b bVarH = dVar.h(iJ);
                            if (bVarH != null && (aVarE = bVarH.e(i12, true)) != null) {
                                t1.a aVar = new t1.a();
                                String strAttributeValue3 = map.get(strAttributeValue);
                                if (strAttributeValue3 == null) {
                                    aVar.f16145a = i11;
                                    strAttributeValue3 = element2.attributeValue("location");
                                } else {
                                    if (strAttributeValue3.contains("mailto")) {
                                        i10 = 3;
                                    } else if (strAttributeValue3.contains("http")) {
                                        aVar.f16145a = 1;
                                    } else {
                                        i10 = 4;
                                    }
                                    aVar.f16145a = i10;
                                }
                                aVar.f16146b = strAttributeValue3;
                                aVarE.f14665g.b((short) 3, aVar);
                            }
                            i12++;
                            i11 = 2;
                        }
                        iJ++;
                        i11 = 2;
                    }
                }
            }
        }
    }

    private Map<String, String> getSheetHyperlinkByRelation(PackagePart packagePart) {
        PackageRelationshipCollection relationshipsByType = packagePart.getRelationshipsByType(PackageRelationshipTypes.HYPERLINK_PART);
        HashMap map = new HashMap(relationshipsByType.size());
        for (PackageRelationship packageRelationship : relationshipsByType) {
            map.put(packageRelationship.getId(), packageRelationship.getTargetURI().toString());
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSheetMergerdCells(Element element) {
        l2.a cellRangeAddress = getCellRangeAddress(element.attributeValue("ref"));
        if (cellRangeAddress.f13711c - cellRangeAddress.f13709a == 1048575 || cellRangeAddress.d - cellRangeAddress.f13710b == 16383) {
            return;
        }
        d dVar = this.sheet;
        dVar.f14689p.add(cellRangeAddress);
        int size = dVar.f14689p.size() - 1;
        for (int i10 = cellRangeAddress.f13709a; i10 <= cellRangeAddress.f13711c; i10++) {
            b bVarH = this.sheet.h(i10);
            if (bVarH == null) {
                bVarH = new b(cellRangeAddress.d - cellRangeAddress.f13710b);
                d dVar2 = this.sheet;
                bVarH.f14666a = dVar2;
                bVarH.d = i10;
                dVar2.a(bVarH);
            }
            for (int i11 = cellRangeAddress.f13710b; i11 <= cellRangeAddress.d; i11++) {
                a aVarE = bVarH.e(i11, true);
                if (aVarE == null) {
                    aVarE = new a((short) 3);
                    aVarE.f14662c = i10;
                    aVarE.d = i11;
                    aVarE.f14660a = this.sheet;
                    aVarE.f14663e = bVarH.f14669e;
                    bVarH.a(aVarE);
                }
                aVarE.f14665g.b((short) 1, Integer.valueOf(size));
            }
        }
    }

    public static SheetReader instance() {
        return reader;
    }

    private boolean isValidateRow(Element element) {
        if (element.attributeValue("ht") != null) {
            return true;
        }
        if (element.attributeValue(ADRequestList.SELF) != null) {
            return e.n(this.sheet.f14675a.f(Integer.parseInt(element.attributeValue(ADRequestList.SELF))));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void modifyRow(b bVar, Element element, int i10) {
        if (element.attributeValue("ht") != null) {
            i10 = (int) (Double.parseDouble(element.attributeValue("ht")) * ((double) x1.a.f18670f));
        }
        boolean z10 = (element.attributeValue(CellUtil.HIDDEN) == null || Integer.parseInt(element.attributeValue(CellUtil.HIDDEN)) == 0) ? false : true;
        int i11 = element.attributeValue(ADRequestList.SELF) != null ? Integer.parseInt(element.attributeValue(ADRequestList.SELF)) : 0;
        bVar.f14670f = i10;
        bVar.f14671g.c((short) 0, Boolean.valueOf(z10));
        bVar.f14669e = i11;
        bVar.f14671g.c((short) 1, Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColumnProperty(Element element) {
        int i10 = Integer.parseInt(element.attributeValue("min")) - 1;
        int i11 = Integer.parseInt(element.attributeValue("max")) - 1;
        double d = element.attributeValue("width") != null ? Double.parseDouble(element.attributeValue("width")) * 6.0d * ((double) x1.a.f18670f) : 0.0d;
        boolean z10 = (element.attributeValue(CellUtil.HIDDEN) == null || Integer.parseInt(element.attributeValue(CellUtil.HIDDEN)) == 0) ? false : true;
        int i12 = element.attributeValue("style") != null ? Integer.parseInt(element.attributeValue("style")) : 0;
        d dVar = this.sheet;
        q2.a aVar = new q2.a(i10, i11, (int) d, i12, z10);
        if (dVar.f14690q == null) {
            dVar.f14690q = new ArrayList();
        }
        dVar.f14690q.add(aVar);
    }

    public void getSheet(g gVar, ZipPackage zipPackage, d dVar, PackagePart packagePart, k kVar) throws IOException {
        this.sheet = dVar;
        this.iReader = kVar;
        SAXReader sAXReader = new SAXReader();
        try {
            XLSXSaxHandler xLSXSaxHandler = new XLSXSaxHandler();
            sAXReader.addHandler("/worksheet/sheetFormatPr", xLSXSaxHandler);
            sAXReader.addHandler("/worksheet/cols/col", xLSXSaxHandler);
            sAXReader.addHandler("/worksheet/sheetData/row", xLSXSaxHandler);
            sAXReader.addHandler("/worksheet/sheetData/row/c", xLSXSaxHandler);
            sAXReader.addHandler("/worksheet/mergeCells/mergeCell", xLSXSaxHandler);
            InputStream inputStream = packagePart.getInputStream();
            Document document = sAXReader.read(inputStream);
            inputStream.close();
            Element rootElement = document.getRootElement();
            sAXReader.resetHandlers();
            Element element = rootElement.element("sheetViews") != null ? rootElement.element("sheetView") : null;
            Element element2 = element != null ? element.element("pane") : null;
            if (element2 != null) {
                if (element2.attributeValue("xSplit") != null) {
                    Integer.parseInt(element2.attributeValue("xSplit"));
                }
                if (element2.attributeValue("ySplit") != null) {
                    Integer.parseInt(element2.attributeValue("ySplit"));
                }
                dVar.getClass();
            }
            Map<String, String> sheetHyperlinkByRelation = getSheetHyperlinkByRelation(packagePart);
            PackageRelationshipCollection relationshipsByType = packagePart.getRelationshipsByType(PackageRelationshipTypes.TABLE_PART);
            if (relationshipsByType.size() > 0) {
                Iterator<PackageRelationship> it = relationshipsByType.iterator();
                while (it.hasNext()) {
                    TableReader.instance().read(gVar, zipPackage.getPart(it.next().getTargetURI()), dVar);
                }
            }
            PackageRelationshipCollection relationshipsByType2 = packagePart.getRelationshipsByType(PackageRelationshipTypes.DRAWING_PART);
            if (relationshipsByType2.size() > 0) {
                DrawingReader.instance().read(gVar, zipPackage, zipPackage.getPart(relationshipsByType2.getRelationship(0).getTargetURI()), dVar);
            }
            DrawingReader.instance().processOLEPicture(gVar, zipPackage, packagePart, dVar, rootElement.element("oleObjects"));
            PictureReader.instance().dispose();
            getSheetHyperlink(dVar, sheetHyperlinkByRelation, rootElement.element("hyperlinks"));
            checkTableCell(dVar);
            dVar.o((short) 2);
            dispose();
        } catch (Throwable th2) {
            sAXReader.resetHandlers();
            throw th2;
        }
    }

    public boolean searchContent(ZipPackage zipPackage, k kVar, PackagePart packagePart, String str) {
        this.key = str;
        this.searched = false;
        this.iReader = kVar;
        SAXReader sAXReader = new SAXReader();
        try {
            sAXReader.addHandler("/worksheet/sheetData/row/c", new XLSXSearchSaxHandler());
            InputStream inputStream = packagePart.getInputStream();
            sAXReader.read(inputStream);
            inputStream.close();
            return this.searched;
        } catch (StopReaderError unused) {
            return true;
        } finally {
            sAXReader.resetHandlers();
        }
    }
}
