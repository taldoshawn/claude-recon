package d37;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fp implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ p69.g CH;
    public final /* synthetic */ h9.c6 CJ;

    public /* synthetic */ fp(p69.b bVar, p69.g gVar, h9.c6 c6Var) {
        this.CG = bVar;
        this.CH = gVar;
        this.CJ = c6Var;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        h9.c6 c6Var = this.CJ;
        p69.g gVar = this.CH;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                c6Var.setValue(Boolean.valueOf(((i35.d) obj2) == i35.d.CJ));
                gVar.invoke(((Boolean) bVar.invoke()).booleanValue() ? gr.CF : ((Boolean) c6Var.getValue()).booleanValue() ? gr.CG : gr.CH);
                return p51.b2.B;
            default:
                ((Integer) obj2).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj);
                bfVar.CD(1813498903);
                List<j47.p> list = (List) c6Var.getValue();
                p69.g gVar2 = (p69.g) g51.r.C(bfVar, bfVar.L(bVar) | bfVar.L(gVar), new e00.gb(bVar, gVar, (byte) 12));
                ArrayList arrayListR = b5.R(-2054665199, bfVar);
                for (j47.p pVar : list) {
                    h03.bj bjVar = null;
                    if (pVar.CH) {
                        bjVar = h03.bj.CH;
                    }
                    p52.b7.BB(arrayListR, p52.t.C0(new h03.bn[]{bjVar, new h03.bg(g35.f.S(pVar.CF, bfVar), pVar.CG, false, null, pVar.CH, null, null, null, 0, null, false, null, 0, 0, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(gVar2) | bfVar.J(pVar.ordinal()), new j47.b1(gVar2, pVar, (byte) 1)), 4194284)}));
                }
                bfVar.Z(false);
                bfVar.Z(false);
                return arrayListR;
        }
    }

    public /* synthetic */ fp(p69.g gVar, p69.b bVar, h9.c6 c6Var) {
        this.CH = gVar;
        this.CG = bVar;
        this.CJ = c6Var;
    }
}
