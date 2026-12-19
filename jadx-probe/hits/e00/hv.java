package e00;

import d71.qp;
import f36.r0;
import j84.bj0;

/* JADX INFO: loaded from: classes4.dex */
public final class hv implements g82.p {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;

    public /* synthetic */ hv(String str, byte b) {
        this.CF = b;
        this.CG = str;
    }

    @Override // g82.p
    public final void WP(h9.m mVar, int i) {
        byte b = this.CF;
        j6.s sVar = j6.s.CF;
        String str = this.CG;
        switch (b) {
            case 0:
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CG(-997672704);
                int i24 = i;
                if ((i & 6) == 0) {
                    i24 = (bfVar.L(this) ? 4 : 2) | i;
                }
                if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
                    h14.g1.B.C(0, 3072, 6, bfVar, null, this.CG);
                } else {
                    bfVar.C4();
                }
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new fs(this, i, (byte) 1);
                }
                break;
            case 1:
                h9.bf bfVar2 = (h9.bf) mVar;
                bfVar2.CG(245681651);
                if (g51.d.J9(bfVar2, g51.d.F(bfVar2, this, i, i))) {
                    h14.g1.B.C(0, 3072, 4, bfVar2, qp.H(sVar, bfVar2, 6, 1), this.CG);
                } else {
                    bfVar2.C4();
                }
                h9.ct ctVarB6 = bfVar2.B5();
                if (ctVarB6 != null) {
                    ctVarB6.F = new fs(this, i, (byte) 4);
                }
                break;
            case 2:
                h9.bf bfVar3 = (h9.bf) mVar;
                bfVar3.CG(-1033132001);
                if (g51.d.J9(bfVar3, g51.d.F(bfVar3, this, i, i))) {
                    r0.BK(str, bfVar3, 0);
                } else {
                    bfVar3.C4();
                }
                h9.ct ctVarB7 = bfVar3.B5();
                if (ctVarB7 != null) {
                    ctVarB7.F = new f19.ck(this, i, (byte) 16);
                }
                break;
            case 3:
                h9.bf bfVar4 = (h9.bf) mVar;
                bfVar4.CG(-1420968571);
                if (g51.d.J9(bfVar4, g51.d.F(bfVar4, this, i, i))) {
                    h0.kt.C(this.CG, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar4, false, new h91.bn((byte) 26))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar4, 0, 0, 262140);
                } else {
                    bfVar4.C4();
                }
                h9.ct ctVarB8 = bfVar4.B5();
                if (ctVarB8 != null) {
                    ctVarB8.F = new h14.fc(this, i, (byte) 12);
                }
                break;
            case 4:
                h9.bf bfVar5 = (h9.bf) mVar;
                bfVar5.CG(1824984010);
                if (g51.d.J9(bfVar5, g51.d.F(bfVar5, this, i, i))) {
                    i94.bt.N(0, 2, bfVar5, null, str);
                } else {
                    bfVar5.C4();
                }
                h9.ct ctVarB9 = bfVar5.B5();
                if (ctVarB9 != null) {
                    ctVarB9.F = new i79.cs(this, i, (byte) 27);
                }
                break;
            case 5:
                h9.bf bfVar6 = (h9.bf) mVar;
                bfVar6.CG(822232359);
                if (g51.d.J9(bfVar6, g51.d.F(bfVar6, this, i, i))) {
                    bj0.S(0, 2, bfVar6, null, str);
                } else {
                    bfVar6.C4();
                }
                h9.ct ctVarB10 = bfVar6.B5();
                if (ctVarB10 != null) {
                    ctVarB10.F = new j82.bg(this, i, (byte) 11);
                }
                break;
            case 6:
                h9.bf bfVar7 = (h9.bf) mVar;
                bfVar7.CG(-1168255958);
                if (g51.d.J9(bfVar7, g51.d.F(bfVar7, this, i, i))) {
                    bj0.S(0, 2, bfVar7, null, str);
                } else {
                    bfVar7.C4();
                }
                h9.ct ctVarB11 = bfVar7.B5();
                if (ctVarB11 != null) {
                    ctVarB11.F = new j82.bg(this, i, (byte) 21);
                }
                break;
            default:
                h9.bf bfVar8 = (h9.bf) mVar;
                bfVar8.CG(-105507728);
                if (g51.d.J9(bfVar8, g51.d.F(bfVar8, this, i, i))) {
                    h0.kt.C(this.CG, n1.x.C(sVar, false, (p69.g) g51.r.C(bfVar8, false, new k88.bk((byte) 4))), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bfVar8, 0, 0, 262140);
                } else {
                    bfVar8.C4();
                }
                h9.ct ctVarB12 = bfVar8.B5();
                if (ctVarB12 != null) {
                    ctVarB12.F = new j86.b9(this, i, (byte) 14);
                }
                break;
        }
    }
}
