package j84;

import android.content.Context;
import android.icu.text.ListFormatter;
import f16.dq2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h9 {
    public static final cx B = new cx((byte) 23);
    public static final c26.b5 C = new c26.b5(13);
    public static final char[] D = {8294, 8295, 8296};
    public static final m2.g F = new m2.g(new s1(6));
    public static final double[] G = {1.0d, 2.0d, 2.5d, 5.0d};
    public static volatile i9.d H;
    public static volatile i9.d J;
    public static volatile i9.d K;
    public static volatile i9.d L;
    public static volatile i9.d M;
    public static volatile i9.d N;

    public static final void B(j83.w wVar, p69.j jVar, p69.j jVar2, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1697709672);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.GB(bfVar, jVar2, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, wVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            k51.bz bzVarK = k51.c0.K(bfVar);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.BB(e4.dn.H(sVar, 1.0f), 0.0f, h12.c.H, 0.0f, 0.0f, 13), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (wVar instanceof j83.v) {
                bfVar.CD(-1312059447);
                nm.B6(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142593, bfVar), ((j83.v) wVar).B, true, bVar, c8.L(), false, false, false, null, k51.c0.G(sVar, bzVarK, bfVar, 6), false, k51.c0.L(sVar, bzVarK, bfVar, 6), bfVar, (iGF & 7168) | 384, 0, 1504);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1312048964);
                Q((j83.t) wVar, jVar, jVar2, k51.c0.P(sVar, bzVarK, bfVar, 6), bfVar, iGF & 1022);
                bfVar.Z(false);
            }
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j35.k((Object) wVar, (Object) jVar, (Object) jVar2, bVar, i, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:121:0x021d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0259  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:172:0x0341  */
    /* JADX WARN: Code duplicated, block: B:184:0x0372  */
    /* JADX WARN: Code duplicated, block: B:188:0x037a  */
    /* JADX WARN: Code duplicated, block: B:213:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:85:0x017d  */
    public static final void B0(j83.dt dtVar, j83.dv dvVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        h14.h9 h9Var;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(640535322);
        int iGB = g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, dvVar, i, g51.d.F(bfVar, dtVar, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            int i24 = iGB & 112;
            if (i24 != 32) {
                z = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object obj = (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 4) | z, new fz(dvVar, dtVar));
            Object objBV = bfVar.BV();
            Object obj2 = h9.l.B;
            if (objBV == obj2) {
                List listF = dtVar.F();
                if (listF != null && listF.isEmpty()) {
                    objBV = null;
                    break;
                }
                Iterator it = listF.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        objBV = null;
                        break;
                    } else if (j78.c0.BM(((j83.hm) it.next()).CB())) {
                        objBV = new g3.w((String) null, 3);
                        break;
                    }
                }
                bfVar.CQ(objBV);
            }
            g3.w wVar = (g3.w) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj2) {
                if (wVar != null) {
                    z21 = true;
                } else {
                    List listF2 = dtVar.F();
                    if (listF2 == null || !listF2.isEmpty()) {
                        Iterator it2 = listF2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                j81.g7 g7VarCB = ((j83.hm) it2.next()).CB();
                                if ((g7VarCB instanceof j81.fv) || (g7VarCB instanceof j81.ft) || (g7VarCB instanceof j81.g5)) {
                                    z21 = true;
                                }
                            }
                        }
                    }
                    z21 = false;
                }
                objBV2 = Boolean.valueOf(z21);
                bfVar.CQ(objBV2);
            }
            boolean zBooleanValue = ((Boolean) objBV2).booleanValue();
            k61.h hVarBJ = k26.h.BJ(bfVar);
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj2) {
                objBV3 = Boolean.valueOf(hVarBJ.BD());
                bfVar.CQ(objBV3);
            }
            boolean zBooleanValue2 = ((Boolean) objBV3).booleanValue();
            Object objBV4 = bfVar.BV();
            if (objBV4 == obj2) {
                objBV4 = Boolean.valueOf(dtVar.B() != null);
                bfVar.CQ(objBV4);
            }
            boolean zBooleanValue3 = ((Boolean) objBV4).booleanValue();
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj2) {
                List listF3 = dtVar.F();
                if (listF3 != null && listF3.isEmpty()) {
                    z20 = false;
                    break;
                }
                Iterator it3 = listF3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z20 = false;
                        break;
                    }
                    j81.g7 g7VarCB2 = ((j83.hm) it3.next()).CB();
                    j81.fp fpVar = g7VarCB2 instanceof j81.fp ? (j81.fp) g7VarCB2 : null;
                    if (fpVar != null) {
                        z20 = true;
                        if (fpVar.V) {
                            break;
                        }
                    }
                }
                objBV5 = Boolean.valueOf(z20);
                bfVar.CQ(objBV5);
            }
            boolean zBooleanValue4 = ((Boolean) objBV5).booleanValue();
            float fD7 = ((o6.d) bfVar.Q(m4.cm.H)).D7();
            boolean zQ = k67.bc_.Q(bfVar);
            bd0 bd0Var = bj0.B;
            h14.h9 h9Var2 = h14.h9.CF;
            h14.h9 h9Var3 = h14.h9.CH;
            if (fD7 <= 1.3f) {
                h9Var = h9Var2;
                if (zQ) {
                    h9Var = h9Var3;
                }
            } else {
                h9Var = h9Var3;
            }
            h14.h9 h9Var4 = h14.h9.CG;
            if (h9Var != h9Var2) {
                h9Var3 = h9Var;
            } else if (zBooleanValue) {
                h9Var3 = h9Var4;
            } else if (!zBooleanValue2 && !zBooleanValue4) {
                if (zBooleanValue3) {
                    h9Var3 = h14.h9.CJ;
                } else {
                    h9Var3 = h9Var;
                }
            }
            Object objBV6 = bfVar.BV();
            if (objBV6 == obj2) {
                objBV6 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV6);
            }
            h9.c6 c6Var = (h9.c6) objBV6;
            boolean zP = k67.bc_.P(bfVar);
            h14.h9 h9Var5 = h9Var3;
            if (((Boolean) c6Var.getValue()).booleanValue() && h9Var3 == h9Var2) {
                h9Var5 = h9Var4;
            }
            boolean zD = g51.r.D(iGB, 4);
            if (i24 != 32) {
                z8 = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, z8 | zD, new fz(dtVar, dvVar));
            if (i24 != 32) {
                z10 = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, bfVar.L(obj) | z10, new j83.tb(dvVar, obj, (byte) 18));
            if (i24 != 32) {
                z11 = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            p69.b bVar4 = (p69.b) g51.r.C(bfVar, g51.r.D(iGB, 256) | z11 | bfVar.L(obj), new d((Object) dvVar, (Object) bVar, obj, (byte) 7));
            if (i24 != 32) {
                z12 = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z12 = true;
                }
            } else {
                z12 = true;
            }
            bp7 bp7VarD = bf8.D(true, h9Var5, bVar2, bVar3, bVar4, (p69.b) g51.r.C(bfVar, z12, new fs(dvVar, (byte) 0)), bfVar, 6, 0);
            boolean z22 = dtVar instanceof j83.dp;
            bp7VarD.H(z22, bfVar, 0);
            Object objBV7 = bfVar.BV();
            Object obj3 = objBV7;
            if (objBV7 == obj2) {
                boolean[] zArr = {false};
                bfVar.CQ(zArr);
                obj3 = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj3;
            if (i24 != 32) {
                z13 = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z13 = true;
                }
            } else {
                z13 = true;
            }
            Object objBS = h9.j.BS((p69.b) g51.r.C(bfVar, g51.r.D(iGB, 4) | z13 | bfVar.N(zArr2) | bfVar.L(bp7VarD), new ft((Object) dvVar, (Object) dtVar, (Object) zArr2, (Object) bp7VarD, (byte) 0)), bfVar);
            h9.j.L(bfVar, bp7VarD, (p69.j) g51.r.C(bfVar, bfVar.L(bp7VarD) | bfVar.L(objBS), new j80.d7(bp7VarD, objBS, (byte) 25)));
            if (i24 != 32) {
                z14 = false;
                if ((iGB & 64) != 0 && bfVar.N(dvVar)) {
                    z14 = true;
                }
            } else {
                z14 = true;
            }
            p69.b bVar5 = (p69.b) g51.r.C(bfVar, bfVar.L(objBS) | z14 | bfVar.L(bp7VarD), new d((Object) dvVar, (Object) bp7VarD, objBS, (byte) 8));
            j83.dp dpVar = z22 ? (j83.dp) dtVar : null;
            j83.dn dnVar = dpVar != null ? dpVar.H : null;
            if (p70.q.H(dnVar, j83.dk.CH) || p70.q.H(dnVar, j83.dm.CH)) {
                z15 = true;
            } else {
                if (!(dnVar instanceof j83.dj) && !p70.q.H(dnVar, j83.dl.CH) && dnVar != null) {
                    o80.k.X();
                    return;
                }
                z15 = false;
            }
            Object objBV8 = bfVar.BV();
            if (objBV8 == obj2) {
                objBV8 = new j83.dt[1];
                bfVar.CQ(objBV8);
            }
            j83.dt[] dtVarArr = (j83.dt[]) objBV8;
            j83.dt dtVar2 = dtVarArr[0];
            if (!z15) {
                dtVar2 = null;
            }
            if (dtVar2 == null) {
                dtVar2 = dtVar;
            }
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(dtVarArr) | bfVar.L(dtVar2), new j83.tb(dtVarArr, dtVar2, (byte) 19)), bfVar);
            int[] iArr = (int[]) j3.b.H(new Object[0], (p69.b) g51.r.C(bfVar, false, new cx((byte) 19)), bfVar, 48);
            if (i24 != 32) {
                z16 = false;
                if ((iGB & 64) != 0 && bfVar.L(dvVar)) {
                    z16 = true;
                }
            } else {
                z16 = true;
            }
            boolean zL = bfVar.L(bp7VarD) | z16;
            Object objBV9 = bfVar.BV();
            if (zL || objBV9 == obj2) {
                objBV9 = new cj3(dvVar, new fv(bp7VarD, (byte) 0));
                bfVar.CQ(objBV9);
            }
            cj3 cj3Var = (cj3) objBV9;
            h14.h9 h9Var6 = h9Var3;
            if (bp7VarD.C().G || zP) {
                z17 = false;
            } else {
                z17 = true;
                if (h9Var6 != h9Var2 && h9Var6 != h9Var4) {
                    z17 = false;
                }
            }
            if (z17) {
                z18 = h9Var6 == h9Var2;
            }
            Object objBV10 = bfVar.BV();
            if (objBV10 == obj2) {
                objBV10 = new cl6();
                bfVar.CQ(objBV10);
            }
            cl6 cl6Var = (cl6) objBV10;
            Object objBV11 = bfVar.BV();
            if (objBV11 == obj2) {
                objBV11 = d5.t.R(k1.d.F(j6.s.CF, new fx(cl6Var, (byte) 2)));
                bfVar.CQ(objBV11);
            }
            j6.w wVar2 = (j6.w) objBV11;
            j83.dr drVar = dtVar instanceof j83.dr ? (j83.dr) dtVar : null;
            boolean z23 = (drVar != null ? drVar.H : null) != null;
            if (zBooleanValue || hVarBJ.BD() || zBooleanValue3) {
                z19 = false;
            } else {
                z19 = true;
                if (dvVar.J() && (z23 || ((Boolean) c6Var.getValue()).booleanValue())) {
                    z19 = false;
                }
            }
            boolean zJ = bp7VarD.J();
            h14.cx cxVar = (h14.cx) bfVar.Q(h14.d2.B);
            Object objBV12 = bfVar.BV();
            if (objBV12 == obj2) {
                objBV12 = d37.b5.F(bfVar);
            }
            h0.jh jhVar = (h0.jh) objBV12;
            if (!zJ) {
                jhVar = null;
            }
            String strG = dtVar.G();
            i9.d dVarG = i9.k.G(734053986, new hp((Object) dtVar2, (Object) dvVar, (Object) cl6Var, (byte) 6), bfVar);
            if (!zJ) {
                dVarG = null;
            }
            i9.d dVarG2 = i9.k.G(544442496, new j45.g((Object) dtVar2, (Object) bVar5, (byte) 26), bfVar);
            if (!zJ) {
                dVarG2 = null;
            }
            i9.d dVarG3 = i9.k.G(-98292486, new f36.gb(z15, (Object) dtVar2, (Object) cj3Var, (byte) 25), bfVar);
            if (!zJ) {
                dVarG3 = null;
            }
            bp7VarD.K(new bp8(strG, dVarG, z19, dVarG2, dVarG3, jhVar, wVar2, i9.k.G(-1013066623, new d52.j(jhVar, zArr2, bVar5, z15, cxVar, dtVar, hVarBJ, bp7VarD, dvVar, dtVar2, cj3Var, zP, z17, z18, zJ, cl6Var, zBooleanValue3, iArr, wVar, c6Var), bfVar)), bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.gm(dtVar, dvVar, bVar, i, (byte) 18);
        }
    }

    public static final void B1(final mz mzVar, List list, boolean z, p69.b bVar, h9.m mVar, int i) {
        j6.w wVarBK;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(199711285);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.BC(bfVar, z, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, mzVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            final byte b = 0;
            h9.j.J(mzVar, (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 4), new p69.g() { // from class: j84.fc
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b44 = b;
                    p51.b2 b2Var = p51.b2.B;
                    mz mzVar2 = mzVar;
                    switch (b44) {
                        case 0:
                            return new i46.q(mzVar2, (byte) 19);
                        case 1:
                            mzVar2.F = (m1.bh) obj;
                            return b2Var;
                        default:
                            mzVar2.G = ((k1.b6) obj).B();
                            return b2Var;
                    }
                }
            }), bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV;
            k61.h hVarBJ = k26.h.BJ(bfVar);
            l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
            k1.p pVar = (k1.p) bfVar.Q(m4.cm.J);
            WeakHashMap weakHashMap = e4.f4.B4;
            e4.f fVar = e4.cx.F(bfVar).D;
            e4.dz dzVarW = k67.bc_.W(bfVar);
            h9.c6 c6VarBS = h9.j.BS(list, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bVar, bfVar);
            boolean zD = g51.r.D(iGF, 4) | bfVar.L(hVarBJ) | bfVar.L(cVar) | bfVar.L(pVar);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                objBV2 = new k42.b(new k42.g(new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142494), null, null, null, 0, 30), R.string._0_resource_name_obfuscated_res_0x7f141301, new d54.sl(hVarBJ, cVar, mzVar, pVar, b2Var, c6VarBS, c6VarBS2), (g35.h) null, (List) null, (Object) null, 120);
                bfVar.CQ(objBV2);
            }
            k42.b bVar2 = (k42.b) objBV2;
            f36.tg tgVar = new f36.tg(fVar, dzVarW, z, e4.cx.F(bfVar).J, mzVar);
            j6.s sVar = j6.s.CF;
            j6.w wVarP = m1.x.P(sVar, tgVar);
            final byte b44 = 1;
            if (hVarBJ.BD()) {
                bfVar.CD(-1350884337);
                bfVar.Z(false);
                wVarBK = h14.hj.C(sVar, false, null, 3);
            } else {
                bfVar.CD(-1350883014);
                wVarBK = BK(sVar, null, bfVar, 1);
                bfVar.Z(false);
            }
            final byte b56 = 2;
            h16.b1.C(bVar2, (p69.b) g51.r.C(bfVar, false, new cx((byte) 17)), e4.q.B7(e4.q.BM(e4.dn.BB(e4.dn.H(k1.d.H(k1.d.N(m1.x.T(wVarP.TS(wVarBK), (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 4), new p69.g() { // from class: j84.fc
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b410 = b44;
                    p51.b2 b2Var2 = p51.b2.B;
                    mz mzVar2 = mzVar;
                    switch (b410) {
                        case 0:
                            return new i46.q(mzVar2, (byte) 19);
                        case 1:
                            mzVar2.F = (m1.bh) obj;
                            return b2Var2;
                        default:
                            mzVar2.G = ((k1.b6) obj).B();
                            return b2Var2;
                    }
                }
            })), (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 4), new p69.g() { // from class: j84.fc
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b410 = b56;
                    p51.b2 b2Var2 = p51.b2.B;
                    mz mzVar2 = mzVar;
                    switch (b410) {
                        case 0:
                            return new i46.q(mzVar2, (byte) 19);
                        case 1:
                            mzVar2.F = (m1.bh) obj;
                            return b2Var2;
                        default:
                            mzVar2.G = ((k1.b6) obj).B();
                            return b2Var2;
                    }
                }
            })), b2Var), 1.0f), null, 3), new e4.cl(e4.cx.F(bfVar).J, 32)), 16.0f, 12.0f), false, false, bfVar, 27704);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h93.c1((Object) mzVar, (Object) list, z, (Object) bVar, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    public static final void B2(j83.dt dtVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(472154510);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, dtVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            String strCN = null;
            if ((dtVar instanceof j83.dq) || j78.c0.BK(dtVar)) {
                bfVar.CD(-62743954);
                j82.fw fwVarBD = j78.c0.BD(dtVar);
                if (fwVarBD == null) {
                    bfVar.CD(-62743955);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1526044652);
                    strCN = CN(fwVarBD, bfVar);
                    bfVar.Z(false);
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-62732113);
                bfVar.Z(false);
            }
            if (strCN == null) {
                bfVar.CD(-1526035450);
                strCN = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f142495, new Object[]{g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142494, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141301, bfVar)}, bfVar);
                j83.dr drVar = dtVar instanceof j83.dr ? (j83.dr) dtVar : null;
                if (drVar == null || !drVar.K) {
                    strCN = null;
                }
            } else {
                bfVar.CD(-1526036318);
            }
            bfVar.Z(false);
            boolean z8 = dtVar instanceof j83.dr;
            if (z8) {
                z = strCN == null;
            }
            if (strCN == null) {
                bfVar.CD(-1526028893);
                strCN = BH(!z8, bfVar);
            } else {
                bfVar.CD(-1526029110);
            }
            bfVar.Z(false);
            if (strCN == null) {
                strCN = null;
                if (!j78.c0.BC(dtVar)) {
                    strCN = "";
                }
            }
            h14.f4.B.K(null, null, null, z, strCN, null, bVar, bfVar, 12582912 | ((iG7 << 15) & 3670016), 39);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.h5(dtVar, bVar, i, (byte) 13);
        }
    }

    public static final void B3(g3.w wVar, boolean z, h14.fw fwVar, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1653029983);
        int iBB = g51.d.BB(bfVar, fwVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, wVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            if (((Boolean) bfVar.Q(fr.B)).booleanValue()) {
                bfVar.CD(678920807);
                bfVar.Z(false);
                z8 = true;
            } else {
                bfVar.CD(576090368);
                if (z) {
                    bfVar.CD(576090647);
                    z8 = !k67.bc_.M(bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(678942110);
                    bfVar.Z(false);
                    z8 = false;
                }
                bfVar.Z(false);
            }
            h19.bc_.B(wVar, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412f3, bfVar), n1.x.C(k1.d.F(fr.B2(e4.dn.M(e4.dn.H(e4.q.B8(e4.q.B5(j6.s.CF, fwVar.B), 0.0f, h14.g1.R, 1), 1.0f), 48.0f, 0.0f, 2), z), (p69.g) g51.r.C(bfVar, bfVar.M(z8), new i56.f((byte) 19, z8))), false, (p69.g) g51.r.C(bfVar, g51.r.D(iBB, 32), new i56.f((byte) 20, z))), null, null, null, null, false, false, null, false, null, null, bfVar, iBB & 14, 0, 16376);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h98.r((Object) wVar, z, (Object) fwVar, i, (byte) 19);
        }
    }

    public static final void B4(String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-233276776);
        int iF = g51.d.F(bfVar, str, i, i);
        if (g51.d.J9(bfVar, iF)) {
            j93.b3 b3Var = j93.b4.B;
            h0.kt.C(str, null, nm.BB(j93.b4.B(bfVar)), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, j93.b4.D(bfVar).W.B.N, bfVar, iF & 14, 24960, 110586);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new r5(str, i, (byte) 1);
        }
    }

    public static final void B5(String str, boolean z, boolean z8, p69.g gVar, h9.m mVar, int i) {
        h0.fp fpVarX;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(31962636);
        int iGF = g51.d.GF(bfVar, gVar, i, g51.d.BP(bfVar, z8, i, 0, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            if (z) {
                bfVar.CD(651355419);
                h0.fp fpVarX2 = h03.c1.X(bfVar);
                j93.b3 b3Var = j93.b4.B;
                fpVarX = h0.fp.B(fpVarX2, j93.b4.B(bfVar).B.BW(), 0L, 0L, 0L, 254);
            } else {
                bfVar.CD(651357592);
                fpVarX = h03.c1.X(bfVar);
            }
            bfVar.Z(false);
            h03.c5.C(i9.k.G(1534517308, new d72.b2(str, z, (byte) 15), bfVar), (p69.b) g51.r.C(bfVar, g51.r.D(iGF, 2080), new d64.bq(gVar, z, (byte) 24)), n1.x.C(k56.q.M(j6.s.CF, z, bfVar, 2), false, (p69.g) g51.r.C(bfVar, g51.r.D(iGF, 32), new i56.f((byte) 16, z))), null, null, z8, fpVarX, null, false, null, null, bfVar, ((iGF << 9) & 458752) | 6, 0, 1944);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i74.t(str, z, z8, gVar, i, (byte) 2);
        }
    }

    public static final void B6(final d09.c0 c0Var, final j6.d dVar, final i9.d dVar2, h9.m mVar, final int i, final int i24) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1068772787);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.J(c0Var.ordinal()) ? 4 : 2) | i;
        }
        int iGB = g51.d.GB(bfVar, dVar2, i, g51.d.B5(bfVar, dVar, i, i24, i39));
        if (g51.d.JF(bfVar, iGB)) {
            if ((i24 & 2) != 0) {
                dVar = j6.c.K2;
            }
            String strBC = BC(c0Var, bfVar);
            if (strBC == null) {
                bfVar.CD(1217717217);
                ctVarB5 = d37.b5.H((iGB >> 6) & 14, dVar2, bfVar, false);
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: j84.g0
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i100 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                h9.B6(c0Var, dVar, dVar2, (h9.m) obj, iC2, i24);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i100 | 1);
                                h9.B6(c0Var, dVar, dVar2, (h9.m) obj, iC3, i24);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(593469754);
                bfVar.Z(false);
                e4.h.B(null, new e4.m(8.0f, true, new e4.g(dVar, (byte) 0)), null, j6.c.JZ, 0, 0, i9.k.G(-828097554, new f44.pv(dVar2, strBC, (byte) 2), bfVar), bfVar, 1575936, 53);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: j84.g0
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            h9.B6(c0Var, dVar, dVar2, (h9.m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            h9.B6(c0Var, dVar, dVar2, (h9.m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void B7(boolean z, p69.b bVar, h9.m mVar, int i) {
        float f;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1657686684);
        int iG7 = g51.d.G7(bfVar, bVar, i, g51.d.G(bfVar, z, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140ba3, bfVar);
            if (z) {
                j93.b3 b3Var = j93.b4.B;
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            j93.b3 b3Var2 = j93.b4.B;
            h0.f4 f4VarQ = h0.fz.Q(j93.bh.BG(j93.b4.B(bfVar).B.BJ(), f), j93.bh.BG(j93.b4.B(bfVar).B.BL(), f), 0L, 0L, bfVar, 24576, 12);
            byte b = 14;
            j6.w wVarC = j6.s.CF;
            byte b44 = 0;
            if (z) {
                bfVar.CD(-395943884);
                wVarC = n1.x.C(wVarC, false, (p69.g) g51.r.C(bfVar, false, new gf(b)));
            } else {
                bfVar.CD(-395942940);
            }
            bfVar.Z(false);
            k47.b0.C(bVar, f4VarQ, wVarC, false, strS, null, null, null, false, i9.k.G(-204251763, new k9(strS, b44), bfVar), bfVar, (iG7 >> 3) & 14, 6, 1000);
            bfVar = bfVar;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d61.k(z, bVar, i, (byte) 28);
        }
    }

    public static final void B8(String str, boolean z, p69.b bVar, boolean z8, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(758473117);
        int iGJ = g51.d.GJ(bfVar, bVar, i24, g51.d.BV(bfVar, z8, i24, g51.d.B8(bfVar, i, i24, g51.d.V(bfVar, str, i24, g51.d.G(bfVar, z, i24, i24)))));
        if (g51.d.J8(bfVar, iGJ)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = new mn();
                bfVar.CQ(objBV);
            }
            mn mnVar = (mn) objBV;
            boolean zD = g51.r.D(iGJ, 260);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                boolean z10 = false;
                if (!z && (mnVar.B || str != null)) {
                    z10 = true;
                }
                objBV2 = d37.b5.G(z10, bfVar);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(mnVar), new j78.ll(mnVar, (byte) 22)), bfVar);
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = d37.b5.G(z, bfVar);
            }
            h9.c6 c6Var2 = (h9.c6) objBV3;
            if (z || !((Boolean) c6Var2.getValue()).booleanValue()) {
                bfVar.CD(-149683803);
            } else {
                bfVar.CD(-1251755615);
                h9.j.R((p69.b) g51.r.C(bfVar, false, new dd(c6Var2, (byte) 12)), bfVar);
            }
            bfVar.Z(false);
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            boolean zC = dtVar.C();
            k61.h hVarBJ = k26.h.BJ(bfVar);
            boolean z11 = false;
            if (((Boolean) c6Var.getValue()).booleanValue() && z8) {
                z11 = true;
            }
            h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(z11), bfVar);
            Object objBV4 = bfVar.BV();
            if (objBV4 == bsVar) {
                boolean z12 = false;
                if (hVarBJ.BD() && (z || z8)) {
                    z12 = true;
                }
                objBV4 = d37.b5.G(z12, bfVar);
            }
            h9.c6 c6Var3 = (h9.c6) objBV4;
            if (((Boolean) c6Var3.getValue()).booleanValue()) {
                bfVar.CD(-148677543);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.L(dtVar) | bfVar.L(c6VarBS) | bfVar.L(hVarBJ), new f94.b5((Object) hVarBJ, (Object) dtVar, (Object) c6VarBS, (Object) c6Var3, (byte) 27)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-148419995);
                bfVar.Z(false);
            }
            if (((Boolean) c6Var.getValue()).booleanValue()) {
                bfVar.CD(-148397520);
                h9.j.L(bfVar, Integer.valueOf(i), (p69.j) g51.r.C(bfVar, bfVar.L(dtVar) | bfVar.L(c6Var), new h92.l(dtVar, c6Var3, c6Var, (byte) 20)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-148192827);
                bfVar.Z(false);
            }
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14248d, bfVar);
            if (!zC || !z || ((Boolean) c6Var2.getValue()).booleanValue()) {
                strS = null;
            }
            j6.s sVar = j6.s.CF;
            X(e4.dn.Z(sVar, 4.0f, 1.0f), strS, bfVar, 48);
            String strS2 = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142496, bfVar);
            if (str != null) {
                strS2 = str;
            }
            if (!zC || ((Boolean) c6Var3.getValue()).booleanValue() || !((Boolean) c6Var.getValue()).booleanValue()) {
                strS2 = null;
            }
            if (strS2 == null || !z8) {
                bfVar.CD(-147612507);
            } else {
                bfVar.CD(-1251688458);
                h9.j.R(bVar, bfVar);
            }
            bfVar.Z(false);
            boolean z13 = i % 2 != 0;
            String str2 = strS2;
            if (z13) {
                str2 = null;
            }
            X(e4.dn.Z(sVar, 2.0f, 1.0f), str2, bfVar, 48);
            if (!z13) {
                strS2 = null;
            }
            X(e4.dn.W(sVar, 1.0f), strS2, bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dq2(z, str, i, z8, bVar, i24);
        }
    }

    public static final boolean B9(boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        h9.j.L(bfVar, Boolean.valueOf(z), (p69.j) g51.r.C(bfVar, bfVar.M(z), new d95.f(z, c6Var, (byte) 9)));
        return z || ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final String BB(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (m90.l2.B0(cCharAt) != p79.b.FORMAT) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (p79.x.D1(string)) {
            return null;
        }
        return string;
    }

    public static final String BC(d09.c0 c0Var, h9.m mVar) {
        int iOrdinal = c0Var.ordinal();
        if (iOrdinal == 0) {
            h9.bf bfVar = (h9.bf) mVar;
            return d37.b5.Q(bfVar, 537710253, R.string._0_resource_name_obfuscated_res_0x7f142455, bfVar, false);
        }
        if (iOrdinal == 1) {
            h9.bf bfVar2 = (h9.bf) mVar;
            return d37.b5.Q(bfVar2, 537713296, R.string._0_resource_name_obfuscated_res_0x7f142456, bfVar2, false);
        }
        h9.bf bfVar3 = (h9.bf) mVar;
        bfVar3.CD(-510641687);
        bfVar3.Z(false);
        return null;
    }

    public static final bf BD(j83.nq nqVar, b7 b7Var, j83.b2 b2Var, cp7 cp7Var, ArrayList arrayList) {
        String str = nqVar.C;
        List list = nqVar.F;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(CM((j83.np) it.next()));
        }
        return new bf(str, b7Var, arrayList2, b2Var, cp7Var, arrayList, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    public static final bk BF(j83.cb cbVar, Map map, boolean z, String str, Map map2, j83.tl tlVar, Set set, j83.b1 b1Var, LinkedHashSet linkedHashSet, boolean z8, j83.b3 b3Var, boolean z10, boolean z11, boolean z12, boolean z13, LinkedHashMap linkedHashMap, boolean z14, c35 c35Var) {
        m2 m2Var;
        if (!cbVar.equals(j83.c9.CH)) {
            if (cbVar instanceof j83.c7) {
                return new bh(((j83.c7) cbVar).B);
            }
            if (cbVar instanceof j83.c8) {
                j83.c8 c8Var = (j83.c8) cbVar;
                return BG(c8Var.B, map, z, tlVar, set, map2, str, b1Var, linkedHashSet, z8, b3Var, z10, z11, z12, z13, linkedHashMap, z14, c8Var.D);
            }
            o80.k.X();
            return null;
        }
        Integer num = (Integer) c35Var.invoke();
        int iK = 2;
        if (num != null) {
            if (num.intValue() == 0) {
                m2 m2Var2 = m2.CH;
                if (z14) {
                    m2Var = m2Var2;
                    if (!z) {
                        m2Var = m2.CG;
                    }
                } else {
                    m2Var = m2.CF;
                }
                iK = 0;
                if (m2Var != m2Var2) {
                    iK = p76.v.K(num.intValue(), 1, 6);
                }
            } else {
                iK = p76.v.K(num.intValue(), 1, 6);
            }
        }
        return new bg(iK);
    }

    /* JADX WARN: Code duplicated, block: B:192:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:298:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    public static final bj BG(List list, Map map, boolean z, j83.tl tlVar, Set set, Map map2, String str, j83.b1 b1Var, Set set2, boolean z8, j83.b3 b3Var, boolean z10, boolean z11, boolean z12, boolean z13, Map map3, boolean z14, j83.ng ngVar) {
        p51.k kVar;
        b0 b0VarBD;
        boolean z15;
        String string;
        String str2;
        boolean zX4;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!set2.contains(new j83.b3(((j83.ks) obj).B))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((j83.ks) obj2).C);
        }
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((j83.ks) it.next()).C);
        }
        int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            j83.ks ksVar = (j83.ks) it2.next();
            int i24 = ksVar.B;
            j83.nq nqVar = ksVar.C;
            j83.b3 b3Var2 = new j83.b3(i24);
            if (set2.contains(new j83.b3(i24))) {
                b0VarBD = new cf(nqVar.C);
            } else {
                j83.b2 b2Var = (j83.b2) map.get(new j83.b3(i24));
                if (b2Var == null) {
                    b2Var = j83.b2.CF;
                }
                int iC6 = C6(i24, z, tlVar, nqVar.D.X4() ? b3Var : null);
                j83.c6 c6Var = nqVar.D;
                j83.bt btVar = j83.bt.CH;
                int iCF = CF(iC6, p70.q.H(c6Var, btVar) ? ngVar : null, nqVar.D);
                j83.c6 c6Var2 = nqVar.D;
                if (iCF == 2) {
                    boolean z16 = z13;
                    if (c6Var2.X4()) {
                        z16 = z12;
                    }
                    if (z16) {
                        iCF = 3;
                    }
                }
                j83.c6 c6Var3 = nqVar.D;
                if (z10) {
                    List list2 = j83.df.C;
                    if (z11) {
                        zX4 = c6Var3.X4();
                    } else if (c6Var3 instanceof j83.c3) {
                        zX4 = true;
                        if (!((j83.c3) c6Var3).C) {
                            zX4 = false;
                        }
                    } else {
                        zX4 = false;
                    }
                    if (zX4 && iCF != 1) {
                        iCF = 5;
                    }
                }
                boolean zB = j83.b3.B(i24, b3Var);
                boolean zContains = set.contains(new j83.b3(i24));
                g35.h hVar = (g35.h) map3.get(new j83.b3(i24));
                boolean zBM = j77.f7.BM(nqVar, arrayList2);
                List listBL = BL(nqVar, z8);
                cp7 cp5Var = null;
                if (!j77.f7.BM(nqVar, arrayList2) && !nqVar.L && !listBL.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList2.size();
                    int i39 = 0;
                    while (i39 < size2) {
                        Object obj3 = arrayList2.get(i39);
                        i39++;
                        j83.nq nqVar2 = (j83.nq) obj3;
                        if (nqVar2 != nqVar && ((str2 = nqVar.B) == null || !p70.q.H(nqVar2.B, str2))) {
                            if (j77.f5.BP(nqVar, nqVar2)) {
                                arrayList4.add(obj3);
                            }
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it3 = listBL.iterator();
                        while (it3.hasNext()) {
                            String str3 = ((j83.np) it3.next()).JZ;
                            if (str3 == null || (string = p79.x.FG(str3).toString()) == null || string.length() == 0) {
                                string = null;
                            }
                            if (string != null) {
                                arrayList5.add(string);
                            }
                        }
                        if (!arrayList5.isEmpty() && !arrayList4.isEmpty()) {
                            int size3 = arrayList4.size();
                            int i100 = 0;
                            while (true) {
                                if (i100 >= size3) {
                                    cp5Var = new cp5(listBL.size());
                                    break;
                                }
                                Object obj4 = arrayList4.get(i100);
                                i100++;
                                if (BL((j83.nq) obj4, z8).size() == listBL.size()) {
                                    List listDJ = p52.b2.DJ(arrayList5, 3);
                                    cp5Var = new cp6(listBL.size() - listDJ.size(), listBL.size(), listDJ);
                                    break;
                                }
                            }
                        } else {
                            cp5Var = new cp5(listBL.size());
                            break;
                        }
                    }
                }
                ArrayList arrayListBJ = null;
                if (z8 && nqVar.P != null && nqVar.B != null) {
                    arrayListBJ = j77.b8.BJ(nqVar);
                }
                ArrayList arrayList6 = null;
                if (arrayListBJ != null) {
                    ArrayList arrayList7 = new ArrayList();
                    int size4 = arrayList3.size();
                    int i101 = 0;
                    while (i101 < size4) {
                        Object obj5 = arrayList3.get(i101);
                        i101++;
                        String str4 = ((j83.nq) obj5).C;
                        String str5 = nqVar.C;
                        if (p79.b5.BX(str4 != null ? p79.x.FG(str4).toString() : null, str5 != null ? p79.x.FG(str5).toString() : null)) {
                            arrayList7.add(obj5);
                        }
                    }
                    int size5 = arrayList7.size();
                    int i102 = 0;
                    int i103 = 0;
                    while (true) {
                        if (i102 >= size5) {
                            i103 = -1;
                            break;
                        }
                        Object obj6 = arrayList7.get(i102);
                        i102++;
                        if (((j83.nq) obj6) == nqVar) {
                            break;
                        }
                        i103++;
                    }
                    p51.k kVar2 = new p51.k(Integer.valueOf(i103 + 1), Integer.valueOf(arrayList7.size()));
                    ArrayList arrayList8 = new ArrayList();
                    int size6 = arrayList7.size();
                    int i104 = 0;
                    while (i104 < size6) {
                        Object obj7 = arrayList7.get(i104);
                        i104++;
                        if (((j83.nq) obj7) != nqVar) {
                            arrayList8.add(obj7);
                        }
                    }
                    ArrayList arrayList9 = new ArrayList();
                    int size7 = arrayList8.size();
                    int i105 = 0;
                    while (i105 < size7) {
                        Object obj8 = arrayList8.get(i105);
                        i105++;
                        j83.nq nqVar3 = (j83.nq) obj8;
                        Iterable iterableBJ = null;
                        if (z8 && nqVar3.P != null && nqVar3.B != null) {
                            iterableBJ = j77.b8.BJ(nqVar3);
                        }
                        if (iterableBJ == null) {
                            iterableBJ = p52.b9.CF;
                        }
                        p52.b7.BB(arrayList9, iterableBJ);
                    }
                    ArrayList arrayList10 = new ArrayList();
                    int size8 = arrayList9.size();
                    int i106 = 0;
                    while (i106 < size8) {
                        Object obj9 = arrayList9.get(i106);
                        i106++;
                        if (((j83.pc) obj9).B.K1 != null) {
                            arrayList10.add(obj9);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    int size9 = arrayList10.size();
                    int i107 = 0;
                    while (i107 < size9) {
                        Object obj10 = arrayList10.get(i107);
                        i107++;
                        String str6 = ((j83.pc) obj10).B.JZ;
                        String string2 = null;
                        if (str6 != null) {
                            string2 = p79.x.FG(str6).toString();
                        }
                        hashSet.add(string2);
                    }
                    int size10 = arrayListBJ.size();
                    int i108 = 0;
                    int i109 = 0;
                    while (true) {
                        if (i108 >= size10) {
                            i109 = -1;
                            break;
                        }
                        Object obj11 = arrayListBJ.get(i108);
                        i108++;
                        if (((j83.pc) obj11).B.K1 != null) {
                            break;
                        }
                        i109++;
                    }
                    arrayList6 = new ArrayList(p52.b3.B5(arrayListBJ, 10));
                    int size11 = arrayListBJ.size();
                    int i110 = 0;
                    int i111 = 0;
                    while (i111 < size11) {
                        Object obj12 = arrayListBJ.get(i111);
                        i111++;
                        int i112 = i110 + 1;
                        if (i110 < 0) {
                            p52.v.B3();
                            throw null;
                        }
                        j83.pc pcVar = (j83.pc) obj12;
                        l lVarCM = CM(pcVar.B);
                        j83.np npVar = pcVar.B;
                        String str7 = npVar.K1;
                        boolean z17 = pcVar.C;
                        String str8 = npVar.JZ;
                        boolean zContains2 = hashSet.contains(str8 != null ? p79.x.FG(str8).toString() : null);
                        p51.k kVar3 = kVar2;
                        if (!zContains2) {
                            kVar3 = null;
                        }
                        arrayList6.add(new b33(lVarCM, str7, z17, kVar3, i110 == i109 ? nqVar.S : d09.c0.CF));
                        i110 = i112;
                    }
                }
                j83.c6 c6Var4 = nqVar.D;
                int i113 = 1;
                if (p70.q.H(c6Var4, btVar)) {
                    p80.n nVar = nqVar.G;
                    if (zContains) {
                        nVar = null;
                    }
                    zp zpVar = null;
                    if (str != null) {
                        String str9 = null;
                        if (nqVar.H != null && iCF != 1 && !zBM) {
                            str9 = str;
                        }
                        if (str9 != null) {
                            if (zB) {
                                z15 = iCF == 4;
                            }
                            zpVar = new zp(str9, iCF, z15);
                        }
                    }
                    b0VarBD = BD(nqVar, new b6(nVar, zContains, zpVar, zBM, hVar), b2Var, cp5Var, arrayList6);
                } else if (p70.q.H(c6Var4, j83.c5.CH)) {
                    b0VarBD = BD(nqVar, new b4(zContains), b2Var, cp5Var, arrayList6);
                } else if (c6Var4 instanceof j83.c4) {
                    int i114 = ((j83.c4) c6Var4).JX;
                    if (i114 != 0) {
                        int i115 = bl.B[d2.fn.X(i114)];
                        i113 = 3;
                    }
                    b0VarBD = CT(nqVar, i113, iCF, zB, map2);
                } else {
                    if (!(c6Var4 instanceof j83.c3)) {
                        o80.k.X();
                        return null;
                    }
                    j83.c3 c3Var = (j83.c3) c6Var4;
                    j83.c2 c2Var = c3Var.B;
                    if (p70.q.H(c2Var, j83.c1.CH)) {
                        b0VarBD = CT(nqVar, 2, iCF, zB, map2);
                    } else if (p70.q.H(c2Var, j83.c0.CH)) {
                        if (!c3Var.C || iCF == 1) {
                            b0VarBD = BD(nqVar, new b5(new bc_(map2 != null ? (String) map2.get(iCF != 1 ? f56.bb.SharesNoneLinkAgain : f56.bb.SharesNoneNoLinking) : null)), b2Var, cp5Var, arrayList6);
                        } else {
                            b0VarBD = CT(nqVar, 4, iCF, zB, map2);
                        }
                    } else if (p70.q.H(c2Var, j83.bz.CH)) {
                        b0VarBD = (!c3Var.C || iCF == 1) ? BD(nqVar, new b5(bb.CH), b2Var, cp5Var, arrayList6) : CT(nqVar, 6, iCF, zB, map2);
                    } else if (p70.q.H(c2Var, j83.bv.CH)) {
                        b0VarBD = (!c3Var.C || iCF == 1) ? BD(nqVar, new b5(b8.CH), b2Var, cp5Var, arrayList6) : CT(nqVar, 5, iCF, zB, map2);
                    } else if (c2Var instanceof j83.bw) {
                        b0VarBD = BD(nqVar, new b5(new b9(((j83.bw) c2Var).B)), b2Var, cp5Var, arrayList6);
                    } else {
                        if (!p70.q.H(c2Var, j83.bx.CH)) {
                            o80.k.X();
                            return null;
                        }
                        b0VarBD = (!c3Var.C || iCF == 1) ? BD(nqVar, new b5(null), b2Var, cp5Var, arrayList6) : CT(nqVar, 5, iCF, zB, map2);
                    }
                }
                j83.c6 c6Var5 = nqVar.D;
                if (b0VarBD instanceof bq2) {
                    bq2 bq2Var = (bq2) b0VarBD;
                    int i116 = bq2Var.K0;
                    if (CF(i116, ngVar, c6Var5) != i116) {
                        b0VarBD = bq2.B38(bq2Var, null, ngVar != null ? ngVar.F : null, 379);
                    }
                }
            }
            linkedHashMap.put(b3Var2, b0VarBD);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(p52.bl.B7(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            int i117 = ((j83.b3) entry.getKey()).B;
            b0 b0VarB38 = (b0) entry.getValue();
            Set setEntrySet = linkedHashMap.entrySet();
            ArrayList arrayList11 = new ArrayList();
            for (Object obj13 : setEntrySet) {
                String name = ((b0) ((Map.Entry) obj13).getValue()).getName();
                String name2 = b0VarB38.getName();
                if (p79.b5.BX(name != null ? p79.x.FG(name).toString() : null, name2 != null ? p79.x.FG(name2).toString() : null)) {
                    arrayList11.add(obj13);
                }
            }
            p51.k kVarC1 = C1(b0VarB38);
            if (kVarC1 != null) {
                int i118 = 0;
                if (!arrayList11.isEmpty()) {
                    int size12 = arrayList11.size();
                    int i119 = 0;
                    while (i119 < size12) {
                        Object obj14 = arrayList11.get(i119);
                        i119++;
                        if (p70.q.H(C1((b0) ((Map.Entry) obj14).getValue()), kVarC1) && (i118 = i118 + 1) < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
                if (i118 > 1) {
                    int size13 = arrayList11.size();
                    int i120 = 0;
                    int i121 = 0;
                    while (true) {
                        if (i120 >= size13) {
                            i121 = -1;
                            break;
                        }
                        Object obj15 = arrayList11.get(i120);
                        i120++;
                        if (((j83.b3) ((Map.Entry) obj15).getKey()).B == i117) {
                            break;
                        }
                        i121++;
                    }
                    kVar = new p51.k(Integer.valueOf(i121 + 1), Integer.valueOf(arrayList11.size()));
                } else {
                    kVar = null;
                }
            } else {
                kVar = null;
            }
            if (b0VarB38 instanceof bf) {
                bf bfVar = (bf) b0VarB38;
                b0VarB38 = new bf(bfVar.JX, bfVar.JZ, bfVar.K0, bfVar.K1, bfVar.K2, bfVar.K3, kVar);
            } else if (b0VarB38 instanceof bq2) {
                b0VarB38 = bq2.B38((bq2) b0VarB38, kVar, null, 447);
            }
            linkedHashMap2.put(key, b0VarB38);
        }
        return new bj(linkedHashMap2, z, b1Var, z14);
    }

    public static final String BH(boolean z, h9.m mVar) {
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14248d, mVar);
        if (z) {
            return strS;
        }
        return null;
    }

    public static final ArrayList BJ(List list) {
        List listBX = p52.b2.BX(list);
        ArrayList arrayList = new ArrayList(p52.b3.B5(listBX, 10));
        ArrayList arrayList2 = (ArrayList) listBX;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(k67.bc_.BM((String) obj, 32000));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            if (!p79.x.D1((String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0042  */
    public static final j6.w BK(j6.w wVar, k61.h hVar, h9.m mVar, int i) {
        boolean z;
        if ((i & 1) != 0) {
            hVar = k26.h.BJ(mVar);
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        j6.w wVarN = k1.d.N(wVar, (p69.g) g51.r.C(bfVar, false, new j49.gk(c6Var, (byte) 25)));
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            z = hVar.BD() ? false : true;
        }
        boolean zB9 = B9(z, bfVar);
        j6.w wVarC = j6.s.CF;
        if (zB9) {
            wVarC = h14.hj.C(wVarC, false, null, 3);
        }
        return wVarN.TS(wVarC);
    }

    public static final List BL(j83.nq nqVar, boolean z) {
        ArrayList arrayListBJ = null;
        if (z && nqVar.P != null && nqVar.B != null) {
            arrayListBJ = j77.b8.BJ(nqVar);
        }
        if (arrayListBJ == null) {
            return nqVar.F;
        }
        ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListBJ, 10));
        int size = arrayListBJ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListBJ.get(i);
            i++;
            arrayList.add(((j83.pc) obj).B);
        }
        return arrayList;
    }

    public static final j6.w BM(j6.w wVar, float f, float f22, boolean z, float f59) {
        if (o6.h.F(f, 0.0f) && o6.h.F(f22, 0.0f) && o6.h.F(f59, 0.0f)) {
            return wVar;
        }
        if (!z) {
            return e4.q.B9(n1.x.C(k56.cr.BK(wVar, f59, f, f59, f22), false, new d50.v((byte) 19)), f59, f, f59, f22);
        }
        p70.b5 b5Var = new p70.b5();
        return BN(m1.x.P(k56.lh.H(m1.x.P(wVar, new h48.ct(b5Var, (byte) 1))).TS(wm.CF), new d71.p5((Object) b5Var, f, (byte) 7)), 0.0f, f22, false, f59, 4);
    }

    public static j6.w BN(j6.w wVar, float f, float f22, boolean z, float f59, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            f59 = 0.0f;
        }
        return BM(wVar, f, f22, z, f59);
    }

    public static final float BP() {
        j93.cw cwVar = j93.cw.B;
        return j93.cw.B() ? 12.0f : 24.0f;
    }

    public static final float BQ() {
        j93.cw cwVar = j93.cw.B;
        return j93.cw.B() ? 16.0f : 20.0f;
    }

    public static final n4.bs BR(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return q9.B(j93.b4.D(mVar).W.B.N, mVar);
    }

    public static final m2 BS(bk bkVar) {
        if (!(bkVar instanceof bj)) {
            return null;
        }
        bj bjVar = (bj) bkVar;
        if (bjVar.CG != null || !bjVar.CJ.isEmpty()) {
            return null;
        }
        boolean z = bjVar.CH;
        boolean z8 = bjVar.CF;
        if (z) {
            return z8 ? m2.CH : m2.CG;
        }
        return m2.CF;
    }

    public static final boolean BT(h9 h9Var) {
        if (h9Var.equals(gz.P)) {
            return false;
        }
        if ((h9Var instanceof gx) || (h9Var instanceof gw) || (h9Var instanceof h1) || (h9Var instanceof h0)) {
            return true;
        }
        o80.k.X();
        return false;
    }

    public static final boolean BW(h9 h9Var) {
        if (h9Var.equals(gz.P) || (h9Var instanceof gx) || (h9Var instanceof gw) || (h9Var instanceof h1)) {
            return false;
        }
        if (h9Var instanceof h0) {
            return ((h0) h9Var).Q;
        }
        o80.k.X();
        return false;
    }

    public static final boolean BX(h9 h9Var) {
        if (h9Var.equals(gz.P) || (h9Var instanceof gx) || (h9Var instanceof gw)) {
            return false;
        }
        if ((h9Var instanceof h1) || (h9Var instanceof h0)) {
            return true;
        }
        o80.k.X();
        return false;
    }

    public static final n4.bs BZ(h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return q9.B(j93.b4.D(mVar).W.B.N, mVar);
    }

    public static final void C(String str, p69.j jVar, h9.m mVar, int i, int i24) {
        p69.j jVar2;
        c26.v vVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-758344350);
        int iG9 = g51.d.G9(bfVar, jVar, i, i24, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iG9)) {
            p69.j jVar3 = jVar;
            if ((i24 & 2) != 0) {
                i9.d dVar = N;
                jVar3 = dVar;
                if (dVar == null) {
                    i9.d dVar2 = new i9.d(-543220631, new kk((byte) 3), false);
                    N = dVar2;
                    jVar3 = dVar2;
                }
            }
            if (str == null) {
                bfVar.CD(-308258397);
                vVar = null;
            } else {
                bfVar.CD(-308258396);
                bfVar.CD(1375530213);
                g16.b2 b2VarB = g17.b.B(bfVar);
                boolean zL = bfVar.L(b2VarB);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = (c26.v) b2VarB.J(c26.v.class, null);
                    bfVar.CQ(objBV);
                }
                vVar = (c26.v) objBV;
                bfVar.Z(false);
            }
            bfVar.Z(false);
            if (str == null || vVar == null) {
                bfVar.CD(-308123670);
                h0.ct.B1((iG9 >> 3) & 14, jVar3, bfVar, false);
                jVar2 = jVar3;
            } else {
                bfVar.CD(-308056586);
                j6.w wVarW = e4.dn.W(j6.s.CF, jh.C2);
                f3.l lVar = jh.BQ;
                j6.w wVarD = k0.l.D(wVarW, lVar);
                j93.b3 b3Var = j93.b4.B;
                k40.b5.B(str, null, d5.t.K(d5.t.M(wVarD, 0.0f, j93.b4.B(bfVar).DJ, lVar), j93.b4.B(bfVar).B.BK(), k3.k.C), str, null, null, 0, 192, null, false, false, vVar, null, null, null, jVar3, bfVar, (iG9 & 14) | 100663344 | ((iG9 << 9) & 7168), ((iG9 << 15) & 3670016) | 48, 59120);
                bfVar.Z(false);
                jVar2 = jVar3;
            }
        } else {
            bfVar.C4();
            jVar2 = jVar;
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i50.g7(str, jVar2, i, i24, (byte) 6);
        }
    }

    public static final b19.f C0(bf bfVar) {
        b7 b7Var = bfVar.JZ;
        boolean z = false;
        if (bfVar.B38() && bfVar.K1 != j83.b2.CF) {
            z = true;
        }
        if (!(b7Var instanceof b6)) {
            return b7Var instanceof b4 ? new b19.f(b7Var.Z8(), (b5) null, (zp) null, z) : new b19.f(b7Var.Z8(), (b5) b7Var, (zp) null, z);
        }
        b6 b6Var = (b6) b7Var;
        boolean z8 = b6Var.F;
        zp zpVar = b6Var.D;
        if (z8) {
            zpVar = null;
        }
        return new b19.f(z8, (b5) null, zpVar, z);
    }

    public static final p51.k C1(b0 b0Var) {
        if (b0Var == null) {
            o80.k.X();
            return null;
        }
        if (b0Var instanceof bf) {
            bf bfVar = (bf) b0Var;
            if (bfVar.B40()) {
                return new p51.k(Boolean.valueOf(bfVar.JZ.Z8()), bfVar.K2);
            }
        } else if (b0Var instanceof bq2) {
            return new p51.k(Boolean.FALSE, null);
        }
        return null;
    }

    public static final String C2(List list, char c, String str) {
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i24 = i + 1;
            if (i < 0) {
                p52.v.B3();
                throw null;
            }
            String strConcat = (String) obj;
            if (i != p52.v.R(list) && !p79.x.CG(".!?…", p79.x.D2(strConcat)) && !p79.b5.BW(strConcat, str, false)) {
                strConcat = strConcat.concat(str);
            }
            arrayList.add(strConcat);
            i = i24;
        }
        return p52.b2.C9(arrayList, String.valueOf(c), null, null, null, 62);
    }

    public static final String C3(sh shVar) {
        if (shVar instanceof sg) {
            return CZ(((sg) shVar).B);
        }
        if (shVar.equals(sf.CF)) {
            return "stop-above-the-link";
        }
        if (shVar.equals(sf.CG)) {
            return null;
        }
        o80.k.X();
        return null;
    }

    public static final float C4(m3.c3 c3Var, final m1.bh bhVar) {
        final m1.bh bhVarF = c3Var.F();
        final byte b = 0;
        final byte b44 = 1;
        p78.k kVar = new p78.k(p78.t.BR(new p78.d(p78.t.BZ(c3Var, new p1((byte) 17)), new p69.g() { // from class: j84.t7
            @Override // p69.g
            public final Object invoke(Object obj) {
                byte b56 = b;
                m1.bh bhVar2 = bhVarF;
                m1.bh bhVar3 = (m1.bh) obj;
                switch (b56) {
                    case 0:
                        return Boolean.valueOf(bhVar3 != bhVar2);
                    default:
                        return Boolean.valueOf(bhVar3 != bhVar2);
                }
            }
        }, (byte) 1), new p69.g() { // from class: j84.t7
            @Override // p69.g
            public final Object invoke(Object obj) {
                byte b56 = b44;
                m1.bh bhVar2 = bhVar;
                m1.bh bhVar3 = (m1.bh) obj;
                switch (b56) {
                    case 0:
                        return Boolean.valueOf(bhVar3 != bhVar2);
                    default:
                        return Boolean.valueOf(bhVar3 != bhVar2);
                }
            }
        }));
        if (!kVar.hasNext()) {
            o80.k.B1();
            return 0.0f;
        }
        m1.bh bhVar2 = (m1.bh) kVar.next();
        k2.f fVarBV = m1.x.M(bhVar2).BV(bhVar2, true);
        float fMin = fVarBV.F - fVarBV.C;
        while (kVar.hasNext()) {
            m1.bh bhVar3 = (m1.bh) kVar.next();
            k2.f fVarBV2 = m1.x.M(bhVar3).BV(bhVar3, true);
            fMin = Math.min(fMin, fVarBV2.F - fVarBV2.C);
        }
        return fMin;
    }

    public static final tm C5(double[] dArr, j82.fw fwVar, double[] dArr2, p69.g gVar) {
        double d = dArr[0];
        double d42 = dArr[1];
        ArrayList arrayList = new ArrayList(dArr2.length);
        for (double d80 : dArr2) {
            arrayList.add(new tk(d80, (String) gVar.invoke(Double.valueOf(d80))));
        }
        return new tm(d, d42, arrayList, gVar != ((w) fwVar.CF));
    }

    public static final int C6(int i, boolean z, j83.tl tlVar, j83.b3 b3Var) {
        if (!z) {
            return 1;
        }
        if (j83.b3.B(i, b3Var)) {
            return 4;
        }
        if (tlVar.equals(j83.tk.CH)) {
            return 2;
        }
        if (tlVar.equals(j83.tj.CH)) {
            return 3;
        }
        if (tlVar instanceof j83.th) {
            return ((j83.th) tlVar).B == i ? 4 : 3;
        }
        o80.k.X();
        return 0;
    }

    public static final c9 C7(Context context, c26.v vVar) {
        return new c9(context, vVar);
    }

    public static final float C8(n4.bs bsVar, h9.m mVar) {
        return (((48.0f - j93.d9.B(bsVar, mVar)) + 0.0f) / 2.0f) + 0.0f;
    }

    public static final b05.b6 C9(p70.b7 b7Var, p70.b7 b7Var2, p70.b7 b7Var3, p70.b7 b7Var4) {
        double[] dArr = (double[]) b7Var.CF;
        if (dArr == null && (dArr = (double[]) b7Var2.CF) == null) {
            dArr = (double[]) b7Var3.CF;
        }
        if (dArr != null) {
            return new b05.b6((Object) dArr, true);
        }
        Object obj = b7Var4.CF;
        boolean z = false;
        if (obj != null) {
            return new b05.b6((double[]) obj, z);
        }
        p99.d.Q("Required value was null.");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x004c  */
    public static final j6.w CB(cl6 cl6Var, h9.m mVar) {
        Object obj;
        h9.bf bfVar = (h9.bf) mVar;
        l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
        boolean z = false;
        p6 p6VarG = p8.G(null, null, bfVar, 0, 7);
        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(cl6Var) | bfVar.L(p6VarG), new j83.tb(cl6Var, p6VarG, (byte) 20)), bfVar);
        j6.w wVarT = m1.x.T(j6.s.CF, (p69.g) g51.r.C(bfVar, bfVar.N(cl6Var), new fx(cl6Var, (byte) 0)));
        boolean zN = bfVar.N(cl6Var);
        Object objBV = bfVar.BV();
        if (zN) {
            Object ckVar = new h94.ck(cl6Var, z ? 1 : 0, (byte) 19);
            bfVar.CQ(ckVar);
            obj = ckVar;
        } else {
            obj = objBV;
            if (objBV == h9.l.B) {
                Object ckVar2 = new h94.ck(cl6Var, z ? 1 : 0, (byte) 19);
                bfVar.CQ(ckVar2);
                obj = ckVar2;
            }
        }
        return k1.d.F(l6.j.F(wVarT, (p69.g) obj), (p69.g) g51.r.C(bfVar, bfVar.N(cVar), new d54.bk2(cVar, (byte) 7))).TS(p6VarG.M(false, false, null, null, null, bfVar, 6, 30));
    }

    public static final double CC(double d, double d42) {
        if (d == 0.0d) {
            return 0.0d;
        }
        return d42 < 1.0d ? d / Math.floor((1.0d / d42) + 0.5d) : d * d42;
    }

    public static final h9 CD(h9 h9Var, String str, String str2, boolean z) {
        if (!p70.q.H(str, "chat_ideas")) {
            str2 = null;
        } else if (str2 == null) {
            str2 = "Based on your transactions and goals";
        }
        if (str2 == null) {
            return h9Var;
        }
        if (h9Var.equals(gz.P)) {
            return z ? new gx(str2) : new gw(str2);
        }
        if ((h9Var instanceof gx) || (h9Var instanceof gw)) {
            return h9Var;
        }
        if (h9Var instanceof h1) {
            return new h1(((h1) h9Var).P, str2);
        }
        if (h9Var instanceof h0) {
            h0 h0Var = (h0) h9Var;
            return new h0(h0Var.P, h0Var.Q, h0Var.R, h0Var.S, str2);
        }
        o80.k.X();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public static final int CF(int i, j83.ng ngVar, j83.c6 c6Var) {
        Boolean boolValueOf;
        if (c6Var.X4()) {
            if (ngVar != null) {
                boolValueOf = Boolean.valueOf(ngVar.C);
            } else {
                boolValueOf = null;
            }
        } else if (ngVar != null) {
            boolValueOf = Boolean.valueOf(ngVar.D);
            if (!c6Var.equals(j83.bt.CH)) {
                boolValueOf = null;
            }
        } else {
            boolValueOf = null;
        }
        if (!p70.q.H(boolValueOf, Boolean.TRUE) || i == 4) {
            return i;
        }
        return 1;
    }

    public static final String CG(l2 l2Var, double d, h9.m mVar) {
        String strT;
        h9.bf bfVar = (h9.bf) mVar;
        if (d < 0.0d) {
            bfVar.CD(-993413351);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(-993399865);
        String strB1 = null;
        if (d > 0.0d && l2Var.B1(d, 1).equals(l2Var.B1(0.0d, 1))) {
            strB1 = l2Var.B1(0.001d, 1);
        }
        if (strB1 == null) {
            bfVar.CD(-993372555);
            strT = null;
        } else {
            bfVar.CD(-993372554);
            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14259b, new Object[]{strB1}, bfVar);
        }
        bfVar.Z(false);
        if (strT == null) {
            strT = l2Var.B1(d, d >= 0.1d ? 0 : 1);
        }
        bfVar.Z(false);
        return strT;
    }

    public static final String CH(l2 l2Var, double d, h9.m mVar) {
        String strB1 = null;
        if (d > 0.0d && l2Var.B1(d, 1).equals(l2Var.B1(0.0d, 1))) {
            strB1 = l2Var.B1(0.001d, 1);
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (strB1 == null) {
            bfVar.CD(-1799811428);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(-1799811427);
        String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f14259c, new Object[]{strB1}, bfVar);
        bfVar.Z(false);
        return strT;
    }

    public static final float CJ(float f, h9.m mVar) {
        o6.d dVar = (o6.d) ((h9.bf) mVar).Q(m4.cm.H);
        return dVar.D1((dVar.BX(f) + 1) / 2);
    }

    public static final ql CK(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new ql();
            bfVar.CQ(objBV);
        }
        return (ql) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    public static final xd CL(String str, String str2, j83.hl hlVar, String str3, j81.kk kkVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        String string;
        String str4;
        int i24 = i & 14;
        l2 l2VarC = b96.C(str, mVar, i24);
        p69.g gVarB8 = fr.B8(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean z12 = bfVar.Q(m4.cm.N) == o6.r.CG;
        boolean zL = bfVar.L(l2VarC) | bfVar.L(gVarB8);
        if ((i24 ^ 6) <= 4 || !bfVar.L(str)) {
            z = (i & 6) == 4;
        }
        boolean z13 = zL | z;
        if (((i & 112) ^ 48) <= 32 || !bfVar.L(str2)) {
            z8 = (i & 48) == 32;
        }
        boolean z14 = z13 | z8;
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(hlVar)) {
            z10 = (i & 384) == 256;
        }
        boolean z15 = z14 | z10;
        if (((i & 7168) ^ 3072) <= 2048 || !bfVar.L(str3)) {
            z11 = (i & 3072) == 2048;
        }
        boolean z16 = z15 | z11;
        boolean z17 = true;
        if ((((57344 & i) ^ 24576) <= 16384 || !bfVar.L(kkVar)) && (i & 24576) != 16384) {
            z17 = false;
        }
        boolean zM = bfVar.M(z12) | z17 | z16;
        Object objBV = bfVar.BV();
        if (zM || objBV == h9.l.B) {
            j78.bz bzVarBP = j78.bx.BP(hlVar);
            f44.fs fsVarV = l2VarC.V(j78.bz.CJ);
            String strBB = BB(fsVarV.C);
            byte b = 0;
            m1 m1Var = null;
            if (bzVarBP != null) {
                if (bzVarBP.F() < 0) {
                    bzVarBP = null;
                }
                String str5 = bzVarBP != null ? (String) p52.b2.D7(j81.qn.B(p52.v.S(bzVarBP), kkVar, gVarB8, new w(l2VarC, b))) : null;
                if (str5 != null) {
                    if (str5.equals(gVarB8.invoke(str2)) || k33.b1.L(str2) != str2.length()) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        m1Var = new m1(str5);
                    }
                }
            }
            if (str3 != null) {
                j78.bz bzVarCQ = j78.c0.CQ(str3);
                if (bzVarCQ != null) {
                    if (bzVarCQ.F() < 0) {
                        bzVarCQ = null;
                    }
                    String str6 = bzVarCQ != null ? (String) p52.b2.D7(j81.qn.B(p52.v.S(bzVarCQ), kkVar, gVarB8, new w(l2VarC, b))) : null;
                    if (str6 != null && (str4 = (String) gVarB8.invoke(str6)) != null) {
                        str3 = str4;
                    }
                }
            } else {
                str3 = null;
            }
            String str7 = strBB;
            if (z12) {
                str7 = null;
            }
            String strBB2 = BB(fsVarV.F);
            if (strBB2 == null || (string = p79.x.FG(strBB2).toString()) == null) {
                if (strBB == null || (string = p79.x.FG(strBB).toString()) == null || !z12) {
                    string = null;
                }
                if (string == null) {
                    string = null;
                    if (strBB == null) {
                        string = str;
                    }
                }
            }
            objBV = new xd(m1Var, str3, str7, string);
            bfVar.CQ(objBV);
        }
        return (xd) objBV;
    }

    public static final l CM(j83.np npVar) {
        return new l(npVar.JX, npVar.JZ, npVar.K0, j77.f5.C0(npVar));
    }

    public static final String CN(j82.fw fwVar, h9.m mVar) {
        String strB5 = fr.B5((j83.hl) fwVar.CG, (j81.kk) ((p69.g) fwVar.CH).invoke(fr.B7(mVar)), mVar, 0);
        h9.bf bfVar = (h9.bf) mVar;
        if (strB5 == null) {
            bfVar.CD(-270359286);
            bfVar.Z(false);
            return null;
        }
        bfVar.CD(-270359285);
        String strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f142497, new Object[]{(String) fwVar.CF, zf.CM(strB5, bfVar)}, bfVar);
        bfVar.Z(false);
        return strT;
    }

    public static final j6.w CP(j6.w wVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, h9.m mVar, int i) {
        if (str3 == null) {
            str3 = null;
        } else if (str4 != null) {
            str3 = str4;
        }
        if (str5 == null) {
            str5 = null;
        } else if (str6 != null) {
            str5 = str6;
        }
        if (str7 == null) {
            str7 = null;
        } else if (str8 != null) {
            str7 = str8;
        }
        return CR(wVar, str, str2, new String[]{str3, str5, str7, str9}, mVar, i & 1022);
    }

    public static final j6.w CQ(j6.w wVar, cm3 cm3Var, String str, h9.m mVar, int i, int i24) {
        if ((i24 & 2) != 0) {
            str = cm3Var.B;
        }
        return CS(wVar, p52.v.S(str), cm3Var, mVar);
    }

    public static final j6.w CR(j6.w wVar, String str, String str2, String[] strArr, h9.m mVar, int i) {
        return CS(wVar, p52.b2.D2(p52.v.T(str, str2), strArr), null, mVar);
    }

    public static final j6.w CS(j6.w wVar, List list, cm3 cm3Var, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1740758845);
        j6.w wVarC = n1.x.C(wVar, true, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
        if (bfVar.Q(jh.B5) != null) {
            bfVar.Z(false);
            return wVarC;
        }
        j6.w wVarTS = wVarC.TS(new bl3(BJ(list), cm3Var, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142578, bfVar)));
        bfVar.Z(false);
        return wVarTS;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    public static final bq2 CT(j83.nq nqVar, int i, int i24, boolean z, Map map) {
        String str;
        String str2 = nqVar.C;
        boolean z8 = false;
        if (z && i24 == 4) {
            z8 = true;
        }
        if (map == null || (str = (String) map.get(f56.bb.EndedDifferentLogin)) == null || i != 3) {
            str = null;
        } else {
            String str3 = nqVar.C;
            if ((str3 != null ? nm.BJ(str3) : null) != null) {
                str = null;
            }
        }
        return new bq2(str2, i, i24, z8, str, map != null ? (String) map.get(f56.bb.SignInAgainButton) : null, null, null, map != null ? (String) map.get(f56.bb.LinkingPausedLine) : null);
    }

    public static final bq6 CV(List list, List list2) {
        p51.k kVar;
        List list3;
        int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        for (Object obj : list) {
            linkedHashMap.put(((bj7) obj).B, obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (!linkedHashMap.containsKey(((bj7) obj2).B)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            arrayList2.add(new p51.k((bj7) obj3, new g35.h(R.string._0_resource_name_obfuscated_res_0x7f14249a)));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            bj7 bj7Var = (bj7) it.next();
            bj7 bj7Var2 = (bj7) linkedHashMap.get(bj7Var.B);
            p51.k kVar2 = null;
            if (bj7Var2 != null) {
                boolean z = bj7Var2.D;
                boolean z8 = bj7Var.D;
                if (z == z8) {
                    bj7Var2 = null;
                }
                if (bj7Var2 != null) {
                    int i24 = R.string._0_resource_name_obfuscated_res_0x7f142498;
                    if (z8) {
                        i24 = R.string._0_resource_name_obfuscated_res_0x7f14249b;
                    }
                    kVar2 = new p51.k(bj7Var, new g35.h(i24));
                }
            }
            if (kVar2 != null) {
                arrayList3.add(kVar2);
            }
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayList2, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            bj7 bj7Var3 = (bj7) obj4;
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!p70.q.H(((bj7) it2.next()).B, bj7Var3.B));
            }
            arrayList4.add(obj4);
        }
        boolean z10 = false;
        if (!list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                bj7 bj7Var4 = (bj7) it3.next();
                bj7 bj7Var5 = (bj7) linkedHashMap.get(bj7Var4.B);
                List list4 = bj7Var5 != null ? bj7Var5.F : null;
                if (list4 != null && (list3 = bj7Var4.F) != null && !list4.equals(list3)) {
                    z10 = true;
                    break;
                }
            }
        }
        if (arrayListCZ.size() == 1) {
            kVar = (p51.k) p52.b2.D7(arrayListCZ);
        } else {
            if (!arrayListCZ.isEmpty() || arrayList4.size() != 1) {
                if (arrayListCZ.isEmpty() && arrayList4.isEmpty() && !z10) {
                    return null;
                }
                return new bq6();
            }
            kVar = new p51.k(p52.b2.D7(arrayList4), new g35.h(R.string._0_resource_name_obfuscated_res_0x7f142499));
        }
        bj7 bj7Var6 = (bj7) kVar.CF;
        return p79.x.D1(bj7Var6.C) ? new bq6() : new bq6(((g35.h) kVar.CG).B, bj7Var6.C);
    }

    public static final j6.w CW(boolean z, float f, p69.b bVar) {
        j6.w wVarBB = j6.s.CF;
        if (z) {
            wVarBB = e4.q.BB(k56.lh.H(k56.cr.BL(wVarBB, 0.0f, f, 0.0f, 0.0f, 13)), 0.0f, f, 0.0f, 0.0f, 13);
        }
        return m1.x.P(wVarBB, new f53.h(bVar, (byte) 25));
    }

    public static final boolean CX(String str) {
        return str.equals("chat_ideas");
    }

    public static final String CZ(int i) {
        return e8.l.W("top-row-", String.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0381  */
    /* JADX WARN: Code duplicated, block: B:27:0x0109  */
    /* JADX WARN: Code duplicated, block: B:6:0x0079  */
    /* JADX WARN: Code duplicated, block: B:75:0x0244  */
    /* JADX WARN: Code duplicated, block: B:94:0x02da  */
    public static final void D(j83.dt dtVar, j83.dv dvVar, h14.fw fwVar, boolean z, boolean z8, boolean z10, j6.w wVar, boolean z11, p69.b bVar, p69.b bVar2, p69.b bVar3, boolean z12, int[] iArr, p69.b bVar4, g3.w wVar2, h9.m mVar, int i, int i24) {
        boolean z13;
        j83.dr drVar;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        h0.jh jhVarD;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1298031818);
        int iH1 = g51.d.H1(bfVar, bVar2, i, g51.d.GX(bfVar, bVar, i, g51.d.DT(bfVar, z11, i, g51.d.DB(bfVar, wVar, i, g51.d.CV(bfVar, z10, i, g51.d.CC(bfVar, z8, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, fwVar, i, g51.d.H7(bfVar, dvVar, i, g51.d.F(bfVar, dtVar, i, i))))))))));
        int iCB = g51.d.CB(bfVar, wVar2, i24, g51.d.GF(bfVar, bVar4, i24, g51.d.GB(bfVar, iArr, i24, g51.d.W(bfVar, z12, i24, g51.d.G5(bfVar, bVar3, i24, i24)))));
        if ((iH1 & 306783379) == 306783378) {
            z13 = (iCB & 9363) != 9362;
        }
        if (bfVar.C1(z13, iH1 & 1)) {
            j83.gz gzVarB = dtVar.B();
            i9.d dVarG = i9.k.G(-961272132, new j37.h((Object) i9.k.G(-2018770159, new j49.bx(wVar, gzVarB != null ? dvVar.X(gzVarB) : null, dtVar, bVar2, z8, dvVar, bVar3), bfVar), (Object) wVar2, (Object) dtVar, (Object) fwVar, (byte) 15), bfVar);
            j83.dr drVar2 = dtVar instanceof j83.dr ? (j83.dr) dtVar : null;
            if (drVar2 == null || drVar2.H == null) {
                drVar2 = null;
            }
            l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            bfVar.CD(-1867993375);
            bn0 bn0VarC = bn1.C(bfVar, 0, 1);
            boolean zL = bfVar.L(bn0VarC);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = new mz(bn0VarC);
                bfVar.CQ(objBV);
            }
            mz mzVar = (mz) objBV;
            bfVar.Z(false);
            if (drVar2 != null) {
                drVar = drVar2;
                if (((Boolean) mzVar.C.getValue()).booleanValue()) {
                    drVar = null;
                }
            } else {
                drVar = null;
            }
            if (bVar4 == null || !((Boolean) mzVar.C.getValue()).booleanValue()) {
                bfVar.CD(-2072347156);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2072861291);
                h9.j.L(bfVar, mzVar, (p69.j) g51.r.C(bfVar, bfVar.L(mzVar) | g51.r.D(iCB, 2048), new f91.ct(mzVar, bVar4, (byte) 6)));
                bfVar.Z(false);
            }
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new h14.hf();
                bfVar.CQ(objBV2);
            }
            h14.hf hfVar = (h14.hf) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new bj9();
                bfVar.CQ(objBV3);
            }
            bj9 bj9Var = (bj9) objBV3;
            h0.j8 j8VarB = null;
            if (hVarBJ.BD()) {
                bfVar.CD(-2072149159);
                h14.cx cxVar = (h14.cx) bfVar.Q(h14.d2.B);
                if (cxVar != null && (jhVarD = cxVar.D()) != null) {
                    j8VarB = jhVarD.B();
                }
                bfVar.Z(false);
            } else {
                bfVar.CD(-2072124825);
                bfVar.Z(false);
            }
            Object objBV4 = bfVar.BV();
            Object obj = objBV4;
            if (objBV4 == bsVar) {
                boolean[] zArr = {false};
                bfVar.CQ(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            boolean zL2 = bfVar.L(j8VarB);
            Object objBV5 = bfVar.BV();
            if (zL2 || objBV5 == bsVar) {
                if (j8VarB == null) {
                    z14 = zArr2[0];
                } else {
                    z14 = true;
                    if (bj9Var.B() == null) {
                        z14 = false;
                    }
                }
                objBV5 = Boolean.valueOf(z14);
                bfVar.CQ(objBV5);
            }
            boolean zBooleanValue = ((Boolean) objBV5).booleanValue();
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(zArr2) | bfVar.M(zBooleanValue), new h02.bm(zArr2, zBooleanValue, (byte) 4)), bfVar);
            String strG = dtVar.G();
            j6.w wVarR = j6.s.CF;
            g51.h.B(bfVar, zf.BL(wVarR, strG, null, bfVar, 6, 6), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (hVarBJ.BD()) {
                bfVar.CD(-1163883444);
                e4.q.F(h14.hj.C(wVarR, false, hfVar, 1), bfVar);
            } else {
                bfVar.CD(-1720586890);
            }
            bfVar.Z(false);
            if (z) {
                bfVar.CD(-1720547210);
            } else {
                e8.l.B5(bfVar, -1163880614, 6, dVarG, bfVar);
            }
            bfVar.Z(false);
            h14.fw fwVarB = fwVar;
            if (drVar != null) {
                fwVarB = h14.fw.B(fwVar, 0.0f, 0.0f, 29);
            }
            if (drVar2 != null) {
                z15 = z12;
            }
            e4.cj cjVar = new e4.cj(1.0f, z15);
            if (!zBooleanValue) {
                hfVar = null;
            }
            j6.w wVarP = m1.x.P(cjVar, new j80.d2((Object) hfVar, (byte) 3));
            if (wVar2 == null || z) {
                bfVar.CD(-1163858540);
            } else {
                bfVar.CD(-1163860135);
                wVarR = k51.b4.R(wVarR, true, null, bfVar, 54, 2);
            }
            bfVar.Z(false);
            byte b = 15;
            int i39 = iH1 & 112;
            int i100 = iH1 >> 12;
            int i101 = (iH1 & 126) | (i100 & 7168) | (i100 & 57344);
            int i102 = iCB << 15;
            F(dtVar, dvVar, fwVarB, z11, bVar, mzVar, drVar, iArr, bj9Var, wVar2, z, wVarP.TS(wVarR), i9.k.G(43146958, new d48.c3(z, dVarG, b), bfVar), bfVar, i101 | (29360128 & i102) | 134217728 | (i102 & 1879048192), ((iH1 >> 9) & 14) | 384);
            if (z10 && drVar2 != null && !j78.c0.BK(drVar2) && cVar.B() == 1) {
                z16 = hVarBJ.BD() ? false : true;
            }
            if (drVar2 != null) {
                bfVar.CD(-1748974954);
                bfVar.C8(-1163832324, Integer.valueOf(drVar2.J));
                boolean zL3 = bfVar.L(drVar2);
                Object objBV6 = bfVar.BV();
                if (zL3 || objBV6 == bsVar) {
                    List list = drVar2.D;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        j83.hm hmVar = (j83.hm) obj2;
                        if ((hmVar instanceof j83.h3) || (hmVar instanceof j83.h4) || ((hmVar instanceof j83.h9) && ((j83.h9) hmVar).B.H != null)) {
                            if (!drVar2.G.contains(hmVar.CB().getKey())) {
                                arrayList.add(obj2);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                    int size = arrayList.size();
                    int i103 = 0;
                    while (i103 < size) {
                        Object obj3 = arrayList.get(i103);
                        i103++;
                        arrayList2.add(((j83.hm) obj3).CB().getKey());
                    }
                    objBV6 = p52.b2.DD(arrayList2, new i50.cs(drVar2, b));
                    bfVar.CQ(objBV6);
                }
                List list2 = (List) objBV6;
                boolean z18 = !z16;
                if (i39 != 32) {
                    z17 = false;
                    if ((iH1 & 64) != 0 && bfVar.N(dvVar)) {
                        z17 = true;
                    }
                } else {
                    z17 = true;
                }
                B1(mzVar, list2, z18, (p69.b) ((p70.m) g51.r.C(bfVar, z17, new j80.bb(0, dvVar, null, "", "266a7e54746f", 0, b))), bfVar, 0);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1718925290);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j24.cf(dtVar, dvVar, fwVar, z, z8, z10, wVar, z11, bVar, bVar2, bVar3, z12, iArr, bVar4, wVar2, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018e  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:106:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:153:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:8: B:99:0x018c->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x014e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0154 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0169 A[LOOP:7: B:89:0x0163->B:91:0x0169, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0179  */
    public static final cp0 D0(j83.x xVar, j83.cb cbVar, int i, boolean z) {
        Object next;
        boolean z8;
        j83.c6 c6Var;
        j83.c3 c3Var;
        ArrayList arrayList;
        Iterator it;
        String str;
        int size;
        int i24;
        Object obj;
        if (xVar == null) {
            return null;
        }
        boolean z10 = cbVar instanceof j83.c8;
        j83.c8 c8Var = z10 ? (j83.c8) cbVar : null;
        List list = c8Var != null ? c8Var.B : null;
        if (list == null) {
            list = p52.b9.CF;
        }
        Iterator it2 = list.iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (((j83.ks) next).B != xVar.B);
        j83.ks ksVar = (j83.ks) next;
        j83.nq nqVar = ksVar != null ? ksVar.C : null;
        j83.nq nqVar2 = nqVar;
        if (nqVar == null) {
            nqVar2 = xVar.C;
        }
        if (list.isEmpty()) {
            z8 = z ? false : true;
        } else {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    if (z) {
                    }
                } else if (((j83.ks) it3.next()).B == xVar.B) {
                }
            }
        }
        String str2 = nqVar2.C;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((j83.ks) it4.next()).C);
        }
        int i39 = 3;
        if (!j77.f7.BM(nqVar2, arrayList2)) {
            if (d2.fn.C(i, 3) >= 0) {
                ArrayList arrayList3 = new ArrayList(p52.b3.B5(list, 10));
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(((j83.ks) it5.next()).C);
                }
                if (nqVar2.L && nqVar2.B != null) {
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i100 = 0;
                    while (i100 < size2) {
                        Object obj2 = arrayList3.get(i100);
                        i100++;
                        j83.nq nqVar3 = (j83.nq) obj2;
                        if (p70.q.H(nqVar3.J, nqVar2.B) && !p70.q.H(nqVar3.B, nqVar2.B)) {
                            arrayList4.add(obj2);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        if (!arrayList4.isEmpty()) {
                            int size3 = arrayList4.size();
                            int i101 = 0;
                            while (true) {
                                if (i101 < size3) {
                                    Object obj3 = arrayList4.get(i101);
                                    i101++;
                                    if (!p70.q.H(((j83.nq) obj3).D, j83.bt.CH)) {
                                        if (d2.fn.C(i, 3) < 0) {
                                            if (d2.fn.C(i, 2) >= 0) {
                                                if (d2.fn.C(i, 2) >= 0) {
                                                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                                                    it = list.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList.add(((j83.ks) it.next()).C);
                                                    }
                                                    str = nqVar.J;
                                                    if (str != null) {
                                                        size = arrayList.size();
                                                        i24 = 0;
                                                        while (true) {
                                                            if (i24 < size) {
                                                                obj = arrayList.get(i24);
                                                                i24++;
                                                                if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                                    i39 = 6;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c6Var = nqVar2.D;
                                                if (c6Var instanceof j83.c3) {
                                                    c3Var = (j83.c3) c6Var;
                                                } else {
                                                    c3Var = null;
                                                }
                                                i39 = 2;
                                                if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                                    i39 = 1;
                                                }
                                            } else {
                                                if (d2.fn.C(i, 2) >= 0) {
                                                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                                                    it = list.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList.add(((j83.ks) it.next()).C);
                                                    }
                                                    str = nqVar.J;
                                                    if (str != null) {
                                                        size = arrayList.size();
                                                        i24 = 0;
                                                        while (true) {
                                                            if (i24 < size) {
                                                                obj = arrayList.get(i24);
                                                                i24++;
                                                                if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                                    i39 = 6;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c6Var = nqVar2.D;
                                                if (c6Var instanceof j83.c3) {
                                                    c3Var = (j83.c3) c6Var;
                                                } else {
                                                    c3Var = null;
                                                }
                                                i39 = 2;
                                                if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                                    i39 = 1;
                                                }
                                            }
                                        } else if (d2.fn.C(i, 2) >= 0) {
                                            if (d2.fn.C(i, 2) >= 0) {
                                                arrayList = new ArrayList(p52.b3.B5(list, 10));
                                                it = list.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(((j83.ks) it.next()).C);
                                                }
                                                str = nqVar.J;
                                                if (str != null) {
                                                    size = arrayList.size();
                                                    i24 = 0;
                                                    while (true) {
                                                        if (i24 < size) {
                                                            obj = arrayList.get(i24);
                                                            i24++;
                                                            if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                                i39 = 6;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            c6Var = nqVar2.D;
                                            if (c6Var instanceof j83.c3) {
                                                c3Var = (j83.c3) c6Var;
                                            } else {
                                                c3Var = null;
                                            }
                                            i39 = 2;
                                            if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                                i39 = 1;
                                            }
                                        } else {
                                            if (d2.fn.C(i, 2) >= 0) {
                                                arrayList = new ArrayList(p52.b3.B5(list, 10));
                                                it = list.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(((j83.ks) it.next()).C);
                                                }
                                                str = nqVar.J;
                                                if (str != null) {
                                                    size = arrayList.size();
                                                    i24 = 0;
                                                    while (true) {
                                                        if (i24 < size) {
                                                            obj = arrayList.get(i24);
                                                            i24++;
                                                            if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                                i39 = 6;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            c6Var = nqVar2.D;
                                            if (c6Var instanceof j83.c3) {
                                                c3Var = (j83.c3) c6Var;
                                            } else {
                                                c3Var = null;
                                            }
                                            i39 = 2;
                                            if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                                i39 = 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i39 = 4;
                    } else if (d2.fn.C(i, 3) < 0) {
                        if (d2.fn.C(i, 2) >= 0) {
                            if (d2.fn.C(i, 2) >= 0) {
                                arrayList = new ArrayList(p52.b3.B5(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((j83.ks) it.next()).C);
                                }
                                str = nqVar.J;
                                if (str != null) {
                                    size = arrayList.size();
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            obj = arrayList.get(i24);
                                            i24++;
                                            if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                i39 = 6;
                                            }
                                        }
                                    }
                                }
                            }
                            c6Var = nqVar2.D;
                            if (c6Var instanceof j83.c3) {
                                c3Var = (j83.c3) c6Var;
                            } else {
                                c3Var = null;
                            }
                            i39 = 2;
                            if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                i39 = 1;
                            }
                        } else {
                            if (d2.fn.C(i, 2) >= 0) {
                                arrayList = new ArrayList(p52.b3.B5(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((j83.ks) it.next()).C);
                                }
                                str = nqVar.J;
                                if (str != null) {
                                    size = arrayList.size();
                                    i24 = 0;
                                    while (true) {
                                        if (i24 < size) {
                                            obj = arrayList.get(i24);
                                            i24++;
                                            if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                i39 = 6;
                                            }
                                        }
                                    }
                                }
                            }
                            c6Var = nqVar2.D;
                            if (c6Var instanceof j83.c3) {
                                c3Var = (j83.c3) c6Var;
                            } else {
                                c3Var = null;
                            }
                            i39 = 2;
                            if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                i39 = 1;
                            }
                        }
                    } else if (d2.fn.C(i, 2) >= 0) {
                        if (d2.fn.C(i, 2) >= 0) {
                            arrayList = new ArrayList(p52.b3.B5(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((j83.ks) it.next()).C);
                            }
                            str = nqVar.J;
                            if (str != null) {
                                size = arrayList.size();
                                i24 = 0;
                                while (true) {
                                    if (i24 < size) {
                                        obj = arrayList.get(i24);
                                        i24++;
                                        if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                            i39 = 6;
                                        }
                                    }
                                }
                            }
                        }
                        c6Var = nqVar2.D;
                        if (c6Var instanceof j83.c3) {
                            c3Var = (j83.c3) c6Var;
                        } else {
                            c3Var = null;
                        }
                        i39 = 2;
                        if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                            i39 = 1;
                        }
                    } else {
                        if (d2.fn.C(i, 2) >= 0) {
                            arrayList = new ArrayList(p52.b3.B5(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((j83.ks) it.next()).C);
                            }
                            str = nqVar.J;
                            if (str != null) {
                                size = arrayList.size();
                                i24 = 0;
                                while (true) {
                                    if (i24 < size) {
                                        obj = arrayList.get(i24);
                                        i24++;
                                        if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                            i39 = 6;
                                        }
                                    }
                                }
                            }
                        }
                        c6Var = nqVar2.D;
                        if (c6Var instanceof j83.c3) {
                            c3Var = (j83.c3) c6Var;
                        } else {
                            c3Var = null;
                        }
                        i39 = 2;
                        if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                            i39 = 1;
                        }
                    }
                } else if (d2.fn.C(i, 3) < 0 && nqVar != null) {
                    ArrayList arrayList5 = new ArrayList(p52.b3.B5(list, 10));
                    Iterator it6 = list.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(((j83.ks) it6.next()).C);
                    }
                    if (nqVar.N && !j77.f7.BM(nqVar, arrayList5)) {
                        i39 = 5;
                        if (nqVar.L) {
                            if (d2.fn.C(i, 2) >= 0) {
                                if (d2.fn.C(i, 2) >= 0) {
                                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((j83.ks) it.next()).C);
                                    }
                                    str = nqVar.J;
                                    if (str != null) {
                                        size = arrayList.size();
                                        i24 = 0;
                                        while (true) {
                                            if (i24 < size) {
                                                obj = arrayList.get(i24);
                                                i24++;
                                                if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                    i39 = 6;
                                                }
                                            }
                                        }
                                    }
                                }
                                c6Var = nqVar2.D;
                                if (c6Var instanceof j83.c3) {
                                    c3Var = (j83.c3) c6Var;
                                } else {
                                    c3Var = null;
                                }
                                i39 = 2;
                                if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                    i39 = 1;
                                }
                            } else {
                                if (d2.fn.C(i, 2) >= 0) {
                                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((j83.ks) it.next()).C);
                                    }
                                    str = nqVar.J;
                                    if (str != null) {
                                        size = arrayList.size();
                                        i24 = 0;
                                        while (true) {
                                            if (i24 < size) {
                                                obj = arrayList.get(i24);
                                                i24++;
                                                if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                                    i39 = 6;
                                                }
                                            }
                                        }
                                    }
                                }
                                c6Var = nqVar2.D;
                                if (c6Var instanceof j83.c3) {
                                    c3Var = (j83.c3) c6Var;
                                } else {
                                    c3Var = null;
                                }
                                i39 = 2;
                                if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                                    i39 = 1;
                                }
                            }
                        }
                    } else if (d2.fn.C(i, 2) >= 0) {
                        if (d2.fn.C(i, 2) >= 0) {
                            arrayList = new ArrayList(p52.b3.B5(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((j83.ks) it.next()).C);
                            }
                            str = nqVar.J;
                            if (str != null) {
                                size = arrayList.size();
                                i24 = 0;
                                while (true) {
                                    if (i24 < size) {
                                        obj = arrayList.get(i24);
                                        i24++;
                                        if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                            i39 = 6;
                                        }
                                    }
                                }
                            }
                        }
                        c6Var = nqVar2.D;
                        if (c6Var instanceof j83.c3) {
                            c3Var = (j83.c3) c6Var;
                        } else {
                            c3Var = null;
                        }
                        i39 = 2;
                        if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                            i39 = 1;
                        }
                    } else {
                        if (d2.fn.C(i, 2) >= 0) {
                            arrayList = new ArrayList(p52.b3.B5(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((j83.ks) it.next()).C);
                            }
                            str = nqVar.J;
                            if (str != null) {
                                size = arrayList.size();
                                i24 = 0;
                                while (true) {
                                    if (i24 < size) {
                                        obj = arrayList.get(i24);
                                        i24++;
                                        if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                            i39 = 6;
                                        }
                                    }
                                }
                            }
                        }
                        c6Var = nqVar2.D;
                        if (c6Var instanceof j83.c3) {
                            c3Var = (j83.c3) c6Var;
                        } else {
                            c3Var = null;
                        }
                        i39 = 2;
                        if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                            i39 = 1;
                        }
                    }
                } else if (d2.fn.C(i, 2) >= 0 || nqVar == null || !nqVar.Q) {
                    if (d2.fn.C(i, 2) >= 0 && nqVar != null) {
                        arrayList = new ArrayList(p52.b3.B5(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((j83.ks) it.next()).C);
                        }
                        str = nqVar.J;
                        if (str != null && !str.equals(nqVar.B) && !arrayList.isEmpty()) {
                            size = arrayList.size();
                            i24 = 0;
                            while (true) {
                                if (i24 < size) {
                                    obj = arrayList.get(i24);
                                    i24++;
                                    if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                        i39 = 6;
                                    }
                                }
                            }
                        }
                    }
                    c6Var = nqVar2.D;
                    if (c6Var instanceof j83.c3) {
                        c3Var = (j83.c3) c6Var;
                    } else {
                        c3Var = null;
                    }
                    i39 = 2;
                    if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                        i39 = 1;
                    }
                } else {
                    i39 = 6;
                }
            } else if (d2.fn.C(i, 3) < 0) {
                if (d2.fn.C(i, 2) >= 0) {
                    if (d2.fn.C(i, 2) >= 0) {
                        arrayList = new ArrayList(p52.b3.B5(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((j83.ks) it.next()).C);
                        }
                        str = nqVar.J;
                        if (str != null) {
                            size = arrayList.size();
                            i24 = 0;
                            while (true) {
                                if (i24 < size) {
                                    obj = arrayList.get(i24);
                                    i24++;
                                    if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                        i39 = 6;
                                    }
                                }
                            }
                        }
                    }
                    c6Var = nqVar2.D;
                    if (c6Var instanceof j83.c3) {
                        c3Var = (j83.c3) c6Var;
                    } else {
                        c3Var = null;
                    }
                    i39 = 2;
                    if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                        i39 = 1;
                    }
                } else {
                    if (d2.fn.C(i, 2) >= 0) {
                        arrayList = new ArrayList(p52.b3.B5(list, 10));
                        it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((j83.ks) it.next()).C);
                        }
                        str = nqVar.J;
                        if (str != null) {
                            size = arrayList.size();
                            i24 = 0;
                            while (true) {
                                if (i24 < size) {
                                    obj = arrayList.get(i24);
                                    i24++;
                                    if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                        i39 = 6;
                                    }
                                }
                            }
                        }
                    }
                    c6Var = nqVar2.D;
                    if (c6Var instanceof j83.c3) {
                        c3Var = (j83.c3) c6Var;
                    } else {
                        c3Var = null;
                    }
                    i39 = 2;
                    if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                        i39 = 1;
                    }
                }
            } else if (d2.fn.C(i, 2) >= 0) {
                if (d2.fn.C(i, 2) >= 0) {
                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((j83.ks) it.next()).C);
                    }
                    str = nqVar.J;
                    if (str != null) {
                        size = arrayList.size();
                        i24 = 0;
                        while (true) {
                            if (i24 < size) {
                                obj = arrayList.get(i24);
                                i24++;
                                if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                    i39 = 6;
                                }
                            }
                        }
                    }
                }
                c6Var = nqVar2.D;
                if (c6Var instanceof j83.c3) {
                    c3Var = (j83.c3) c6Var;
                } else {
                    c3Var = null;
                }
                i39 = 2;
                if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                    i39 = 1;
                }
            } else {
                if (d2.fn.C(i, 2) >= 0) {
                    arrayList = new ArrayList(p52.b3.B5(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((j83.ks) it.next()).C);
                    }
                    str = nqVar.J;
                    if (str != null) {
                        size = arrayList.size();
                        i24 = 0;
                        while (true) {
                            if (i24 < size) {
                                obj = arrayList.get(i24);
                                i24++;
                                if (p70.q.H(((j83.nq) obj).B, nqVar.J)) {
                                    i39 = 6;
                                }
                            }
                        }
                    }
                }
                c6Var = nqVar2.D;
                if (c6Var instanceof j83.c3) {
                    c3Var = (j83.c3) c6Var;
                } else {
                    c3Var = null;
                }
                i39 = 2;
                if (!p70.q.H(c3Var != null ? c3Var.B : null, j83.c1.CH)) {
                    i39 = 1;
                }
            }
        }
        j83.c6 c6Var2 = nqVar2.D;
        j83.c3 c3Var2 = c6Var2 instanceof j83.c3 ? (j83.c3) c6Var2 : null;
        boolean z11 = (c3Var2 != null ? c3Var2.B : null) instanceof j83.bw;
        j83.c8 c8Var2 = z10 ? (j83.c8) cbVar : null;
        String str3 = c8Var2 != null ? c8Var2.F : null;
        if (!z8) {
            str3 = null;
        }
        return new cp0(str2, str3, z8, i39, z11);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    public static final String D1(String str, String... strArr) {
        boolean zH;
        boolean zCK;
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            if (p79.x.CK(str2, (char) 8297)) {
                String strCJ = p79.x.CJ(str2, 1);
                int iD6 = p79.x.D6(strCJ, D, 0, 6);
                Character chCR = p79.x.CR(strCJ, iD6);
                if (chCR != null) {
                    zH = true;
                    if (chCR.charValue() != 8295) {
                        if (chCR != null) {
                            zH = false;
                            if (chCR.charValue() != 8294) {
                                zH = p70.q.H(k33.b1.R(strCJ.substring(iD6 + 1), false), Boolean.TRUE);
                            }
                        } else {
                            zH = p70.q.H(k33.b1.R(strCJ.substring(iD6 + 1), false), Boolean.TRUE);
                        }
                    }
                } else if (chCR != null) {
                    zH = false;
                    if (chCR.charValue() != 8294) {
                        zH = p70.q.H(k33.b1.R(strCJ.substring(iD6 + 1), false), Boolean.TRUE);
                    }
                } else {
                    zH = p70.q.H(k33.b1.R(strCJ.substring(iD6 + 1), false), Boolean.TRUE);
                }
                if (p79.x.CK(strCJ, '.')) {
                    zCK = true;
                    if (zH) {
                        zCK = false;
                    }
                } else {
                    zCK = false;
                }
            } else {
                zCK = p79.x.CK(str2, '.');
            }
            if (zCK) {
                arrayList.add(str2);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str3 = (String) obj;
            str = p79.b5.C1(str, str3 + ".", str3, false);
        }
        return str;
    }

    public static final String D2(g35.j jVar, bq6 bq6Var) {
        String str = bq6Var.C;
        int i = bq6Var.B;
        if (str == null) {
            return ((g35.b) jVar).C(i);
        }
        return ((g35.b) jVar).D(i, str);
    }

    public static final j6.w D3(j6.w wVar) {
        float f = jh.BR;
        return e4.dn.B6(e4.q.BB(k56.cr.BL(e4.q.B8(wVar, 0.0f, f, 1), 0.0f, 0.0f + (f - 4.0f), 0.0f, 0.0f, 13), 0.0f, 0.0f, 0.0f, 4.0f, 7), j6.c.JX, 2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0221  */
    public static final void F(j83.dt dtVar, j83.dv dvVar, h14.fw fwVar, boolean z, p69.b bVar, mz mzVar, j83.dr drVar, int[] iArr, bj9 bj9Var, g3.w wVar, boolean z8, j6.w wVar2, i9.d dVar, h9.m mVar, int i, int i24) {
        boolean z10;
        bq6 bq6VarCV;
        p51.k kVar;
        String strT;
        String strL;
        j81.g4 g4Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2072579137);
        int iFS = g51.d.FS(bfVar, wVar, i, g51.d.HX(bfVar, bj9Var, i, g51.d.GT(bfVar, iArr, i, g51.d.DB(bfVar, drVar, i, g51.d.CT(bfVar, mzVar, i, g51.d.GJ(bfVar, bVar, i, g51.d.BV(bfVar, z, i, g51.d.BB(bfVar, fwVar, i, g51.d.H7(bfVar, dvVar, i, g51.d.F(bfVar, dtVar, i, i))))))))));
        int iG = g51.d.G(bfVar, z8, i24, i24);
        if ((i24 & 48) == 0) {
            iG |= bfVar.L(wVar2) ? 32 : 16;
        }
        int iGB = g51.d.GB(bfVar, dVar, i24, iG);
        if ((iFS & 306783379) == 306783378) {
            z10 = (iGB & 147) != 146;
        }
        if (bfVar.C1(z10, iFS & 1)) {
            g51.h.B(bfVar, wVar2, e4.z.D(j6.c.CF, false));
            int i39 = (iFS & 14) | ((iFS >> 9) & 112);
            k61.h hVarBJ = k26.h.BJ(bfVar);
            g35.j jVarB = g35.k.B(bfVar);
            m4.dt dtVar2 = (m4.dt) bfVar.Q(m4.cm.X);
            List<j83.hm> listF = dtVar.F();
            ArrayList arrayList = new ArrayList(p52.b3.B5(listF, 10));
            for (j83.hm hmVar : listF) {
                String key = hmVar.CB().getKey();
                j81.g7 g7VarCB = hmVar.CB();
                j81.g2 g2Var = g7VarCB instanceof j81.g2 ? (j81.g2) g7VarCB : null;
                if (g2Var == null || (g4Var = g2Var.H) == null || (strL = g4Var.B) == null) {
                    strL = g7VarCB.L();
                }
                boolean zContains = dtVar.C().contains(hmVar.CB().getKey());
                j81.g7 g7VarCB2 = hmVar.CB();
                j81.ft ftVar = g7VarCB2 instanceof j81.ft ? (j81.ft) g7VarCB2 : null;
                List list = null;
                if (ftVar != null) {
                    if (ftVar.S == null) {
                        ftVar = null;
                    }
                    if (ftVar != null) {
                        list = ftVar.G;
                    }
                }
                arrayList.add(new bj7(key, strL, list, zContains));
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            if (dtVar instanceof j83.ds) {
                bfVar.CD(721832349);
                h9.j.R((p69.b) g51.r.C(bfVar, false, new dd(c6Var, (byte) 13)), bfVar);
            } else {
                bfVar.CD(901991327);
            }
            bfVar.Z(false);
            boolean zM = bfVar.M(j78.c0.BK(dtVar));
            Object objBV2 = bfVar.BV();
            if (zM || objBV2 == bsVar) {
                List list2 = (List) c6Var.getValue();
                objBV2 = null;
                if (list2 != null) {
                    if (!j78.c0.BK(dtVar)) {
                        list2 = null;
                    }
                    if (list2 != null && (bq6VarCV = CV(list2, arrayList)) != null) {
                        objBV2 = D2(jVarB, bq6VarCV);
                    }
                }
                bfVar.CQ(objBV2);
            }
            String str = (String) objBV2;
            if (j78.c0.BK(dtVar)) {
                bfVar.CD(721839214);
                h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, bfVar.N(arrayList), new j77.n(arrayList, c6Var, (byte) 6)));
            } else {
                bfVar.CD(902220479);
            }
            bfVar.Z(false);
            List<bj7> list3 = (List) c6Var.getValue();
            if (list3 != null) {
                kVar = new p51.k(list3, arrayList);
                if (j78.c0.BK(dtVar)) {
                    ArrayList arrayList2 = new ArrayList(p52.b3.B5(list3, 10));
                    for (bj7 bj7Var : list3) {
                        arrayList2.add(new p51.q(bj7Var.B, Boolean.valueOf(bj7Var.D), bj7Var.F));
                    }
                    ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList, 10));
                    int size = arrayList.size();
                    int i100 = 0;
                    while (i100 < size) {
                        Object obj = arrayList.get(i100);
                        i100++;
                        bj7 bj7Var2 = (bj7) obj;
                        arrayList3.add(new p51.q(bj7Var2.B, Boolean.valueOf(bj7Var2.D), bj7Var2.F));
                    }
                    if (arrayList2.equals(arrayList3)) {
                        kVar = null;
                    }
                } else {
                    kVar = null;
                }
            } else {
                kVar = null;
            }
            boolean zL = bfVar.L(dtVar.F()) | bfVar.L(dtVar.C()) | bfVar.L(jVarB);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                j83.dr drVar2 = dtVar instanceof j83.dr ? (j83.dr) dtVar : null;
                String str2 = drVar2 != null ? drVar2.M : null;
                bq6 bq6VarCV2 = kVar != null ? CV((List) kVar.CF, (List) kVar.CG) : null;
                objBV3 = null;
                if (str2 != null && bq6VarCV2 != null) {
                    objBV3 = new z1(str2, D2(jVarB, bq6VarCV2));
                }
                bfVar.CQ(objBV3);
            }
            z1 z1Var = (z1) objBV3;
            if (z1Var == null || kVar == null) {
                z1Var = null;
            }
            Object[] objArr = new Object[0];
            List list4 = kVar != null ? (List) kVar.CG : null;
            if (list4 == null) {
                list4 = p52.b9.CF;
            }
            boolean zL2 = bfVar.L(dtVar2);
            boolean z11 = true;
            if ((((i39 & 112) ^ 48) <= 32 || !bfVar.L(bVar)) && (i39 & 48) != 32) {
                z11 = false;
            }
            br4.B7(objArr, list4, (p69.b) g51.r.C(bfVar, z11 | zL2, new f15.rh(dtVar2, bVar, (byte) 3)), z1Var == null ? 2500L : 2800L, (p69.b) g51.r.C(bfVar, bfVar.N(kVar) | bfVar.N(z1Var) | bfVar.L(hVarBJ) | bfVar.L(jVarB), new h34.kg((Object) kVar, (Object) z1Var, (Object) hVarBJ, (Object) jVarB, (Object) c6Var, (byte) 25)), bfVar, 0, 0);
            int i101 = iFS >> 6;
            fr.D(dtVar, dvVar, fwVar, mzVar, drVar, z, bj9Var, z1Var, wVar, z8, dVar, bfVar, (iFS & 1022) | (i101 & 7168) | (57344 & i101) | ((iFS << 6) & 458752) | 2097152 | (i101 & 3670016) | ((iFS >> 3) & 234881024) | ((iGB << 27) & 1879048192), (iGB >> 6) & 14);
            boolean z12 = dtVar instanceof j83.dr;
            j83.dr drVar3 = z12 ? (j83.dr) dtVar : null;
            Object objBV4 = bfVar.BV();
            Object obj2 = objBV4;
            if (objBV4 == bsVar) {
                int i102 = iArr[0];
                b80 b80Var = new b80();
                b80Var.B = i102;
                b80Var.C = i102;
                bfVar.CQ(b80Var);
                obj2 = b80Var;
            }
            b80 b80Var2 = (b80) obj2;
            h9.j.R((p69.b) g51.r.C(bfVar, bfVar.L(drVar3) | bfVar.N(b80Var2), new j83.tb(drVar3, b80Var2, (byte) 21)), bfVar);
            if ((drVar3 != null ? drVar3.H : null) == null || drVar3.J == b80Var2.B) {
                bfVar.CD(-1639973598);
                strT = null;
            } else {
                bfVar.CD(1194023947);
                strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f142495, new Object[]{g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142494, bfVar), g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141301, bfVar)}, bfVar);
            }
            bfVar.Z(false);
            boolean z13 = !z12;
            if (strT != null) {
                str = strT;
            }
            B8(str, z13, (p69.b) g51.r.C(bfVar, bfVar.L(drVar3) | bfVar.N(iArr), new j83.tb(drVar3, iArr, (byte) 22)), strT != null, bfVar, drVar3 != null ? drVar3.J : b80Var2.C, 0);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.ff(dtVar, dvVar, fwVar, z, bVar, mzVar, drVar, iArr, bj9Var, wVar, z8, wVar2, dVar, i, i24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0149  */
    /* JADX WARN: Code duplicated, block: B:28:0x0159  */
    public static final void G(final p69.b bVar, final j83.dv dvVar, final p92.p pVar, final h0.jh jhVar, final p69.g gVar, final p92.p pVar2, final p69.g gVar2, final p92.p pVar3, final p69.g gVar3, final p69.j jVar, h9.m mVar, final int i, final int i24) {
        p69.j jVar2;
        h9.ct ctVarB5;
        boolean z;
        Object obj;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1889080894);
        int iJ2 = g51.d.J2(bfVar, jVar, i, i24, g51.d.GX(bfVar, gVar3, i, g51.d.HT(bfVar, pVar3, i, g51.d.GQ(bfVar, gVar2, i, g51.d.HM(bfVar, pVar2, i, g51.d.GJ(bfVar, gVar, i, g51.d.BT(bfVar, jhVar, i, g51.d.HB(bfVar, pVar, i, g51.d.H7(bfVar, dvVar, i, g51.d.G5(bfVar, bVar, i, i))))))))));
        if (g51.d.J4(bfVar, iJ2)) {
            bfVar.C6();
            byte b = 0;
            boolean z8 = false;
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
                if ((i24 & 512) != 0) {
                    iJ2 &= -1879048193;
                }
            } else if ((i24 & 512) != 0) {
                jVar = (p69.j) g51.r.C(bfVar, false, new j10.hd((byte) 9, 2, z8 ? 1 : 0));
                iJ2 &= -1879048193;
            }
            bfVar.B0();
            h9.c6 c6VarBS = h9.j.BS(bfVar.Q(h14.d2.B), bfVar);
            h14.cx cxVarC = h14.d2.C(bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(gVar, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(jVar, bfVar);
            Object objBS = h9.j.BS(gVar3, bfVar);
            Object objBS2 = h9.j.BS(bVar, bfVar);
            i3.b.K(pVar3, (p69.j) g51.r.C(bfVar, bfVar.L(objBS2) | bfVar.L(cxVarC) | bfVar.L(objBS), new h29.l(cxVarC, objBS2, objBS, (byte) 20)), bfVar, (iJ2 >> 21) & 14);
            i3.b.K(pVar, (p69.j) g51.r.C(bfVar, bfVar.L(cxVarC) | bfVar.L(c6VarBS3) | g51.r.D(iJ2, 1048576) | bfVar.L(c6VarBS2) | g51.r.D(iJ2, 2048) | bfVar.L(c6VarBS), new d37.k8(cxVarC, gVar2, jhVar, c6VarBS3, c6VarBS2, c6VarBS)), bfVar, (iJ2 >> 6) & 14);
            i3.b.K(pVar2, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.L(cxVarC) | g51.r.D(iJ2, 1050624), new d72.ck((Object) jhVar, (Object) gVar2, (Object) cxVarC, (Object) c6VarBS, (byte) 9)), bfVar, (iJ2 >> 15) & 14);
            j3.f fVarJ = j3.b.J(bfVar);
            j83.dt dtVar = (j83.dt) bVar.invoke();
            if (dtVar == null || dvVar == null) {
                bfVar.CD(656533418);
                h9.j.L(bfVar, fVarJ, (p69.j) g51.r.C(bfVar, bfVar.N(fVarJ), new f5(fVarJ, b)));
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b44 = 0;
                jVar2 = new p69.j() { // from class: j84.f2
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b56 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        int i39 = i;
                        switch (b56) {
                            case 0:
                                ((Integer) obj3).getClass();
                                int iC2 = h9.j.C2(i39 | 1);
                                h9.G(bVar, dvVar, pVar, jhVar, gVar, pVar2, gVar2, pVar3, gVar3, jVar, (h9.m) obj2, iC2, i24);
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                int iC3 = h9.j.C2(i39 | 1);
                                h9.G(bVar, dvVar, pVar, jhVar, gVar, pVar2, gVar2, pVar3, gVar3, jVar, (h9.m) obj2, iC3, i24);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(656773668);
                bfVar.Z(false);
                if ((iJ2 & 112) != 32) {
                    z = false;
                    if ((iJ2 & 64) != 0 && bfVar.L(dvVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                boolean zL = bfVar.L(cxVarC) | z;
                Object objBV = bfVar.BV();
                if (zL) {
                    Object f6Var = new f6(dvVar, cxVarC);
                    bfVar.CQ(f6Var);
                    obj = f6Var;
                } else {
                    obj = objBV;
                    if (objBV == h9.l.B) {
                        Object f6Var2 = new f6(dvVar, cxVarC);
                        bfVar.CQ(f6Var2);
                        obj = f6Var2;
                    }
                }
                fVarJ.B("card edit", i9.k.G(557797501, new hp((Object) cxVarC, (Object) dtVar, obj, (byte) 3), bfVar), bfVar, 54);
            }
            ctVarB5.F = jVar2;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar2 = new p69.j() { // from class: j84.f2
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    byte b510 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i39 = i;
                    switch (b510) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int iC2 = h9.j.C2(i39 | 1);
                            h9.G(bVar, dvVar, pVar, jhVar, gVar, pVar2, gVar2, pVar3, gVar3, jVar, (h9.m) obj2, iC2, i24);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int iC3 = h9.j.C2(i39 | 1);
                            h9.G(bVar, dvVar, pVar, jhVar, gVar, pVar2, gVar2, pVar3, gVar3, jVar, (h9.m) obj2, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar2;
        }
    }

    public static final void H(j83.dt dtVar, j83.dv dvVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(311252605);
        int iH7 = g51.d.H7(bfVar, dvVar, i, g51.d.F(bfVar, dtVar, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            boolean zJ = bfVar.J(dtVar.D());
            Object objBV = bfVar.BV();
            if (zJ || objBV == h9.l.B) {
                objBV = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV;
            bfVar.C8(-1533947505, bfVar.BK(Integer.valueOf(dtVar.D()), Integer.valueOf(cfVar.N())));
            B0(dtVar, dvVar, (p69.b) g51.r.C(bfVar, bfVar.L(cfVar), new j49.gn(cfVar, (byte) 3)), bfVar, iH7 & 126);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.h5(dtVar, dvVar, i, (byte) 12);
        }
    }

    public static final void J(h9 h9Var, j6.w wVar, h9.m mVar, int i, int i24) {
        n4.l lVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1072140084);
        if (g51.d.J6(bfVar, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, h9Var, i, i)))) {
            int i39 = i24 & 2;
            j6.s sVar = j6.s.CF;
            if (i39 != 0) {
                wVar = sVar;
            }
            gz gzVar = gz.P;
            if (h9Var.equals(gzVar) || (h9Var instanceof gx) || (h9Var instanceof gw)) {
                lVar = null;
            } else if (h9Var instanceof h1) {
                lVar = new n4.l(((h1) h9Var).P);
            } else {
                if (!(h9Var instanceof h0)) {
                    o80.k.X();
                    return;
                }
                lVar = ((h0) h9Var).P;
            }
            String strBV = h9Var.BV();
            float f = jh.BR;
            j6.w wVarTS = e4.dn.M(k56.cr.BL(sVar, 0.0f, f, 0.0f, f, 5), 48.0f, 0.0f, 2).TS(wVar);
            if (h9Var.equals(gzVar)) {
                bfVar.CD(-465523080);
                bfVar.Z(false);
            } else if (h9Var instanceof gx) {
                bfVar.CD(-465521830);
                jh.CG(jh.DP(bfVar), ((gx) h9Var).P, BR(bfVar), D3(wVarTS), 0, 0, bfVar, 0, 48);
                bfVar.Z(false);
            } else {
                if (!(h9Var instanceof gw) && !(h9Var instanceof h1) && !(h9Var instanceof h0)) {
                    throw d37.b5.W(-465523267, false, bfVar);
                }
                bfVar.CD(-465511524);
                dr.B(i9.k.G(78543022, new j37.h((Object) lVar, (Object) h9Var, (Object) wVarTS, (Object) strBV, (byte) 16), bfVar), bfVar, 6);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i50.g7(h9Var, wVar, i, i24, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    public static final void K(String str, jp jpVar, float f, j6.w wVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-193433003);
        k3.b1 b1Var = null;
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.B7(bfVar, f, i, g51.d.V(bfVar, jpVar, i, g51.d.F(bfVar, str, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            h9.c6 c6VarBS = h9.j.BS(jpVar, bfVar);
            h9.j.J(p51.b2.B, (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS), new h95.v(c6Var, c6VarBS, (byte) 7)), bfVar);
            j93.b3 b3Var = j93.b4.B;
            g86.bf bfVar2 = new g86.bf(new k3.b1(j93.b4.B(bfVar).D4), b1Var, 2);
            if (!jpVar.B && jpVar.K == null) {
                z = L(c6Var);
            }
            kl.D(f, jpVar.D, (p69.b) g51.r.C(bfVar, bfVar.L(c6VarBS), new h0.mb(c6VarBS, c6Var, (byte) 11)), i9.k.G(-1222930946, new j24.b9(str, jpVar, z, bfVar2, wVar, c6Var), bfVar), new hp((Object) jpVar, (Object) c6Var, bfVar.Q(b74.B), (byte) 8), bfVar, ((iC5 >> 6) & 14) | 3072, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d65.b2((Object) str, (Object) jpVar, f, wVar, i, (byte) 20);
        }
    }

    public static final boolean L(h9.c6 c6Var) {
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc A[LOOP:2: B:39:0x00fa->B:40:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5 A[SYNTHETIC] */
    public static final void M(h43.bv bvVar, List list, l2 l2Var, p69.g gVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i24;
        Object obj;
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-365539144);
        int iGJ = g51.d.GJ(bfVar, bVar, i, g51.d.GF(bfVar, gVar, i, g51.d.BB(bfVar, l2Var, i, g51.d.H7(bfVar, list, i, g51.d.F(bfVar, bvVar, i, i)))));
        if (g51.d.J8(bfVar, iGJ)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            bfVar.CD(904213345);
            ArrayList arrayListD0 = p52.b2.D0(j81.cg.CL, null);
            int iB7 = p52.bl.B7(p52.b3.B5(arrayListD0, 10));
            if (iB7 < 16) {
                iB7 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
            int size2 = arrayListD0.size();
            int i100 = 0;
            while (i100 < size2) {
                Object obj2 = arrayListD0.get(i100);
                i100++;
                j81.cg cgVar = (j81.cg) obj2;
                if (cgVar != null) {
                    int iOrdinal = cgVar.ordinal();
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f1424a8;
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1424a5;
                        } else if (iOrdinal != 3) {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f1424a6;
                        } else {
                            i39 = R.string._0_resource_name_obfuscated_res_0x7f14248a;
                        }
                    }
                } else {
                    i39 = R.string._0_resource_name_obfuscated_res_0x7f1424a6;
                }
                linkedHashMap.put(obj2, zf.CM(g35.f.S(i39, bfVar), bfVar));
            }
            bfVar.Z(false);
            h9.c6 c6VarB4 = cg7.B4(bfVar);
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            h9.c6 c6VarBS = h9.j.BS(list, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(l2Var, bfVar);
            h9.c6 c6VarBS3 = h9.j.BS(gVar, bfVar);
            h9.c6 c6VarBS4 = h9.j.BS(bVar, bfVar);
            if ((iGJ & 112) != 32) {
                z = false;
                if ((iGJ & 64) != 0 && bfVar.L(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            if (z) {
                arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (j77.f6.BL((j78.gw) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                size = arrayList.size();
                i24 = 0;
                while (i24 < size) {
                    Object obj4 = arrayList.get(i24);
                    i24++;
                    arrayList2.add(((j78.gw) obj4).getKey());
                }
                bfVar.CQ(arrayList2);
                obj = arrayList2;
            } else {
                obj = objBV;
                if (objBV == h9.l.B) {
                    arrayList = new ArrayList();
                    while (r20.hasNext()) {
                        if (j77.f6.BL((j78.gw) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                    size = arrayList.size();
                    i24 = 0;
                    while (i24 < size) {
                        Object obj5 = arrayList.get(i24);
                        i24++;
                        arrayList2.add(((j78.gw) obj5).getKey());
                    }
                    bfVar.CQ(arrayList2);
                    obj = arrayList2;
                }
            }
            h9.j.M(bvVar, bvVar.B4(), (List) obj, lifecycle, (p69.j) g51.r.C(bfVar, g51.r.D(iGJ, 4) | bfVar.N(lifecycle) | bfVar.L(c6VarBS4) | bfVar.L(c6VarBS) | bfVar.L(c6VarB4) | bfVar.N(linkedHashMap) | bfVar.L(c6VarBS2) | bfVar.L(c6VarBS3) | bfVar.L(hVarBJ), new d37.gb(bvVar, lifecycle, c6VarBS4, hVarBJ, c6VarBS, c6VarB4, linkedHashMap, c6VarBS2, c6VarBS3)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.h2((Object) bvVar, (Object) list, (Object) l2Var, (Object) gVar, (p51.d) bVar, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    public static final void N(j83.h4 h4Var, boolean z, j83.dv dvVar, e4.cz czVar, boolean z8, boolean z10, h9.m mVar, int i) {
        String strQ;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1873533402);
        int iD6 = g51.d.D6(bfVar, z10, i, 0, g51.d.CC(bfVar, z8, i, g51.d.BT(bfVar, czVar, i, g51.d.HB(bfVar, dvVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, h4Var, i, i))))));
        if (g51.d.J5(bfVar, iD6)) {
            j81.fq fqVar = h4Var.B;
            ArrayList arrayListCZ = p52.b2.CZ(fqVar.F, fqVar.J);
            Set setBF = j78.bx.BF(h4Var);
            String strBK = j78.bx.BK(h4Var);
            l2 l2VarC = b96.C("USD", bfVar, 6);
            if (h4Var.C.isEmpty() || (h4Var.B.M && j78.bx.BH(h4Var))) {
                strQ = d37.b5.Q(bfVar, 874313557, R.string._0_resource_name_obfuscated_res_0x7f14248f, bfVar, false);
            } else {
                bfVar.CD(874315901);
                bfVar.Z(false);
                ArrayList arrayList = new ArrayList();
                int size = arrayListCZ.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj = arrayListCZ.get(i24);
                    i24++;
                    if (setBF.contains(((j81.fw) obj).B)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size2 = arrayList.size();
                int i39 = 0;
                while (i39 < size2) {
                    Object obj2 = arrayList.get(i39);
                    i39++;
                    arrayList2.add(((j81.fw) obj2).C);
                }
                l2VarC.getClass();
                try {
                    ListFormatter listFormatter = (ListFormatter) l2VarC.J().R.getValue();
                    strQ = listFormatter != null ? listFormatter.format(arrayList2) : null;
                } catch (RuntimeException unused) {
                }
                if (strQ == null) {
                    strQ = p52.b2.C9(arrayList2, ", ", null, null, null, 62);
                }
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Boolean bool = (Boolean) bfVar.Q(fr.B);
            boolean zBooleanValue = bool.booleanValue();
            if (!z && !z10) {
                z11 = zBooleanValue;
            }
            h9.c6 c6VarBS = h9.j.BS(Boolean.valueOf(z11), bfVar);
            int i100 = (iD6 >> 3) & 14;
            h9.j.N(Boolean.valueOf(z), Boolean.valueOf(z10), bool, (p69.j) g51.r.C(bfVar, g51.r.D(iD6, 131104) | bfVar.M(zBooleanValue), new d89.jp(z, z10, zBooleanValue, c6Var)), bfVar);
            h9.c6 c6Var2 = (h9.c6) bfVar.Q(fb.B);
            if (c6Var2 == null) {
                bfVar.CD(1334571274);
                bfVar.Z(false);
            } else {
                bfVar.CD(1334571275);
                h9.j.H(c6Var2, Boolean.valueOf(((String) c6Var.getValue()) != null), (p69.g) g51.r.C(bfVar, bfVar.L(c6Var2), new h95.v(c6Var2, c6Var, (byte) 6)), bfVar);
                bfVar.Z(false);
            }
            String str = (String) c6Var.getValue();
            if (str == null) {
                str = strQ;
            }
            boolean z12 = ((String) c6Var.getValue()) != null;
            String str2 = h4Var.B.C;
            String strBC = fr.BC(z, z8, bfVar, i100 | ((iD6 >> 9) & 112));
            if (z10) {
                strBC = null;
            }
            boolean z13 = !z10;
            j6.w wVarBK = BK(e4.q.B5(j6.s.CF, czVar), null, bfVar, 1);
            p69.g gVar = (p69.g) g51.r.C(bfVar, bfVar.M(zBooleanValue) | bfVar.L(strQ), new j38.r(zBooleanValue, strQ, c6Var, (byte) 1));
            i9.d dVar = kl.C;
            if (dVar == null) {
                dVar = new i9.d(-1743805622, new j62.r((byte) 10), false);
                kl.C = dVar;
            }
            h03.c1.J(str, "", z12, gVar, str2, wVarBK, true, strBC, z13, null, null, 0.0f, dVar, new j49.h3((List) arrayListCZ, (Collection) setBF, (Object) strBK, c6VarBS, (Object) dvVar, (Object) h4Var, (byte) 2), bfVar, 1572912, 384, 3584);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d98.b00(h4Var, z, dvVar, czVar, z8, z10, i);
        }
    }

    public static final void P(p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(103346602);
        int iG7 = g51.d.G7(bfVar2, bVar2, i, g51.d.G5(bfVar2, bVar, i, i));
        if (g51.d.J6(bfVar2, iG7)) {
            int i24 = iG7 << 12;
            bfVar = bfVar2;
            g90.d2.R(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412cf, bfVar2), null, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412bb, bfVar2), g86.bj.CH, bVar, bVar2, null, null, null, false, false, null, null, null, false, null, null, false, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1412be, bfVar2), false, false, bfVar, (57344 & i24) | 3120 | (i24 & 458752), 0, 0, 3669952);
        } else {
            bfVar = bfVar2;
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d79.k(bVar, bVar2, i, (byte) 27);
        }
    }

    public static final void Q(final j83.t tVar, final p69.j jVar, final p69.j jVar2, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(686503525);
        int iBT = g51.d.BT(bfVar, wVar, i, g51.d.GB(bfVar, jVar2, i, g51.d.G7(bfVar, jVar, i, g51.d.F(bfVar, tVar, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            final j81.b1 b1Var = tVar.B;
            int i24 = (iBT >> 3) & 896;
            final byte b = 0;
            S(b1Var.J, null, wVar, bfVar, i24, 2);
            h12.r.C(384, 3, bfVar, i9.k.G(1620850951, new p69.k() { // from class: j84.v
                @Override // p69.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    String strS;
                    byte b44 = b;
                    p51.b2 b2Var = p51.b2.B;
                    p69.j jVar3 = jVar;
                    j83.t tVar2 = tVar;
                    j81.b1 b1Var2 = b1Var;
                    switch (b44) {
                        case 0:
                            h9.m mVar2 = (h9.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            h9.bf bfVar2 = (h9.bf) mVar2;
                            if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                                String str = b1Var2.L;
                                List list = b1Var2.K;
                                if (list.isEmpty()) {
                                    list = null;
                                }
                                n4.l lVar = list != null ? new n4.l(p52.b2.C9(list, "\n", null, null, null, 62)) : null;
                                boolean z = b1Var2.B;
                                boolean z8 = tVar2.C;
                                Boolean bool = tVar2.D;
                                boolean z10 = bool != null;
                                if (bool == null) {
                                    bfVar2.CD(-1546148209);
                                    strS = null;
                                } else {
                                    bfVar2.CD(-1546148208);
                                    boolean zBooleanValue = bool.booleanValue();
                                    int i39 = R.string._0_resource_name_obfuscated_res_0x7f142599;
                                    if (zBooleanValue) {
                                        i39 = R.string._0_resource_name_obfuscated_res_0x7f14259a;
                                    }
                                    strS = g35.f.S(i39, bfVar2);
                                }
                                bfVar2.Z(false);
                                h12.r.Q(null, str, z, (p69.g) g51.r.C(bfVar2, bfVar2.L(jVar3) | bfVar2.L(b1Var2), new j82.d7(jVar3, b1Var2, (byte) 12)), null, lVar, null, z8, z10, strS, true, 0, null, bfVar2, 6, 6, 6224);
                            } else {
                                bfVar2.C4();
                            }
                            break;
                        default:
                            h9.m mVar3 = (h9.m) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            h9.bf bfVar3 = (h9.bf) mVar3;
                            if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                                for (j81.z zVar : b1Var2.H) {
                                    String str2 = zVar.C;
                                    String str3 = zVar.D;
                                    boolean zH = p70.q.H(zVar.B, tVar2.F);
                                    boolean z11 = false;
                                    if (tVar2.D == null) {
                                        z11 = true;
                                    }
                                    h12.r.P(str2, (p69.b) g51.r.C(bfVar3, bfVar3.L(jVar3) | bfVar3.L(b1Var2) | bfVar3.L(zVar), new d(jVar3, b1Var2, zVar, (byte) 1)), zH, null, str3, null, null, z11, null, 0, null, null, null, null, null, null, null, null, null, bfVar3, 0, 0, 524136);
                                }
                            } else {
                                bfVar3.C4();
                            }
                            break;
                    }
                    return b2Var;
                }
            }, bfVar), null, false);
            String str = b1Var.P;
            if (str == null) {
                bfVar.CD(-1006839620);
            } else {
                bfVar.CD(-1006839619);
                h12.r.D(0, 0, 6, bfVar, null, str);
            }
            bfVar.Z(false);
            boolean z = b1Var.B;
            j6.s sVar = j6.s.CF;
            if (!z || b1Var.H.isEmpty()) {
                bfVar.CD(-1006296003);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1006740946);
                String str2 = b1Var.M;
                if (str2 == null) {
                    bfVar.CD(-1006721789);
                } else {
                    bfVar.CD(-1006721788);
                    S(str2, e4.q.BB(sVar, 0.0f, h12.c.H, 0.0f, 0.0f, 13), null, bfVar, 0, 4);
                }
                bfVar.Z(false);
                final byte b44 = 1;
                h12.r.C(390, 2, bfVar, i9.k.G(-903229086, new p69.k() { // from class: j84.v
                    @Override // p69.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        String strS;
                        byte b410 = b44;
                        p51.b2 b2Var = p51.b2.B;
                        p69.j jVar3 = jVar2;
                        j83.t tVar2 = tVar;
                        j81.b1 b1Var2 = b1Var;
                        switch (b410) {
                            case 0:
                                h9.m mVar2 = (h9.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                h9.bf bfVar2 = (h9.bf) mVar2;
                                if (bfVar2.C1((iIntValue & 17) != 16, iIntValue & 1)) {
                                    String str3 = b1Var2.L;
                                    List list = b1Var2.K;
                                    if (list.isEmpty()) {
                                        list = null;
                                    }
                                    n4.l lVar = list != null ? new n4.l(p52.b2.C9(list, "\n", null, null, null, 62)) : null;
                                    boolean z8 = b1Var2.B;
                                    boolean z10 = tVar2.C;
                                    Boolean bool = tVar2.D;
                                    boolean z11 = bool != null;
                                    if (bool == null) {
                                        bfVar2.CD(-1546148209);
                                        strS = null;
                                    } else {
                                        bfVar2.CD(-1546148208);
                                        boolean zBooleanValue = bool.booleanValue();
                                        int i39 = R.string._0_resource_name_obfuscated_res_0x7f142599;
                                        if (zBooleanValue) {
                                            i39 = R.string._0_resource_name_obfuscated_res_0x7f14259a;
                                        }
                                        strS = g35.f.S(i39, bfVar2);
                                    }
                                    bfVar2.Z(false);
                                    h12.r.Q(null, str3, z8, (p69.g) g51.r.C(bfVar2, bfVar2.L(jVar3) | bfVar2.L(b1Var2), new j82.d7(jVar3, b1Var2, (byte) 12)), null, lVar, null, z10, z11, strS, true, 0, null, bfVar2, 6, 6, 6224);
                                } else {
                                    bfVar2.C4();
                                }
                                break;
                            default:
                                h9.m mVar3 = (h9.m) obj2;
                                int iIntValue2 = ((Integer) obj3).intValue();
                                h9.bf bfVar3 = (h9.bf) mVar3;
                                if (bfVar3.C1((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                                    for (j81.z zVar : b1Var2.H) {
                                        String str4 = zVar.C;
                                        String str5 = zVar.D;
                                        boolean zH = p70.q.H(zVar.B, tVar2.F);
                                        boolean z12 = false;
                                        if (tVar2.D == null) {
                                            z12 = true;
                                        }
                                        h12.r.P(str4, (p69.b) g51.r.C(bfVar3, bfVar3.L(jVar3) | bfVar3.L(b1Var2) | bfVar3.L(zVar), new d(jVar3, b1Var2, zVar, (byte) 1)), zH, null, str5, null, null, z12, null, 0, null, null, null, null, null, null, null, null, null, bfVar3, 0, 0, 524136);
                                    }
                                } else {
                                    bfVar3.C4();
                                }
                                break;
                        }
                        return b2Var;
                    }
                }, bfVar), f2.d.D(sVar), false);
                bfVar.Z(false);
            }
            String str3 = b1Var.N;
            if (str3 == null) {
                bfVar.CD(-1006275172);
            } else {
                bfVar.CD(-1006275171);
                h12.r.D(0, 0, 6, bfVar, null, str3);
            }
            bfVar.Z(false);
            e4.q.F(e4.dn.K(sVar, h12.c.H), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j35.k((Object) tVar, (Object) jVar, (Object) jVar2, wVar, i, (byte) 20);
        }
    }

    public static final void R(String str, d09.c0 c0Var, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1808729957);
        int iF = g51.d.F(bfVar, str, i, i);
        if ((i & 48) == 0) {
            iF |= bfVar.J(c0Var.ordinal()) ? 32 : 16;
        }
        int iBB = g51.d.BB(bfVar, wVar, i, iF);
        if (g51.d.JF(bfVar, iBB)) {
            B6(c0Var, null, i9.k.G(1201467271, new d65.b3(str, wVar, (byte) 8), bfVar), bfVar, ((iBB >> 3) & 14) | 384, 2);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.gm(str, c0Var, i, false, wVar, (byte) 17);
        }
    }

    public static final void S(String str, j6.w wVar, j6.w wVar2, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-312195543);
        int iBN = g51.d.BN(bfVar, wVar2, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            int i39 = i24 & 2;
            j6.w wVarJ = j6.s.CF;
            if (i39 != 0) {
                wVar = wVarJ;
            }
            if ((i24 & 4) != 0) {
                wVar2 = null;
            }
            g51.h.B(bfVar, e4.dn.M(wVar, (48.0f - h12.c.H) + 0.0f, 0.0f, 2), e4.z.D(j6.c.CM, false));
            if (wVar2 != null) {
                float f = p8.C;
                wVarJ = c8.J(wVarJ, e4.q.B8(k56.cr.BL(wVarJ, f, 0.0f, f, 0.0f, 10).TS(wVar2), f, 0.0f, 2));
            }
            h12.r.G(iBN & 14, 0, bfVar, wVarJ, str);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h03.d0((Object) str, (Object) wVar, (Object) wVar2, i, i24, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    public static final void T(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final long j, final p69.j jVar, final String str8, final j6.w wVar, final float f, final bk5 bk5Var, final boolean z, final p69.b bVar, final String str9, final String str10, final String str11, final String str12, final String str13, final boolean z8, final float f22, final q4 q4Var, final boolean z10, final j6.w wVar2, h9.m mVar, final int i, final int i24, final int i39, final int i100) {
        boolean z11;
        o6.h hVar;
        int i101;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1586941676);
        int iFS = g51.d.FS(bfVar, str8, i, g51.d.GX(bfVar, jVar, i, g51.d.DR(bfVar, j, i, g51.d.DB(bfVar, str7, i, g51.d.CT(bfVar, str6, i, g51.d.CN(bfVar, str5, i, i100, g51.d.C5(bfVar, str4, i, i100, g51.d.BB(bfVar, str3, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i))))))))));
        int iDS = g51.d.DS(bfVar, str11, i24, g51.d.DB(bfVar, str10, i24, g51.d.CT(bfVar, str9, i24, g51.d.GJ(bfVar, bVar, i24, g51.d.BV(bfVar, z, i24, g51.d.BB(bfVar, bk5Var, i24, g51.d.R(bfVar, f, i24, g51.d.F(bfVar, wVar, i24, i24))))))));
        int i102 = i100 & 262144;
        if (i102 != 0) {
            iDS |= 100663296;
        } else if ((100663296 & i24) == 0) {
            iDS |= bfVar.L(str12) ? 67108864 : 33554432;
        }
        int i103 = i100 & 524288;
        if (i103 != 0) {
            iDS |= 805306368;
        } else if ((805306368 & i24) == 0) {
            iDS |= bfVar.L(str13) ? 536870912 : 268435456;
        }
        int i104 = i39;
        if ((i39 & 6) == 0) {
            int i105 = 2;
            if ((i100 & 1048576) == 0 && bfVar.M(z8)) {
                i105 = 4;
            }
            i104 = i39 | i105;
        }
        int i106 = i100 & 2097152;
        if (i106 != 0) {
            i104 |= 48;
        } else if ((i39 & 48) == 0) {
            i104 |= bfVar.H(f22) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            if ((i100 & 4194304) == 0) {
                i101 = bfVar.L(q4Var) ? 256 : 128;
            }
            i104 |= i101;
        }
        int i107 = i100 & 8388608;
        if (i107 != 0) {
            i104 |= 3072;
        } else if ((i39 & 3072) == 0) {
            i104 |= bfVar.M(z10) ? 2048 : 1024;
        }
        int i108 = i100 & 16777216;
        if (i108 != 0) {
            i104 |= 24576;
        } else if ((i39 & 24576) == 0) {
            i104 |= bfVar.L(wVar2) ? 16384 : 8192;
        }
        if ((iFS & 306783379) == 306783378 && (iDS & 306783379) == 306783378) {
            z11 = (i104 & 9363) != 9362;
        }
        if (bfVar.C1(z11, iFS & 1)) {
            bfVar.C6();
            int i109 = i & 1;
            j6.w wVarBF = j6.s.CF;
            if (i109 == 0 || bfVar.BC()) {
                if ((i100 & 8) != 0) {
                    str4 = null;
                }
                if ((i100 & 16) != 0) {
                    str5 = null;
                }
                if (i102 != 0) {
                    str12 = null;
                }
                if (i103 != 0) {
                    str13 = null;
                }
                if ((i100 & 1048576) != 0) {
                    z8 = str12 != null;
                    i104 &= -15;
                }
                if (i106 != 0) {
                    f22 = 0.0f;
                }
                if ((i100 & 4194304) != 0) {
                    q4Var = q4.JX;
                    i104 &= -897;
                }
                if (i107 != 0) {
                    z10 = false;
                }
                if (i108 != 0) {
                    wVar2 = wVarBF;
                }
            } else {
                bfVar.C4();
                if ((i100 & 1048576) != 0) {
                    i104 &= -15;
                }
                if ((i100 & 4194304) != 0) {
                    i104 &= -897;
                }
            }
            bfVar.B0();
            j6.w wVarBL = wVarBF;
            if (o6.h.D(f, 48.0f) < 0) {
                wVarBL = k56.b.BL(wVarBL, 48.0f, 0.0f, 0.0f, 14);
            }
            if (bVar == null) {
                bfVar.CD(337597908);
                bfVar.Z(false);
            } else {
                bfVar.CD(337601242);
                wVarBF = zf.BF(jh.CW(wVarBL, jh.DX(str9, bVar, bfVar).TS(wVar2), q4Var, bfVar), str10, bfVar, (iDS >> 15) & 112);
                bfVar.Z(false);
            }
            int iC6 = nm.C6(bfVar);
            i9.d dVarG = null;
            i9.d dVarG2 = null;
            n4.bs bsVarB = n4.bs.B(bk5Var.B, 0L, 0L, null, null, null, null, 0L, null, null, iC6, 0, 0L, null, null, null, 0, 0, 16744447);
            j93.b3 b3Var = j93.b4.B;
            long jDR = j93.b4.B(bfVar).B.DR();
            if (str2 == null) {
                bfVar.CD(1876797560);
                bfVar.Z(false);
            } else {
                bfVar.CD(1876797561);
                dVarG = i9.k.G(-2019323295, new j46.c(bk5Var, iC6, z, str4, str5, str2), bfVar);
                bfVar.Z(false);
            }
            if (str6 == null) {
                bfVar.CD(1877161965);
                bfVar.Z(false);
            } else {
                bfVar.CD(1877161966);
                dVarG2 = i9.k.G(1138719780, new j2(str6, j, bk5Var, (byte) 2), bfVar);
                bfVar.Z(false);
            }
            if (z) {
                hVar = new o6.h(z8 ? 96.0f : 48.0f);
            } else {
                hVar = null;
                if (z8) {
                    hVar = new o6.h(Float.POSITIVE_INFINITY);
                }
            }
            int i110 = iFS >> 24;
            int i111 = iDS >> 15;
            int i112 = (i110 & 112) | ((iFS << 6) & 896) | (i111 & 7168) | (i111 & 57344) | (458752 & iFS) | (iFS & 3670016);
            int i113 = iFS << 18;
            j6.w wVarM = e4.dn.M(CP(wVar.TS(wVarBF), str8, str, str12, str13, str6, str7, str2, str3, str11, bfVar, i112 | (29360128 & i113) | (i113 & 234881024) | ((iDS << 6) & 1879048192)), f, 0.0f, 2);
            int i114 = i104 << 15;
            V(jVar, i9.k.G(-1984953573, new f71.g(str12, str, z, bsVarB, jDR), bfVar), dVarG, dVarG2, wVarM, hVar, f22, false, z10, bfVar, (i110 & 14) | 48 | (i114 & 3670016) | (i114 & 234881024), 128);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: j84.t6
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    int iC4 = h9.j.C2(i39);
                    h9.T(str, str2, str3, str4, str5, str6, str7, j, jVar, str8, wVar, f, bk5Var, z, bVar, str9, str10, str11, str12, str13, z8, f22, q4Var, z10, wVar2, (h9.m) obj, iC2, iC3, iC4, i100);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void V(final p69.j jVar, final i9.d dVar, final p69.j jVar2, final p69.j jVar3, final j6.w wVar, final o6.h hVar, final float f, final boolean z, final boolean z8, h9.m mVar, final int i, final int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-974797435);
        int iFN = g51.d.FN(bfVar, z8, i, i24, g51.d.F5(bfVar, z, i, i24, g51.d.DK(bfVar, f, i, i24, g51.d.D5(bfVar, hVar, i, i24, g51.d.CN(bfVar, wVar, i, i24, g51.d.GF(bfVar, jVar3, i, g51.d.GB(bfVar, jVar2, i, g51.d.G7(bfVar, dVar, i, g51.d.G5(bfVar, jVar, i, i)))))))));
        if (g51.d.J7(bfVar, iFN)) {
            if ((i24 & 16) != 0) {
                wVar = j6.s.CF;
            }
            if ((i24 & 32) != 0) {
                hVar = null;
            }
            if ((i24 & 64) != 0) {
                f = 0.0f;
            }
            if ((i24 & 128) != 0) {
                z = false;
            }
            if ((i24 & 256) != 0) {
                z8 = false;
            }
            List listT = p52.v.T(i9.k.G(1451259845, new g94.n(jVar, (byte) 23), bfVar), i9.k.G(71474532, new hn(dVar, (byte) 5), bfVar), i9.k.G(-1308310781, new g94.n(jVar2, (byte) 21), bfVar), i9.k.G(1606871202, new g94.n(jVar3, (byte) 22), bfVar));
            boolean zD = g51.r.D(iFN, 1179648) | g51.r.D(iFN, 75497472);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = new t8(hVar, f, z, z8);
                bfVar.CQ(objBV);
            }
            t8 t8Var = (t8) objBV;
            i9.d dVarK = m1.x.K(listT);
            boolean zL = bfVar.L(t8Var);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new m1.cj(t8Var);
                bfVar.CQ(objBV2);
            }
            g51.h.B(bfVar, wVar, (m1.c7) objBV2);
            d98.fq.W(0, dVarK, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: j84.t5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    h9.V(jVar, dVar, jVar2, jVar3, wVar, hVar, f, z, z8, (h9.m) obj, iC2, i24);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void W(n4.l lVar, h0 h0Var, j6.w wVar, h9.m mVar, int i) {
        Object objK;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-876328747);
        int iBB = g51.d.BB(bfVar, wVar, i, g51.d.V(bfVar, h0Var, i, g51.d.F(bfVar, lVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            Object objBV2 = bfVar.BV();
            Object obj = objBV2;
            if (objBV2 == bsVar) {
                boolean[] zArr = {false};
                bfVar.CQ(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            cm3 cm3VarBS = br4.BS(lVar.CG, bfVar, 0);
            j93.b4.B.getClass();
            k51.ct ctVarH = k51.cx.H(j93.b3.F, sVar, false, null, false, bfVar, 48, 28);
            if (h0Var == null) {
                bfVar.CD(-1898106027);
                bfVar.Z(false);
                objK = j6.s.CF;
            } else {
                bfVar.CD(-1897889957);
                objK = k56.cr.K(k1.d.N(k1.d.H(ctVarH.C, h0Var.R), (p69.g) g51.r.C(bfVar, bfVar.N(zArr2), new f15.bm(zArr2, (byte) 8))), sVar, null, h0Var.Q, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14249e, bfVar), new n1.r(0), (p69.b) g51.r.C(bfVar, g51.r.D(iBB, 32) | bfVar.N(zArr2), new j83.tb(h0Var, zArr2, (byte) 24)));
                bfVar.Z(false);
            }
            b74.B(h0Var != null ? h0Var.R : null, i9.k.G(100734822, new d55.gn((Object) wVar, objK, (Object) cm3VarBS, (Object) lVar, (Object) ctVarH, (Object) sVar, (Object) h0Var, (byte) 29), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j49.gm(lVar, h0Var, i, false, wVar, (byte) 19);
        }
    }

    public static final void X(j6.w wVar, String str, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-49944666);
        byte b = 0;
        int iB5 = g51.d.B5(bfVar, wVar, i, 0, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iB5)) {
            e4.z.B(n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, g51.r.D(iB5, 4), new g1(str, b))), bfVar, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f36.bh9(str, wVar, i, (byte) 25);
        }
    }

    public static final void Z(String str, String str2, n4.bs bsVar, long j, j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1369276539);
        int iCN = g51.d.CN(bfVar, wVar, i, 16, g51.d.BS(bfVar, j, i, g51.d.BB(bfVar, bsVar, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = new k56.hb();
                bfVar.CQ(objBV);
            }
            k56.hb hbVar = (k56.hb) objBV;
            j6.l lVar = j6.c.JZ;
            int i24 = iCN >> 3;
            wVar = j6.s.CF;
            g51.h.B(bfVar, jh.DD(wVar, bsVar, 0, bfVar, ((iCN >> 12) & 14) | (i24 & 112), 2), e4.dc.B(e4.q.B, lVar, bfVar, 48));
            h0.kt.C(k67.bc_.BK(str, 1), m1.x.P(new e4.cj(1.0f, false), new j80.d2((Object) hbVar, (byte) 29)), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, hbVar, bsVar, bfVar, i24 & 896, 2122112 | ((iCN << 15) & 29360128), 45048);
            if (str2 != null) {
                bfVar.CD(-310227473);
                jh.CS(str2, bsVar, j, null, null, bfVar, i24 & 1022, 24);
            } else {
                bfVar.CD(-1027070941);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.f1(str, (Object) str2, (Object) bsVar, j, (Object) wVar, i, (byte) 9);
        }
    }

    public String BV() {
        return null;
    }
}
