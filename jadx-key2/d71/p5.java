package d71;

import android.content.Context;
import d54.b49;
import d54.rw;
import f16.cq3;
import f36.zf;
import j84.cr6;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p5 implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ float CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ p5(float f, Object obj, byte b) {
        this.CF = b;
        this.CG = f;
        this.CH = obj;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        h9.bf bfVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p52.bb bbVar = p52.bb.CF;
        float f = this.CG;
        Object obj4 = this.CH;
        int i = 0;
        int i24 = 0;
        switch (b) {
            case 0:
                r8 r8Var = (r8) obj4;
                m1.cc ccVar = (m1.cc) obj;
                m1.c6 c6Var = (m1.c6) obj2;
                o6.b bVar = (o6.b) obj3;
                int iL = o6.b.L(bVar.B);
                float fMin = Math.min(1.0f, iL / ccVar.D9(196.0f));
                int iD = p72.c.D(ccVar.D9(r8Var.CG) * fMin);
                int iBX = ccVar.BX(f) + ((iL - iD) - p72.c.D(ccVar.D9(r8Var.CH) * fMin));
                long j = bVar.B;
                int iMin = Math.min(o6.b.M(j), p72.c.D(iBX * r8Var.CF));
                if (!((iMin >= 0) & (iBX >= 0))) {
                    d2.fn.S("width(", iMin, iBX, ") and height(", ") must be >= 0");
                }
                return ccVar.C7(o6.b.M(j), iL, bbVar, new p6(c6Var.BM(o6.c.K(iMin, iMin, iBX, iBX)), bVar, iD, (byte) 0));
            case 1:
                c91.cp cpVar = (c91.cp) obj4;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar;
                if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                    com.anthropic.claude.chat.bottomsheet.dp.H(this.CG, cpVar.D, 0, bfVar2, cpVar.C, cpVar.B);
                } else {
                    bfVar2.C4();
                }
                return b2Var;
            case 2:
                m1.cc ccVar2 = (m1.cc) obj;
                m1.d2 d2VarBM = ((m1.c6) obj2).BM(((o6.b) obj3).B);
                return ccVar2.C7(d2VarBM.CF, d2VarBM.CG + (((d5.dl) obj4).H.N() > ccVar2.BX(f) ? ccVar2.BX(8.0f) : 0), bbVar, new e32.f(d2VarBM, (byte) 19));
            case 3:
                f16.h1 h1Var = (f16.h1) obj4;
                e6.d dVar = (e6.d) obj;
                h9.m mVar2 = (h9.m) obj2;
                if (d55.fc.T((Integer) obj3, mVar2, dVar, mVar2)) {
                    h9.bf bfVar3 = (h9.bf) mVar2;
                    cq3.K(true, (p69.b) g51.r.C(bfVar3, bfVar3.L(h1Var), new b49(i, h1Var, "21ee2174903c", i24, (byte) 12)), e4.q.BB(zf.C(dVar), 0.0f, this.CG, 0.0f, 0.0f, 13), 0, 0, null, false, bfVar3, 6, 120);
                } else {
                    ((h9.bf) mVar2).C4();
                }
                return b2Var;
            case 4:
                m1.cc ccVar3 = (m1.cc) obj;
                o6.b bVar2 = (o6.b) obj3;
                m1.d2 d2VarBM2 = ((m1.c6) obj2).BM(o6.b.C(bVar2.B, 0, 0, 0, p76.v.K(p72.c.D((ccVar3.BX(f) - ((e4.f2) obj4).B(ccVar3)) * 0.5f), o6.b.N(bVar2.B), o6.b.L(bVar2.B)), 7));
                return ccVar3.C7(d2VarBM2.CF, d2VarBM2.CG, bbVar, new e89.bp(d2VarBM2, (byte) 24));
            case 5:
                h40.c1 c1Var = (h40.c1) obj4;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar3 = (h9.m) obj2;
                if (b05.dg.V((Integer) obj3, mVar3, b4Var, mVar3)) {
                    k9.d dVar2 = c1Var.K;
                    if (dVar2 == null || o6.h.D(b4Var.F(), 900.0f) > 0) {
                        dVar2 = null;
                    }
                    if (dVar2 == null || ((Boolean) c1Var.L.getValue()).booleanValue()) {
                        bfVar = (h9.bf) mVar3;
                        bfVar.CD(-1144045774);
                    } else {
                        bfVar = (h9.bf) mVar3;
                        bfVar.CD(-1699475974);
                        d5.t.F(dVar2, null, e4.q.BB(e4.dn.F(j6.s.CF, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13), j6.c.CG, m1.b0.CJ, 0.0f, null, bfVar, 28088, 96);
                    }
                    bfVar.Z(false);
                    d2.r.G(199680, 20, null, d2.c5.K(null, 0.0f, 3), mVar3, h35.b7.B2(b4Var, f), null, i9.k.G(739431768, new g90.b0(dVar2, (byte) 18), mVar3), !c1Var.F());
                } else {
                    ((h9.bf) mVar3).C4();
                }
                return b2Var;
            case 6:
                h85.b3 b3Var = (h85.b3) obj;
                h84.c cVarB0 = h02.c.B0(((Float) obj2).floatValue(), ((Float) obj3).floatValue(), f, 48.0f);
                List list = b3Var.B6;
                b3Var.B6 = new ArrayList();
                ((h85.d6) obj4).B(b3Var, cVarB0);
                List list2 = b3Var.B6;
                b3Var.B6 = list;
                String strBP = h01.bv.BP(p52.b2.C9(list2, null, null, null, new h83.b7((byte) 10), 31), 500);
                h87.bk.JC.getClass();
                h87.bj bjVar = h87.bf.C;
                h84.x xVar = h84.x.INSTANCE;
                p52.b9 b9Var = p52.b9.CF;
                h84.r rVarD = b3Var.D(cVarB0, bjVar, strBP, xVar, b9Var);
                if (rVarD != null) {
                    b3Var.BL(rVarD, 0, b3Var.M.size(), b9Var);
                }
                return b2Var;
            case 7:
                p70.b5 b5Var = (p70.b5) obj4;
                m1.cc ccVar4 = (m1.cc) obj;
                o6.b bVar3 = (o6.b) obj3;
                m1.d2 d2VarBM3 = ((m1.c6) obj2).BM(bVar3.B);
                b5Var.CF = d2VarBM3.CG;
                return ccVar4.C7(d2VarBM3.CF, p76.v.K(ccVar4.BX(48.0f) - (ccVar4.BX(f) * 2), o6.b.N(bVar3.B), b5Var.CF), bbVar, new i98.p(d2VarBM3, (byte) 26));
            case 8:
                m1.cc ccVar5 = (m1.cc) obj;
                long j30 = ((o6.b) obj3).B;
                m1.d2 d2VarBM4 = ((m1.c6) obj2).BM(o6.b.C(j30, 0, 0, 0, o6.c.H(j30, ccVar5.BX(f) + ((Number) ((rw) obj4).get()).intValue()), 7));
                return ccVar5.C7(d2VarBM4.CF, d2VarBM4.CG, bbVar, new cr6(d2VarBM4, (byte) 15));
            case 9:
                Context context = (Context) obj4;
                v8.b bVar4 = (v8.b) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (g51.d.J6(mVar4, g51.d.H4(mVar4, bVar4, iIntValue2, iIntValue2))) {
                    l6.f.B(new u4.b(R.drawable.claude_spark_icon), context.getApplicationInfo().loadLabel(context.getPackageManager()).toString(), v3.w.Q(f), 0, new u4.g(new u4.x(bVar4)), mVar4, 32768, 8);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return b2Var;
            default:
                p69.g gVar = (p69.g) obj4;
                m1.cc ccVar6 = (m1.cc) obj;
                m1.c6 c6Var2 = (m1.c6) obj2;
                o6.b bVar5 = (o6.b) obj3;
                int iD2 = 0;
                if (gVar != null && o6.b.H(bVar5.B)) {
                    iD2 = p72.c.D(((Number) gVar.invoke(Integer.valueOf(o6.b.M(bVar5.B)))).floatValue());
                }
                long j60 = bVar5.B;
                int iL2 = o6.b.J(j60) ? o6.b.L(j60) : p76.v.K(ccVar6.BX(f) + iD2, o6.b.N(j60), o6.b.L(j60));
                m1.d2 d2VarBM5 = c6Var2.BM(o6.b.C(bVar5.B, 0, 0, iL2, iL2, 3));
                return ccVar6.C7(d2VarBM5.CF, d2VarBM5.CG, bbVar, new k67.bn(d2VarBM5, (byte) 12));
        }
    }

    public /* synthetic */ p5(Object obj, float f, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = f;
    }
}
