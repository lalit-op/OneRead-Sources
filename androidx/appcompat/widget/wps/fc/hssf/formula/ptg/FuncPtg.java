package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FunctionMetadata;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FunctionMetadataRegistry;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class FuncPtg extends AbstractFunctionPtg {
    public static final int SIZE = 3;
    public static final byte sid = 33;

    private FuncPtg(int i10, FunctionMetadata functionMetadata) {
        super(i10, functionMetadata.getReturnClassCode(), functionMetadata.getParameterClassCodes(), functionMetadata.getMinParams());
    }

    public static FuncPtg create(int i10) {
        FunctionMetadata functionByIndex = FunctionMetadataRegistry.getFunctionByIndex(i10);
        if (functionByIndex != null) {
            return new FuncPtg(i10, functionByIndex);
        }
        throw new RuntimeException(j.h("Invalid built-in function index (", i10, ")"));
    }

    public static FuncPtg create(LittleEndianInput littleEndianInput) {
        return create(littleEndianInput.readUShort());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AbstractFunctionPtg, androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public int getSize() {
        return 3;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public void write(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(getPtgClass() + 33);
        littleEndianOutput.writeShort(getFunctionIndex());
    }
}
