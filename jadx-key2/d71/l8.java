package d71;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l8 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ String CK;

    public /* synthetic */ l8(String str, String str2, p69.b bVar, p69.b bVar2) {
        this.CF = (byte) 0;
        this.CJ = str;
        this.CK = str2;
        this.CG = bVar;
        this.CH = bVar2;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        String str = this.CK;
        String str2 = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    String strC9 = p52.b2.C9(p52.t.C0(new String[]{str2, str}), "\n", null, null, null, 62);
                    String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1403b7, mVar);
                    p69.b bVar = this.CG;
                    p69.b bVar2 = this.CH;
                    if (bVar != null && bVar2 != null) {
                        h9.bf bfVar = (h9.bf) mVar;
                        bfVar.CD(-1016364345);
                        g94.p.B(null, i9.k.G(198901740, new lj(strC9, bVar, strS, bVar2, (byte) 0), bfVar), bfVar, 48);
                        bfVar.Z(false);
                    } else if (bVar != null) {
                        h9.bf bfVar2 = (h9.bf) mVar;
                        bfVar2.CD(-1016350774);
                        f04.f1.G(false, bVar, qp.F(sVar, strC9, bfVar2), null, bfVar2, 6, 8);
                        bfVar2.Z(false);
                    } else if (bVar2 == null) {
                        h9.bf bfVar3 = (h9.bf) mVar;
                        bfVar3.CD(-1441825532);
                        bfVar3.Z(false);
                    } else {
                        h9.bf bfVar4 = (h9.bf) mVar;
                        bfVar4.CD(-1016345781);
                        g86.w.C(strS, null, false, null, g86.bp.CH, g86.b6.H, null, null, null, 0, null, null, null, bVar2, bfVar4, 221184, 0, 8142);
                        bfVar4.Z(false);
                    }
                }
                break;
            case 1:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    g51.h.B(mVar2, e4.q.B9(sVar, 14.0f, 8.0f, 12.0f, 8.0f), e4.dc.B(new e4.m(12.0f, true, new f62.bs((byte) 9)), j6.c.JZ, mVar2, 54));
                    j93.b3 b3Var = j93.b4.B;
                    d72.rf.B6(j93.b4.D(mVar2).W.B.R, i9.k.G(-839712782, new d43.l(this.CH, (byte) 6), mVar2), 12.0f, i9.k.G(-723748236, new d72.l2(str2, str, (byte) 3), mVar2), mVar2, 28038);
                    d72.rf.G(this.CG, null, R.string._0_resource_name_obfuscated_res_0x7f14285a, 0L, mVar2, 0, 10);
                    ((h9.bf) mVar2).Z(true);
                }
                break;
            case 2:
                h9.m mVar3 = (h9.m) obj;
                if (!g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar3).C4();
                } else {
                    f36.rh.C(this.CG, this.CH, this.CJ, null, null, null, false, null, null, this.CK, mVar3, 0, 504);
                }
                break;
            case 3:
                h9.m mVar4 = (h9.m) obj;
                if (!g51.d.J9(mVar4, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar4).C4();
                } else {
                    g86.w.C(this.CJ, null, false, null, g86.bn.CH, null, null, null, null, 0, null, null, null, this.CG, mVar4, 24576, 0, 8174);
                    g86.w.C(this.CK, null, false, null, g86.bp.CH, null, null, null, null, 0, null, null, null, this.CH, mVar4, 24576, 0, 8174);
                }
                break;
            case 4:
                h9.m mVar5 = (h9.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                h9.bf bfVar5 = (h9.bf) mVar5;
                if (!bfVar5.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar5.C4();
                } else {
                    g86.b0 b0Var = g86.b0.H;
                    g86.w.C(this.CJ, null, false, null, g86.bn.CH, b0Var, null, null, null, 0, null, null, null, this.CG, bfVar5, 221184, 0, 8142);
                    g86.w.C(this.CK, null, false, null, g86.bp.CH, b0Var, null, null, null, 0, null, null, null, this.CH, bfVar5, 221184, 0, 8142);
                }
                break;
            default:
                h9.m mVar6 = (h9.m) obj;
                if (!g51.d.J9(mVar6, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar6).C4();
                } else {
                    g86.b0 b0Var2 = g86.b0.H;
                    g86.w.C(this.CJ, null, false, null, g86.bn.CH, b0Var2, null, null, null, 0, null, null, null, this.CG, mVar6, 221184, 0, 8142);
                    g86.w.C(this.CK, null, false, null, g86.bp.CH, b0Var2, null, null, null, 0, null, null, null, this.CH, mVar6, 221184, 0, 8142);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ l8(String str, p69.b bVar, String str2, p69.b bVar2, byte b) {
        this.CF = b;
        this.CJ = str;
        this.CG = bVar;
        this.CK = str2;
        this.CH = bVar2;
    }

    public /* synthetic */ l8(p69.b bVar, p69.b bVar2, String str, String str2, byte b) {
        this.CF = b;
        this.CG = bVar;
        this.CH = bVar2;
        this.CJ = str;
        this.CK = str2;
    }
}
