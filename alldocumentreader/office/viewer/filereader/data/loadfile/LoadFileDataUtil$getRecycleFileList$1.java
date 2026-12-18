package alldocumentreader.office.viewer.filereader.data.loadfile;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import gh.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil", f = "LoadFileDataUtil.kt", l = {ShapeTypes.ACTION_BUTTON_BACK_PREVIOUS}, m = "getRecycleFileList")
public final class LoadFileDataUtil$getRecycleFileList$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadFileDataUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileDataUtil$getRecycleFileList$1(LoadFileDataUtil loadFileDataUtil, kotlin.coroutines.c<? super LoadFileDataUtil$getRecycleFileList$1> cVar) {
        super(cVar);
        this.this$0 = loadFileDataUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, this);
    }
}
