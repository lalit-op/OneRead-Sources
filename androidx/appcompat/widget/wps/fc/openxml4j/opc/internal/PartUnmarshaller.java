package androidx.appcompat.widget.wps.fc.openxml4j.opc.internal;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.unmarshallers.UnmarshallContext;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public interface PartUnmarshaller {
    PackagePart unmarshall(UnmarshallContext unmarshallContext, InputStream inputStream);
}
