package alldocumentreader.office.viewer.filereader.data.loadfile;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import gh.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil", f = "LoadFileDataUtil.kt", l = {ShapeTypes.FLOW_CHART_MAGNETIC_DRUM}, m = "getRecycleFilesCount")
final class LoadFileDataUtil$getRecycleFilesCount$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadFileDataUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileDataUtil$getRecycleFilesCount$1(LoadFileDataUtil loadFileDataUtil, kotlin.coroutines.c<? super LoadFileDataUtil$getRecycleFilesCount$1> cVar) {
        super(cVar);
        this.this$0 = loadFileDataUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, this);
    }
}
