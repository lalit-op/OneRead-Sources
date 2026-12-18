package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import androidx.appcompat.widget.wps.fc.hssf.formula.function.FunctionMetadata;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FunctionMetadataRegistry;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class FuncVarPtg extends AbstractFunctionPtg {
    private static final int SIZE = 4;
    public static final OperationPtg SUM = create("SUM", 1);
    public static final byte sid = 34;

    private FuncVarPtg(int i10, int i11, byte[] bArr, int i12) {
        super(i10, i11, bArr, i12);
    }

    private static FuncVarPtg create(int i10, int i11) {
        FunctionMetadata functionByIndex = FunctionMetadataRegistry.getFunctionByIndex(i11);
        return functionByIndex == null ? new FuncVarPtg(i11, 32, new byte[]{32}, i10) : new FuncVarPtg(i11, functionByIndex.getReturnClassCode(), functionByIndex.getParameterClassCodes(), i10);
    }

    public static FuncVarPtg create(LittleEndianInput littleEndianInput) {
        return create(littleEndianInput.readByte(), littleEndianInput.readShort());
    }

    public static FuncVarPtg create(String str, int i10) {
        return create(i10, AbstractFunctionPtg.lookupIndex(str));
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AbstractFunctionPtg, androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public int getSize() {
        return 4;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public void write(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(getPtgClass() + 34);
        littleEndianOutput.writeByte(getNumberOfOperands());
        littleEndianOutput.writeShort(getFunctionIndex());
    }
}
