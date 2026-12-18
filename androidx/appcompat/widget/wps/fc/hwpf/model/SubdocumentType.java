package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.util.Internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType, still in use, count: 1, list:
  (r0v0 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType) from 0x005c: FILLED_NEW_ARRAY 
  (r0v0 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r1v1 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r4v1 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r7v1 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r10v1 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r12v1 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r14v1 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
  (r6v2 androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType)
 A[WRAPPED] elemType: androidx.appcompat.widget.wps.fc.hwpf.model.SubdocumentType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Internal
public final class SubdocumentType {
    MAIN(3),
    FOOTNOTE(4),
    HEADER(5),
    MACRO(6),
    ANNOTATION(7),
    ENDNOTE(8),
    TEXTBOX(9),
    HEADER_TEXTBOX(10);

    public static final SubdocumentType[] ORDERED = {new SubdocumentType(3), new SubdocumentType(4), new SubdocumentType(5), new SubdocumentType(6), new SubdocumentType(7), new SubdocumentType(8), new SubdocumentType(9), new SubdocumentType(10)};
    private final int fibLongFieldIndex;

    static {
    }

    private SubdocumentType(int i10) {
        super(str, i);
        this.fibLongFieldIndex = i10;
    }

    public static SubdocumentType valueOf(String str) {
        return (SubdocumentType) Enum.valueOf(SubdocumentType.class, str);
    }

    public static SubdocumentType[] values() {
        return (SubdocumentType[]) $VALUES.clone();
    }

    public int getFibLongFieldIndex() {
        return this.fibLongFieldIndex;
    }
}
