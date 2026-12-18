package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.hwpf.model.types.TLPAbstractType;

/* JADX INFO: loaded from: classes.dex */
public class TableAutoformatLookSpecifier extends TLPAbstractType implements Cloneable {
    public static final int SIZE = 4;

    public TableAutoformatLookSpecifier() {
    }

    public TableAutoformatLookSpecifier(byte[] bArr, int i10) {
        fillFields(bArr, i10);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TableAutoformatLookSpecifier m9clone() {
        try {
            return (TableAutoformatLookSpecifier) super.clone();
        } catch (CloneNotSupportedException e4) {
            throw new Error(e4.getMessage(), e4);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TableAutoformatLookSpecifier tableAutoformatLookSpecifier = (TableAutoformatLookSpecifier) obj;
        return this.field_1_itl == tableAutoformatLookSpecifier.field_1_itl && this.field_2_tlp_flags == tableAutoformatLookSpecifier.field_2_tlp_flags;
    }

    public int hashCode() {
        return ((this.field_1_itl + 31) * 31) + this.field_2_tlp_flags;
    }

    public boolean isEmpty() {
        return this.field_1_itl == 0 && this.field_2_tlp_flags == 0;
    }
}
