package androidx.appcompat.widget.wps.fc.poifs.filesystem;

import a.j;
import androidx.appcompat.widget.wps.fc.poifs.storage.BATBlock;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class BlockStore {

    public class ChainLoopDetector {
        private boolean[] used_blocks;

        public ChainLoopDetector(long j10) {
            this.used_blocks = new boolean[(int) Math.ceil(j10 / ((long) BlockStore.this.getBlockStoreBlockSize()))];
        }

        public void claim(int i10) {
            boolean[] zArr = this.used_blocks;
            if (i10 >= zArr.length) {
                return;
            }
            if (zArr[i10]) {
                throw new IllegalStateException(j.h("Potential loop detected - Block ", i10, " was already claimed but was just requested again"));
            }
            zArr[i10] = true;
        }
    }

    public abstract ByteBuffer createBlockIfNeeded(int i10);

    public abstract BATBlock.BATBlockAndIndex getBATBlockAndIndex(int i10);

    public abstract ByteBuffer getBlockAt(int i10);

    public abstract int getBlockStoreBlockSize();

    public abstract ChainLoopDetector getChainLoopDetector();

    public abstract int getFreeBlock();

    public abstract int getNextBlock(int i10);

    public abstract void setNextBlock(int i10, int i11);
}
