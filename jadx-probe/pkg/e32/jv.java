package e32;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class jv extends g51.l implements p69.g {
    public int CF;
    public int CG;
    public byte CH;
    public final /* synthetic */ k0 CJ;
    public final /* synthetic */ e37.bp CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ boolean CM;
    public final /* synthetic */ boolean CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv(k0 k0Var, e37.bp bpVar, String str, boolean z, boolean z8, p58.f fVar) {
        super(1, fVar);
        this.CJ = k0Var;
        this.CK = bpVar;
        this.CL = str;
        this.CM = z;
        this.CN = z8;
    }

    @Override // p60.b
    public final p58.f create(p58.f fVar) {
        return new jv(this.CJ, this.CK, this.CL, this.CM, this.CN, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0171  */
    /* JADX WARN: Code duplicated, block: B:116:0x0181  */
    /* JADX WARN: Code duplicated, block: B:121:0x01af  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0116  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        int i24;
        hp hpVar;
        c84.cd cdVar;
        boolean zEquals;
        String str;
        k0 k0Var;
        m7 m7VarW1;
        e37.j jVar;
        k0 k0Var2;
        Object objC = obj;
        hp hpVar2 = hp.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b = this.CH;
        try {
            if (b == 0) {
                p51.j.F(objC);
                k0 k0Var3 = this.CJ;
                e37.bw bwVar = k0Var3.KF;
                e37.bp bpVar = this.CK;
                e37.cq cqVar = k0Var3.MK;
                String str2 = this.CL;
                boolean z8 = this.CM;
                this.CH = (byte) 1;
                e37.bb bbVar = bwVar.B;
                objC = bbVar != null ? bbVar.C(bpVar, cqVar, str2, z8, new e37.b1(bbVar, this, (byte) 0)) : null;
                if (objC != bVar) {
                }
                return bVar;
            }
            if (b != 1) {
                i24 = this.CG;
                if (b != 2) {
                    p51.j.F(objC);
                    return b2Var;
                }
                i = this.CF;
                p51.j.F(objC);
            } else {
                p51.j.F(objC);
            }
            this.CJ.B78(false);
            if (i24 != 0) {
                k0Var2 = this.CJ;
                this.CF = i;
                this.CG = i24;
                this.CH = (byte) 3;
                if (k0Var2.B48(this) == bVar) {
                    return bVar;
                }
            }
            return b2Var;
            e37.l lVar = (e37.l) objC;
            if (lVar != null && k0.BB8(this.CJ) && p70.q.H(this.CJ.N3.G().CH.toString(), this.CL)) {
                k0 k0Var4 = this.CJ;
                if (k0Var4.W1() == null) {
                    z = k0Var4.VD() != null;
                }
                if (z == this.CN) {
                    i = 0;
                    if ((this.CM || ((jVar = lVar.B) != null && d72.rz.BQ(jVar))) && !p70.q.H(lVar.B, k0.PN(this.CJ, null, 3))) {
                        i = 1;
                    }
                    List<bn> listW = this.CJ.RN().W();
                    i24 = 0;
                    if (listW == null || !listW.isEmpty()) {
                        for (bn bnVar : listW) {
                            e37.j jVar2 = lVar.B;
                            if (jVar2 == null || !k0.ZX(jVar2, bnVar.B)) {
                                i24 = 1;
                                break;
                            }
                        }
                    }
                    if (i24 != 0) {
                        if (i != 0) {
                            e37.j jVar3 = lVar.B;
                            if ((jVar3 != null ? jVar3.J : null) == null) {
                                if ((jVar3 != null ? jVar3.N : null) == null) {
                                }
                            }
                        }
                    }
                    if (i == 0 || (((m7VarW1 = (k0Var = this.CJ).W1()) == null || !m7VarW1.D) && k0Var.RK() == null && k0Var.MT == null)) {
                        e37.j jVar4 = lVar.B;
                        if (jVar4 == null || (str = jVar4.N) == null) {
                            hpVar = hpVar2;
                        } else {
                            hpVar = (hp) this.CJ.VW().invoke(new k32.d5(str));
                            if (hpVar == null) {
                                hpVar = hpVar2;
                            }
                        }
                        if (hpVar == hpVar2) {
                            e37.cq cqVar2 = this.CJ.MK;
                            synchronized (cqVar2.C) {
                                cqVar2.K = false;
                            }
                        }
                        if (i != 0) {
                            this.CJ.B78(true);
                            k0 k0Var5 = this.CJ;
                            k0Var5.N8 = true;
                            q1 q1VarVD = k0Var5.VD();
                            e37.j jVar5 = lVar.B;
                            if (!p70.q.H(q1VarVD, jVar5 != null ? jVar5.D() : null) && i24 == 0) {
                                this.CJ.PV();
                            }
                            m7 m7VarW2 = this.CJ.W1();
                            if (m7VarW2 != null) {
                                String str3 = m7VarW2.B;
                                e37.j jVar6 = lVar.B;
                                String str4 = jVar6 != null ? jVar6.J : null;
                                if (str4 != null ? p70.q.H(str3, str4) : false) {
                                    String str5 = m7VarW2.C;
                                    String str6 = lVar.B.K;
                                    if (str5 == null) {
                                        zEquals = true;
                                        if (str6 != null) {
                                            zEquals = false;
                                        }
                                    } else if (str6 != null) {
                                        zEquals = str5.equals(str6);
                                    } else {
                                        zEquals = false;
                                    }
                                    if (!zEquals || lVar.B.N != null) {
                                        m7VarW2 = null;
                                    }
                                } else {
                                    m7VarW2 = null;
                                }
                            } else {
                                m7VarW2 = null;
                            }
                            this.CJ.QV();
                            this.CJ.B71(m7VarW2);
                            k0 k0Var6 = this.CJ;
                            c70.fb fbVar = c70.fb.SCREEN_ENTRY;
                            p69.g gVarVW = k0Var6.VW();
                            this.CF = i;
                            this.CG = i24;
                            this.CH = (byte) 2;
                            if (k0.ZN(k0Var6, fbVar, gVarVW, null, null, false, false, null, this, 108) != bVar) {
                                this.CJ.B78(false);
                                if (i24 != 0) {
                                    k0Var2 = this.CJ;
                                    this.CF = i;
                                    this.CG = i24;
                                    this.CH = (byte) 3;
                                    if (k0Var2.B48(this) == bVar) {
                                    }
                                }
                            }
                            return bVar;
                        }
                        e37.j jVar7 = lVar.B;
                        String str7 = jVar7 != null ? jVar7.D : null;
                        if (str7 == null) {
                            str7 = "";
                        }
                        if (!str7.equals(p79.x.FG(this.CL).toString())) {
                            int length = str7.length();
                            k0 k0Var7 = this.CJ;
                            if (length == 0) {
                                k0Var7.QV();
                            } else {
                                e37.j jVar8 = lVar.B;
                                String strC = jVar8 != null ? jVar8.C() : null;
                                String str8 = strC != null ? strC : "";
                                e37.j jVar9 = lVar.B;
                                if (jVar9 == null || (cdVar = jVar9.H) == null) {
                                    cdVar = c84.cd.CG;
                                }
                                k0Var7.B72(str8, cdVar, jVar9 != null ? jVar9.W : null);
                                this.CJ.Q0();
                            }
                        }
                        e37.cq cqVar3 = this.CJ.MK;
                        cqVar3.F(this.CK, str7, lVar.C, cqVar3.G);
                    }
                }
            }
            return b2Var;
        } catch (Throwable th) {
            this.CJ.B78(false);
            throw th;
        }
    }
}
