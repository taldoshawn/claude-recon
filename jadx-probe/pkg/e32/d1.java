package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;

    public /* synthetic */ d1(h9.c6 c6Var, byte b) {
        this.CF = b;
        this.CG = c6Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CG;
        switch (b) {
            case 0:
                c6Var.setValue((p69.b) obj2);
                return b2Var;
            case 1:
                ((Boolean) obj2).booleanValue();
                c6Var.setValue(j77.bc_.FIELD);
                return b2Var;
            case 2:
                h9.m mVar = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    g82.p pVar = (g82.p) c6Var.getValue();
                    if (pVar == null) {
                        bfVar.CD(1076150205);
                    } else {
                        bfVar.CD(1420187844);
                        pVar.WP(bfVar, 0);
                    }
                    bfVar.Z(false);
                } else {
                    bfVar.C4();
                }
                return b2Var;
            case 3:
                h9.m mVar2 = (h9.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (bfVar2.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    ((p69.j) c6Var.getValue()).invoke(bfVar2, 0);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 4:
                h9.m mVar3 = (h9.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    p69.j jVar = (p69.j) c6Var.getValue();
                    if (jVar == null) {
                        bfVar3.CD(1271506958);
                    } else {
                        d2.fn.R(bfVar3, 1703584339, 0, jVar, bfVar3);
                    }
                    bfVar3.Z(false);
                } else {
                    bfVar3.C4();
                }
                return b2Var;
            default:
                ((Integer) obj2).getClass();
                h9.bf bfVar4 = (h9.bf) ((h9.m) obj);
                bfVar4.CD(-681520146);
                Boolean bool = (Boolean) ((p69.j) c6Var.getValue()).invoke(bfVar4, 0);
                bool.getClass();
                bfVar4.Z(false);
                return bool;
        }
    }
}
