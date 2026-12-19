package d71;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pc implements p69.l {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;

    public /* synthetic */ pc(int i, byte b) {
        this.CF = b;
        this.CG = i;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.CF;
        int i = this.CG;
        switch (b) {
            case 0:
                ((Integer) obj4).getClass();
                h9.bf bfVar = (h9.bf) ((h9.m) obj3);
                bfVar.CD(-66930139);
                n4.l lVar = new n4.l(g35.f.T(i, new Object[]{(String) obj}, bfVar));
                bfVar.Z(false);
                return lVar;
            default:
                m1.cc ccVar = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(o6.b.C(((o6.b) obj3).B, 0, Integer.MAX_VALUE, 0, 0, 12));
                h0.k9 k9Var = (h0.k9) p52.b2.C4((List) obj4, i);
                int iBX = k9Var != null ? ccVar.BX(k9Var.C) : 0;
                return ccVar.C7(0, d2VarBM.CG, p52.bb.CF, new d44.d(d2VarBM, ccVar, (iBX / 2) - ((iBX - (k9Var != null ? ccVar.BX(k9Var.D) : 0)) / 2), (byte) 20));
        }
    }
}
