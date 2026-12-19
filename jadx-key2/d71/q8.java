package d71;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q8 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ List CG;
    public final /* synthetic */ i9.d CH;

    public /* synthetic */ q8(i9.d dVar, List list, byte b) {
        this.CF = b;
        this.CH = dVar;
        this.CG = list;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        List<d72.d5> list = this.CG;
        i9.d dVar = this.CH;
        switch (b) {
            case 0:
                h14.fw fwVar = (h14.fw) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar, fwVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iF)) {
                    dVar.invoke(fwVar, mVar, Integer.valueOf(iF & 14));
                    m9.G(list, mVar, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                break;
            case 1:
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar2;
                if (bfVar.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    for (d72.d5 d5Var : list) {
                        bfVar.C8(1197337368, d5Var.K9);
                        dVar.invoke(d5Var, j6.s.CF, bfVar, 48);
                        bfVar.Z(false);
                    }
                } else {
                    bfVar.C4();
                }
                break;
            case 2:
                h14.fw fwVar2 = (h14.fw) obj;
                h9.m mVar3 = (h9.m) obj2;
                if (d55.fc.V((Integer) obj3, mVar3, fwVar2, mVar3)) {
                    h9.j.C(k67.cs.B.B(list), i9.k.G(-1780148202, new e00.hp(dVar, fwVar2, (byte) 4), mVar3), mVar3, 48);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                break;
            default:
                Integer num = (Integer) obj;
                int iIntValue3 = num.intValue();
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                int iC = g51.d.C(mVar4, iIntValue3, iIntValue4, iIntValue4);
                if (g51.d.J6(mVar4, iC)) {
                    dVar.invoke(num, list.get(iIntValue3), mVar4, Integer.valueOf(iC & 14));
                } else {
                    ((h9.bf) mVar4).C4();
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ q8(List list, i9.d dVar, byte b) {
        this.CF = b;
        this.CG = list;
        this.CH = dVar;
    }
}
