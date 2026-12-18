package j3;

import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.wp.control.PrintWord;
import androidx.appcompat.widget.wps.wp.control.Word;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Word f12753a;

    public h(Word word) {
        this.f12753a = word;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PrintWord printWord;
        APageListView listView;
        Word word = this.f12753a;
        if (word.f2895e != 2 || (printWord = word.f2908r) == null || (listView = printWord.getListView()) == null || listView.getChildCount() != 1) {
            return;
        }
        listView.requestLayout();
    }
}
