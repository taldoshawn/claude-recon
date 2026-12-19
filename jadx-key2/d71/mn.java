package d71;

import android.content.Context;
import j84.b31;
import j84.b50;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class mn implements p69.k {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ String CG;
    public final /* synthetic */ p69.g CH;
    public final /* synthetic */ boolean CJ;
    public final /* synthetic */ p51.d CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;

    public /* synthetic */ mn(d68.c8 c8Var, d69.f0 f0Var, d69.f6 f6Var, d69.fq fqVar, d69.g1 g1Var, b2 b2Var, r5 r5Var, String str, String str2, k3.bd bdVar, k61.cp cpVar, p69.b bVar, p69.b bVar2, p69.g gVar, boolean z) {
        this.CL = r5Var;
        this.CJ = z;
        this.CM = f6Var;
        this.CG = str;
        this.CN = str2;
        this.CP = bdVar;
        this.JX = f0Var;
        this.JZ = g1Var;
        this.K0 = c8Var;
        this.K1 = b2Var;
        this.CK = bVar;
        this.K2 = bVar2;
        this.K3 = fqVar;
        this.CH = gVar;
        this.K4 = cpVar;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue;
        switch (this.CF) {
            case 0:
                r5 r5Var = (r5) this.CL;
                boolean z = this.CJ;
                d69.f6 f6Var = (d69.f6) this.CM;
                String str = this.CG;
                String str2 = (String) this.CN;
                k3.bd bdVar = (k3.bd) this.CP;
                d69.f0 f0Var = (d69.f0) this.JX;
                d69.g1 g1Var = (d69.g1) this.JZ;
                d68.c8 c8Var = (d68.c8) this.K0;
                b2 b2Var = (b2) this.K1;
                p69.b bVar = (p69.b) this.CK;
                p69.b bVar2 = (p69.b) this.K2;
                d69.fq fqVar = (d69.fq) this.K3;
                p69.g gVar = this.CH;
                k61.cp cpVar = (k61.cp) this.K4;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar = (h9.bf) mVar;
                if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    h9.b7 b7Var = k56.fq.B;
                    if (r5Var.F()) {
                        bfVar.CD(-923222567);
                        bfVar.Z(false);
                        zBooleanValue = true;
                    } else {
                        bfVar.CD(-1276706311);
                        zBooleanValue = ((Boolean) bfVar.Q(b7Var)).booleanValue();
                        bfVar.Z(false);
                    }
                    h9.j.C(b7Var.B(Boolean.valueOf(zBooleanValue)), i9.k.G(1447828210, new mp(c8Var, f0Var, f6Var, fqVar, g1Var, b2Var, r5Var, str, str2, bdVar, cpVar, bVar, bVar2, gVar, z), bfVar), bfVar, 56);
                } else {
                    bfVar.C4();
                }
                break;
            case 1:
                j27.j jVar = (j27.j) this.CL;
                h0.jh jhVar = (h0.jh) this.CM;
                k51.bz bzVar = (k51.bz) this.CN;
                String str3 = this.CG;
                p69.k kVar = (p69.k) this.CP;
                p69.k kVar2 = (p69.k) this.JX;
                h9.dq dqVar = (h9.dq) this.JZ;
                p69.g gVar2 = this.CH;
                f52.g gVar3 = (f52.g) this.K0;
                Context context = (Context) this.K1;
                boolean z8 = this.CJ;
                k61.b8 b8Var = (k61.b8) this.K2;
                h9.c6 c6Var = (h9.c6) this.K3;
                p69.b bVar3 = (p69.b) this.CK;
                h9.c6 c6Var2 = (h9.c6) this.K4;
                e4.cz czVar = (e4.cz) obj;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar2, czVar, iIntValue2, iIntValue2);
                if (g51.d.J6(mVar2, iF)) {
                    f89.p.D(jVar.CM, jhVar, mVar2, 48);
                    List listS = jVar.CL.S();
                    k19.k kVarC = jVar.CP.C();
                    i9.d dVarB1 = j78.k.B1(jVar.CP, bzVar, str3, mVar2, 0);
                    e6.b8 b8VarB = e6.bc_.B(0, 0, mVar2, 0, 3);
                    k67.d0 d0Var = new k67.d0(czVar, e4.q.C(0.0f, h12.c.H, 1));
                    j6.w wVarJ = h01.bl.J(e4.dn.F(j6.s.CF, 1.0f), b8VarB, czVar, null, 0.0f, null, mVar2, ((iF << 6) & 896) | 6, 60);
                    i9.d dVar = i90.l.F;
                    if (dVar == null) {
                        dVar = new i9.d(2084633183, new j25.h((byte) 6), false);
                        i90.l.F = dVar;
                    }
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    f07.bs.N(wVarJ, b8VarB, null, d0Var, dVar, null, (p69.g) g51.r.C(bfVar2, bfVar2.N(jVar) | bfVar2.L(kVar2) | bfVar2.L(kVarC) | bfVar2.L(dqVar) | bfVar2.N(listS) | bfVar2.L(gVar2) | bfVar2.N(gVar3) | bfVar2.N(context) | bfVar2.M(z8) | bfVar2.L(b8Var) | bfVar2.L(kVar) | bfVar2.L(c6Var) | bfVar2.L(dVarB1) | bfVar2.L(bVar3), new f20.c9(kVar2, kVarC, dVarB1, jVar, jhVar, listS, b8Var, kVar, dqVar, c6Var2, gVar2, gVar3, context, z8, c6Var, bVar3)), bfVar2, 24576, 36);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                break;
            default:
                p69.g gVar4 = this.CH;
                g98.d dVar2 = (g98.d) this.CL;
                String str4 = this.CG;
                n4.bq bqVar = (n4.bq) this.CM;
                p69.g gVar5 = (p69.g) this.CN;
                b50 b50Var = (b50) this.CP;
                p69.g gVar6 = (p69.g) this.JX;
                b31 b31Var = (b31) this.JZ;
                k61.cp cpVar2 = (k61.cp) this.K4;
                d09.f9 f9Var = (d09.f9) this.K0;
                b31 b31Var2 = (b31) this.K1;
                p69.g gVar7 = (p69.g) this.CK;
                p69.g gVar8 = (p69.g) this.K2;
                p69.g gVar9 = (p69.g) this.K3;
                boolean z10 = this.CJ;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                long j = b4Var.C;
                if (g51.d.J6(mVar3, g51.d.F(mVar3, b4Var, iIntValue3, iIntValue3))) {
                    h9.bf bfVar3 = (h9.bf) mVar3;
                    o6.d dVar3 = (o6.d) bfVar3.Q(m4.cm.H);
                    int iM = o6.b.M(j) - (j84.rc.W(dVar3, o6.b.M(j)) * 2);
                    int iM2 = o6.b.M(j);
                    int iM3 = o6.b.M(j);
                    float fD7 = dVar3.D7();
                    int iW = j84.rc.W(dVar3, iM3);
                    if (fD7 < 1.9f) {
                        iW = Math.max(iW, dVar3.BX(j84.rc.L));
                    }
                    int i = iM2 - (iW * 2);
                    boolean zL = bfVar3.L(gVar4) | bfVar3.L(dVar3);
                    Object objBV = bfVar3.BV();
                    if (zL || objBV == h9.l.B) {
                        objBV = gVar4 != null ? new f16.f9(gVar4, dVar3.BX(j84.rc.N), dVar3.BX(j84.rc.M) * 2, (byte) 6) : null;
                        bfVar3.CQ(objBV);
                    }
                    j84.rc.K((p69.g) objBV, i9.k.G(1586125226, new d72.rg(dVar2, i, str4, bqVar, gVar5, b50Var, gVar6, b31Var, cpVar2, f9Var), bfVar3), i9.k.G(193191817, new i98.bp(f9Var, b31Var2, gVar7, b50Var, gVar8, iM, gVar9, z10), bfVar3), bfVar3, 432);
                } else {
                    ((h9.bf) mVar3).C4();
                }
                break;
        }
        return p51.b2.B;
    }

    public /* synthetic */ mn(j27.j jVar, h0.jh jhVar, k51.bz bzVar, String str, p69.k kVar, p69.k kVar2, h9.c6 c6Var, p69.g gVar, f52.g gVar2, Context context, boolean z, k61.b8 b8Var, h9.c6 c6Var2, p69.b bVar, h9.c6 c6Var3) {
        this.CL = jVar;
        this.CM = jhVar;
        this.CN = bzVar;
        this.CG = str;
        this.CP = kVar;
        this.JX = kVar2;
        this.JZ = c6Var;
        this.CH = gVar;
        this.K0 = gVar2;
        this.K1 = context;
        this.CJ = z;
        this.K2 = b8Var;
        this.K3 = c6Var2;
        this.CK = bVar;
        this.K4 = c6Var3;
    }

    public /* synthetic */ mn(p69.g gVar, g98.d dVar, String str, n4.bq bqVar, p69.g gVar2, b50 b50Var, p69.g gVar3, b31 b31Var, k61.cp cpVar, d09.f9 f9Var, b31 b31Var2, p69.g gVar4, p69.g gVar5, p69.g gVar6, boolean z) {
        this.CH = gVar;
        this.CL = dVar;
        this.CG = str;
        this.CM = bqVar;
        this.CN = gVar2;
        this.CP = b50Var;
        this.JX = gVar3;
        this.JZ = b31Var;
        this.K4 = cpVar;
        this.K0 = f9Var;
        this.K1 = b31Var2;
        this.CK = gVar4;
        this.K2 = gVar5;
        this.K3 = gVar6;
        this.CJ = z;
    }
}
