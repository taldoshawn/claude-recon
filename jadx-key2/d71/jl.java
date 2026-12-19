package d71;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import f16.cf7;
import f16.xl;
import f33.cd3;
import f33.cd6;
import f33.cm9;
import f33.cn8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jl implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    public /* synthetic */ jl(jj jjVar, d68.fc fcVar, k84.dk dkVar, jd jdVar, boolean z, g56.k kVar, Configuration configuration, Resources resources, Activity activity) {
        this.CF = (byte) 0;
        this.CH = jjVar;
        this.CJ = fcVar;
        this.CK = dkVar;
        this.CL = jdVar;
        this.CG = z;
        this.CM = kVar;
        this.CN = configuration;
        this.CP = resources;
        this.JX = activity;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x020a  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        f4.d6 d6VarG;
        switch (this.CF) {
            case 0:
                jj jjVar = (jj) this.CH;
                d68.fc fcVar = (d68.fc) this.CJ;
                k84.dk dkVar = (k84.dk) this.CK;
                jd jdVar = (jd) this.CL;
                boolean z = this.CG;
                g56.k kVar = (g56.k) this.CM;
                Configuration configuration = (Configuration) this.CN;
                Resources resources = (Resources) this.CP;
                Activity activity = (Activity) this.JX;
                mg mgVarC = kh.C(jjVar.H, fcVar.C, dkVar, jdVar.H, new jc(jdVar, (byte) 1), new jf(jjVar, (byte) 1));
                q qVar = jjVar.H;
                n7 n7VarB5 = g1.B5((k84.c4) obj, fcVar, qVar, mgVarC, z, kVar, new d64.dx(jdVar, (byte) 13), new d68.fx(qVar, (byte) 14));
                d69.g1 g1Var = qVar.B;
                if (n7VarB5 == null) {
                    g1Var.BG();
                    n7VarB5 = null;
                } else {
                    g1Var.BF(n7VarB5.B, n7VarB5.C, n7VarB5.D);
                }
                k84.b9 b9Var = null;
                if (n7VarB5 != null) {
                    b9Var = n7VarB5.B;
                    j82.fw fwVar = jdVar.F;
                    fn fnVar = n7VarB5.F;
                    fwVar.B4(configuration, resources, activity, fnVar instanceof fm ? ((fm) fnVar).CF : null);
                    b9Var.setVerticalScrollBarEnabled(false);
                }
                return b9Var;
            case 1:
                cf7 cf7Var = (cf7) this.CH;
                boolean z8 = this.CG;
                f29.bc_ bc_Var = (f29.bc_) this.CJ;
                p69.g gVar = (p69.g) this.CK;
                j6.w wVar = (j6.w) this.CL;
                e4.cz czVar = (e4.cz) this.CM;
                String str = (String) this.CN;
                p69.g gVar2 = (p69.g) this.CP;
                p69.g gVar3 = (p69.g) this.JX;
                e7.n nVar = (e7.n) obj;
                List list = cf7Var.B;
                nVar.B9(list.size(), new d64.bz(new f15.mn((byte) 15), list, (byte) 21), null, new f16.fk(new f15.mn((byte) 16), list, (byte) 0), new i9.d(-1117249557, new f16.fl(list, bc_Var, gVar, cf7Var, wVar, czVar, str, gVar2, gVar3), true));
                if (!cf7Var.C.isEmpty()) {
                    f15.mn mnVar = new f15.mn((byte) 17);
                    i9.d dVar = xl.B;
                    if (dVar == null) {
                        dVar = new i9.d(-1422836492, new f09.cm((byte) 14), false);
                        xl.B = dVar;
                    }
                    e7.n.B8(nVar, "section-unavailable", mnVar, null, dVar, 4);
                    List list2 = cf7Var.C;
                    nVar.B9(list2.size(), new d64.bz(new f15.mn((byte) 18), list2, (byte) 22), null, new f16.fk(new f15.mn((byte) 16), list2, (byte) 1), new i9.d(-1117249557, new e00.k2(list2, bc_Var, czVar, str, gVar2, gVar3), true));
                }
                if (z8) {
                    f15.mn mnVar2 = new f15.mn((byte) 19);
                    i9.d dVar2 = xl.C;
                    if (dVar2 == null) {
                        dVar2 = new i9.d(1162987485, new f09.cm((byte) 15), false);
                        xl.C = dVar2;
                    }
                    e7.n.B8(nVar, "page-loading", mnVar2, null, dVar2, 4);
                }
                return p51.b2.B;
            case 2:
                cd6 cd6Var = (cd6) this.CH;
                c70.lt ltVar = (c70.lt) this.CJ;
                c70.lk lkVar = (c70.lk) this.CK;
                Integer num = (Integer) this.CL;
                c70.gn gnVar = (c70.gn) this.CM;
                cd3 cd3Var = (cd3) this.CN;
                cn8 cn8Var = (cn8) this.CP;
                String str2 = (String) this.JX;
                boolean z10 = this.CG;
                cm9 cm9Var = (cm9) obj;
                Boolean bool = Boolean.TRUE;
                if (!z10) {
                    bool = null;
                }
                c68.b1 b1Var = cd6Var.D;
                LinkedHashMap linkedHashMap = cd6Var.X;
                int iOrdinal = cm9Var.ordinal();
                int i = 2;
                if (iOrdinal != 0) {
                    i = 3;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            i = 5;
                        } else if (iOrdinal != 3) {
                            i = (iOrdinal == 4 || iOrdinal == 5) ? 7 : 8;
                        } else {
                            i = 6;
                        }
                    }
                }
                c68.m.H(b1Var, new c70.kw(ltVar, i, lkVar, num, gnVar, bool));
                int iOrdinal2 = cm9Var.ordinal();
                if (iOrdinal2 == 0) {
                    cd6Var.S(cd3Var);
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 4) {
                        if (iOrdinal2 == 5) {
                            cd6Var.S(cd3Var);
                        } else if (cd6Var.G(cd3Var, p79.x.D1(cn8Var.F()))) {
                            cd6Var.B0 = new p51.k(cn8Var, str2);
                        } else if (p79.x.D1(cn8Var.F())) {
                            cn8Var.N(str2);
                            cn8Var.JZ = str2;
                        }
                    } else if (cd3Var != null && linkedHashMap.get(cn8Var) == cd3Var) {
                        cd6Var.Q(cn8Var, str2, cd3Var);
                    }
                } else if (p79.x.D1(cn8Var.F())) {
                    cd6Var.S(cd3Var);
                    if (p79.x.D1(cn8Var.F())) {
                        cn8Var.N(str2);
                        cn8Var.JZ = str2;
                    }
                } else if (cd6Var.G(cd3Var, p79.x.D1(cn8Var.F()))) {
                    cd6Var.B0 = new p51.k(cn8Var, str2);
                } else if (p79.x.D1(cn8Var.F())) {
                    cn8Var.N(str2);
                    cn8Var.JZ = str2;
                }
                if (cd3Var != null && linkedHashMap.get(cn8Var) == cd3Var) {
                    linkedHashMap.remove(cn8Var);
                }
                return p51.b2.B;
            case 3:
                f4.cf cfVar = (f4.cf) this.CH;
                boolean z11 = this.CG;
                n9.b5 b5Var = (n9.b5) this.CJ;
                n9.b4 b4Var = (n9.b4) this.CK;
                n9.n nVar2 = (n9.n) this.CL;
                n9.w wVar2 = (n9.w) this.CM;
                g8.cq cqVar = (g8.cq) this.CN;
                p90.b8 b8Var = (p90.b8) this.CP;
                f1.d dVar3 = (f1.d) this.JX;
                k1.b6 b6Var = (k1.b6) obj;
                p51.b2 b2Var = p51.b2.B;
                if (cfVar.D() != b6Var.D()) {
                    cfVar.H.setValue(Boolean.valueOf(b6Var.D()));
                    if (cfVar.D() && z11) {
                        f4.c6.B4(b5Var, cfVar, b4Var, nVar2, wVar2);
                    } else {
                        f4.c6.N(cfVar);
                    }
                    if (b6Var.D() && (d6VarG = cfVar.G()) != null) {
                        p90.b9.BF(b8Var, null, 0, new c26.b3(dVar3, b4Var, cfVar, d6VarG, wVar2, null, (byte) 3), 3);
                    }
                    if (!b6Var.D()) {
                        cqVar.L(null);
                    }
                }
                return b2Var;
            case 4:
                String str3 = (String) this.CH;
                j01.cc ccVar = (j01.cc) this.CJ;
                j01.d dVar4 = (j01.d) this.CK;
                i99.gp gpVar = (i99.gp) this.CL;
                p69.j jVar = (p69.j) this.CM;
                i99.bt btVar = (i99.bt) this.CN;
                p69.g gVar4 = (p69.g) this.CP;
                boolean z12 = this.CG;
                j02.v vVar = (j02.v) this.JX;
                n1.b9 b9Var2 = (n1.b9) obj;
                n1.b6.B4(str3, b9Var2);
                n1.b6.BK(b9Var2, 0);
                n1.b6.N(b9Var2, null, new j01.bx(ccVar, dVar4, gpVar, jVar, btVar, gVar4, z12, vVar, (byte) 1));
                return p51.b2.B;
            case 5:
                ArrayList arrayList = (ArrayList) this.CH;
                ((e6.b1) obj).F(arrayList.size(), null, new e08.t(arrayList, (byte) 12), new i9.d(2039820996, new f20.db(arrayList, (n4.l[]) this.CJ, (o6.r) this.CK, (String) this.CL, (j6.w) this.CM, (k39.w) this.CN, (k39.b1) this.CP, (n4.bs) this.JX, this.CG, arrayList), true));
                return p51.b2.B;
            default:
                String str4 = (String) this.CH;
                String str5 = (String) this.CJ;
                boolean z13 = this.CG;
                String str6 = (String) this.CK;
                ArrayList arrayList2 = (ArrayList) this.CL;
                m4.dj djVar = (m4.dj) this.CM;
                h9.c6 c6Var = (h9.c6) this.CN;
                h9.dq dqVar = (h9.dq) this.CP;
                h9.c6 c6Var2 = (h9.c6) this.JX;
                n1.b9 b9Var3 = (n1.b9) obj;
                n1.b6.B4(str4, b9Var3);
                if (str5 != null) {
                    n1.b6.BQ(str5, b9Var3);
                }
                if (z13) {
                    n1.b6.BK(b9Var3, 0);
                    n1.b6.N(b9Var3, str6, new l02.fl(djVar, c6Var, dqVar, c6Var2, (byte) 1));
                    n1.b6.B6(b9Var3, arrayList2);
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ jl(String str, j01.cc ccVar, j01.d dVar, i99.gp gpVar, p69.j jVar, i99.bt btVar, p69.g gVar, boolean z, j02.v vVar) {
        this.CF = (byte) 4;
        this.CH = str;
        this.CJ = ccVar;
        this.CK = dVar;
        this.CL = gpVar;
        this.CM = jVar;
        this.CN = btVar;
        this.CP = gVar;
        this.CG = z;
        this.JX = vVar;
    }

    public /* synthetic */ jl(String str, String str2, boolean z, String str3, ArrayList arrayList, m4.dj djVar, h9.c6 c6Var, h9.dq dqVar, h9.c6 c6Var2) {
        this.CF = (byte) 6;
        this.CH = str;
        this.CJ = str2;
        this.CG = z;
        this.CK = str3;
        this.CL = arrayList;
        this.CM = djVar;
        this.CN = c6Var;
        this.CP = dqVar;
        this.JX = c6Var2;
    }

    public /* synthetic */ jl(Object obj, Serializable serializable, Enum r6, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CJ = serializable;
        this.CK = r6;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
        this.CP = obj5;
        this.JX = obj6;
        this.CG = z;
    }

    public /* synthetic */ jl(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.CF = b;
        this.CH = obj;
        this.CG = z;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CP = obj7;
        this.JX = obj8;
    }
}
