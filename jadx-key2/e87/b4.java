package e87;

import e86.bn;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b4 extends g51.c implements b6 {
    public final bn JX;

    public b4(bn bnVar) {
        this.JX = bnVar;
    }

    @Override // g51.c
    public final Object B37() {
        return Integer.valueOf(this.JX.ordinal() + 1);
    }

    @Override // e87.b6
    public final d28.b2 K() {
        return new d28.b2(d74.x.C0(this.JX), (List) null, (List) null, (List) null, 30);
    }
}
