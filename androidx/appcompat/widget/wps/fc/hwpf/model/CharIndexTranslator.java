package androidx.appcompat.widget.wps.fc.hwpf.model;

import androidx.appcompat.widget.wps.fc.util.Internal;

/* JADX INFO: loaded from: classes.dex */
@Internal
public interface CharIndexTranslator {
    int getByteIndex(int i10);

    int getCharIndex(int i10);

    int getCharIndex(int i10, int i11);

    boolean isIndexInTable(int i10);

    int lookIndexBackward(int i10);

    int lookIndexForward(int i10);
}
