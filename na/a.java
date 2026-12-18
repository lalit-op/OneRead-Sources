package na;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a(View view, int i10, int i11, c cVar);

    View b(int i10);

    int c(int i10, int i11, int i12);

    void d(int i10, View view);

    View e(int i10);

    int f(View view, int i10, int i11);

    int g(int i10, int i11, int i12);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    boolean h();

    void i(c cVar);

    int j(View view);

    void setFlexLines(List<c> list);
}
