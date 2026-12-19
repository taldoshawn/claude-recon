package d71;

import d54.ss;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ll implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ p69.j CH;

    public /* synthetic */ ll(byte b, String str, p69.j jVar) {
        this.CF = b;
        this.CG = str;
        this.CH = jVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        j6.w wVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CH;
        String str = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    e4.h.B(null, new e4.m(6.0f, true, new f62.bs((byte) 9)), null, j6.c.JZ, 0, 0, i9.k.G(-903873736, new lx(b44, str, jVar), mVar), mVar, 1575984, 53);
                }
                break;
            default:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    h9.bf bfVar = (h9.bf) mVar2;
                    if (jVar == null) {
                        bfVar.CD(-1031744656);
                        bfVar.Z(false);
                        wVar = null;
                    } else {
                        wVar = (j6.w) ss.G(bfVar, -1418755407, 0, jVar, bfVar);
                        bfVar.Z(false);
                    }
                    if (wVar == null) {
                        wVar = j6.s.CF;
                    }
                    h23.ch.D(wVar, str, mVar2, 0);
                }
                break;
        }
        return b2Var;
    }
}
