package androidx.appcompat.widget.wps.fc.hpsf;

import androidx.appcompat.widget.wps.fc.a;
import androidx.appcompat.widget.wps.fc.b;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.NPOIFSFileSystem;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.POIFSFileSystem;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.File;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class HPSFPropertiesExtractor extends b {

    public static final class PropertiesOnlyDocument extends a {
        public PropertiesOnlyDocument(NPOIFSFileSystem nPOIFSFileSystem) {
            super(nPOIFSFileSystem.getRoot());
        }

        public PropertiesOnlyDocument(POIFSFileSystem pOIFSFileSystem) {
            super(pOIFSFileSystem);
        }

        @Override // androidx.appcompat.widget.wps.fc.a
        public void write(OutputStream outputStream) {
            throw new IllegalStateException("Unable to write, only for properties!");
        }
    }

    public HPSFPropertiesExtractor(a aVar) {
        super(aVar);
    }

    public HPSFPropertiesExtractor(b bVar) {
        super(bVar);
    }

    public HPSFPropertiesExtractor(NPOIFSFileSystem nPOIFSFileSystem) {
        super(new PropertiesOnlyDocument(nPOIFSFileSystem));
    }

    public HPSFPropertiesExtractor(POIFSFileSystem pOIFSFileSystem) {
        super(new PropertiesOnlyDocument(pOIFSFileSystem));
    }

    private static String getPropertiesText(SpecialPropertySet specialPropertySet) {
        if (specialPropertySet == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        PropertyIDMap propertySetIDMap = specialPropertySet.getPropertySetIDMap();
        Property[] properties = specialPropertySet.getProperties();
        for (int i10 = 0; i10 < properties.length; i10++) {
            String string = Long.toString(properties[i10].getID());
            Object obj = propertySetIDMap.get(properties[i10].getID());
            if (obj != null) {
                string = obj.toString();
            }
            stringBuffer.append(string + " = " + getPropertyValueText(properties[i10].getValue()) + "\n");
        }
        return stringBuffer.toString();
    }

    private static String getPropertyValueText(Object obj) {
        if (obj == null) {
            return "(not set)";
        }
        if (!(obj instanceof byte[])) {
            return obj.toString();
        }
        byte[] bArr = (byte[]) obj;
        if (bArr.length == 0) {
            return "";
        }
        if (bArr.length == 1) {
            return Byte.toString(bArr[0]);
        }
        if (bArr.length == 2) {
            return Integer.toString(LittleEndian.getUShort(bArr));
        }
        return bArr.length == 4 ? Long.toString(LittleEndian.getUInt(bArr)) : new String(bArr);
    }

    public static void main(String[] strArr) {
        for (String str : strArr) {
            System.out.println(new HPSFPropertiesExtractor(new NPOIFSFileSystem(new File(str))).getText());
        }
    }

    public String getDocumentSummaryInformationText() {
        DocumentSummaryInformation documentSummaryInformation = this.document.getDocumentSummaryInformation();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getPropertiesText(documentSummaryInformation));
        CustomProperties customProperties = documentSummaryInformation == null ? null : documentSummaryInformation.getCustomProperties();
        if (customProperties != null) {
            for (String str : customProperties.nameSet()) {
                stringBuffer.append(str + " = " + getPropertyValueText(customProperties.get(str)) + "\n");
            }
        }
        return stringBuffer.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.b
    public b getMetadataTextExtractor() {
        throw new IllegalStateException("You already have the Metadata Text Extractor, not recursing!");
    }

    public String getSummaryInformationText() {
        return getPropertiesText(this.document.getSummaryInformation());
    }

    @Override // androidx.appcompat.widget.wps.fc.b
    public String getText() {
        return getSummaryInformationText() + getDocumentSummaryInformationText();
    }
}
