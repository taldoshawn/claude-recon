package d55;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public final class fq implements d44.bd {
    @Override // d44.bd
    public final d44.bq B7() {
        return fp.CH;
    }

    @Override // d44.bd
    public final d44.h1 B8(Intent intent) {
        h58.b bVarCF = i3.b.CF(intent);
        if (bVarCF != null) {
            return new fs(bVarCF);
        }
        return null;
    }
}
