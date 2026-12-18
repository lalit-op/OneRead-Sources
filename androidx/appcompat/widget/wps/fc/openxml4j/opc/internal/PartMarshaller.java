package androidx.appcompat.widget.wps.fc.openxml4j.opc.internal;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public interface PartMarshaller {
    boolean marshall(PackagePart packagePart, OutputStream outputStream);
}
