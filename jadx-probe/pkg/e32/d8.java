package e32;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d8 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ j6.w CG;
    public final /* synthetic */ i9.d CH;

    public /* synthetic */ d8(i9.d dVar, j6.w wVar) {
        this.CF = (byte) 2;
        this.CH = dVar;
        this.CG = wVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        j6.w wVar = this.CG;
        i9.d dVar = this.CH;
        h9.m mVar = (h9.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    dVar.invoke(bfVar, d37.b5.L(j6.c.CF, false, bfVar, wVar, 6));
                    bfVar.Z(true);
                }
                break;
            case 1:
                h9.bf bfVar2 = (h9.bf) mVar;
                if (!bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar2.C4();
                } else if (wVar != j6.s.CF) {
                    bfVar2.CD(-1043448629);
                    g51.h.B(bfVar2, wVar, e4.z.D(j6.c.CF, false));
                    e8.l.B6(dVar, bfVar2, 0, true, false);
                } else {
                    bfVar2.CD(-1043449127);
                    dVar.invoke(bfVar2, 0);
                    bfVar2.Z(false);
                }
                break;
            default:
                h9.bf bfVar3 = (h9.bf) mVar;
                if (!bfVar3.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar3.C4();
                } else {
                    dVar.invoke(wVar, bfVar3, 6);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ d8(j6.w wVar, i9.d dVar, byte b) {
        this.CF = b;
        this.CG = wVar;
        this.CH = dVar;
    }
}
