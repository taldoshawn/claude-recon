package e32;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rt implements p69.j {
    public final /* synthetic */ byte CF = 2;
    public final /* synthetic */ float CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ rt(d00.dp dpVar, float f, e4.cz czVar, c26.v vVar, h30.b5 b5Var, o6.r rVar, o6.r rVar2, j6.w wVar) {
        this.CH = dpVar;
        this.CG = f;
        this.CJ = czVar;
        this.CK = vVar;
        this.CL = b5Var;
        this.CM = rVar;
        this.CN = rVar2;
        this.CP = wVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = this.CP;
        Object obj4 = this.CN;
        Object obj5 = this.CM;
        Object obj6 = this.CL;
        Object obj7 = this.CK;
        Object obj8 = this.CJ;
        Object obj9 = this.CH;
        switch (b) {
            case 0:
                String str = (String) obj9;
                d5.dl dlVar = (d5.dl) obj5;
                g89.c cVar = (g89.c) obj4;
                String str2 = (String) obj8;
                String str3 = (String) obj7;
                String str4 = (String) obj6;
                n4.bs bsVar = (n4.bs) obj3;
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    h9.bf bfVar = (h9.bf) mVar;
                    boolean zL = bfVar.L(str);
                    Object objBV = bfVar.BV();
                    if (zL || objBV == h9.l.B) {
                        objBV = k67.bc_.BR(new n4.l(str));
                        bfVar.CQ(objBV);
                    }
                    n4.l lVar = (n4.l) objBV;
                    j93.b3 b3Var = j93.b4.B;
                    h0.kt.D(lVar, n1.x.C(d5.t.B7(e4.dn.M(e4.dn.H(j6.s.CF, 1.0f), 0.0f, ((k67.bc_.P(bfVar) ? 2 : 6) * this.CG) + 0.0f, 1), dlVar, false, null, false, 14), false, (p69.g) g51.r.C(bfVar, bfVar.L(cVar) | bfVar.L(str2) | bfVar.L(str3) | bfVar.L(str4), new e00.cj((Object) cVar, (Object) str2, (Object) str3, (Object) str4, (byte) 21))), j93.b4.B(bfVar).B.DR(), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, bsVar, bfVar, 0, 0, 262136);
                }
                break;
            case 1:
                h14.c1 c1Var = (h14.c1) obj9;
                h14.h9 h9Var = (h14.h9) obj8;
                h14.gv gvVar = (h14.gv) obj7;
                o6.d dVar = (o6.d) obj6;
                p69.b bVar = (p69.b) obj5;
                h9.c6 c6Var = (h9.c6) obj4;
                h9.c6 c6Var2 = (h9.c6) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                int i = c1Var.B5;
                float f = i * (h9Var == h14.h9.CK ? 0.0f : 0.5f);
                float fJ = 0.0f;
                if (!gvVar.F && h9Var != h14.h9.CF && h9Var != h14.h9.CG) {
                    float f22 = ((int) (gvVar.C & 4294967295L)) - f;
                    float f59 = i - f;
                    if (f59 < 1.0f) {
                        f59 = 1.0f;
                    }
                    fJ = p76.v.J(f22 / f59, 0.0f, 1.0f);
                }
                float fD9 = dVar.D9(h14.g1.F) * fJ;
                if (zBooleanValue || ((Boolean) c6Var.getValue()).booleanValue() || !((Boolean) c6Var2.getValue()).booleanValue()) {
                    bVar = null;
                }
                c1Var.B2(fFloatValue, dVar, this.CG, fD9, bVar);
                break;
            default:
                d00.dp dpVar = (d00.dp) obj9;
                e4.cz czVar = (e4.cz) obj8;
                c26.v vVar = (c26.v) obj7;
                h30.b5 b5Var = (h30.b5) obj6;
                o6.r rVar = (o6.r) obj5;
                o6.r rVar2 = (o6.r) obj4;
                j6.w wVar = (j6.w) obj3;
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    h05.b.BF(dpVar, this.CG, czVar, vVar, b5Var, rVar != rVar2, wVar, mVar2, 0);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ rt(h14.c1 c1Var, h14.h9 h9Var, h14.gv gvVar, o6.d dVar, float f, p69.b bVar, h9.c6 c6Var, h9.c6 c6Var2) {
        this.CH = c1Var;
        this.CJ = h9Var;
        this.CK = gvVar;
        this.CL = dVar;
        this.CG = f;
        this.CM = bVar;
        this.CN = c6Var;
        this.CP = c6Var2;
    }

    public /* synthetic */ rt(String str, float f, d5.dl dlVar, g89.c cVar, String str2, String str3, String str4, n4.bs bsVar) {
        this.CH = str;
        this.CG = f;
        this.CM = dlVar;
        this.CN = cVar;
        this.CJ = str2;
        this.CK = str3;
        this.CL = str4;
        this.CP = bsVar;
    }
}
