package d71;

import d54.v7;
import f16.db2;
import f16.dc0;
import f16.v3;

/* JADX INFO: loaded from: classes3.dex */
public final class k6 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public int CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public final /* synthetic */ g51.c CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(jd jdVar, d69.g1 g1Var, int i, d69.bp bpVar, d68.fc fcVar, p69.b bVar, p69.b bVar2, q qVar, h9.c6 c6Var) {
        super(2, null);
        this.CL = jdVar;
        this.CM = g1Var;
        this.CJ = i;
        this.CN = bpVar;
        this.CP = fcVar;
        this.JX = bVar;
        this.JZ = bVar2;
        this.K0 = qVar;
        this.K1 = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0178 A[EXC_TOP_SPLITTER, PHI: r11 r14 r28
      0x0178: PHI (r11v6 p70.b7) = (r11v4 p70.b7), (r11v10 p70.b7) binds: [B:60:0x0176, B:30:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x0178: PHI (r14v5 int) = (r14v3 int), (r14v7 int) binds: [B:60:0x0176, B:30:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x0178: PHI (r28v5 java.lang.Object) = (r28v4 java.lang.Object), (r28v0 java.lang.Object) binds: [B:60:0x0176, B:30:0x00c5] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x017f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b6  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        p70.b7 b7VarT;
        int i;
        String str;
        String str2;
        int i24;
        String str3;
        h88.cf cfVar;
        h82.dj djVar;
        h88.bv bvVar;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.K1;
        Object obj3 = this.K0;
        Object obj4 = this.JX;
        p59.b bVar = p59.b.CF;
        Object obj5 = this.JZ;
        g51.c cVar = this.CP;
        byte b44 = 0;
        switch (b) {
            case 0:
                q qVar = (q) obj3;
                d68.fc fcVar = (d68.fc) cVar;
                h9.c6 c6Var = (h9.c6) obj2;
                d69.g1 g1Var = (d69.g1) this.CM;
                jd jdVar = (jd) this.CL;
                p51.j.F(obj);
                byte b56 = this.CK;
                if (b56 == 0) {
                    if (jdVar != null && jdVar.C) {
                        return b2Var;
                    }
                    int i39 = this.CJ;
                    if (g1Var.B9() && g1Var.KP && i39 == g1Var.KX) {
                        return b2Var;
                    }
                    if (((Boolean) c6Var.getValue()).booleanValue()) {
                        p93.cg cgVarBX = h9.j.BX(new gq(c6Var, (byte) 6));
                        k3 k3Var = new k3((byte) 4, 2, null);
                        this.CK = (byte) 1;
                        if (p93.v.B7(cgVarBX, k3Var, this) != bVar) {
                        }
                    }
                    return bVar;
                }
                if (b56 != 1) {
                    return b2Var;
                }
                d68.h6 h6Var = new d68.h6(1, qVar, null, "", "eab7798a0a67", 0, (byte) 23);
                d37.hg hgVar = new d37.hg(qVar, fcVar, (byte) 13);
                d47.bd bdVar = new d47.bd((Object) qVar, (Object) fcVar, (Object) g1Var, (Object) jdVar, (byte) 8);
                this.CK = (byte) 2;
                int i100 = kd.C;
                if (kd.B((d69.g1) this.CM, (d69.bp) this.CN, (d68.fc) cVar, this.CJ, (p69.b) obj4, (p69.b) obj5, h6Var, hgVar, bdVar, new kb(this)) != bVar) {
                    return b2Var;
                }
                return bVar;
            case 1:
                String str4 = (String) obj4;
                j18.gr grVar = (j18.gr) cVar;
                f33.qd qdVar = (f33.qd) this.CN;
                h9.cj cjVar = (h9.cj) qdVar.Q;
                byte b78 = this.CK;
                if (b78 != 0) {
                    if (b78 != 1) {
                        if (b78 == 2) {
                            b2Var = (p51.b2) this.CM;
                        } else if (b78 != 3) {
                            Object obj6 = this.CM;
                            if (b78 != 4) {
                                Throwable th = (Throwable) obj6;
                                p51.j.F(obj);
                                throw th;
                            }
                        } else {
                            i = this.CJ;
                            b7VarT = (p70.b7) this.CL;
                            try {
                                p51.j.F(obj);
                                try {
                                    i24 = obj == c70.ps.SUCCESS ? 1 : 0;
                                    cjVar.setValue(null);
                                    if (i24 == 0 || (str3 = (String) b7VarT.CF) == null) {
                                        return b2Var;
                                    }
                                    p90.cr crVar = p90.cr.CG;
                                    f31.f4 f4Var = new f31.f4(qdVar, str3, (byte) 21);
                                    this.CL = null;
                                    this.CM = null;
                                    this.CJ = i24;
                                    this.CK = (byte) 4;
                                    if (p90.b9.BX(crVar, f4Var, this) != bVar) {
                                        return b2Var;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cjVar.setValue(null);
                                    if (i == 0) {
                                        throw th;
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        p51.j.F(obj);
                        return b2Var;
                    }
                    i = this.CJ;
                    b7VarT = (p70.b7) this.CL;
                    try {
                        p51.j.F(obj);
                        try {
                            if (((Boolean) obj).booleanValue()) {
                                try {
                                    dc0 dc0Var = (dc0) qdVar.G;
                                    String str5 = (String) obj3;
                                    c70.pt ptVar = (c70.pt) obj5;
                                    f31.kb kbVar = new f31.kb(qdVar, grVar, (byte) 6);
                                    f33.qc qcVar = new f33.qc((p69.j) obj2, b7VarT, b44);
                                    this.CL = b7VarT;
                                    this.CJ = i;
                                    this.CK = (byte) 3;
                                    try {
                                        obj = dc0Var.LN(str4, str5, ptVar, kbVar, qcVar, this);
                                        if (obj != bVar) {
                                            if (obj == c70.ps.SUCCESS) {
                                            }
                                            cjVar.setValue(null);
                                            if (i24 == 0) {
                                                return b2Var;
                                            }
                                            return b2Var;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } else {
                                try {
                                    String str6 = grVar.B;
                                    k42.g gVar = (k42.g) ((v7) qdVar.N).CJ;
                                    ((db2) qdVar.H).invoke(str4, (c70.pt) obj5);
                                    ((v3) qdVar.P).invoke(str6, gVar);
                                    cjVar.setValue(null);
                                    if (i != 0 && (str = (String) b7VarT.CF) != null) {
                                        p90.cr crVar2 = p90.cr.CG;
                                        f31.f4 f4Var2 = new f31.f4(qdVar, str, (byte) 21);
                                        this.CL = null;
                                        this.CM = b2Var;
                                        this.CJ = i;
                                        this.CK = (byte) 2;
                                        if (p90.b9.BX(crVar2, f4Var2, this) != bVar) {
                                            return b2Var;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    cjVar.setValue(null);
                                    if (i == 0) {
                                        throw th;
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                    cjVar.setValue(null);
                    if (i == 0 || (str2 = (String) b7VarT.CF) == null) {
                        throw th;
                    }
                    p90.cr crVar3 = p90.cr.CG;
                    f31.f4 f4Var3 = new f31.f4(qdVar, str2, (byte) 21);
                    this.CL = null;
                    this.CM = th;
                    this.CJ = i;
                    this.CK = (byte) 5;
                    if (p90.b9.BX(crVar3, f4Var3, this) != bVar) {
                        throw th;
                    }
                } else {
                    b7VarT = d98.fq.T(obj);
                    i = 0;
                    try {
                        p90.b4 b4VarC = ((g12.j) qdVar.C).C();
                        f33.qb qbVar = new f33.qb(qdVar, grVar, b44);
                        this.CL = b7VarT;
                        this.CJ = 0;
                        this.CK = (byte) 1;
                        obj = p90.b9.BX(b4VarC, qbVar, this);
                        if (obj != bVar) {
                            if (((Boolean) obj).booleanValue()) {
                                String str7 = grVar.B;
                                k42.g gVar2 = (k42.g) ((v7) qdVar.N).CJ;
                                ((db2) qdVar.H).invoke(str4, (c70.pt) obj5);
                                ((v3) qdVar.P).invoke(str7, gVar2);
                                cjVar.setValue(null);
                                return i != 0 ? b2Var : b2Var;
                            }
                            dc0 dc0Var2 = (dc0) qdVar.G;
                            String str8 = (String) obj3;
                            c70.pt ptVar2 = (c70.pt) obj5;
                            f31.kb kbVar2 = new f31.kb(qdVar, grVar, (byte) 6);
                            f33.qc qcVar2 = new f33.qc((p69.j) obj2, b7VarT, b44);
                            this.CL = b7VarT;
                            this.CJ = i;
                            this.CK = (byte) 3;
                            obj = dc0Var2.LN(str4, str8, ptVar2, kbVar2, qcVar2, this);
                            if (obj != bVar) {
                                if (obj == c70.ps.SUCCESS) {
                                }
                                cjVar.setValue(null);
                                if (i24 == 0) {
                                    return b2Var;
                                }
                                return b2Var;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                }
                return bVar;
            default:
                p51.j.F(obj);
                byte b88 = this.CK;
                if (b88 == 0) {
                    if (((h82.dw) cVar) != null) {
                        return b2Var;
                    }
                    h88.d3 d3Var = (h88.d3) obj4;
                    cfVar = new h88.cf(z7.d.R("timelines-", this.CJ), new h88.s(d3Var.B, d3Var.G), g51.p.B(h82.dw.class), true);
                    djVar = (h82.dj) obj5;
                    bvVar = (h88.bv) obj3;
                    h88.ds dsVar = ((h81.j) bvVar).C;
                    this.CL = djVar;
                    this.CM = bvVar;
                    this.CN = cfVar;
                    this.CK = (byte) 1;
                    obj = djVar.B4(dsVar, cfVar, (h82.dw) obj2, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b88 != 1) {
                    return b2Var;
                }
                cfVar = (h88.cf) this.CN;
                bvVar = (h88.bv) this.CM;
                djVar = (h82.dj) this.CL;
                if (((Boolean) obj).booleanValue()) {
                    return b2Var;
                }
                h88.ds dsVar2 = ((h81.j) bvVar).C;
                this.CL = null;
                this.CM = null;
                this.CN = null;
                this.CK = (byte) 2;
                if (djVar.B4(dsVar2, cfVar, null, this) != bVar) {
                    return b2Var;
                }
                return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(f33.qd qdVar, j18.gr grVar, String str, c70.pt ptVar, String str2, p69.j jVar) {
        super(2, null);
        this.CN = qdVar;
        this.CP = grVar;
        this.JX = str;
        this.JZ = ptVar;
        this.K0 = str2;
        this.K1 = jVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(h82.dw dwVar, int i, h88.d3 d3Var, h82.dj djVar, h88.bv bvVar, h82.dw dwVar2) {
        super(2, null);
        this.CP = dwVar;
        this.CJ = i;
        this.JX = d3Var;
        this.JZ = djVar;
        this.K0 = bvVar;
        this.K1 = dwVar2;
    }
}
