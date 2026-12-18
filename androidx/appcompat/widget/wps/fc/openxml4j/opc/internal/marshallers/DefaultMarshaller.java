package androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.marshallers;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.PartMarshaller;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultMarshaller implements PartMarshaller {
    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.PartMarshaller
    public boolean marshall(PackagePart packagePart, OutputStream outputStream) {
        return packagePart.save(outputStream);
    }
}
