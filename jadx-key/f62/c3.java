package f62;

import e89.sm;
import e92.kl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public abstract class c3 {
    public static final g16.v B = new g16.v(new f49.l(19));
    public static final g16.v C = new g16.v(new bx(18));

    public static final void B(g04.bf bfVar, kg kgVar, long j) {
        bfVar.B();
        jc jcVar = (jc) bfVar.C;
        Long l = (Long) ((p83.l) jcVar.F9.getValue()).get(kgVar);
        long jLongValue = (l != null ? l.longValue() : 0L) + 1;
        bfVar.B();
        bfVar.B();
        jcVar.F9.setValue(((p83.l) jcVar.F9.getValue()).BB(kgVar, Long.valueOf(jLongValue)));
        bfVar.D(new gf(kgVar, j, jLongValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static dm C(kl klVar, h3 h3Var, d85.d dVar, k26.g gVar, n nVar, boolean z, int i) {
        p96.f fVar = (p96.f) klVar.C;
        d87.b bVar = f78.g.H;
        d87.b bVar2 = f78.g.J;
        if ((i & 128) != 0) {
            z = false;
        }
        dm dmVar = new dm(new f78.g(dVar, k26.h.B3(gVar), z, bVar, bVar2), gVar, nVar, klVar, h3Var);
        nVar.J0();
        p90.b9.BF(fVar, null, 0, new h0(h3Var, dmVar, null, 0 == true ? 1 : 0), 3);
        p90.b9.BF(fVar, null, 0, new h0(h3Var, dmVar, 0 == true ? 1 : 0, (byte) 1), 3);
        return dmVar;
    }

    public static final c61.g1 D(h3 h3Var, n nVar) {
        return M(f78.r.D(nVar.LK(), ((Boolean) h3Var.BN.invoke()).booleanValue(), ((Boolean) h3Var.BP.invoke()).booleanValue(), Boolean.FALSE.booleanValue(), false, false, p52.bc_.CF, false, false, false, false, F(nVar), 192560), false, false, false);
    }

    public static final boolean F(n nVar) {
        return nVar.JB() && nVar.K7() == f76.bn.CF && nVar.C().L0 != 2;
    }

    public static final boolean G(k26.g gVar, n nVar) {
        return (gVar instanceof k26.c) && nVar.equals(x.CH);
    }

    public static final i28.h H(e73.r rVar, bl blVar, c0 c0Var, q20.s sVar, g12.j jVar, n00.d dVar, i02.gv gvVar, List list, c2 c2Var, d47.bw bwVar, p51.h hVar, q20.bf bfVar, q20.bf bfVar2, f78.b6 b6Var, String str, f78.bf bfVar3) {
        boolean zB2 = i3.b.B2(bfVar, bfVar2);
        boolean zBooleanValue = ((Boolean) ((f11.f) rVar.J).invoke()).booleanValue();
        OkHttpClient okHttpClient = (OkHttpClient) c0Var.invoke();
        String strFL = p79.x.FL(bfVar.L, '/');
        p90.b4 b4VarC = jVar.C();
        f78.f fVar = new f78.f(str, (String) rVar.C, (Map) rVar.D, bfVar2, (f4.b5) dVar.CG, (f11.l) rVar.F, (c2) rVar.G, (d17.b) rVar.H, (i14.f) rVar.M, zBooleanValue);
        e58.bl blVar2 = new e58.bl(c2Var, dVar, bfVar, bfVar2, (byte) 5);
        d38.bc_ bc_Var = new d38.bc_(zB2, (Object) bwVar, (byte) 15);
        p96.f fVar2 = (p96.f) rVar.K;
        e92.hm hmVarJ = J(rVar, dVar, hVar, bfVar, bfVar2, b6Var, str, bfVar3);
        int i = f78.bd.C;
        n00.d dVar2 = new n00.d((byte) 19);
        q20.bn bnVarC = okHttpClient.C();
        i3.b.C5(bnVarC);
        bnVarC.G = new sm((byte) 20);
        bnVarC.N = q20.z.JT;
        bnVarC.K = q20.c.JS;
        bnVarC.L = false;
        bnVarC.M = false;
        f78.bd.C(bnVarC, sVar);
        List<Object> list2 = okHttpClient.C;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof i13.p) {
                obj = ((i13.p) obj).J;
            } else if (!(obj instanceof i13.v)) {
                obj = null;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj2 = arrayList.get(i24);
            i24++;
            bnVarC.B((q20.bh) obj2);
        }
        bnVarC.D.add(fVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q20.bh bhVar = (q20.bh) it.next();
            if (bhVar instanceof i23.j) {
                bnVarC.B(bhVar);
            } else {
                bnVarC.F.add(bhVar);
            }
        }
        OkHttpClient okHttpClient2 = new OkHttpClient(bnVarC);
        if (bfVar3 != null) {
            q20.bn bnVarC2 = okHttpClient2.C();
            bnVarC2.G(bfVar3.B);
            okHttpClient2 = new OkHttpClient(bnVarC2);
        }
        i27.h hVar2 = new i27.h(new i27.k(new i13.c0(okHttpClient2, new d37.db((byte) 26)), strFL.concat("/"), blVar2, bc_Var), zBooleanValue, dVar2, bfVar3 != null ? new f53.ch((Object) bfVar3, false, (byte) 15) : f78.b9.CF, b4VarC, fVar2, f78.bb.CF, gvVar);
        return hmVarJ == null ? hVar2 : new i27.p((f15.kf) hmVarJ.CG, hVar2, new f78.b8(hmVarJ, hVar2, zBooleanValue, dVar2, bfVar3, b4VarC, fVar2, gvVar));
    }

    public static final e92.hm J(e73.r rVar, n00.d dVar, p51.h hVar, q20.bf bfVar, q20.bf bfVar2, f78.b6 b6Var, String str, f78.bf bfVar3) {
        if (bfVar.equals(i3.b.B1(null, (String) rVar.B, b6Var.CF))) {
            return new e92.hm((Object) new f15.kf(dVar, bfVar, bfVar2, (Object) rVar, (byte) 3), (Object) new e58.bl(hVar, b6Var, str, bfVar3, (byte) 4), (byte) 9);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public static final f60.b4 K(n nVar, j jVar, k26.g gVar, h3 h3Var, boolean z, boolean z8, boolean z10, String str) {
        int i;
        boolean z11;
        int i24 = jVar.L7;
        int iX = d2.fn.X(jVar.L0);
        if (iX != 0) {
            i = 3;
            if (iX == 1) {
                i = 2;
                if (!((Boolean) h3Var.N.invoke()).booleanValue()) {
                    i = 1;
                }
            }
        } else {
            i = 1;
        }
        if (G(gVar, nVar)) {
            z11 = true;
        } else {
            z11 = false;
            if ((gVar instanceof k26.f) && ((k26.f) gVar).B == k26.bk.CF && nVar.equals(x.CH)) {
                z11 = true;
            }
        }
        boolean zBooleanValue = ((Boolean) h3Var.W.invoke()).booleanValue();
        boolean z12 = jVar.JX;
        boolean z13 = jVar.JZ;
        boolean z14 = jVar.KC;
        int i39 = jVar.L1;
        boolean z15 = d2.fn.X(i24) != 0;
        boolean z16 = d2.fn.X(i24) != 0;
        boolean z17 = jVar.K0;
        boolean z18 = jVar.K1;
        boolean z19 = jVar.K2;
        int i100 = jVar.L2;
        boolean z20 = jVar.K3;
        boolean z21 = jVar.K9;
        int i101 = jVar.L3;
        int i102 = jVar.L4;
        boolean z22 = jVar.K5;
        boolean z23 = nVar.K7() == f76.bn.CG;
        f60.b3 b3Var = jVar.K4;
        return new f60.b4(true, i, z, z8, z10, z11, false, jVar.KF, zBooleanValue, z12, z13, z14, i39, z17, jVar.L5, z15, z16, z21, z18, z19, i100, i102, z20, z23, b3Var, z22, i101, jVar.K6, jVar.K7, jVar.K8, jVar.L6, jVar.KB, jVar.KZ, jVar.KD, jVar.KS, jVar.KG, jVar.KH, jVar.KJ, jVar.KK, jVar.KL, jVar.KM, jVar.KN, jVar.KP, G(gVar, nVar), nVar.G1() ? k3.CF : null, jVar.KQ, jVar.KR, jVar.KT, jVar.KV, jVar.KW, jVar.KX, str, -1996488384, 1049680, 0);
    }

    public static final boolean L(jc jcVar, kg kgVar, long j) {
        Long l = (Long) ((p83.l) jcVar.F9.getValue()).get(kgVar);
        return l != null && l.longValue() == j;
    }

    public static final c61.g1 M(c61.g1 g1Var, boolean z, boolean z8, boolean z10) {
        return c61.g1.L(g1Var, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, z10, false, false, false, false, false, false, false, false, false, z8, false, false, z, null, null, false, null, -134217729, -1089537, -6291713, 2097022);
    }
}
