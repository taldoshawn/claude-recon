package f41;

import d98.b50;
import e89.x6;
import e89.x9;
import f16.dl6;
import f33.c31;
import f36.b35;
import f36.bb5;
import j10.mq;
import j18.d59;

/* JADX INFO: loaded from: classes4.dex */
public final class gw implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ gw(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        switch (this.CF) {
            case 0:
                g16.b2 b2Var = (g16.b2) obj;
                return new d8(((l1) b2Var.G(l1.class, null)).B(), (f16.fz) b2Var.G(f16.fz.class, null), ((lm) b2Var.G(lm.class, null)).CG);
            case 1:
                return new fn(((l1) ((g16.b2) obj).G(l1.class, null)).B());
            case 2:
                return new fp(((l1) ((g16.b2) obj).G(l1.class, null)).B());
            case 3:
                g16.b2 b2Var2 = (g16.b2) obj;
                l1 l1Var = (l1) b2Var2.G(l1.class, null);
                f34.g gVar = new f34.g((dl6) b2Var2.G(dl6.class, null));
                if (!l1Var.B()) {
                    gVar = null;
                }
                return new fx(gVar);
            case 4:
                g16.b2 b2Var3 = (g16.b2) obj;
                return new fs((l0) b2Var3.G(l0.class, null), (l9) b2Var3.G(l9.class, null), (h4) b2Var3.G(h4.class, null), (dl6) b2Var3.G(dl6.class, null), (j10.ls) b2Var3.G(j10.ls.class, null), (g66.bg) b2Var3.G(g66.bg.class, null), (h68.b) b2Var3.G(h68.b.class, null));
            case 5:
                return new g1(((l1) ((g16.b2) obj).G(l1.class, null)).B());
            case 6:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new dq((kk) b2Var4.G(kk.class, null), (kx) b2Var4.G(kx.class, null), (kj) b2Var4.G(kj.class, null));
            case 7:
                return new fb((lc) ((g16.b2) obj).G(lc.class, null));
            case 8:
                return new g2((lf) ((g16.b2) obj).G(lf.class, null));
            case 9:
                g16.b2 b2Var5 = (g16.b2) obj;
                final l1 l1Var2 = (l1) b2Var5.G(l1.class, null);
                final l9 l9Var = (l9) b2Var5.G(l9.class, null);
                final f16.ct ctVar = (f16.ct) b2Var5.G(f16.ct.class, null);
                final f16.fz fzVar = (f16.fz) b2Var5.G(f16.fz.class, null);
                return new x9() { // from class: f41.g4
                    @Override // e89.x9
                    public final x6 CB() {
                        d59 d59VarC = l9Var.C();
                        Boolean boolValueOf = d59VarC != null ? Boolean.valueOf(f07.b3.BN(d59VarC)) : null;
                        if (l1Var2.B() && ctVar.C() && !p70.q.H(boolValueOf, Boolean.FALSE)) {
                            g21.k kVar = fzVar.B;
                            f16.cw.C.getClass();
                            if (g21.p.C(kVar, f16.cw.C0())) {
                                return boolValueOf == null ? x6.CG : x6.CF;
                            }
                        }
                        return x6.CH;
                    }
                };
            case 10:
                g16.b2 b2Var6 = (g16.b2) obj;
                return new h1((g21.k) b2Var6.G(g21.k.class, null), (f16.ct) b2Var6.G(f16.ct.class, null));
            case 11:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new g9((l0) b2Var7.G(l0.class, null), (h1) b2Var7.G(h1.class, null), (mq) b2Var7.G(mq.class, null), (dl6) b2Var7.G(dl6.class, null));
            case 12:
                g16.b2 b2Var8 = (g16.b2) obj;
                j3 j3Var = (j3) b2Var8.G(j3.class, null);
                l9 l9Var2 = (l9) b2Var8.G(l9.class, null);
                int i = v.C;
                return new t(j3Var, l9Var2);
            case 13:
                g16.b2 b2Var9 = (g16.b2) obj;
                x xVar = (x) b2Var9.G(x.class, null);
                j7 j7Var = (j7) b2Var9.G(j7.class, null);
                g62.c cVar = (g62.c) b2Var9.G(g62.c.class, null);
                int i24 = b4.F;
                return new b3(xVar, cVar, j7Var);
            case 14:
                g16.b2 b2Var10 = (g16.b2) obj;
                j7 j7Var2 = (j7) b2Var10.G(j7.class, null);
                j5 j5Var = (j5) b2Var10.G(j5.class, null);
                fs fsVar = (fs) b2Var10.G(fs.class, null);
                g62.c cVar2 = (g62.c) b2Var10.G(g62.c.class, null);
                int i39 = b4.F;
                return new b2(fsVar, j7Var2, j5Var, cVar2);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b2 b2Var11 = (g16.b2) obj;
                return new jw((l0) b2Var11.G(l0.class, null), (f33.gf) b2Var11.G(f33.gf.class, null));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var12 = (g16.b2) obj;
                b50 b50Var = (b50) b2Var12.G(b50.class, null);
                c68.b1 b1Var = (c68.b1) b2Var12.G(c68.b1.class, null);
                l9 l9Var3 = (l9) b2Var12.G(l9.class, null);
                d6 d6Var = (d6) b2Var12.G(d6.class, null);
                f11.bd bdVar = (f11.bd) b2Var12.G(f11.bd.class, null);
                g34.g gVar2 = (g34.g) b2Var12.G(g34.g.class, null);
                g48.k kVar = (g48.k) b2Var12.G(g48.k.class, null);
                g62.c cVar3 = (g62.c) b2Var12.G(g62.c.class, null);
                c72.bb bbVar = (c72.bb) b2Var12.G(c72.bb.class, null);
                cr crVar = (cr) b2Var12.G(cr.class, null);
                String strB1 = k26.h.B1(b50Var.B);
                return strB1 != null ? new cq(new fq(strB1, b1Var, new d9(l9Var3, (byte) 2), new f17.f(l9Var3, l9.class, "codeSurface", "getCodeSurface()Lcom/anthropic/claude/analytics/events/CodeEvents$CodeSurface;", 0, (byte) 26), new bb5(d6Var, (byte) 24), new bs(bdVar, strB1, (byte) 20), new f92.c9(gVar2, cVar3, kVar, (byte) 17), new f15.dp(bbVar, (byte) 2)), crVar) : hr.CF;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.b2 b2Var13 = (g16.b2) obj;
                final l1 l1Var3 = (l1) b2Var13.G(l1.class, null);
                final g07.b bVar = (g07.b) b2Var13.G(g07.b.class, null);
                final l0 l0Var = (l0) b2Var13.G(l0.class, null);
                k32.dg dgVar = (k32.dg) b2Var13.G(k32.dg.class, null);
                final d57.b3 b3Var = (d57.b3) b2Var13.G(d57.b3.class, null);
                final l9 l9Var4 = (l9) b2Var13.G(l9.class, null);
                final ln lnVar = (ln) b2Var13.G(ln.class, null);
                final f16.ct ctVar2 = (f16.ct) b2Var13.G(f16.ct.class, null);
                final kk kkVar = (kk) b2Var13.G(kk.class, null);
                final g62.c cVar4 = (g62.c) b2Var13.G(g62.c.class, null);
                final String str = dgVar.B;
                return new e89.h5() { // from class: f41.br
                    @Override // e89.h5
                    public final e89.h0 K() {
                        if (!l1Var3.B() || !((i59.b) bVar).B()) {
                            return null;
                        }
                        f17.f fVar = new f17.f(l0Var, l0.class, "id", "getId-UFAIyc8()Ljava/lang/String;", 0, (byte) 24);
                        c31 c31VarC8 = f07.bs.C8("1.261211.51", 26121151, b3Var.B, "release");
                        f17.f fVar2 = new f17.f(l9Var4, l9.class, "shown", "getShown()Lcom/anthropic/claude/sessions/types/SessionResource;", 0, (byte) 25);
                        f34.kp kpVar = new f34.kp(ctVar2, lnVar, (byte) 6);
                        kk kkVar2 = kkVar;
                        return new f19.cn(kpVar, fVar, str, c31VarC8, fVar2, new bq(kkVar2, (byte) 0), new bq(kkVar2, (byte) 1), new b35(0, cVar4, null, "", "0e861d5a7311", 0, (byte) 18));
                    }
                };
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new ks();
            default:
                return new lt((g21.k) ((g16.b2) obj).G(g21.k.class, null));
        }
    }
}
