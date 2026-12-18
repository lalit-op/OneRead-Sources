package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.hwpf.model.PlexOfField;
import androidx.appcompat.widget.wps.fc.util.Internal;

/* JADX INFO: loaded from: classes.dex */
@Internal
class FieldImpl implements Field {
    private PlexOfField endPlex;
    private PlexOfField separatorPlex;
    private PlexOfField startPlex;

    public FieldImpl(PlexOfField plexOfField, PlexOfField plexOfField2, PlexOfField plexOfField3) {
        if (plexOfField == null) {
            throw new IllegalArgumentException("startPlex == null");
        }
        if (plexOfField3 == null) {
            throw new IllegalArgumentException("endPlex == null");
        }
        if (plexOfField.getFld().getBoundaryType() != 19) {
            throw new IllegalArgumentException("startPlex (" + plexOfField + ") is not type of FIELD_BEGIN");
        }
        if (plexOfField2 != null && plexOfField2.getFld().getBoundaryType() != 20) {
            throw new IllegalArgumentException("separatorPlex" + plexOfField2 + ") is not type of FIELD_SEPARATOR");
        }
        if (plexOfField3.getFld().getBoundaryType() == 21) {
            this.startPlex = plexOfField;
            this.separatorPlex = plexOfField2;
            this.endPlex = plexOfField3;
        } else {
            throw new IllegalArgumentException("endPlex (" + plexOfField3 + ") is not type of FIELD_END");
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public Range firstSubrange(Range range) {
        if (hasSeparator()) {
            if (getMarkStartOffset() + 1 == getMarkSeparatorOffset()) {
                return null;
            }
            return new Range(getMarkStartOffset() + 1, getMarkSeparatorOffset(), range) { // from class: androidx.appcompat.widget.wps.fc.hwpf.usermodel.FieldImpl.1
                @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range
                public String toString() {
                    return d.e(new StringBuilder("FieldSubrange1 ("), super.toString(), ")");
                }
            };
        }
        if (getMarkStartOffset() + 1 == getMarkEndOffset()) {
            return null;
        }
        return new Range(getMarkStartOffset() + 1, getMarkEndOffset(), range) { // from class: androidx.appcompat.widget.wps.fc.hwpf.usermodel.FieldImpl.2
            @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range
            public String toString() {
                return d.e(new StringBuilder("FieldSubrange1 ("), super.toString(), ")");
            }
        };
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public int getFieldEndOffset() {
        return this.endPlex.getFcStart() + 1;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public int getFieldStartOffset() {
        return this.startPlex.getFcStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public CharacterRun getMarkEndCharacterRun(Range range) {
        return new Range(getMarkEndOffset(), getMarkEndOffset() + 1, range).getCharacterRun(0);
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public int getMarkEndOffset() {
        return this.endPlex.getFcStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public CharacterRun getMarkSeparatorCharacterRun(Range range) {
        if (hasSeparator()) {
            return new Range(getMarkSeparatorOffset(), getMarkSeparatorOffset() + 1, range).getCharacterRun(0);
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public int getMarkSeparatorOffset() {
        return this.separatorPlex.getFcStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public CharacterRun getMarkStartCharacterRun(Range range) {
        return new Range(getMarkStartOffset(), getMarkStartOffset() + 1, range).getCharacterRun(0);
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public int getMarkStartOffset() {
        return this.startPlex.getFcStart();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public int getType() {
        return this.startPlex.getFld().getFieldType();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean hasSeparator() {
        return this.separatorPlex != null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isHasSep() {
        return this.endPlex.getFld().isFHasSep();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isLocked() {
        return this.endPlex.getFld().isFLocked();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isNested() {
        return this.endPlex.getFld().isFNested();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isPrivateResult() {
        return this.endPlex.getFld().isFPrivateResult();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isResultDirty() {
        return this.endPlex.getFld().isFResultDirty();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isResultEdited() {
        return this.endPlex.getFld().isFResultEdited();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public boolean isZombieEmbed() {
        return this.endPlex.getFld().isFZombieEmbed();
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field
    public Range secondSubrange(Range range) {
        if (!hasSeparator() || getMarkSeparatorOffset() + 1 == getMarkEndOffset()) {
            return null;
        }
        return new Range(getMarkSeparatorOffset() + 1, getMarkEndOffset(), range) { // from class: androidx.appcompat.widget.wps.fc.hwpf.usermodel.FieldImpl.3
            @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range
            public String toString() {
                return d.e(new StringBuilder("FieldSubrange2 ("), super.toString(), ")");
            }
        };
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Field [");
        sb2.append(getFieldStartOffset());
        sb2.append("; ");
        sb2.append(getFieldEndOffset());
        sb2.append("] (type: 0x");
        sb2.append(Integer.toHexString(getType()));
        sb2.append(" = ");
        return j.j(sb2, getType(), " )");
    }
}
