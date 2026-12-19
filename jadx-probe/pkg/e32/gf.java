package e32;

import d98.cf7;
import d98.cg8;
import j18.dq5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gf implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ gf(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0369  */
    /* JADX WARN: Code duplicated, block: B:138:0x038c  */
    /* JADX WARN: Code duplicated, block: B:167:0x0450  */
    /* JADX WARN: Code duplicated, block: B:194:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:199:0x0514  */
    /* JADX WARN: Code duplicated, block: B:238:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:241:0x05a8 A[PHI: r9
      0x05a8: PHI (r9v3 e32.p6) = (r9v2 e32.p6), (r9v6 e32.p6) binds: [B:207:0x052b, B:240:0x05a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:243:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0276  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        e37.d1 d1VarBX;
        e37.d1 d1Var;
        e37.j jVar;
        String strSF;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Long l;
        switch (this.CF) {
            case 0:
                k0 k0Var = (k0) this.CG;
                ks ksVar = (ks) this.CH;
                e37.j jVarPN = k0.PN(k0Var, null, 3);
                boolean zXS = k0Var.XS();
                hm hmVarVV = k0Var.VV();
                boolean zH = p70.q.H(hmVarVV != null ? hmVarVV.C : null, hj.CH);
                String str = k0Var.LT;
                pp ppVarVB = k0Var.VB();
                if (ppVarVB != null) {
                    z = ppVarVB.H();
                }
                boolean zH2 = k0Var.RX.H();
                if (k0Var.S5().B0() != null) {
                    z8 = k0Var.TT() ? false : true;
                }
                e37.d1 d1VarBX2 = d73.l.BX(jVarPN, zXS, zH, str, z, zH2, z8, k0Var.WM());
                if (d1VarBX2 != null) {
                    e37.d1 d1Var2 = d1VarBX2.F == 3 ? d1VarBX2 : null;
                    if (d1Var2 != null) {
                        return d1Var2;
                    }
                }
                p6 p6VarC8 = ksVar.C8();
                if (p6VarC8 != null) {
                    d1VarBX = d73.l.BX(k0Var.BC4(p6VarC8.C, p6VarC8.B, false, p6VarC8.F, p6VarC8.D, k0Var.S5().D6()), k0Var.XS(), true, null, false, false, (192 & 64) == 0, false);
                    d1Var = null;
                    if (d1VarBX != null) {
                        d1Var = new e37.d1(d1VarBX.B, d1VarBX.C, false, 2, d1VarBX.G, d1VarBX.H, d1VarBX.J, k0Var.S5().DB(), p6VarC8.G);
                    }
                } else {
                    if (!k0Var.Z5() || k0Var.TT() || k0Var.S5().B6()) {
                        p6VarC8 = null;
                    } else {
                        g21.k kVar = k0Var.JZ.B;
                        k2.C.getClass();
                        if (!g21.p.N(kVar, k2.B8()) || (jVar = k0Var.LZ) == null) {
                            p6VarC8 = null;
                        } else {
                            if (!p70.q.H(jVar.W, Boolean.TRUE) || jVar.D() != null || jVar.J != null) {
                                jVar = null;
                            }
                            if (jVar == null || (strSF = k0Var.SF()) == null) {
                                p6VarC8 = null;
                            } else {
                                k32.d5 d5Var = new k32.d5(strSF);
                                String str2 = d5Var.B;
                                String str3 = jVar.N;
                                if (!(str3 != null ? p70.q.H(str2, str3) : false)) {
                                    d5Var = null;
                                }
                                String str4 = d5Var != null ? d5Var.B : null;
                                if (str4 != null) {
                                    p6VarC8 = new p6(new k32.d5(str4).B, jVar.D, jVar.W, jVar.S, false);
                                } else {
                                    p6VarC8 = null;
                                }
                            }
                        }
                    }
                    d1Var = null;
                    if (p6VarC8 != null) {
                        d1VarBX = d73.l.BX(k0Var.BC4(p6VarC8.C, p6VarC8.B, false, p6VarC8.F, p6VarC8.D, k0Var.S5().D6()), k0Var.XS(), true, null, false, false, (192 & 64) == 0, false);
                        d1Var = null;
                        if (d1VarBX != null) {
                            d1Var = new e37.d1(d1VarBX.B, d1VarBX.C, false, 2, d1VarBX.G, d1VarBX.H, d1VarBX.J, k0Var.S5().DB(), p6VarC8.G);
                        }
                    }
                }
                return d1Var == null ? d1VarBX2 : d1Var;
            case 1:
                k0 k0Var2 = (k0) this.CG;
                h6 h6Var = (h6) this.CH;
                g3.w wVar = k0Var2.N3;
                g3.k kVarL = wVar.L();
                try {
                    d73.p.C5(kVarL, h6Var.B);
                    kVarL.P(h6Var.D);
                    wVar.B(kVarL);
                    return p51.b2.B;
                } finally {
                    wVar.D();
                }
            case 2:
                k0 k0Var3 = (k0) this.CG;
                hq hqVar = (hq) this.CH;
                c84.cd cdVar = hqVar.C;
                String str5 = hqVar.B;
                g3.w wVar2 = k0Var3.N3;
                String string = wVar2.G().CH.toString();
                k0Var3.PM(3);
                g3.k kVarL2 = wVar2.L();
                try {
                    d73.l.C3(kVarL2, str5);
                    wVar2.B(kVarL2);
                    wVar2.D();
                    k0Var3.PC.B(3);
                    k0Var3.RC(str5, string);
                    k0Var3.NK.D(str5, c00.h.R(cdVar));
                    if (cdVar == c84.cd.K0) {
                        k0Var3.BD2(true);
                    }
                    k0Var3.BD3(str5, cdVar);
                    k0Var3.NL.G(str5, hqVar.F, true);
                    return p51.b2.B;
                } catch (Throwable th) {
                    wVar2.D();
                    throw th;
                }
            case 3:
                k0 k0Var4 = (k0) this.CG;
                p69.b bVar = (p69.b) this.CH;
                if (!k0Var4.S2() && !k0Var4.XQ() && !((Boolean) bVar.invoke()).booleanValue()) {
                    z10 = k0Var4.Z8();
                }
                return Boolean.valueOf(z10);
            case 4:
                b01.c cVar = (b01.c) this.CG;
                q41.bf bfVar = (q41.bf) this.CH;
                k0 k0Var5 = (k0) cVar.CK;
                h9 h9VarV8 = k0Var5.V8();
                h9 h9Var = (h9) cVar.CJ;
                if (k0Var5.XQ()) {
                    k0Var5.QF(p52.v.S(bfVar));
                } else if (h9Var != null && h9VarV8 == h9Var) {
                    h9 h9Var2 = new h9(h9Var.B, h9Var.C, p52.b2.D0(h9Var.D, bfVar), h9Var.F, h9Var.G);
                    k0Var5.B81(h9Var2);
                    cVar.CJ = h9Var2;
                } else if (h9VarV8 == null) {
                    h9 h9Var3 = new h9("", (String) cVar.CF, p52.v.S(bfVar), (String) cVar.CG, (d08.bf) cVar.CH);
                    k0Var5.B81(h9Var3);
                    cVar.CJ = h9Var3;
                } else {
                    k0Var5.QF(p52.v.S(bfVar));
                }
                return p51.b2.B;
            case 5:
                p52.b7.BG(((rb) this.CG).C, new e31.n((kc) this.CH, (byte) 6), true);
                return p51.b2.B;
            case 6:
                e33.bj bjVar = (e33.bj) this.CG;
                e33.bh bhVar = (e33.bh) this.CH;
                if (bjVar.M()) {
                    bjVar.P(false);
                    bhVar.C.invoke();
                }
                return p51.b2.B;
            case 7:
                e33.bj bjVar2 = (e33.bj) this.CG;
                e33.j jVar2 = (e33.j) this.CH;
                if (!((Boolean) bjVar2.J.getValue()).booleanValue()) {
                    z11 = jVar2.G();
                }
                return Boolean.valueOf(z11);
            case 8:
                e33.bj bjVar3 = (e33.bj) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                d3.ck ckVar = e33.bg.B;
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    z12 = ((Boolean) bjVar3.K.getValue()).booleanValue() ? false : true;
                }
                return Boolean.valueOf(z12);
            case 9:
                e04.q qVar = (e04.q) this.CG;
                ((p69.b) ((h9.c6) this.CH).getValue()).invoke();
                qVar.invoke();
                return p51.b2.B;
            case 10:
                ((p69.g) this.CG).invoke((d14.j) this.CH);
                return p51.b2.B;
            case 11:
                p69.g gVar = (p69.g) this.CG;
                nl nlVar = (nl) this.CH;
                gVar.invoke(new m6(nlVar.B, nlVar.C));
                return p51.b2.B;
            case 12:
                j3.d dVar = (j3.d) this.CG;
                h9.c6 c6Var2 = (h9.c6) this.CH;
                dVar.C("notice");
                c6Var2.setValue(null);
                return p51.b2.B;
            case 13:
                ((h9.c6) this.CG).setValue(((e36.bq) this.CH).H);
                return p51.b2.B;
            case 14:
                p80.n nVar = (p80.n) this.CG;
                e36.c7 c7Var = (e36.c7) this.CH;
                Long lValueOf = null;
                if (nVar != null) {
                    if (!(c7Var instanceof e36.bq)) {
                        nVar = null;
                    }
                    if (nVar != null) {
                        lValueOf = Long.valueOf(nVar.K());
                    }
                }
                return h9.j.BH(lValueOf);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((h9.c6) this.CG).setValue(Long.valueOf(((p80.n) this.CH).K()));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                e36.d4 d4Var = (e36.d4) this.CG;
                n4.v vVar = (n4.v) this.CH;
                if (d4Var instanceof e36.d2) {
                    ((e36.d2) d4Var).C.invoke();
                } else {
                    vVar.B(new n4.s(((e36.d3) d4Var).C, null, vVar, 2));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((e36.dt) this.CG).K5.invoke((k26.b6) this.CH);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                e37.c6 c6Var3 = (e37.c6) this.CG;
                String str6 = (String) this.CH;
                e37.cc ccVar = (e37.cc) c6Var3.F;
                if (!ccVar.L(str6, c6Var3)) {
                    z13 = ccVar.M(str6);
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                e38.cm cmVar = (e38.cm) this.CG;
                p51.q qVar2 = (p51.q) this.CH;
                k42.g gVar2 = e38.cm.C2;
                return Boolean.valueOf(cmVar.BH().equals(qVar2));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e38.f2 f2Var = (e38.f2) this.CG;
                p69.g gVar3 = (p69.g) this.CH;
                q41.bf bfVarC = f2Var.B.C("upload-staging");
                f2Var.F(bfVarC, bfVarC.L(f2Var.H));
                ArrayList arrayListN = e38.f2.N(bfVarC);
                ArrayList arrayList = new ArrayList();
                int size = arrayListN.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListN.get(i);
                    i++;
                    q41.bf bfVar2 = (q41.bf) obj;
                    e38.fr frVarW = f2Var.W(bfVar2);
                    e38.fn fnVar = null;
                    if (frVarW != null) {
                        if (!((Boolean) gVar3.invoke(frVarW)).booleanValue()) {
                            frVarW = null;
                        }
                        if (frVarW != null) {
                            q41.bf bfVarBF = d72.nw.BF(bfVar2);
                            if (!g25.bl.D(bfVarBF)) {
                                bfVarBF = null;
                            }
                            if (bfVarBF != null) {
                                e38.dx dxVar = (e38.dx) frVarW.C;
                                String str7 = dxVar.B;
                                String strCL = f04.dp.CL(bfVarBF);
                                q41.v vVarV = g25.b2.V(bfVarBF.CF.B3());
                                long jLongValue = 0;
                                if (vVarV != null && (l = vVarV.F) != null) {
                                    jLongValue = l.longValue();
                                }
                                String str8 = dxVar.C;
                                String str9 = dxVar.D;
                                Boolean bool = dxVar.J;
                                boolean zBooleanValue = bool != null ? bool.booleanValue() : e38.z.C(str9);
                                Boolean bool2 = dxVar.K;
                                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : e38.z.C(dxVar.D);
                                e38.h2 h2Var = dxVar.H;
                                fnVar = new e38.fn(str7, bfVarBF, strCL, jLongValue, str8, str9, zBooleanValue, zBooleanValue2, h2Var != null ? p70.q.H(h2Var.Z, Boolean.TRUE) : false, dxVar.G, dxVar.L, false, false, null);
                            }
                        }
                    }
                    if (fnVar != null) {
                        arrayList.add(fnVar);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj2 = arrayList.get(i24);
                    i24++;
                    o88.f fVar = e38.fp.B;
                    if (!e38.fp.B(((e38.fn) obj2).B)) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            case 21:
                e38.f2 f2Var2 = (e38.f2) this.CG;
                Collection collection = (Collection) this.CH;
                q41.bf bfVarL = f2Var2.B.C("upload-staging").L(f2Var2.H);
                synchronized (e38.fp.B) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        g25.b2.H(d72.nv.BL(bfVarL.L("kept-" + ((String) it.next()))));
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return ((e38.fk) this.CG).F.BX((q41.bf) this.CH);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((p69.g) this.CG).invoke(new k32.d7(((d12.x) this.CH).B));
                return p51.b2.B;
            case 24:
                p69.j jVar3 = (p69.j) this.CG;
                qn qnVar = (qn) this.CH;
                jVar3.invoke(qnVar.C, Integer.valueOf(qnVar.D));
                return p51.b2.B;
            case 25:
                ((Boolean) ((p69.g) this.CG).invoke(((f88.r3.b) this.CH).B)).getClass();
                return p51.b2.B;
            case 26:
                g89.c cVar2 = (g89.c) this.CG;
                k12.f fVar2 = (k12.f) this.CH;
                cVar2.B(true);
                ((p69.b) fVar2.CG).invoke();
                return Boolean.TRUE;
            case 27:
                p69.b bVar2 = (p69.b) this.CG;
                k12.f fVar3 = (k12.f) this.CH;
                bVar2.invoke();
                ((p69.b) fVar3.CG).invoke();
                return p51.b2.B;
            case 28:
                e48.c1 c1Var = (e48.c1) this.CG;
                String str10 = (String) this.CH;
                boolean z14 = false;
                if (c1Var != null) {
                    j4.b1 b1Var = c1Var.W;
                    if (!b1Var.isEmpty()) {
                        Object it2 = b1Var.CG.iterator();
                        while (((j4.bb) it2).hasNext()) {
                            Map.Entry entry = (Map.Entry) ((j4.b9) it2).next();
                            String str11 = ((k32.fm) entry.getKey()).B;
                            cg8 cg8Var = (cg8) entry.getValue();
                            if (c1Var.Z.containsKey(new k32.fm(str11))) {
                                String str12 = cg8Var.K4;
                                if ((str12 != null ? str12.equals(str10) : false) && cg8Var.K0 != null && p70.q.H(cg8Var.K1, cf7.CH)) {
                                    z14 = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z14);
            default:
                i85.bg bgVar = (i85.bg) this.CG;
                c84.m mVar = (c84.m) this.CH;
                String str13 = mVar.B;
                bgVar.NZ(new i85.bd(new dq5(str13, 0), mVar.F, mVar.J, bgVar.JX.contains(new k32.bp(str13))));
                return p51.b2.B;
        }
    }
}
