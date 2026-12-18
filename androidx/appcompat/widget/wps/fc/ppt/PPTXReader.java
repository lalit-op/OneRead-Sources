package androidx.appcompat.widget.wps.fc.ppt;

import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipCollection;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import androidx.appcompat.widget.wps.fc.ppt.bulletnumber.BulletNumberManage;
import androidx.appcompat.widget.wps.fc.ppt.reader.BackgroundReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.HyperlinkReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.LayoutReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.MasterReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.PictureReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.fc.ppt.reader.SmartArtReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.StyleReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.TableStyleReader;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.StopReaderError;
import androidx.appcompat.widget.wps.system.c;
import c2.b;
import c2.d;
import c2.e;
import c2.f;
import c2.g;
import com.google.ads.ADRequestList;
import i2.l;
import i2.m;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w1.k;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class PPTXReader extends c {
    public static final int FIRST_READ_SLIDE_NUM = 2;
    private int currentReaderIndex;
    private g defaultStyle;
    private String filePath;
    private String key;
    private boolean note;
    private PackagePart packagePart;
    private b pgLayout;
    private c2.c pgMaster;
    private d pgModel;
    private f pgSlide;
    private boolean searched;
    private boolean showMasterSp;
    private List<String> sldIds;
    private PackagePart slidePart;
    private ZipPackage zipPackage;
    private boolean isReaderFinish = false;
    private int slideNum = 1;
    private Map<String, b> nameLayout = new Hashtable();
    private Map<String, c2.c> nameMaster = new Hashtable();

    public class PresentationSaxHandler implements ElementHandler {
        public PresentationSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (((c) PPTXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            String name = current.getName();
            try {
                if (name.equals("sldMasterIdLst")) {
                    PPTXReader.this.processMasterPart(current);
                } else if (name.equals("defaultTextStyle")) {
                    PPTXReader.this.processDefaultTextStyle(current);
                } else if (name.equals("sldSz")) {
                    PPTXReader.this.setPageSize(current);
                } else if (name.equals("sldId")) {
                    PPTXReader.this.addSlideID(current);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public class PresentationSaxHandler_Search implements ElementHandler {
        public PresentationSaxHandler_Search() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (((c) PPTXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            if ("sldId".equals(current.getName())) {
                PPTXReader.this.note = false;
                PackagePart part = PPTXReader.this.zipPackage.getPart(PPTXReader.this.packagePart.getRelationship(PPTXReader.this.getUsefulAttributeValue(current)).getTargetURI());
                if (part != null) {
                    SAXReader sAXReader = new SAXReader();
                    try {
                        try {
                            try {
                                InputStream inputStream = part.getInputStream();
                                SlideNoteSaxHandler_Search slideNoteSaxHandler_Search = PPTXReader.this.new SlideNoteSaxHandler_Search();
                                sAXReader.addHandler("/sld/cSld/spTree/sp", slideNoteSaxHandler_Search);
                                sAXReader.addHandler("/sld/cSld/spTree/grpSp", slideNoteSaxHandler_Search);
                                sAXReader.read(inputStream);
                                inputStream.close();
                                PackageRelationship relationship = part.getRelationshipsByType(PackageRelationshipTypes.NOTES_SLIDE).getRelationship(0);
                                if (relationship != null) {
                                    PackagePart part2 = PPTXReader.this.zipPackage.getPart(relationship.getTargetURI());
                                    PPTXReader.this.note = true;
                                    InputStream inputStream2 = part2.getInputStream();
                                    sAXReader.resetHandlers();
                                    sAXReader.addHandler("/notes/cSld/spTree/sp", slideNoteSaxHandler_Search);
                                    sAXReader.read(inputStream2);
                                    inputStream2.close();
                                }
                            } catch (StopReaderError unused) {
                                current.detach();
                                throw new StopReaderError("stop");
                            }
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        sAXReader.resetHandlers();
                    } catch (Throwable th2) {
                        sAXReader.resetHandlers();
                        throw th2;
                    }
                }
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public class SlideNoteSaxHandler_Search implements ElementHandler {
        public SlideNoteSaxHandler_Search() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (((c) PPTXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            PPTXReader pPTXReader = PPTXReader.this;
            pPTXReader.searchContentForText(current, pPTXReader.key);
            current.detach();
            if (PPTXReader.this.searched) {
                throw new StopReaderError("stop");
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public class SlideSaxHandler implements ElementHandler {
        public SlideSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            String strAttributeValue;
            if (((c) PPTXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            try {
                if ("bg".equals(current.getName())) {
                    PPTXReader pPTXReader = PPTXReader.this;
                    pPTXReader.processBackground(pPTXReader.slidePart, PPTXReader.this.pgMaster, PPTXReader.this.pgLayout, PPTXReader.this.pgSlide, current);
                } else if ("sld".equals(current.getName())) {
                    if (current.attribute("showMasterSp") != null && (strAttributeValue = current.attributeValue("showMasterSp")) != null && strAttributeValue.length() > 0 && Integer.valueOf(strAttributeValue).intValue() == 0) {
                        PPTXReader.this.showMasterSp = false;
                    }
                } else if ("par".equals(current.getName())) {
                    PPTXReader pPTXReader2 = PPTXReader.this;
                    pPTXReader2.processSlideShow(pPTXReader2.pgSlide, current);
                } else if ("transition".equals(current.getName())) {
                    f fVar = PPTXReader.this.pgSlide;
                    current.elements().size();
                    fVar.getClass();
                } else {
                    ShapeManage.instance().processShape(((c) PPTXReader.this).control, PPTXReader.this.zipPackage, PPTXReader.this.slidePart, PPTXReader.this.pgModel, PPTXReader.this.pgMaster, PPTXReader.this.pgLayout, PPTXReader.this.defaultStyle, PPTXReader.this.pgSlide, (byte) 2, current, null, 1.0f, 1.0f);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public PPTXReader(androidx.appcompat.widget.wps.system.g gVar, String str) {
        this.control = gVar;
        this.filePath = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSlideID(Element element) {
        if (this.sldIds == null) {
            this.sldIds = new ArrayList();
        }
        this.sldIds.add(getUsefulAttributeValue(element));
    }

    private int getGroupShapeID(int i10, Map<Integer, List<Integer>> map) {
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            List<Integer> list = map.get(Integer.valueOf(iIntValue));
            if (list != null && list.contains(Integer.valueOf(i10))) {
                return iIntValue;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getUsefulAttributeValue(Element element) {
        for (int i10 = 0; i10 < element.attributeCount(); i10++) {
            if (!TextUtils.isEmpty(element.attribute(i10).getQName().getNamespace().getURI())) {
                return element.attribute(i10).getValue();
            }
        }
        return "";
    }

    private void processAnimation(f fVar, Element element) {
        a2.c cVar;
        String strAttributeValue = element.attributeValue("presetClass");
        Element element2 = element.element("childTnLst");
        byte b10 = 0;
        Element element3 = (element2.element("set") != null ? element2.element("set") : (Element) element2.elements().get(0)).element("cBhvr").element("tgtEl").element("spTgt");
        String strAttributeValue2 = element3.attributeValue("spid");
        if (!strAttributeValue.equals("entr")) {
            if (strAttributeValue.equals("emph")) {
                b10 = 1;
            } else if (!strAttributeValue.equals("exit")) {
                return;
            } else {
                b10 = 2;
            }
        }
        if (element3.element("txEl") != null && element3.element("txEl").element("pRg") != null) {
            Element element4 = element3.element("txEl").element("pRg");
            String strAttributeValue3 = element4.attributeValue("st");
            String strAttributeValue4 = element4.attributeValue("end");
            Integer.parseInt(strAttributeValue2);
            fVar.b(new a2.c(b10, Integer.parseInt(strAttributeValue3), Integer.parseInt(strAttributeValue4)));
            return;
        }
        if (element3.element("bg") != null) {
            Integer.parseInt(strAttributeValue2);
            cVar = new a2.c(b10, -1, -1);
        } else {
            Integer.parseInt(strAttributeValue2);
            cVar = new a2.c(b10);
        }
        fVar.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processBackground(PackagePart packagePart, c2.c cVar, b bVar, f fVar, Element element) {
        if (element != null || fVar.f4854h != null) {
            if (element != null) {
                fVar.f4854h = BackgroundReader.instance().getBackground(this.control, this.zipPackage, packagePart, cVar, element);
            }
        } else {
            p1.b bVar2 = bVar.f4825a;
            if (bVar2 == null) {
                bVar2 = cVar.f4831a;
            }
            fVar.f4854h = bVar2;
        }
    }

    private void processDefaultFontColor(Element element, int i10) {
        Element element2;
        Element element3;
        Element element4;
        String strAttributeValue;
        if (element == null || (element2 = element.element("defRPr")) == null || (element3 = element2.element("solidFill")) == null || (element4 = element3.element("schemeClr")) == null || element4.attribute("val") == null || (strAttributeValue = element4.attributeValue("val")) == null || strAttributeValue.length() <= 0) {
            return;
        }
        g gVar = this.defaultStyle;
        gVar.getClass();
        if (i10 > 0) {
            if (gVar.d == null) {
                gVar.d = new Hashtable();
            }
            gVar.d.put(Integer.valueOf(i10), strAttributeValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processDefaultTextStyle(Element element) {
        Map<String, c2.c> map = this.nameMaster;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            if (it.hasNext()) {
                StyleReader.instance().setStyleIndex(1);
                this.defaultStyle = StyleReader.instance().getStyles(this.control, this.nameMaster.get(it.next()), null, element);
            }
        }
        if (element == null || this.defaultStyle == null) {
            return;
        }
        Element element2 = element.element("lvl1pPr");
        if (element2 != null) {
            processDefaultFontColor(element2, 1);
        }
        Element element3 = element.element("lvl2pPr");
        if (element3 != null) {
            processDefaultFontColor(element3, 2);
        }
        Element element4 = element.element("lvl3pPr");
        if (element4 != null) {
            processDefaultFontColor(element4, 3);
        }
        Element element5 = element.element("lvl4pPr");
        if (element5 != null) {
            processDefaultFontColor(element5, 4);
        }
        Element element6 = element.element("lvl5pPr");
        if (element6 != null) {
            processDefaultFontColor(element6, 5);
        }
        Element element7 = element.element("lvl6pPr");
        if (element7 != null) {
            processDefaultFontColor(element7, 6);
        }
        Element element8 = element.element("lvl7pPr");
        if (element8 != null) {
            processDefaultFontColor(element8, 7);
        }
        Element element9 = element.element("lvl8pPr");
        if (element9 != null) {
            processDefaultFontColor(element9, 8);
        }
        Element element10 = element.element("lvl9pPr");
        if (element10 != null) {
            processDefaultFontColor(element10, 9);
        }
    }

    private void processGroupShape(f fVar) {
        HashMap map = fVar.f4856j;
        if (map == null) {
            return;
        }
        int iF = fVar.f();
        for (int i10 = 0; i10 < iF; i10++) {
            w1.g gVarE = fVar.e(i10);
            gVarE.g(getGroupShapeID(gVarE.c(), map));
        }
    }

    private void processGroupShapeID(Map<Integer, List<Integer>> map) {
        Iterator<Integer> it = map.keySet().iterator();
        ArrayList arrayList = null;
        boolean z10 = false;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            List list = map.get(Integer.valueOf(iIntValue));
            int size = list.size();
            ArrayList arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                List<Integer> list2 = map.get(list.get(i10));
                if (list2 != null && list2.size() > 0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.addAll(list2);
                }
            }
            if (arrayList2 == null || arrayList2.size() <= 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(Integer.valueOf(iIntValue));
            } else {
                list.addAll(arrayList2);
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                map.remove(arrayList.get(i11));
            }
            processGroupShapeID(map);
        }
    }

    private void processNotes(PackagePart packagePart, f fVar) throws IOException {
        String notes;
        PackageRelationship relationship = packagePart.getRelationshipsByType(PackageRelationshipTypes.NOTES_SLIDE).getRelationship(0);
        if (relationship != null) {
            PackagePart part = this.zipPackage.getPart(relationship.getTargetURI());
            SAXReader sAXReader = new SAXReader();
            InputStream inputStream = part.getInputStream();
            Element rootElement = sAXReader.read(inputStream).getRootElement();
            if (rootElement != null && (notes = ReaderKit.instance().getNotes(rootElement)) != null) {
                fVar.f4853g = new e(notes, 0);
            }
            inputStream.close();
        }
    }

    private void processPresentation() {
        PackagePart packagePart;
        g gVar;
        int iB;
        i2.b bVar;
        String strAttributeValue;
        SAXReader sAXReader = new SAXReader();
        try {
            try {
                InputStream inputStream = this.packagePart.getInputStream();
                PresentationSaxHandler presentationSaxHandler = new PresentationSaxHandler();
                sAXReader.addHandler("/presentation/sldMasterIdLst", presentationSaxHandler);
                sAXReader.addHandler("/presentation/defaultTextStyle", presentationSaxHandler);
                sAXReader.addHandler("/presentation/sldSz", presentationSaxHandler);
                sAXReader.addHandler("/presentation/sldIdLst/sldId", presentationSaxHandler);
                Element rootElement = sAXReader.read(inputStream).getRootElement();
                if (rootElement != null && rootElement.attribute("firstSlideNum") != null && (strAttributeValue = rootElement.attributeValue("firstSlideNum")) != null && strAttributeValue.length() > 0) {
                    this.pgModel.f4844g = Integer.valueOf(strAttributeValue).intValue() - 1;
                }
                inputStream.close();
                List<String> list = this.sldIds;
                if (list == null) {
                    throw new Exception("Format error");
                }
                this.pgModel.f4842e = list.size();
                ArrayList<PackagePart> partsByContentType = this.zipPackage.getPartsByContentType(ContentTypes.TABLE_STYLE_PART);
                if (partsByContentType.size() > 0 && (packagePart = partsByContentType.get(0)) != null && (gVar = this.defaultStyle) != null) {
                    l lVarA = m.f12281b.a(gVar.b(1));
                    if (lVarA == null || (bVar = lVarA.f12280c) == null || (iB = bVar.b((short) 1, true)) < 0) {
                        iB = 12;
                    }
                    new TableStyleReader().read(this.pgModel, packagePart, iB);
                }
                processSlidePart();
                sAXReader.resetHandlers();
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Throwable th2) {
            sAXReader.resetHandlers();
            throw th2;
        }
    }

    private void processSlide(String str) {
        this.showMasterSp = true;
        PackagePart part = this.zipPackage.getPart(this.packagePart.getRelationship(str).getTargetURI());
        this.slidePart = part;
        PackagePart part2 = this.zipPackage.getPart(part.getRelationshipsByType(PackageRelationshipTypes.LAYOUT_PART).getRelationship(0).getTargetURI());
        PackageRelationship relationship = part2.getRelationshipsByType(PackageRelationshipTypes.SLIDE_MASTER).getRelationship(0);
        c2.c cVar = this.nameMaster.get(relationship.getTargetURI().toString());
        this.pgMaster = cVar;
        if (cVar == null) {
            PackagePart part3 = this.zipPackage.getPart(relationship.getTargetURI());
            this.pgMaster = MasterReader.instance().getMasterData(this.control, this.zipPackage, part3, this.pgModel);
            this.nameMaster.put(part3.getPartName().getName(), this.pgMaster);
        }
        b bVar = this.nameLayout.get(part2.getPartName().getName());
        this.pgLayout = bVar;
        if (bVar == null) {
            this.pgLayout = LayoutReader.instance().getLayouts(this.control, this.zipPackage, part2, this.pgModel, this.pgMaster, null);
            this.nameLayout.put(part2.getPartName().getName(), this.pgLayout);
        }
        f fVar = new f();
        this.pgSlide = fVar;
        fVar.f4850c = 2;
        PackageRelationshipCollection relationshipsByType = this.slidePart.getRelationshipsByType(PackageRelationshipTypes.DIAGRAM_DATA);
        if (relationshipsByType != null && relationshipsByType.size() > 0) {
            int size = relationshipsByType.size();
            for (int i10 = 0; i10 < size; i10++) {
                PackageRelationship relationship2 = relationshipsByType.getRelationship(i10);
                f fVar2 = this.pgSlide;
                String id2 = relationship2.getId();
                SmartArtReader smartArtReaderInstance = SmartArtReader.instance();
                androidx.appcompat.widget.wps.system.g gVar = this.control;
                ZipPackage zipPackage = this.zipPackage;
                k kVar = smartArtReaderInstance.read(gVar, zipPackage, this.pgModel, this.pgMaster, this.pgLayout, this.pgSlide, this.slidePart, zipPackage.getPart(relationship2.getTargetURI()));
                if (fVar2.f4858l == null) {
                    fVar2.f4858l = new HashMap();
                }
                fVar2.f4858l.put(id2, kVar);
            }
        }
        HyperlinkReader.instance().getHyperlinkList(this.control, this.slidePart);
        SAXReader sAXReader = new SAXReader();
        try {
            InputStream inputStream = this.slidePart.getInputStream();
            SlideSaxHandler slideSaxHandler = new SlideSaxHandler();
            sAXReader.addHandler("/sld/cSld/bg", slideSaxHandler);
            sAXReader.addHandler("/sld/cSld/spTree/sp", slideSaxHandler);
            sAXReader.addHandler("/sld/cSld/spTree/cxnSp", slideSaxHandler);
            sAXReader.addHandler("/sld/cSld/spTree/pic", slideSaxHandler);
            sAXReader.addHandler("/sld/cSld/spTree/graphicFrame", slideSaxHandler);
            sAXReader.addHandler("/sld/cSld/spTree/grpSp", slideSaxHandler);
            sAXReader.addHandler("/sld/cSld/spTree/AlternateContent", slideSaxHandler);
            sAXReader.addHandler("/sld/timing/tnLst/par/cTn/childTnLst/seq/cTn/childTnLst/par", slideSaxHandler);
            sAXReader.addHandler("/sld/timing/bldLst/bldP", slideSaxHandler);
            sAXReader.addHandler("/sld/transition", slideSaxHandler);
            sAXReader.addHandler("/sld/AlternateContent/Choice/transition", slideSaxHandler);
            sAXReader.addHandler("/sld", slideSaxHandler);
            sAXReader.read(inputStream);
            inputStream.close();
            processBackground(this.slidePart, this.pgMaster, this.pgLayout, this.pgSlide, null);
            processGroupShape(this.pgSlide);
            f fVar3 = this.pgSlide;
            int i11 = this.slideNum;
            this.slideNum = i11 + 1;
            fVar3.f4849b = i11;
            processNotes(this.slidePart, fVar3);
            if (this.showMasterSp && this.pgLayout.f4830g) {
                f fVar4 = this.pgSlide;
                fVar4.f4855i[0] = this.pgMaster.f4838i;
            }
            f fVar5 = this.pgSlide;
            fVar5.f4855i[1] = this.pgLayout.f4829f;
            d dVar = this.pgModel;
            synchronized (dVar) {
                ArrayList arrayList = dVar.f4840b;
                if (arrayList != null) {
                    arrayList.add(fVar5);
                }
            }
            this.pgSlide = null;
            this.pgLayout = null;
            this.pgMaster = null;
            this.slidePart = null;
            PictureReader.instance().dispose();
            HyperlinkReader.instance().disposs();
            sAXReader.resetHandlers();
        } catch (Throwable th2) {
            sAXReader.resetHandlers();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processSlideShow(f fVar, Element element) {
        try {
            List listElements = element.element("cTn").element("childTnLst").elements("par");
            if (listElements.size() >= 1) {
                Iterator it = listElements.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((Element) it.next()).element("cTn").element("childTnLst").elements("par").iterator();
                    while (it2.hasNext()) {
                        processAnimation(fVar, ((Element) it2.next()).element("cTn"));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void backReader() {
        try {
            List<String> list = this.sldIds;
            int i10 = this.currentReaderIndex;
            this.currentReaderIndex = i10 + 1;
            processSlide(list.get(i10));
            this.control.h(536870927, null);
        } catch (Error e4) {
            this.control.c().c().a(true, e4);
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        d dVar;
        List<String> list;
        if (isReaderFinish()) {
            Log.d(getClass().getPackage().getName(), "dispose");
            super.dispose();
            if (this.abortReader && (dVar = this.pgModel) != null && dVar.f4842e < 2 && (list = this.sldIds) != null && list.size() > 0) {
                this.pgModel.a();
            }
            this.pgModel = null;
            this.filePath = null;
            this.zipPackage = null;
            this.packagePart = null;
            Map<String, b> map = this.nameLayout;
            if (map != null) {
                Iterator<String> it = map.keySet().iterator();
                while (it.hasNext()) {
                    b bVar = this.nameLayout.get(it.next());
                    if (bVar.f4825a != null) {
                        bVar.f4825a = null;
                    }
                    HashMap map2 = bVar.f4826b;
                    if (map2 != null) {
                        Iterator it2 = map2.keySet().iterator();
                        while (it2.hasNext()) {
                            ((g) bVar.f4826b.get(it2.next())).a();
                        }
                        bVar.f4826b.clear();
                        bVar.f4826b = null;
                    }
                    HashMap map3 = bVar.f4827c;
                    if (map3 != null) {
                        Iterator it3 = map3.keySet().iterator();
                        while (it3.hasNext()) {
                            ((g) bVar.f4827c.get(it3.next())).a();
                        }
                        bVar.f4827c.clear();
                        bVar.f4827c = null;
                    }
                    HashMap map4 = bVar.d;
                    if (map4 != null) {
                        map4.clear();
                        bVar.d = null;
                    }
                    HashMap map5 = bVar.f4828e;
                    if (map5 != null) {
                        map5.clear();
                        bVar.f4828e = null;
                    }
                }
                this.nameLayout.clear();
                this.nameLayout = null;
            }
            Map<String, c2.c> map6 = this.nameMaster;
            if (map6 != null) {
                map6.clear();
                this.nameMaster = null;
            }
            List<String> list2 = this.sldIds;
            if (list2 != null) {
                list2.clear();
                this.sldIds = null;
            }
            g gVar = this.defaultStyle;
            if (gVar != null) {
                gVar.a();
                this.defaultStyle = null;
            }
            this.key = null;
            this.pgSlide = null;
            this.pgLayout = null;
            this.pgMaster = null;
            this.slidePart = null;
            HyperlinkReader.instance().disposs();
            PictureReader.instance().dispose();
            LayoutReader.instance().dispose();
            MasterReader.instance().dispose();
            RunAttr.instance().dispose();
            BulletNumberManage.instance().dispose();
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() throws Exception {
        this.isReaderFinish = false;
        d dVar = this.pgModel;
        if (dVar != null) {
            this.isReaderFinish = true;
            return dVar;
        }
        initPackagePart();
        this.pgModel = new d();
        processPresentation();
        this.isReaderFinish = true;
        return this.pgModel;
    }

    public void initPackagePart() throws Exception {
        ZipPackage zipPackage = new ZipPackage(this.filePath);
        this.zipPackage = zipPackage;
        PackageRelationship relationship = zipPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0);
        if (relationship == null || !relationship.getTargetURI().toString().equals("/ppt/presentation.xml")) {
            throw new Exception("Format error");
        }
        this.packagePart = this.zipPackage.getPart(relationship);
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public boolean isReaderFinish() {
        List<String> list;
        d dVar = this.pgModel;
        return (dVar == null || (list = this.sldIds) == null || this.abortReader || dVar.f4842e == 0 || this.currentReaderIndex >= list.size()) && this.isReaderFinish;
    }

    public void processMasterPart(Element element) {
        List listElements = element.elements("sldMasterId");
        if (listElements.size() > 0) {
            Element element2 = (Element) listElements.get(0);
            if (this.abortReader) {
                return;
            }
            PackagePart part = this.zipPackage.getPart(this.packagePart.getRelationship(getUsefulAttributeValue(element2)).getTargetURI());
            this.nameMaster.put(part.getPartName().getName(), MasterReader.instance().getMasterData(this.control, this.zipPackage, part, this.pgModel));
        }
    }

    public void processSlidePart() throws Exception {
        if (this.sldIds.size() <= 0) {
            throw new Exception("Format error");
        }
        int iMin = Math.min(this.sldIds.size(), 2);
        for (int i10 = 0; i10 < iMin && !this.abortReader; i10++) {
            List<String> list = this.sldIds;
            int i11 = this.currentReaderIndex;
            this.currentReaderIndex = i11 + 1;
            processSlide(list.get(i11));
        }
        if (isReaderFinish()) {
            return;
        }
        new androidx.appcompat.widget.wps.system.d(this, this.control).start();
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) {
        this.searched = false;
        this.key = str;
        ZipPackage zipPackage = new ZipPackage(file.getAbsolutePath());
        this.zipPackage = zipPackage;
        this.packagePart = this.zipPackage.getPart(zipPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0));
        SAXReader sAXReader = new SAXReader();
        try {
            InputStream inputStream = this.packagePart.getInputStream();
            sAXReader.addHandler("/presentation/sldIdLst/sldId", new PresentationSaxHandler_Search());
            sAXReader.read(inputStream);
            inputStream.close();
        } catch (StopReaderError unused) {
        } catch (Throwable th2) {
            sAXReader.resetHandlers();
            throw th2;
        }
        sAXReader.resetHandlers();
        this.key = null;
        this.zipPackage = null;
        this.packagePart = null;
        return this.searched;
    }

    public boolean searchContentForText(Element element, String str) {
        Element element2;
        String name = element.getName();
        if (!name.equals("sp")) {
            if (name.equals("grpSp")) {
                Iterator itElementIterator = element.elementIterator();
                while (itElementIterator.hasNext()) {
                    if (searchContentForText((Element) itElementIterator.next(), str)) {
                        this.key = null;
                        this.zipPackage = null;
                        this.packagePart = null;
                        this.searched = true;
                        return true;
                    }
                }
            }
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((!this.note || "body".equals(ReaderKit.instance().getPlaceholderType(element))) && (element2 = element.element("txBody")) != null) {
            Iterator it = element2.elements("p").iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Element) it.next()).elements(ADRequestList.ORDER_R).iterator();
                while (it2.hasNext()) {
                    Element element3 = ((Element) it2.next()).element("t");
                    if (element3 != null) {
                        sb2.append(element3.getText());
                    }
                }
                if (sb2.indexOf(str) >= 0) {
                    this.key = null;
                    this.zipPackage = null;
                    this.packagePart = null;
                    this.searched = true;
                    return true;
                }
                sb2.delete(0, sb2.length());
            }
        }
        return false;
    }

    public void setPageSize(Element element) {
        float f10;
        float f11;
        if (element != null) {
            float f12 = Float.parseFloat(element.attributeValue("cx"));
            boolean z10 = a.f18666a;
            f10 = (f12 * 96.0f) / 914400.0f;
            f11 = (Float.parseFloat(element.attributeValue("cy")) * 96.0f) / 914400.0f;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.pgModel.f4841c = new Dimension((int) f10, (int) f11);
    }
}
