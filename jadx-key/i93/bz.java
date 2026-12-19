package i93;

import d72.kl;
import d72.nr;
import d89.kh;
import f04.f1;
import f16.cx9;
import h0.jh;
import h0.kt;
import h14.fw;
import h34.gf;
import h34.jd;
import j49.dv;
import j49.fc;
import j49.gx;
import j77.f7;
import j84.b31;
import j84.cf2;
import j84.ph;
import j85.g2;
import j85.hb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import k07.dw;
import k09.fb;
import k51.hp;
import k51.hs;
import okhttp3.OkHttpClient;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bz implements p69.k {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ bz(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }

    private final Object B(Object obj, Object obj2, Object obj3) {
        j57.x xVar = (j57.x) this.CG;
        m4.dm dmVar = (m4.dm) this.CH;
        p69.b bVar = (p69.b) this.CJ;
        e4.cz czVar = (e4.cz) obj;
        h9.m mVar = (h9.m) obj2;
        if (d26.g.G((Integer) obj3, mVar, czVar, mVar)) {
            h9.bf bfVar = (h9.bf) mVar;
            b5.D(xVar.P6(), ((Boolean) xVar.CM.getValue()).booleanValue(), xVar.K8, (p69.b) g51.r.C(bfVar, bfVar.L(xVar), new j57.j(xVar, (byte) 3)), xVar.P8(), xVar.P4(), xVar.P3(), ((Boolean) xVar.K1.getValue()).booleanValue(), ((Boolean) xVar.JZ.getValue()).booleanValue(), (Integer) xVar.K0.getValue(), (j56.g) xVar.K2.getValue(), ((Boolean) xVar.K4.getValue()).booleanValue(), xVar.K5.N(), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(xVar), new dv(0, xVar, null, "", "d1e775c1adce", 0, (byte) 29))), (p69.g) ((p70.m) g51.r.C(bfVar, bfVar.L(xVar), new j40.f(1, xVar, null, "", "dcc3318210ca", 0, (byte) 27))), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(xVar), new j57.b0(0, xVar, null, "", "7b22d2e4728d", 0, (byte) 0))), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(xVar), new j57.b0(0, xVar, null, "", "b78316911845", 0, (byte) 1))), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(xVar), new j57.b0(0, xVar, null, "", "056672f16a07", 0, (byte) 2))), (p69.b) g51.r.C(bfVar, bfVar.N(dmVar), new d52.ck(dmVar, (byte) 14)), bVar, e4.q.B5(e4.dn.F(j6.s.CF, 1.0f), czVar), bfVar, 0, 0, 0);
        } else {
            ((h9.bf) mVar).C4();
        }
        return p51.b2.B;
    }

    private final Object C(Object obj, Object obj2, Object obj3) {
        h9.c6 c6Var = (h9.c6) this.CG;
        p69.b bVar = (p69.b) this.CH;
        j79.f fVar = (j79.f) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            j79.r rVar = (j79.r) c6Var.getValue();
            if (rVar == null) {
                bfVar.CD(1692667160);
                bfVar.Z(false);
            } else {
                bfVar.CD(1692667161);
                p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
                boolean zL = bfVar.L(pVar);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = new j79.v(pVar);
                    bfVar.CQ(objBV);
                }
                j79.v vVar = (j79.v) objBV;
                String str = rVar.B;
                String str2 = rVar.D;
                boolean z = rVar.F;
                j78.bj.D(1572864, bfVar, e4.q.BB(j6.s.CF, 0.0f, 12.0f, 0.0f, 0.0f, 13), str, str2, rVar.G, rVar.C, (p69.b) g51.r.C(bfVar, bfVar.L(bVar) | bfVar.N(fVar) | bfVar.L(rVar) | bfVar.N(vVar), new j24.bp((Object) bVar, (Object) fVar, (Object) rVar, (Object) vVar, (byte) 21)), z, rVar.J);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object D(Object obj, Object obj2, Object obj3) {
        p51.k kVar;
        j86.b4 b4Var;
        String str;
        String strB;
        hb hbVar;
        String strB2;
        j86.b3 b3Var = (j86.b3) this.CG;
        j86.b4 b4Var2 = (j86.b4) this.CH;
        fw fwVar = (fw) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            bfVar.CD(-517647615);
            j86.p pVar = b3Var.B;
            j86.p pVar2 = b3Var.B;
            h9.cj cjVar = b3Var.M;
            h9.cj cjVar2 = pVar.S;
            j86.b bVar = pVar.D;
            j86.x xVarN = pVar.N();
            if (xVarN == null || !xVarN.JX) {
                xVarN = null;
            }
            p51.k kVar2 = new p51.k("a13", null);
            if (xVarN != null) {
                kVar = new p51.k("a14", Long.valueOf(xVarN.C));
            } else {
                kVar = new p51.k("a17", null);
                if (pVar.N() == null && !bVar.B() && !bVar.B.F().G.G) {
                    kVar = null;
                }
            }
            if (xVarN == null || (b4Var = xVarN.D) == null) {
                b4Var = b4Var2;
            }
            List listC0 = p52.t.C0(new p51.k[]{kVar2, kVar, new p51.k("a15", Long.valueOf(b4Var.B39()))});
            ArrayList arrayList = new ArrayList(p52.b3.B5(listC0, 10));
            ArrayList arrayList2 = (ArrayList) listC0;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList2.get(i);
                i++;
                p51.k kVar3 = (p51.k) obj4;
                String str2 = (String) kVar3.CF;
                Long l = (Long) kVar3.CG;
                if (l == null) {
                    bfVar.CD(-2082722206);
                    bfVar.Z(false);
                    strB2 = null;
                } else {
                    bfVar.CD(-2082722205);
                    long jLongValue = l.longValue();
                    k55.j jVarBV = j78.k.BV(bfVar, 0, 1);
                    p80.n nVar = p80.n.CH;
                    strB2 = jVarBV.B(p80.h.B(jLongValue), 6);
                    bfVar.Z(false);
                }
                if (strB2 == null) {
                    strB2 = "";
                }
                arrayList.add(b4Var2.B38(str2, strB2));
            }
            bfVar.Z(false);
            String strC9 = p52.b2.C9(arrayList, " ", null, null, null, 62);
            bfVar.CD(-517644172);
            boolean zT = pVar.T();
            if (pVar.Q() == null) {
                str = "a16";
            } else if (pVar.P() != null && !pVar.R()) {
                str = "a5";
            } else if (((j86.l) cjVar2.getValue()) == j86.l.CF) {
                str = "a6";
            } else {
                str = ((j86.l) cjVar2.getValue()) == j86.l.CG ? "a4" : "a3";
            }
            Long lP = pVar.P();
            if (lP == null) {
                bfVar.CD(491312952);
                bfVar.Z(false);
                strB = null;
            } else {
                bfVar.CD(491312953);
                long jLongValue2 = lP.longValue();
                k55.j jVarBV2 = j78.k.BV(bfVar, 0, 1);
                p80.n nVar2 = p80.n.CH;
                strB = jVarBV2.B(p80.h.B(jLongValue2), 6);
                bfVar.Z(false);
            }
            boolean z = ((p90.c7) b3Var.P.getValue()) != null;
            if (pVar.R()) {
                hbVar = new hb(0, b3Var, null, "", "e866789ef6dd", 0, (byte) 7);
            } else {
                hbVar = new hb(0, b3Var, null, "", "34569119743f", 0, (byte) 8);
                if (!((Boolean) cjVar.getValue()).booleanValue() || pVar2.Q() == null) {
                    hbVar = null;
                }
            }
            hb hbVar2 = new hb(0, b3Var, null, "", "1ff1acad9be4", 0, (byte) 6);
            if (!((Boolean) cjVar.getValue()).booleanValue()) {
                hbVar2 = null;
            }
            hb hbVar3 = new hb(0, b3Var, null, "", "34569119743f", 0, (byte) 8);
            if (!((Boolean) cjVar.getValue()).booleanValue() || pVar2.Q() == null) {
                hbVar3 = null;
            }
            if (!pVar.R()) {
                hbVar3 = null;
            }
            j86.g gVar = new j86.g(b3Var, (byte) 4);
            if (pVar.N() == null && !bVar.B() && !bVar.B.F().G.G) {
                gVar = null;
            }
            float f = fwVar.D;
            float f22 = h12.c.H;
            j6.s sVar = j6.s.CF;
            j77.ck.B7(b4Var2, zT, str, strB, z, strC9, hbVar, hbVar2, hbVar3, gVar, e4.q.BB(sVar, 0.0f, f, 0.0f, f22, 5), bfVar, 0, 0);
            bfVar.Z(false);
            g51.h.B(bfVar, e4.q.BB(sVar, 0.0f, 0.0f, 0.0f, fwVar.C, 7), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (pVar.P() != null) {
                bfVar.CD(177249864);
                e37.c6 c6Var = b3Var.L;
                p76.n nVarQ = p52.v.Q(p79.x.D8(b4Var2.B38("s2", new Object[0])));
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(nVarQ, 10));
                Iterator it = nVarQ.iterator();
                while (((p76.m) it).CH) {
                    int iNextInt = ((p52.bh) it).nextInt();
                    arrayList3.add(p79.x.FG(b4Var2.B38("s8", e37.c6.H(c6Var, iNextInt, new g2((byte) 28)), e37.c6.H(c6Var, iNextInt, new g2((byte) 29)), e37.c6.H(c6Var, iNextInt, new j86.c3((byte) 0))) + "\n" + p52.b2.C9(b4Var2.J, null, null, null, new h50.b2((Object) b4Var2, (Object) c6Var, iNextInt, (byte) 16), 31)).toString());
                }
                j77.cm.F(b4Var2, arrayList3, (p69.b) ((p70.m) g51.r.C(bfVar, false, new hb(0, b3Var, null, "", "6169ea26e07b", 0, (byte) 2))), bfVar, 0);
            } else {
                bfVar.CD(1199829423);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object F(Object obj, Object obj2, Object obj3) {
        j86.b4 b4Var = (j86.b4) this.CG;
        ArrayList arrayList = (ArrayList) this.CH;
        p69.b bVar = (p69.b) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        boolean zC1 = bfVar.C1((iIntValue & 17) != 16, iIntValue & 1);
        p51.b2 b2Var = p51.b2.B;
        if (!zC1) {
            bfVar.C4();
            return b2Var;
        }
        bfVar.CD(1518180141);
        List listD8 = p79.x.D8(b4Var.B38("s2", new Object[0]));
        Iterator it = listD8.iterator();
        Iterator it2 = arrayList.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(p52.b3.B5(listD8, 10), p52.b3.B5(arrayList, 10)));
        while (it.hasNext() && it2.hasNext()) {
            h12.r.R(null, (String) it.next(), null, null, null, null, (String) it2.next(), null, 0, null, false, 0, null, null, null, null, null, bfVar, 390, 0, 131000);
            arrayList2.add(b2Var);
        }
        bfVar.Z(false);
        h12.r.L(null, b4Var.B38("s11", new Object[0]), bVar, e4.dn.H(j6.s.CF, 1.0f), false, false, null, null, 0, null, null, 0, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar, 3078, 0, 0, 134217712);
        return b2Var;
    }

    private final Object G(Object obj, Object obj2, Object obj3) {
        String str = (String) this.CG;
        g86.b7 b7Var = (g86.b7) this.CH;
        String str2 = (String) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            i9.d dVarG = i9.k.G(693817142, new ph(b7Var, (byte) 11), bfVar);
            if (str == null) {
                e8.l.B5(bfVar, -1954522565, 6, dVarG, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1954484063);
                g86.cl.D(b7Var, null, false, dVarG, bfVar, 3078, 6);
                g86.bd.B(str, b7Var, null, str2, 0, false, null, bfVar, 48, 116);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    private final Object H(Object obj, Object obj2, Object obj3) {
        fb fbVar = (fb) this.CG;
        k15.p pVar = (k15.p) this.CH;
        j96.bd bdVar = (j96.bd) this.CJ;
        h9.m mVar = (h9.m) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        h9.bf bfVar = (h9.bf) mVar;
        if (bfVar.C1((iIntValue & 17) != 16, iIntValue & 1)) {
            j78.c0.G(fbVar, (p69.g) g51.r.C(bfVar, bfVar.N(pVar) | bfVar.N(bdVar), new cf2(pVar, bdVar, (byte) 29)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:203:0x0430  */
    /* JADX WARN: Code duplicated, block: B:238:0x051b  */
    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        h9.bf bfVar;
        h32.x xVar;
        String strQ;
        String str;
        boolean z;
        String str2;
        boolean z8;
        int i;
        boolean z10;
        b13.c4 c4Var;
        boolean z11;
        p58.f fVar = null;
        String str3 = null;
        switch (this.CF) {
            case 0:
                ck ckVar = (ck) this.CG;
                cl clVar = (cl) this.CH;
                c0 c0Var = (c0) this.CJ;
                i22.n nVar = (i22.n) obj2;
                dl dlVar = (dl) obj3;
                OkHttpClient okHttpClient = (ckVar == ck.VIEW && clVar == null) ? c0Var.F : c0Var.D;
                q38.j jVar = new q38.j(okHttpClient.B9, (q20.br) c0Var.B.invoke(nVar), new dp(dlVar), new Random(), okHttpClient.B5, okHttpClient.B7, okHttpClient.B6);
                jVar.F(okHttpClient);
                return new f34.g(jVar);
            case 1:
                i99.bt btVar = (i99.bt) this.CG;
                j01.bl blVar = (j01.bl) this.CH;
                j01.c8 c8Var = (j01.c8) this.CJ;
                g82.d dVar = (g82.d) obj;
                h9.m mVar = (h9.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                int iF = g51.d.F(mVar, dVar, iIntValue, iIntValue);
                if (g51.d.J6(mVar, iF)) {
                    byte b = 1;
                    if (btVar != null) {
                        bfVar = (h9.bf) mVar;
                        bfVar.CD(-954408054);
                        g04.b.B(false, i9.k.G(491841687, new j01.b5(btVar, blVar, c8Var, b), bfVar), dVar, bfVar, ((iF << 6) & 896) | 48, 1);
                    } else {
                        bfVar = (h9.bf) mVar;
                        bfVar.CD(478202124);
                    }
                    bfVar.Z(false);
                    g04.b.B(false, i9.k.G(-1288706862, new j01.b6(btVar, (byte) 4), mVar), dVar, mVar, ((iF << 6) & 896) | 48, 1);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return p51.b2.B;
            case 2:
                j20.c1 c1Var = (j20.c1) this.CG;
                p69.b bVar = (p69.b) this.CH;
                hp hpVar = (hp) this.CJ;
                h9.m mVar2 = (h9.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                h9.bf bfVar2 = (h9.bf) mVar2;
                if (bfVar2.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    com.anthropic.claude.settings.j.K(new j20.r(c1Var, false, bVar, hs.D(j6.s.CF, hpVar, c1Var)), null, null, null, null, bfVar2, 384, 26);
                } else {
                    bfVar2.C4();
                }
                return p51.b2.B;
            case 3:
                String str4 = (String) this.CG;
                n4.bs bsVar = (n4.bs) this.CH;
                String str5 = (String) this.CJ;
                h9.m mVar3 = (h9.m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                h9.bf bfVar3 = (h9.bf) mVar3;
                if (bfVar3.C1((iIntValue3 & 17) != 16, iIntValue3 & 1)) {
                    j93.b3 b3Var = j93.b4.B;
                    kt.C(str4, null, j93.b4.B(bfVar3).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bsVar, bfVar3, 0, 0, 131066);
                    f1.N(str5, null, null, j93.b4.B(bfVar3).B.CZ(), j93.b4.B(bfVar3).B.BW(), null, null, null, null, 0, 0, false, bfVar3, 0, 0, 8142);
                } else {
                    bfVar3.C4();
                }
                return p51.b2.B;
            case 4:
                p69.g gVar = (p69.g) this.CG;
                p69.g gVar2 = (p69.g) this.CH;
                j25.c1 c1Var2 = (j25.c1) this.CJ;
                List list = (List) obj;
                h9.m mVar4 = (h9.m) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                int iH4 = g51.d.H4(mVar4, list, iIntValue4, iIntValue4);
                if (g51.d.J6(mVar4, iH4)) {
                    j25.cr.C(list, gVar, gVar2, c1Var2.C, null, mVar4, iH4 & 14);
                } else {
                    ((h9.bf) mVar4).C4();
                }
                return p51.b2.B;
            case 5:
                List<String> list2 = (List) this.CG;
                k51.bz bzVar = (k51.bz) this.CH;
                p69.g gVar3 = (p69.g) this.CJ;
                h9.m mVar5 = (h9.m) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                h9.bf bfVar4 = (h9.bf) mVar5;
                if (bfVar4.C1((iIntValue5 & 17) != 16, iIntValue5 & 1)) {
                    for (String str6 : list2) {
                        bfVar4.C8(-128940991, str6);
                        i90.l.C(str6, g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f141c28, new Object[]{str6}, bfVar4), bzVar, (p69.b) g51.r.C(bfVar4, bfVar4.L(gVar3) | bfVar4.L(str6), new cx9(gVar3, str6, (byte) 28)), null, bfVar4, 0, 16);
                        bfVar4.Z(false);
                    }
                } else {
                    bfVar4.C4();
                }
                return p51.b2.B;
            case 6:
                List<h32.j> list3 = (List) this.CG;
                List list4 = (List) this.CH;
                p69.g gVar4 = (p69.g) this.CJ;
                h9.m mVar6 = (h9.m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                h9.bf bfVar5 = (h9.bf) mVar6;
                if (bfVar5.C1((iIntValue6 & 17) != 16, iIntValue6 & 1)) {
                    for (h32.j jVar2 : list3) {
                        h01.bs.G(g35.f.S(jVar2.C, bfVar5), list4.contains(jVar2), 1, (p69.b) g51.r.C(bfVar5, bfVar5.L(gVar4) | bfVar5.N(jVar2), new j24.cm(gVar4, jVar2, (byte) 20)), null, null, null, false, bfVar5, 384, 240);
                    }
                } else {
                    bfVar5.C4();
                }
                return p51.b2.B;
            case 7:
                j29.w wVar = (j29.w) this.CG;
                j29.k kVar = (j29.k) this.CH;
                j77.p pVar = (j77.p) this.CJ;
                j6.w wVar2 = (j6.w) obj;
                h9.m mVar7 = (h9.m) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                int iF2 = g51.d.F(mVar7, wVar2, iIntValue7, iIntValue7);
                if (g51.d.J6(mVar7, iF2)) {
                    g3.w wVar3 = wVar.JZ;
                    int i24 = R.string._0_resource_name_obfuscated_res_0x7f141267;
                    if (kVar != null && (xVar = kVar.B) != null) {
                        i24 = ((f21.f) xVar).G;
                    }
                    String strS = g35.f.S(i24, mVar7);
                    j77.j jVar3 = wVar.K2;
                    if (pVar == null) {
                        jVar3 = null;
                    }
                    j29.b1.G(wVar3, strS, wVar2, jVar3, mVar7, (iF2 << 6) & 896);
                } else {
                    ((h9.bf) mVar7).C4();
                }
                return p51.b2.B;
            case 8:
                jd jdVar = (jd) this.CG;
                g16.b2 b2Var = (g16.b2) this.CH;
                jh jhVar = (jh) this.CJ;
                h9.m mVar8 = (h9.m) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                h9.bf bfVar6 = (h9.bf) mVar8;
                if (bfVar6.C1((iIntValue8 & 17) != 16, iIntValue8 & 1)) {
                    if (jdVar != null) {
                        bfVar6.CD(-1300874635);
                        i94.bw.R(p52.t.C0(new g25.l[]{(g25.m) b2Var.J(g25.m.class, null), (g25.k) b2Var.J(g25.k.class, null)}), jdVar, jhVar, null, null, bfVar6, 0);
                    } else {
                        bfVar6.CD(-1672275401);
                    }
                    bfVar6.Z(false);
                } else {
                    bfVar6.C4();
                }
                return p51.b2.B;
            case 9:
                j34.b bVar2 = (j34.b) this.CG;
                j34.x xVar2 = (j34.x) this.CH;
                p69.g gVar5 = (p69.g) this.CJ;
                h9.m mVar9 = (h9.m) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                h9.bf bfVar7 = (h9.bf) mVar9;
                if (bfVar7.C1((iIntValue9 & 17) != 16, iIntValue9 & 1)) {
                    String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14141f, bfVar7);
                    if (bVar2 == null) {
                        strQ = d37.b5.Q(bfVar7, -1257339306, R.string._0_resource_name_obfuscated_res_0x7f141421, bfVar7, false);
                    } else {
                        bfVar7.CD(-322748187);
                        bfVar7.Z(false);
                        strQ = "";
                    }
                    h12.r.H(null, 0, strS2, strQ, bfVar7, 4);
                    g86.cl.B0(384, 2, bfVar7, i9.k.G(1527354971, new j32.bb(bVar2, gVar5, (byte) 3), bfVar7), e4.q.B8(e4.dn.H(j6.s.CF, 1.0f), h12.c.B, 0.0f, 2), false);
                    h12.r.D(0, 0, 6, bfVar7, null, xVar2.C);
                } else {
                    bfVar7.C4();
                }
                return p51.b2.B;
            case 10:
                k15.h hVar = (k15.h) this.CG;
                dw dwVar = (dw) this.CH;
                Map map = (Map) this.CJ;
                e4.cz czVar = (e4.cz) obj;
                h9.m mVar10 = (h9.m) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                int iF3 = g51.d.F(mVar10, czVar, iIntValue10, iIntValue10);
                if (g51.d.J6(mVar10, iF3)) {
                    h9.bf bfVar8 = (h9.bf) mVar10;
                    nr.F(null, null, czVar, false, new e4.m(8.0f, true, new f62.bs((byte) 9)), null, null, false, null, null, (p69.g) g51.r.C(bfVar8, bfVar8.N(hVar) | bfVar8.N(dwVar) | bfVar8.N(map), new j25.bf(hVar, dwVar, map, (byte) 7)), bfVar8, ((iF3 << 6) & 896) | 24576, 0, 1003);
                } else {
                    ((h9.bf) mVar10).C4();
                }
                return p51.b2.B;
            case 11:
                h9.c6 c6Var = (h9.c6) this.CG;
                j38.b bVar3 = (j38.b) this.CH;
                p69.g gVar6 = (p69.g) this.CJ;
                p69.b bVar4 = (p69.b) obj;
                h9.m mVar11 = (h9.m) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                int iG5 = g51.d.G5(mVar11, bVar4, iIntValue11, iIntValue11);
                if (g51.d.J6(mVar11, iG5)) {
                    h03.bw.B(((Boolean) c6Var.getValue()).booleanValue(), bVar4, new j29.b0((Object) bVar4, (Object) bVar3, (Object) gVar6, (byte) 5), null, 0L, null, null, null, null, 0.0f, false, false, false, null, null, mVar11, (iG5 << 3) & 112, 0, 131064);
                } else {
                    ((h9.bf) mVar11).C4();
                }
                return p51.b2.B;
            case 12:
                k58.bb bbVar = (k58.bb) this.CG;
                p69.b bVar5 = (p69.b) this.CH;
                c68.b1 b1Var = (c68.b1) this.CJ;
                e4.b4 b4Var = (e4.b4) obj;
                h9.m mVar12 = (h9.m) obj2;
                if (b05.dg.V((Integer) obj3, mVar12, b4Var, mVar12)) {
                    long jD = o6.p.D(b4Var.F(), b4Var.D());
                    i9.d dVar2 = i90.l.J;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(394058360, new h50.d((byte) 21), false);
                        i90.l.J = dVar2;
                    }
                    j42.h.D(bbVar, jD, bVar5, b1Var, dVar2, mVar12, 24576);
                } else {
                    ((h9.bf) mVar12).C4();
                }
                return p51.b2.B;
            case 13:
                gf gfVar = (gf) this.CG;
                p69.g gVar7 = (p69.g) this.CH;
                p69.b bVar6 = (p69.b) this.CJ;
                h9.m mVar13 = (h9.m) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                h9.bf bfVar9 = (h9.bf) mVar13;
                if (bfVar9.C1((iIntValue12 & 17) != 16, iIntValue12 & 1)) {
                    h12.r.L(g98.w.B(g98.d.F.B1, bfVar9, 0), (String) gfVar.D, (p69.b) g51.r.C(bfVar9, bfVar9.L(gVar7) | bfVar9.L(bVar6), new kh(gVar7, bVar6, (byte) 27)), e4.dn.H(j6.s.CF, 1.0f), false, false, null, null, 0, null, null, 0, null, null, 0L, null, null, false, null, null, null, null, null, null, null, false, null, bfVar9, 3080, 0, 0, 134217712);
                } else {
                    bfVar9.C4();
                }
                return p51.b2.B;
            case 14:
                j46.h hVar2 = (j46.h) this.CG;
                k51.bz bzVar2 = (k51.bz) this.CH;
                p69.g gVar8 = (p69.g) this.CJ;
                h9.m mVar14 = (h9.m) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                h9.bf bfVar10 = (h9.bf) mVar14;
                if (bfVar10.C1((iIntValue13 & 17) != 16, iIntValue13 & 1)) {
                    for (j10.n nVar2 : ((j46.f) hVar2).CF) {
                        bfVar10.C8(1128048339, new j10.q(nVar2.B));
                        boolean zL = bfVar10.L(gVar8) | bfVar10.N(nVar2);
                        Object objBV = bfVar10.BV();
                        if (zL || objBV == h9.l.B) {
                            objBV = new j34.q(gVar8, nVar2, (byte) 16);
                            bfVar10.CQ(objBV);
                        }
                        i94.c2.W(nVar2, bzVar2, (p69.b) objBV, bfVar10, 0);
                        bfVar10.Z(false);
                    }
                } else {
                    bfVar10.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j46.b4 b4Var2 = (j46.b4) this.CG;
                p69.b bVar7 = (p69.b) this.CH;
                p69.b bVar8 = (p69.b) this.CJ;
                h9.m mVar15 = (h9.m) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                h9.bf bfVar11 = (h9.bf) mVar15;
                if (bfVar11.C1((iIntValue14 & 17) != 16, iIntValue14 & 1)) {
                    h9.b3 b3Var2 = b4Var2.CP;
                    h9.b3 b3Var3 = b4Var2.JX;
                    i33.bx bxVar = b4Var2.CH;
                    if (((Boolean) b3Var2.getValue()).booleanValue()) {
                        bfVar11.CD(927238315);
                        String str7 = (String) b3Var3.getValue();
                        if (str7 == null) {
                            p99.d.B3("Required value was null.");
                            return null;
                        }
                        h.F(str7, bVar7, bfVar11, 0);
                        bfVar11.Z(false);
                    } else if (bxVar.Q() == null) {
                        bfVar11.CD(927416906);
                        i12.x xVarP0 = b4Var2.P0();
                        if (xVarP0 == null || (str2 = (String) b3Var3.getValue()) == null) {
                            p99.d.B3("Required value was null.");
                            return null;
                        }
                        boolean zH = bxVar.H();
                        i33.bx bxVar2 = b4Var2.CH;
                        h.K(xVarP0, str2, zH, (p69.b) ((p70.m) g51.r.C(bfVar11, bfVar11.L(bxVar2), new j45.d(0, bxVar2, null, "", "000212172356", 0, (byte) 11))), bfVar11, 0);
                        bfVar11.Z(false);
                    } else {
                        bfVar11.CD(927653405);
                        int iC = bxVar.C();
                        i12.x xVarP1 = b4Var2.P0();
                        if (xVarP1 == null || (str = (String) b3Var3.getValue()) == null) {
                            p99.d.B3("Required value was null.");
                            return null;
                        }
                        boolean zP1 = b4Var2.P1();
                        Boolean bool = (Boolean) b4Var2.CJ.G.getValue();
                        if (b4Var2.P1() || bxVar.R()) {
                            z = b4Var2.P2() ? false : true;
                        }
                        if (!b4Var2.P1() && !bxVar.R()) {
                            str3 = (String) bxVar.R.getValue();
                        }
                        h.H(iC, xVarP1, str, zP1, bool, z, str3, (p69.g) ((p70.m) g51.r.C(bfVar11, bfVar11.L(b4Var2), new j40.f(1, b4Var2, null, "", "47a02d625564", 0, (byte) 6))), bVar8, false, bfVar11, 0);
                        l01.m.C(null, (p69.g) g51.r.C(bfVar11, bfVar11.L(b4Var2), new kl(b4Var2, fVar, (byte) 5)), bfVar11, 0, 1);
                        if (((Boolean) b4Var2.K0.getValue()).booleanValue()) {
                            bfVar11.CD(928475339);
                            h.Z(((g64.w) b4Var2.CL).B1, (p69.b) ((p70.m) g51.r.C(bfVar11, bfVar11.L(b4Var2), new j45.d(0, b4Var2, null, "", "7c5fd7ae2245", 0, (byte) 12))), bfVar11, 0);
                            bfVar11.Z(false);
                        } else {
                            bfVar11.CD(928611801);
                            bfVar11.Z(false);
                        }
                        bfVar11.Z(false);
                    }
                } else {
                    bfVar11.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                j47.b8 b8Var = (j47.b8) this.CG;
                e32.t tVar = (e32.t) this.CH;
                p69.g gVar9 = (p69.g) this.CJ;
                p69.l lVar = (p69.l) obj;
                h9.m mVar16 = (h9.m) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                int iG6 = g51.d.G5(mVar16, lVar, iIntValue15, iIntValue15);
                if (g51.d.J6(mVar16, iG6)) {
                    h9.bf bfVar12 = (h9.bf) mVar16;
                    p69.b bVar9 = (p69.b) g51.r.C(bfVar12, bfVar12.L(b8Var) | bfVar12.N(tVar), new j34.q(b8Var, tVar, (byte) 20));
                    if (((j47.f) b8Var.K9.getValue()) == null) {
                        z8 = ((Boolean) b8Var.KD.getValue()).booleanValue();
                    }
                    b7.G(bVar9, gVar9, z8, lVar, bfVar12, (iG6 << 9) & 7168);
                } else {
                    ((h9.bf) mVar16).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                j49.b1 b1Var2 = (j49.b1) this.CG;
                j49.q qVar = (j49.q) this.CH;
                d5.dl dlVar2 = (d5.dl) this.CJ;
                m1.cc ccVar = (m1.cc) obj;
                m1.c6 c6Var2 = (m1.c6) obj2;
                o6.b bVar10 = (o6.b) obj3;
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    h9.cf cfVar = dlVar2.B;
                    h9.cf cfVar2 = dlVar2.B;
                    int iN = cfVar.N();
                    j4.k.F(lVarB, lVarC, gVarG);
                    if (iN != b1Var2.Z) {
                        b1Var2.X = 0;
                    }
                    int i39 = (ccVar.BP() || b1Var2.W) ? iN : b1Var2.B0 + iN;
                    m1.d2 d2VarBM = c6Var2.BM(bVar10.B);
                    int i100 = i39;
                    if (!ccVar.BP()) {
                        if (qVar != null && b1Var2.F) {
                            int i101 = b1Var2.T + b1Var2.N;
                            boolean z12 = b1Var2.G || ((qVar.H || ((c4Var = qVar.J) != null && c4Var.CG == i39 && p80.j.J(p80.v.K(((p80.v) c4Var.CH).CF), j49.dd.B) < 0)) && !b1Var2.H && i101 - i39 <= b1Var2.R);
                            if (!b1Var2.H && ((!b1Var2.L || i39 >= b1Var2.T) && i39 > ccVar.BX(24.0f) && b1Var2.M > 0)) {
                                z10 = i101 - i39 < b1Var2.R / 2;
                            }
                            if ((b1Var2.K || b1Var2.G) && (z12 || z10)) {
                                i100 += qVar.F - b1Var2.N;
                            }
                            if (b1Var2.J && b1Var2.G && qVar.F > b1Var2.N) {
                                qVar.K.setValue(Boolean.TRUE);
                            }
                            if (i100 != i39) {
                                b1Var2.P = true;
                            }
                        }
                        int iK = p76.v.K(b1Var2.R - d2VarBM.CG, 0, b1Var2.Q);
                        if (b1Var2.P) {
                            i100 += iK + (b1Var2.S - b1Var2.T);
                            if (b1Var2.W) {
                                i100 += b1Var2.X;
                            }
                            b1Var2.X = 0;
                            j4.l lVarB2 = j4.k.B();
                            p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                            j4.l lVarC2 = j4.k.C(lVarB2);
                            try {
                                dlVar2.Q(i100 - cfVar2.N());
                                j4.k.F(lVarB2, lVarC2, gVarG2);
                            } catch (Throwable th) {
                                j4.k.F(lVarB2, lVarC2, gVarG2);
                                throw th;
                            }
                        }
                        if (qVar != null) {
                            j4.l lVarB3 = j4.k.B();
                            p69.g gVarG3 = lVarB3 != null ? lVarB3.G() : null;
                            j4.l lVarC3 = j4.k.C(lVarB3);
                            try {
                                int iN2 = cfVar2.N();
                                j4.k.F(lVarB3, lVarC3, gVarG3);
                                b13.c4 c4Var2 = qVar.J;
                                if (c4Var2 != null) {
                                    if (c4Var2.CG != i39) {
                                        c4Var2 = null;
                                    }
                                    if (c4Var2 != null) {
                                        c4Var2.CG = iN2;
                                    }
                                }
                                b1Var2.F = false;
                                b1Var2.M = qVar.G;
                                b1Var2.N = qVar.F;
                            } catch (Throwable th2) {
                                j4.k.F(lVarB3, lVarC3, gVarG3);
                                throw th2;
                            }
                        }
                        b1Var2.P = false;
                        b1Var2.W = false;
                        b1Var2.R = d2VarBM.CG;
                        b1Var2.T = b1Var2.S;
                    }
                    j4.l lVarB4 = j4.k.B();
                    p69.g gVarG4 = lVarB4 != null ? lVarB4.G() : null;
                    j4.l lVarC4 = j4.k.C(lVarB4);
                    try {
                        int iN3 = cfVar2.N();
                        j4.k.F(lVarB4, lVarC4, gVarG4);
                        b1Var2.Z = iN3;
                        int i102 = b1Var2.X;
                        int i103 = (i100 - iN3) - (i39 - iN);
                        if (i103 < 0) {
                            i103 = 0;
                        }
                        b1Var2.X = i103 + i102;
                        if (!ccVar.BP() || qVar == null) {
                            i = 0;
                        } else {
                            int i104 = b1Var2.B0;
                            int i105 = iN - b1Var2.Z;
                            if (i105 < 0) {
                                i105 = 0;
                            }
                            i = i104 + i105;
                        }
                        b1Var2.B0 = i;
                        return ccVar.C7(d2VarBM.CF, d2VarBM.CG, p52.bb.CF, new i98.p(d2VarBM, (byte) 8));
                    } catch (Throwable th3) {
                        j4.k.F(lVarB4, lVarC4, gVarG4);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th4;
                }
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p69.j jVar4 = (p69.j) this.CG;
                j49.br brVar = (j49.br) this.CH;
                j49.bv bvVar = (j49.bv) this.CJ;
                e4.b7 b7Var = (e4.b7) obj;
                h9.m mVar17 = (h9.m) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                int iF4 = g51.d.F(mVar17, b7Var, iIntValue16, iIntValue16);
                if (g51.d.J6(mVar17, iF4)) {
                    h9.bf bfVar13 = (h9.bf) mVar17;
                    j49.cv.V(b7Var, (p69.g) g51.r.C(bfVar13, bfVar13.L(jVar4) | bfVar13.L(brVar), new j34.b3(jVar4, brVar, (byte) 20)), bvVar.G, bfVar13, iF4 & 14);
                } else {
                    ((h9.bf) mVar17).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                k51.bz bzVar3 = (k51.bz) this.CG;
                p69.b bVar11 = (p69.b) this.CH;
                j49.bv bvVar2 = (j49.bv) this.CJ;
                o6.h hVar3 = (o6.h) obj;
                h9.m mVar18 = (h9.m) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                if ((iIntValue17 & 6) == 0) {
                    iIntValue17 |= ((h9.bf) mVar18).H(hVar3.CF) ? 4 : 2;
                }
                if (g51.d.J6(mVar18, iIntValue17)) {
                    gx.P(bzVar3, bVar11, bvVar2.G, hVar3, false, null, mVar18, (iIntValue17 << 9) & 7168, 48);
                } else {
                    ((h9.bf) mVar18).C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p69.g gVar10 = (p69.g) this.CG;
                fc fcVar = (fc) this.CH;
                j49.bv bvVar3 = (j49.bv) this.CJ;
                p69.j jVar5 = (p69.j) obj;
                h9.m mVar19 = (h9.m) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                int iG7 = g51.d.G5(mVar19, jVar5, iIntValue18, iIntValue18);
                if (g51.d.J6(mVar19, iG7)) {
                    j49.f1.G(gVar10, fcVar, bvVar3.Q, jVar5, mVar19, ((iG7 << 9) & 7168) | 64, 0);
                } else {
                    ((h9.bf) mVar19).C4();
                }
                return p51.b2.B;
            case 21:
                List<q02.n> list5 = (List) this.CG;
                List list6 = (List) this.CH;
                p69.j jVar6 = (p69.j) this.CJ;
                h9.m mVar20 = (h9.m) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                h9.bf bfVar14 = (h9.bf) mVar20;
                if (bfVar14.C1((iIntValue19 & 17) != 16, iIntValue19 & 1)) {
                    for (q02.n nVar3 : list5) {
                        if (list6 != null && list6.isEmpty()) {
                        }
                        Iterator it = list6.iterator();
                        do {
                            z11 = it.hasNext();
                            break;
                        } while (((d26.c) it.next()).B != j55.q.C(nVar3));
                        break;
                        h01.bs.G(f7.BZ(nVar3, bfVar14), z11, 1, (p69.b) g51.r.C(bfVar14, bfVar14.L(jVar6) | bfVar14.J(nVar3.ordinal()) | bfVar14.M(z11), new i98.c7((Object) jVar6, (Object) nVar3, z11, (byte) 8)), null, f7.C0(nVar3, true, false, bfVar14, 48, 4), new o6.h(40.0f), false, bfVar14, 1573248, 144);
                    }
                } else {
                    bfVar14.C4();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return B(obj, obj2, obj3);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return C(obj, obj2, obj3);
            case 24:
                j82.b bVar12 = (j82.b) this.CG;
                b31 b31Var = (b31) this.CH;
                k61.cp cpVar = (k61.cp) this.CJ;
                fw fwVar = (fw) obj;
                h9.m mVar21 = (h9.m) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                int iF5 = g51.d.F(mVar21, fwVar, iIntValue20, iIntValue20);
                if (g51.d.J6(mVar21, iF5)) {
                    j82.bh.G(bVar12, fwVar, b31Var, cpVar, mVar21, ((iF5 << 3) & 112) | 4608);
                } else {
                    ((h9.bf) mVar21).C4();
                }
                return p51.b2.B;
            case 25:
                return D(obj, obj2, obj3);
            case 26:
                return F(obj, obj2, obj3);
            case 27:
                return G(obj, obj2, obj3);
            case 28:
                return H(obj, obj2, obj3);
            default:
                i9.d dVar3 = (i9.d) this.CG;
                j93.b7 b7Var2 = (j93.b7) this.CH;
                i9.d dVar4 = (i9.d) this.CJ;
                h9.m mVar22 = (h9.m) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                h9.bf bfVar15 = (h9.bf) mVar22;
                if (bfVar15.C1((iIntValue21 & 17) != 16, iIntValue21 & 1)) {
                    n4.bs bsVarBP = f04.dp.BP(bfVar15);
                    Float fValueOf = Float.valueOf(0.6f);
                    j6.s sVar = j6.s.CF;
                    dVar3.X5(bsVarBP, fValueOf, sVar, bfVar15, 3504);
                    dVar3.X5(b7Var2.N, Float.valueOf(0.3f), sVar, bfVar15, 3504);
                    dVar4.invoke(bfVar15, 6);
                } else {
                    bfVar15.C4();
                }
                return p51.b2.B;
        }
    }
}
