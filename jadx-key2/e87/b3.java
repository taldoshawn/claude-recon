package e87;

import e86.bn;
import e86.br;
import java.util.List;
import k32.bp;

/* JADX INFO: loaded from: classes4.dex */
public final class b3 extends g51.c {
    public final br JX;
    public final List JZ;
    public final bn K0;
    public final String K1;
    public final String K2;
    public final d28.n K3;
    public final String K4;
    public final String K5;

    public b3(br brVar, List list, bn bnVar, String str, String str2, d28.n nVar, String str3, String str4) {
        this.JX = brVar;
        this.JZ = list;
        this.K0 = bnVar;
        this.K1 = str;
        this.K2 = str2;
        this.K3 = nVar;
        this.K4 = str3;
        this.K5 = str4;
    }

    @Override // g51.c
    public final Object B37() {
        bn bnVar = this.K0;
        Integer numValueOf = bnVar != null ? Integer.valueOf(bnVar.ordinal() + 1) : null;
        String str = this.K2;
        return new Object[]{this.JX, this.JZ, numValueOf, this.K1, str != null ? new bp(str) : null, this.K3, this.K4, this.K5};
    }
}
