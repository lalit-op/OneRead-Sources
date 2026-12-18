package androidx.appcompat.widget.wps.fc.ss.usermodel;

import androidx.appcompat.widget.wps.fc.ss.usermodel.charts.ChartAxis;
import androidx.appcompat.widget.wps.fc.ss.usermodel.charts.ChartAxisFactory;
import androidx.appcompat.widget.wps.fc.ss.usermodel.charts.ChartData;
import androidx.appcompat.widget.wps.fc.ss.usermodel.charts.ChartDataFactory;
import androidx.appcompat.widget.wps.fc.ss.usermodel.charts.ChartLegend;
import androidx.appcompat.widget.wps.fc.ss.usermodel.charts.ManuallyPositionable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface Chart extends ManuallyPositionable {
    void deleteLegend();

    List<? extends ChartAxis> getAxis();

    ChartAxisFactory getChartAxisFactory();

    ChartDataFactory getChartDataFactory();

    ChartLegend getOrCreateLegend();

    void plot(ChartData chartData, ChartAxis... chartAxisArr);
}
