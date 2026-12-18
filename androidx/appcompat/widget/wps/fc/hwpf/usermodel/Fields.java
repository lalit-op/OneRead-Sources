package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.hwpf.model.FieldsDocumentPart;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface Fields {
    Field getFieldByStartOffset(FieldsDocumentPart fieldsDocumentPart, int i10);

    Collection<Field> getFields(FieldsDocumentPart fieldsDocumentPart);
}
