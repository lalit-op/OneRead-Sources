package m2;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.record.BlankRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.BoolErrRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.FormulaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.LabelSSTRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NumberRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.StringRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.aggregates.FormulaRecordAggregate;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.common.UnicodeString;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import i2.h;
import i2.i;
import i2.k;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a extends n2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CellValueRecordInterface f14270i;

    public a(c cVar, int i10, short s10) {
        super((short) 5);
        this.f14660a = cVar;
        r(3, i10, s10, cVar.f14271y.getXFIndexForColAt(s10));
    }

    public static void k(int i10, FormulaRecord formulaRecord) {
        int cachedResultType = formulaRecord.getCachedResultType();
        if (cachedResultType != i10) {
            throw s(i10, cachedResultType, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int l(CellValueRecordInterface cellValueRecordInterface) {
        if (cellValueRecordInterface instanceof FormulaRecordAggregate) {
            return 2;
        }
        Record record = (Record) cellValueRecordInterface;
        short sid = record.getSid();
        if (sid == 253) {
            return 1;
        }
        if (sid == 513) {
            return 3;
        }
        switch (sid) {
            case 515:
                return 0;
            case 516:
                return 1;
            case 517:
                return ((BoolErrRecord) record).isBoolean() ? 4 : 5;
            default:
                throw new RuntimeException("Bad cell value rec (" + cellValueRecordInterface.getClass().getName() + ")");
        }
    }

    public static String n(int i10) {
        if (i10 == 0) {
            return "numeric";
        }
        if (i10 == 1) {
            return "text";
        }
        if (i10 == 2) {
            return "formula";
        }
        if (i10 == 3) {
            return "blank";
        }
        if (i10 != 4) {
            return i10 != 5 ? j.h("#unknown cell type (", i10, ")#") : "error";
        }
        return "boolean";
    }

    public static IllegalStateException s(int i10, int i11, boolean z10) {
        StringBuilder sb2 = new StringBuilder("Cannot get a ");
        sb2.append(n(i10));
        sb2.append(" value from a ");
        sb2.append(n(i11));
        sb2.append(" ");
        return new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.e(sb2, z10 ? "formula " : "", "cell"));
    }

    @Override // n2.a
    public final void a() {
        super.a();
        this.f14270i = null;
    }

    public final boolean m() {
        short s10 = this.f14661b;
        if (s10 == 2) {
            FormulaRecord formulaRecord = ((FormulaRecordAggregate) this.f14270i).getFormulaRecord();
            k(4, formulaRecord);
            return formulaRecord.getCachedBooleanValue();
        }
        if (s10 == 3) {
            return false;
        }
        if (s10 == 4) {
            return ((BoolErrRecord) this.f14270i).getBooleanValue();
        }
        throw s(4, s10, false);
    }

    public final byte o() {
        short s10 = this.f14661b;
        if (s10 != 2) {
            if (s10 == 5) {
                return ((BoolErrRecord) this.f14270i).getErrorValue();
            }
            throw s(5, s10, false);
        }
        FormulaRecord formulaRecord = ((FormulaRecordAggregate) this.f14270i).getFormulaRecord();
        k(5, formulaRecord);
        return (byte) formulaRecord.getCachedErrorValue();
    }

    public final double p() {
        short s10 = this.f14661b;
        if (s10 == 0) {
            return ((NumberRecord) this.f14270i).getValue();
        }
        if (s10 != 2) {
            if (s10 == 3) {
                return 0.0d;
            }
            throw s(0, s10, false);
        }
        FormulaRecord formulaRecord = ((FormulaRecordAggregate) this.f14270i).getFormulaRecord();
        k(0, formulaRecord);
        return formulaRecord.getValue();
    }

    public final void q(int i10) {
        r(i10, this.f14270i.getRow(), this.f14270i.getColumn(), this.f14270i.getXFIndex());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002a  */
    public final void r(int i10, int i11, short s10, short s11) {
        CellValueRecordInterface numberRecord;
        if (i10 > 5) {
            throw new RuntimeException("I have no idea what type that is!");
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        numberRecord = this.f14661b != i10 ? new BlankRecord() : (BlankRecord) this.f14270i;
                        numberRecord.setColumn(s10);
                        numberRecord.setXFIndex(s11);
                        numberRecord.setRow(i11);
                    } else if (i10 != 4) {
                        if (i10 == 5) {
                            if (i10 != this.f14661b) {
                                numberRecord = new BoolErrRecord();
                            } else {
                                numberRecord = (BoolErrRecord) this.f14270i;
                            }
                        }
                    } else if (i10 != this.f14661b) {
                        numberRecord = new BoolErrRecord();
                    } else {
                        numberRecord = (BoolErrRecord) this.f14270i;
                    }
                    this.f14661b = (short) i10;
                }
                if (this.f14661b != i10) {
                    numberRecord = ((c) this.f14660a).f14271y.getRowsAggregate().createFormula(i11, s10);
                } else {
                    numberRecord = (FormulaRecordAggregate) this.f14270i;
                    numberRecord.setRow(i11);
                    numberRecord.setColumn(s10);
                }
                numberRecord.setXFIndex(s11);
            } else if (i10 == this.f14661b) {
                numberRecord = (LabelSSTRecord) this.f14270i;
            } else {
                numberRecord = new LabelSSTRecord();
                numberRecord.setColumn(s10);
                numberRecord.setRow(i11);
                numberRecord.setXFIndex(s11);
            }
            this.f14270i = numberRecord;
            this.f14661b = (short) i10;
        }
        numberRecord = i10 != this.f14661b ? new NumberRecord() : (NumberRecord) this.f14270i;
        numberRecord.setColumn(s10);
        numberRecord.setXFIndex(s11);
        numberRecord.setRow(i11);
        this.f14270i = numberRecord;
        this.f14661b = (short) i10;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public a(n2.d dVar, CellValueRecordInterface cellValueRecordInterface) {
        Object objValueOf;
        int i10;
        Object objValueOf2;
        super((short) 3);
        this.f14270i = cellValueRecordInterface;
        this.f14661b = (short) l(cellValueRecordInterface);
        this.f14660a = dVar;
        this.f14662c = cellValueRecordInterface.getRow();
        this.d = cellValueRecordInterface.getColumn();
        this.f14663e = cellValueRecordInterface.getXFIndex();
        short s10 = this.f14661b;
        if (s10 != 0) {
            byte b10 = 2;
            if (s10 != 1) {
                if (s10 == 2) {
                    FormulaRecordAggregate formulaRecordAggregate = (FormulaRecordAggregate) cellValueRecordInterface;
                    StringRecord stringRecord = formulaRecordAggregate.getStringRecord();
                    if (stringRecord != null) {
                        this.f14661b = (short) 1;
                        objValueOf2 = Integer.valueOf(this.f14660a.f14675a.d(stringRecord.getString()));
                    } else {
                        FormulaRecord formulaRecord = formulaRecordAggregate.getFormulaRecord();
                        short cachedResultType = (short) formulaRecord.getCachedResultType();
                        this.f14661b = cachedResultType;
                        if (cachedResultType == 0) {
                            objValueOf2 = Double.valueOf(formulaRecord.getValue());
                        } else if (cachedResultType == 4) {
                            objValueOf2 = Boolean.valueOf(formulaRecord.getCachedBooleanValue());
                        } else if (cachedResultType != 5) {
                            return;
                        } else {
                            objValueOf2 = Byte.valueOf((byte) formulaRecord.getCachedErrorValue());
                        }
                    }
                    this.f14664f = objValueOf2;
                    return;
                }
                if (s10 == 4) {
                    objValueOf = Boolean.valueOf(m());
                } else if (s10 != 5) {
                    return;
                } else {
                    objValueOf = Byte.valueOf(o());
                }
            } else {
                if (cellValueRecordInterface instanceof LabelSSTRecord) {
                    Integer numValueOf = Integer.valueOf(((LabelSSTRecord) cellValueRecordInterface).getSSTIndex());
                    this.f14664f = numValueOf;
                    n2.e eVar = this.f14660a.f14675a;
                    Object objI = eVar.i(numValueOf.intValue());
                    if (objI instanceof UnicodeString) {
                        UnicodeString unicodeString = (UnicodeString) objI;
                        u2.b.f16412a = eVar;
                        r2.e eVarC = c();
                        k kVar = new k();
                        kVar.f12264a = 0L;
                        i2.e eVar2 = kVar.f12266c;
                        float f10 = x1.a.f18673i * 2.0f;
                        i2.b bVar = (i2.b) eVar2;
                        bVar.e((short) 8194, Math.round(f10));
                        bVar.e((short) 8195, Math.round(f10));
                        bVar.e((short) 8196, 0);
                        bVar.e((short) 8197, 0);
                        short sK = eVarC.k();
                        if (sK == 0) {
                            i10 = 0;
                        } else if (sK == 1) {
                            i10 = 1;
                        } else if (sK == 2) {
                            i10 = 2;
                        } else if (sK != 3) {
                            i10 = 0;
                        } else {
                            i10 = 3;
                        }
                        bVar.e((short) 8198, i10);
                        u2.b.f16413b = 0;
                        String string = unicodeString.getString();
                        short sI = eVarC.i();
                        if (sI == 1) {
                            b10 = 0;
                        } else if (sI == 2) {
                            b10 = 1;
                        } else if (sI != 3) {
                            if (sI == 5 || sI == 6) {
                                b10 = 1;
                            } else {
                                b10 = 0;
                            }
                        }
                        i iVar = new i();
                        u2.b.f16414c = iVar;
                        iVar.f12264a = u2.b.f16413b;
                        u2.b.d = new i2.b();
                        ParaAttr.instance().setParaAttribute(eVarC, u2.b.f16414c.f12266c, u2.b.d);
                        ((i2.b) u2.b.f16414c.f12266c).e(DataFormatRecord.sid, b10);
                        if (unicodeString.getFormatRunCount() == 0) {
                            u2.b.b(kVar, eVarC, string, eVarC.f15694b, b10);
                        } else {
                            Iterator<UnicodeString.FormatRun> iterator = unicodeString.formatIterator();
                            UnicodeString.FormatRun next = iterator.next();
                            String strSubstring = string.substring(0, next.getCharacterPos());
                            u2.b.b(kVar, eVarC, eVarC.l() ? strSubstring : strSubstring.replace("\n", ""), eVarC.f15694b, b10);
                            while (iterator.hasNext()) {
                                UnicodeString.FormatRun next2 = iterator.next();
                                if (next2.getCharacterPos() > string.length()) {
                                    break;
                                }
                                String strSubstring2 = string.substring(next.getCharacterPos(), next2.getCharacterPos());
                                if (!eVarC.l()) {
                                    strSubstring2 = strSubstring2.replace("\n", "");
                                }
                                u2.b.b(kVar, eVarC, strSubstring2, next.getFontIndex(), b10);
                                next = next2;
                            }
                            String strSubstring3 = string.substring(next.getCharacterPos());
                            u2.b.b(kVar, eVarC, eVarC.l() ? strSubstring3 : strSubstring3.replace("\n", ""), next.getFontIndex(), b10);
                            h hVar = u2.b.f16415e;
                            if (hVar != null) {
                                hVar.a(u2.b.f16415e.d + "\n");
                                u2.b.f16413b = u2.b.f16413b + 1;
                            }
                        }
                        h hVar2 = u2.b.f16415e;
                        if (hVar2 != null && u2.b.f16414c.c(hVar2.f12264a) == null) {
                            h hVar3 = u2.b.f16415e;
                            hVar3.f12265b = u2.b.f16413b;
                            u2.b.f16414c.a(hVar3);
                        }
                        i iVar2 = u2.b.f16414c;
                        if (iVar2 != null && kVar.b(iVar2.f12264a) == null) {
                            i iVar3 = u2.b.f16414c;
                            iVar3.f12265b = u2.b.f16413b;
                            kVar.a(iVar3);
                        }
                        int i11 = u2.b.f16413b;
                        if (i11 != 0) {
                            kVar.f12265b = i11;
                        } else {
                            kVar.dispose();
                            kVar = null;
                        }
                        u2.b.f16415e = null;
                        u2.b.f16414c = null;
                        u2.b.f16412a = null;
                        u2.b.f16413b = 0;
                        u2.b.d = null;
                        this.f14664f = Integer.valueOf(eVar.d(kVar));
                        return;
                    }
                    return;
                }
                if (!(cellValueRecordInterface instanceof LabelRecord)) {
                    return;
                } else {
                    objValueOf = Integer.valueOf(dVar.f14675a.d(((LabelRecord) cellValueRecordInterface).getValue()));
                }
            }
        } else {
            objValueOf = Double.valueOf(p());
        }
        this.f14664f = objValueOf;
    }
}
