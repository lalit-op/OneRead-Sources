package androidx.appcompat.widget.wps.fc.ss.usermodel.charts;

import androidx.appcompat.widget.wps.fc.ss.util.DataMarker;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ScatterChartData extends ChartData {
    ScatterChartSerie addSerie(DataMarker dataMarker, DataMarker dataMarker2);

    List<? extends ScatterChartSerie> getSeries();
}
