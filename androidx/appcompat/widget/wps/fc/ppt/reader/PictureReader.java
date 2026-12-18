package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import o2.a;
import o2.b;

/* JADX INFO: loaded from: classes.dex */
public class PictureReader {
    private static PictureReader picReader = new PictureReader();
    private Map<String, b> spIDAnchors;
    private Map<String, String> spIDs;
    private PackagePart vmlDrawingPart;

    private void getShapeIds(Boolean bool) throws IOException {
        Element element;
        String text;
        String[] strArrSplit;
        if (this.vmlDrawingPart != null) {
            SAXReader sAXReader = new SAXReader();
            InputStream inputStream = this.vmlDrawingPart.getInputStream();
            Element rootElement = sAXReader.read(inputStream).getRootElement();
            if (rootElement != null) {
                if (this.spIDs == null) {
                    this.spIDs = new Hashtable();
                }
                if (bool.booleanValue() && this.spIDAnchors == null) {
                    this.spIDAnchors = new Hashtable();
                }
                for (Element element2 : rootElement.elements("shape")) {
                    Element element3 = element2.element("imagedata");
                    if (element3 != null) {
                        String strAttributeValue = element2.attributeValue("spid");
                        if (bool.booleanValue()) {
                            if (strAttributeValue == null) {
                                strAttributeValue = element2.attributeValue(FacebookMediationAdapter.KEY_ID);
                            }
                            if (strAttributeValue == null || strAttributeValue.length() <= 8) {
                                return;
                            }
                            String strSubstring = strAttributeValue.substring(8);
                            this.spIDs.put(strSubstring, element3.attributeValue("relid"));
                            Element element4 = element2.element("ClientData");
                            if (element4 != null && (element = element4.element("Anchor")) != null && (text = element.getText()) != null && text.length() > 0 && (strArrSplit = text.trim().replaceAll(" ", "").split(",")) != null && strArrSplit.length == 8) {
                                a aVar = new a();
                                aVar.f14944b = (short) Integer.parseInt(strArrSplit[0]);
                                aVar.f14945c = (short) Integer.parseInt(strArrSplit[1]);
                                aVar.f14943a = (short) Integer.parseInt(strArrSplit[2]);
                                aVar.d = (short) Integer.parseInt(strArrSplit[3]);
                                a aVar2 = new a();
                                aVar2.f14944b = (short) Integer.parseInt(strArrSplit[4]);
                                aVar2.f14945c = (short) Integer.parseInt(strArrSplit[5]);
                                aVar2.f14943a = (short) Integer.parseInt(strArrSplit[6]);
                                aVar2.d = (short) Integer.parseInt(strArrSplit[7]);
                                b bVar = new b((short) 1);
                                bVar.f14947b = aVar;
                                bVar.f14948c = aVar2;
                                this.spIDAnchors.put(strSubstring, bVar);
                            }
                        } else if (strAttributeValue == null || strAttributeValue.length() <= 0) {
                            this.spIDs.put(element2.attributeValue(FacebookMediationAdapter.KEY_ID), element3.attributeValue("relid"));
                        } else {
                            this.spIDs.put(strAttributeValue, element3.attributeValue("relid"));
                        }
                    }
                }
            }
            inputStream.close();
        }
    }

    public static PictureReader instance() {
        return picReader;
    }

    public void dispose() {
        this.vmlDrawingPart = null;
        Map<String, String> map = this.spIDs;
        if (map != null) {
            map.clear();
            this.spIDs = null;
        }
        Map<String, b> map2 = this.spIDAnchors;
        if (map2 != null) {
            Iterator<String> it = map2.keySet().iterator();
            while (it.hasNext()) {
                b bVar = this.spIDAnchors.get(it.next());
                if (bVar.f14947b != null) {
                    bVar.f14947b = null;
                }
                if (bVar.f14948c != null) {
                    bVar.f14948c = null;
                }
            }
            this.spIDAnchors.clear();
            this.spIDAnchors = null;
        }
    }

    public b getExcelShapeAnchor(String str) {
        Map<String, b> map;
        if (str == null || (map = this.spIDAnchors) == null || map.size() <= 0) {
            return null;
        }
        return this.spIDAnchors.get(str);
    }

    public PackagePart getOLEPart(ZipPackage zipPackage, PackagePart packagePart, String str, Boolean bool) throws IOException {
        String str2;
        PackageRelationship relationship;
        if (this.vmlDrawingPart == null) {
            Iterator<PackageRelationship> it = packagePart.getRelationshipsByType(PackageRelationshipTypes.VMLDRAWING_PART).iterator();
            while (it.hasNext()) {
                this.vmlDrawingPart = zipPackage.getPart(it.next().getTargetURI());
                getShapeIds(bool);
            }
        }
        Map<String, String> map = this.spIDs;
        if (map == null || (str2 = map.get(str)) == null || (relationship = this.vmlDrawingPart.getRelationship(str2)) == null) {
            return null;
        }
        return zipPackage.getPart(relationship.getTargetURI());
    }
}
