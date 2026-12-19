package e32;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dt implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ dt(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:134:0x0313  */
    /* JADX WARN: Code duplicated, block: B:185:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0222  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01c0, please report this as an issue */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        d08.d dVarBJ;
        String str;
        boolean z8;
        boolean z10;
        e73.w sVar;
        boolean z11;
        j4.l lVarB;
        p69.g gVarG;
        j4.l lVarC;
        i93.b9 b9VarB40;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(((kp) obj).C());
            case 1:
                return Boolean.valueOf(((p69.k) obj) != null);
            case 2:
                return (Boolean) ((k67.q) obj).getValue();
            case 3:
                return Boolean.valueOf(((k51.bz) obj).J());
            case 4:
                p5 p5Var = (p5) obj;
                ml mlVarG = p5Var.G(p5Var.B());
                p3 p3Var = p5Var.B;
                if (mlVarG != null && p3Var.M() != null) {
                    z = p3Var.B2() ? false : true;
                }
                return Boolean.valueOf(z);
            case 5:
                return ((e36.g) obj).D.B("account_composer_notices");
            case 6:
                e38.f2 f2Var = (e38.f2) obj;
                q41.bf bfVarC = f2Var.B.C("upload-staging");
                f2Var.F(bfVarC, bfVarC.L(f2Var.H));
                return b2Var;
            case 7:
                return ((e38.fk) obj).D.B("uploads");
            case 8:
                int iIntValue = ((Number) ((d47.dj) obj).invoke()).intValue();
                if (iIntValue < 1) {
                    iIntValue = 1;
                }
                return Integer.valueOf(iIntValue);
            case 9:
                int iIntValue2 = ((Number) ((e39.t) obj).B.getValue()).intValue();
                int i = q00.l.B;
                return new q00.k(iIntValue2);
            case 10:
                e47.f fVar = (e47.f) obj;
                e47.d dVar = (e47.d) fVar.F.getValue();
                k08.bk bkVar = fVar.B;
                if (dVar == null) {
                    return null;
                }
                d08.c6 c6VarJ = dVar.ZP().H == null ? bkVar.J(dVar.ZP().C) : null;
                d08.c6 c6VarJ2 = bkVar.J(dVar.ZP().C);
                if (c6VarJ2 == null || (!c6VarJ2.B3 && ((str = c6VarJ2.B2) == null || p79.x.D1(str)))) {
                    c6VarJ2 = null;
                }
                f88.dh dhVarZP = dVar.ZP();
                String str2 = dVar.ZP().G;
                if (str2 != null) {
                    dVarBJ = c6VarJ2 != null ? d08.bx.BJ(c6VarJ2) : new d08.b(str2);
                } else {
                    dVarBJ = null;
                    if (c6VarJ != null) {
                        dVarBJ = d08.bx.BJ(c6VarJ);
                    }
                }
                String str3 = dVar.ZP().H;
                if (str3 == null) {
                    str3 = null;
                    if (c6VarJ != null) {
                        str3 = c6VarJ.K;
                    }
                }
                return new e71.d7(dhVarZP, dVarBJ, str3, dVar instanceof e47.c);
            case 11:
                e48.s sVar2 = (e48.s) obj;
                if (((Boolean) sVar2.D.getValue()).booleanValue()) {
                    z8 = ((Boolean) sVar2.B.invoke()).booleanValue();
                }
                return Boolean.valueOf(z8);
            case 12:
                return p52.b2.DZ(((j4.b1) ((c63.d) obj).CG).CJ);
            case 13:
                e48.bg bgVar = (e48.bg) obj;
                return Long.valueOf(bgVar.D.C().C(bgVar.C.B()));
            case 14:
                f04.b0 b0Var = (f04.b0) obj;
                if (b0Var != null) {
                    z10 = b0Var.B();
                }
                return Boolean.valueOf(!z10);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((p93.cb) obj).C(b2Var);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d89.lg lgVar = (d89.lg) obj;
                if (lgVar != null) {
                    ((d92.br) lgVar).DQ();
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return k51.ft.B(l6.j.F(n1.x.B(j6.s.CF, new e29.v((byte) 15)), k56.b1.CK), (k51.fx) obj, new b7.m((byte) 27));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return Boolean.valueOf(!((Boolean) ((d54.m) obj).invoke()).booleanValue());
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(((i88.h) obj).F());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g21.k kVar = ((e65.c) obj).B;
                e65.b.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, e65.b.M()));
            case 21:
                return Boolean.valueOf(((i02.bh) obj).B() != null);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                e73.r rVar = (e73.r) obj;
                h9.cj cjVar = (h9.cj) rVar.H;
                f88.gl glVar = (f88.gl) ((d98.ct) rVar.B).invoke();
                if (glVar == null) {
                    return null;
                }
                if (!glVar.B39()) {
                    if (p70.q.H((e73.q) ((h9.cj) rVar.G).getValue(), new e73.q(glVar.B, glVar.C))) {
                        return null;
                    }
                    return new e73.b0(glVar);
                }
                f88.jf jfVar = glVar.L;
                if (jfVar == null || p70.q.H((e73.q) ((h9.cj) rVar.K).getValue(), new e73.q(glVar.B, glVar.C))) {
                    jfVar = null;
                }
                f88.gl glVar2 = (f88.gl) ((h9.cj) rVar.F).getValue();
                if (glVar2 == null || !glVar.TG(glVar2)) {
                    sVar = jfVar != null ? new e73.s(jfVar) : e73.t.CH;
                } else {
                    sVar = e73.v.CH;
                }
                if (glVar.J && !glVar.B40()) {
                    e73.q qVar = new e73.q(glVar.B, glVar.C);
                    p51.k kVar2 = (p51.k) rVar.L;
                    if (kVar2 == null) {
                        lVarB = j4.k.B();
                        gVarG = lVarB != null ? lVarB.G() : null;
                        lVarC = j4.k.C(lVarB);
                        try {
                            Boolean bool = (Boolean) ((d98.ct) rVar.D).invoke();
                            j4.k.F(lVarB, lVarC, gVarG);
                            kVar2 = new p51.k(qVar, bool);
                            rVar.L = kVar2;
                        } catch (Throwable th) {
                            j4.k.F(lVarB, lVarC, gVarG);
                            throw th;
                        }
                    } else {
                        if (!p70.q.H(kVar2.CF, qVar)) {
                            kVar2 = null;
                        }
                        if (kVar2 == null) {
                            lVarB = j4.k.B();
                            if (lVarB != null) {
                            }
                            lVarC = j4.k.C(lVarB);
                            Boolean bool2 = (Boolean) ((d98.ct) rVar.D).invoke();
                            j4.k.F(lVarB, lVarC, gVarG);
                            kVar2 = new p51.k(qVar, bool2);
                            rVar.L = kVar2;
                        }
                    }
                    if (((Boolean) kVar2.CG).booleanValue() && !p70.q.H((e73.q) ((h9.cj) rVar.J).getValue(), new e73.q(glVar.B, glVar.C))) {
                        z11 = p70.q.H((e73.q) cjVar.getValue(), new e73.q(glVar.B, glVar.C)) ? false : true;
                    }
                }
                return ((z11 || p70.q.H((e73.q) cjVar.getValue(), new e73.q(glVar.B, glVar.C))) && !(sVar instanceof e73.s)) ? new e73.x(glVar, sVar, z11) : new e73.z(glVar, sVar);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                e75.g gVar = (e75.g) obj;
                return e75.w.D(gVar.C, gVar.B);
            case 24:
                g21.k kVar3 = ((e77.q) obj).B.B;
                e77.b.C.getClass();
                return Boolean.valueOf(g21.p.N(kVar3, e77.b.S()));
            case 25:
                e77.bs bsVar = (e77.bs) obj;
                i93.k kVarC = bsVar.C();
                if (bsVar.S()) {
                    kVarC = null;
                }
                if (kVarC == null || (b9VarB40 = kVarC.B40()) == null) {
                    return null;
                }
                if (kVarC.B39() != 1) {
                    b9VarB40 = null;
                }
                if (b9VarB40 != null) {
                    return new e77.p(b9VarB40.B(), b9VarB40.D(), kVarC.B41(), b9VarB40.C());
                }
                return null;
            case 26:
                return Boolean.valueOf(((e81.bq) obj).C.B(d01.c.CONVERSATION_SEARCH));
            case 27:
                return Boolean.valueOf(((e81.fq) obj).B.BP());
            case 28:
                f60.cd cdVar = (f60.cd) ((e85.b6) obj).K.invoke();
                if (cdVar != null) {
                    return cdVar.C();
                }
                return null;
            default:
                f88.dx dxVarBL = ((f60.db) ((e92.b4) obj).C.invoke()).BL();
                ArrayList arrayListCZ = p52.b2.CZ(dxVarBL.C(), dxVarBL.F);
                ArrayList arrayList = new ArrayList(p52.b3.B5(arrayListCZ, 10));
                int size = arrayListCZ.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj2 = arrayListCZ.get(i24);
                    i24++;
                    arrayList.add(d72.nh.B9((f88.k3) obj2));
                }
                Map linkedHashMap = new LinkedHashMap();
                int size2 = arrayListCZ.size();
                int i39 = 0;
                while (i39 < size2) {
                    Object obj3 = arrayListCZ.get(i39);
                    i39++;
                    f88.k3 k3Var = (f88.k3) obj3;
                    String str4 = k3Var.B4;
                    if (str4 != null) {
                    }
                }
                int size3 = arrayListCZ.size();
                int i100 = 0;
                while (i100 < size3) {
                    Object obj4 = arrayListCZ.get(i100);
                    i100++;
                    String str5 = ((f88.k3) obj4).B;
                    linkedHashMap.put(new k32.d5(str5), new k32.d5(str5));
                }
                if (linkedHashMap.isEmpty()) {
                    linkedHashMap = p52.bb.CF;
                }
                return new e92.b3(arrayList, linkedHashMap);
        }
    }
}
