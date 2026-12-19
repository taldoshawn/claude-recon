package d71;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kd {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(1, p80.m.SECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x032c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x032d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0331  */
    /* JADX WARN: Code duplicated, block: B:105:0x0339  */
    /* JADX WARN: Code duplicated, block: B:107:0x0344  */
    /* JADX WARN: Code duplicated, block: B:109:0x034c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0350  */
    /* JADX WARN: Code duplicated, block: B:27:0x011c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0140  */
    /* JADX WARN: Code duplicated, block: B:35:0x0168  */
    /* JADX WARN: Code duplicated, block: B:38:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x0219 A[PHI: r6 r7 r8 r9 r11 r12 r14
      0x0219: PHI (r6v3 p69.k) = (r6v2 p69.k), (r6v11 p69.k) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0219: PHI (r7v3 p69.j) = (r7v2 p69.j), (r7v18 p69.j) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0219: PHI (r8v7 java.lang.Object) = (r8v5 java.lang.Object), (r8v0 java.lang.Object) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0219: PHI (r9v3 d69.g1) = (r9v2 d69.g1), (r9v11 d69.g1) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0219: PHI (r11v4 d68.fc) = (r11v2 d68.fc), (r11v13 d68.fc) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0219: PHI (r12v4 int) = (r12v2 int), (r12v6 int) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0219: PHI (r14v4 p69.b) = (r14v2 p69.b), (r14v13 p69.b) binds: [B:47:0x0217, B:11:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x021d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0236  */
    /* JADX WARN: Code duplicated, block: B:59:0x0265  */
    /* JADX WARN: Code duplicated, block: B:71:0x028e  */
    /* JADX WARN: Code duplicated, block: B:73:0x029b  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x02df  */
    /* JADX WARN: Code duplicated, block: B:84:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0305  */
    /* JADX WARN: Code duplicated, block: B:92:0x030d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0318  */
    /* JADX WARN: Code duplicated, block: B:96:0x0320  */
    /* JADX WARN: Code duplicated, block: B:98:0x0324  */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x02d4, please report this as an issue */
    public static Object B(d69.g1 g1Var, d69.bp bpVar, d68.fc fcVar, int i, p69.b bVar, p69.b bVar2, d68.h6 h6Var, d37.hg hgVar, d47.bd bdVar, kb kbVar) {
        d69.g0 g0Var;
        Integer num;
        boolean z;
        boolean z8;
        p90.cx cxVar;
        Object objB6;
        Object obj;
        d69.dv dvVar;
        d69.dq dqVar;
        d69.gc gcVar;
        String strConcat;
        p69.k kVar = bdVar;
        p69.j jVar = hgVar;
        c70.hj hjVar = c70.hj.SIGN_IN_REQUIRED;
        p51.b2 b2Var = p51.b2.B;
        Object objB7 = kbVar.K0;
        p59.b bVar3 = p59.b.CF;
        p51.j.F(objB7);
        byte b = kbVar.CJ;
        p58.f fVar = null;
        if (b == 0) {
            bpVar.K1 = 0;
            bpVar.K2 = 0;
            bpVar.K3 = null;
            p90.cx cxVar2 = bpVar.CP;
            if (cxVar2 != null) {
                cxVar2.J(null);
            }
            bpVar.CP = null;
            bpVar.JX = false;
            bpVar.JZ = false;
            bpVar.K0 = false;
            bpVar.CN.setValue(bpVar.CM);
            if (g1Var.KL) {
                long j = B;
                kbVar.CK = g1Var;
                kbVar.CL = fcVar;
                kbVar.CM = bVar;
                kbVar.CN = bVar2;
                kbVar.CP = h6Var;
                kbVar.JX = jVar;
                kbVar.JZ = kVar;
                kbVar.CG = i;
                kbVar.CJ = (byte) 1;
                if (p90.b9.W(j, kbVar) != bVar3) {
                }
            }
            return bVar3;
        }
        i = kbVar.CG;
        if (b == 1) {
            kVar = (p69.k) kbVar.JZ;
            jVar = (p69.j) kbVar.JX;
            h6Var = (d68.h6) kbVar.CP;
            bVar2 = (p69.b) kbVar.CN;
            bVar = (p69.b) kbVar.CM;
            fcVar = (d68.fc) kbVar.CL;
            g1Var = (d69.g1) kbVar.CK;
        } else {
            if (b == 2) {
                kVar = (p69.k) kbVar.JZ;
                jVar = (p69.j) kbVar.JX;
                bVar2 = (p69.b) kbVar.CN;
                bVar = (p69.b) kbVar.CM;
                fcVar = (d68.fc) kbVar.CL;
                g1Var = (d69.g1) kbVar.CK;
                g0Var = (d69.g0) bVar.invoke();
                g1Var.K2.setValue(null);
                g1Var.KH = false;
                g1Var.K9 = null;
                num = g1Var.KV;
                if (num != null || num.intValue() != i) {
                    g1Var.KS = ((Number) g1Var.CK.invoke()).longValue();
                    g1Var.KT = (g29.j) g1Var.JZ.invoke();
                }
                g1Var.KV = null;
                if (g1Var.X() || i != g1Var.KX) {
                    g1Var.KP = g1Var.X();
                }
                h9.cj cjVar = g1Var.KN;
                Boolean bool = Boolean.FALSE;
                cjVar.setValue(bool);
                g1Var.KX = i;
                g1Var.L0++;
                g1Var.L2 = g1Var.L1;
                g1Var.L1 = false;
                g1Var.BM();
                z = g1Var.KL;
                g1Var.KL = false;
                z8 = g1Var.MT == 2;
                g1Var.MT = 3;
                g1Var.L4 = false;
                g1Var.KR = false;
                g1Var.K1.setValue(d69.fs.CF);
                d69.g2.C = g1Var;
                g59.b1.B("loading", "viewer_phase");
                g1Var.KZ.P(g1Var.KZ.N() + 1);
                g1Var.KC.setValue(bool);
                g1Var.L5.setValue(null);
                g1Var.L6.setValue(bool);
                g1Var.LV.setValue(null);
                g1Var.LJ.setValue(bool);
                g1Var.LL = null;
                g1Var.LX.setValue(null);
                g1Var.KD = false;
                if (g0Var instanceof d69.fw) {
                    if (z8) {
                        d69.g1.L(g1Var, c70.hj.WEBVIEW_UNAVAILABLE, null, null, null, 28);
                        return b2Var;
                    }
                    if (!z) {
                        cxVar = g1Var.L3;
                        if (cxVar != null) {
                            cxVar.J(null);
                        }
                        g1Var.L3 = p90.b9.BF(g1Var.CL, null, 0, new d37.c5(30000 - (((Number) g1Var.CK.invoke()).longValue() - g1Var.KS), (Object) g1Var, (byte) 1), 3);
                    }
                    i33.b5 b5Var = new i33.b5(h9.j.BX(new d68.ch(g1Var, (byte) 15)), (byte) 17);
                    kbVar.CK = g1Var;
                    kbVar.CL = fcVar;
                    kbVar.CM = null;
                    kbVar.CN = bVar2;
                    kbVar.CP = null;
                    kbVar.JX = jVar;
                    kbVar.JZ = kVar;
                    kbVar.CG = i;
                    kbVar.CJ = (byte) 3;
                    objB7 = p93.v.B6(b5Var, kbVar);
                    if (objB7 != bVar3) {
                        if (fcVar.D == null) {
                        }
                        if (g1Var.KP) {
                            p94.m mVarB = p93.br.B(h9.j.BX(new kc(g1Var, objB7)), new d37.fk((Object) jVar, objB7, fVar, (byte) 4));
                            kbVar.CK = g1Var;
                            kbVar.CL = fcVar;
                            kbVar.CM = null;
                            kbVar.CN = bVar2;
                            kbVar.CP = null;
                            kbVar.JX = null;
                            kbVar.JZ = kVar;
                            kbVar.CH = objB7;
                            kbVar.CG = i;
                            kbVar.CJ = (byte) 4;
                            objB6 = p93.v.B6(mVarB, kbVar);
                            obj = objB7;
                            if (objB6 != bVar3) {
                                objB7 = objB6;
                            }
                        }
                        dvVar = (d69.dv) bVar2.invoke();
                        if (dvVar instanceof d69.dq) {
                            dqVar = (d69.dq) dvVar;
                            boolean z10 = dqVar.C;
                            g1Var.L7 = z10;
                            g1Var.L8 = z10;
                            gcVar = null;
                            if (g1Var.L7) {
                                gcVar = new d69.gc(g1Var.M0.contains(d68.bg.PlainPageInCard), new d68.ch(g1Var, (byte) 5));
                            }
                            g1Var.L9 = gcVar;
                            g1Var.LB.setValue(Boolean.FALSE);
                            g1Var.LC = g1Var.L0 + 1;
                            g1Var.LP = dqVar.C;
                            if (dqVar.C) {
                                strConcat = j69.h.J(fcVar.C, g1Var.M0, "&via=preload");
                            } else {
                                String strJ = j69.h.J(fcVar.C, g1Var.M0, fcVar.G ? "&via=auto_preview" : "");
                                d68.f8 f8Var = fcVar.D;
                                if (f8Var != null) {
                                }
                                strConcat = strJ.concat(strV != null ? strV : "");
                            }
                            kVar.invoke(objB7, dqVar, strConcat);
                            return b2Var;
                        }
                        if (p70.q.H(dvVar, d69.ds.CH)) {
                            d69.g1.L(g1Var, hjVar, null, null, null, 28);
                            return b2Var;
                        }
                        if (p70.q.H(dvVar, d69.dt.CH)) {
                            g1Var.BH();
                            return b2Var;
                        }
                        if (p70.q.H(dvVar, d69.dr.CH)) {
                            return b2Var;
                        }
                        o80.k.X();
                    }
                    return bVar3;
                }
                if (g0Var.equals(d69.fx.CH)) {
                    d69.g1.L(g1Var, hjVar, null, null, null, 28);
                    return b2Var;
                }
                if (g0Var.equals(d69.fz.CH)) {
                    g1Var.BH();
                    return b2Var;
                }
                o80.k.X();
                return null;
            }
            if (b == 3) {
                kVar = (p69.k) kbVar.JZ;
                jVar = (p69.j) kbVar.JX;
                bVar2 = (p69.b) kbVar.CN;
                fcVar = (d68.fc) kbVar.CL;
                g1Var = (d69.g1) kbVar.CK;
                if (fcVar.D == null && !g1Var.M0.contains(d68.bg.InviteOffer)) {
                    d69.g1.L(g1Var, c70.hj.POLICY_BLOCKED, null, null, null, 28);
                    return b2Var;
                }
                if (g1Var.KP) {
                    p94.m mVarB2 = p93.br.B(h9.j.BX(new kc(g1Var, objB7)), new d37.fk((Object) jVar, objB7, fVar, (byte) 4));
                    kbVar.CK = g1Var;
                    kbVar.CL = fcVar;
                    kbVar.CM = null;
                    kbVar.CN = bVar2;
                    kbVar.CP = null;
                    kbVar.JX = null;
                    kbVar.JZ = kVar;
                    kbVar.CH = objB7;
                    kbVar.CG = i;
                    kbVar.CJ = (byte) 4;
                    objB6 = p93.v.B6(mVarB2, kbVar);
                    obj = objB7;
                    if (objB6 != bVar3) {
                        objB7 = objB6;
                    }
                    return bVar3;
                }
                dvVar = (d69.dv) bVar2.invoke();
                if (dvVar instanceof d69.dq) {
                    if (p70.q.H(dvVar, d69.ds.CH)) {
                        d69.g1.L(g1Var, hjVar, null, null, null, 28);
                        return b2Var;
                    }
                    if (p70.q.H(dvVar, d69.dt.CH)) {
                        g1Var.BH();
                        return b2Var;
                    }
                    if (p70.q.H(dvVar, d69.dr.CH)) {
                        return b2Var;
                    }
                    o80.k.X();
                    return null;
                }
                dqVar = (d69.dq) dvVar;
                boolean z11 = dqVar.C;
                g1Var.L7 = z11;
                g1Var.L8 = z11;
                gcVar = null;
                if (g1Var.L7 && dqVar.D) {
                    gcVar = new d69.gc(g1Var.M0.contains(d68.bg.PlainPageInCard), new d68.ch(g1Var, (byte) 5));
                }
                g1Var.L9 = gcVar;
                g1Var.LB.setValue(Boolean.FALSE);
                g1Var.LC = g1Var.L0 + 1;
                g1Var.LP = dqVar.C;
                if (dqVar.C) {
                    strConcat = j69.h.J(fcVar.C, g1Var.M0, "&via=preload");
                } else {
                    String strJ2 = j69.h.J(fcVar.C, g1Var.M0, fcVar.G ? "&via=auto_preview" : "");
                    d68.f8 f8Var2 = fcVar.D;
                    String strV = f8Var2 != null ? j7.b.V("&invite=", f8Var2.B, "&org=", g65.j.C(f8Var2.C, "")) : null;
                    strConcat = strJ2.concat(strV != null ? strV : "");
                }
                kVar.invoke(objB7, dqVar, strConcat);
                return b2Var;
            }
            obj = kbVar.CH;
            kVar = (p69.k) kbVar.JZ;
            bVar2 = (p69.b) kbVar.CN;
            fcVar = (d68.fc) kbVar.CL;
            g1Var = (d69.g1) kbVar.CK;
        }
        boolean zBooleanValue = ((Boolean) objB7).booleanValue();
        if (!g1Var.B9() || g1Var.K3.getValue() != obj) {
            return b2Var;
        }
        objB7 = obj;
        if (!zBooleanValue) {
            g1Var.KQ.invoke();
            return b2Var;
        }
        dvVar = (d69.dv) bVar2.invoke();
        if (dvVar instanceof d69.dq) {
            if (p70.q.H(dvVar, d69.ds.CH)) {
                d69.g1.L(g1Var, hjVar, null, null, null, 28);
                return b2Var;
            }
            if (p70.q.H(dvVar, d69.dt.CH)) {
                g1Var.BH();
                return b2Var;
            }
            if (p70.q.H(dvVar, d69.dr.CH)) {
                return b2Var;
            }
            o80.k.X();
            return null;
        }
        dqVar = (d69.dq) dvVar;
        boolean z12 = dqVar.C;
        g1Var.L7 = z12;
        g1Var.L8 = z12;
        gcVar = null;
        if (g1Var.L7) {
            gcVar = new d69.gc(g1Var.M0.contains(d68.bg.PlainPageInCard), new d68.ch(g1Var, (byte) 5));
        }
        g1Var.L9 = gcVar;
        g1Var.LB.setValue(Boolean.FALSE);
        g1Var.LC = g1Var.L0 + 1;
        g1Var.LP = dqVar.C;
        if (dqVar.C) {
            strConcat = j69.h.J(fcVar.C, g1Var.M0, "&via=preload");
        } else {
            String strJ3 = j69.h.J(fcVar.C, g1Var.M0, fcVar.G ? "&via=auto_preview" : "");
            d68.f8 f8Var3 = fcVar.D;
            if (f8Var3 != null) {
            }
            strConcat = strJ3.concat(strV != null ? strV : "");
        }
        kVar.invoke(objB7, dqVar, strConcat);
        return b2Var;
        g1Var.KV = Integer.valueOf(i);
        g1Var.KS = ((Number) g1Var.CK.invoke()).longValue();
        g1Var.KT = (g29.j) g1Var.JZ.invoke();
        kbVar.CK = g1Var;
        kbVar.CL = fcVar;
        kbVar.CM = bVar;
        kbVar.CN = bVar2;
        kbVar.CP = null;
        kbVar.JX = jVar;
        kbVar.JZ = kVar;
        kbVar.CG = i;
        kbVar.CJ = (byte) 2;
        if (h6Var.invoke(kbVar) != bVar3) {
            g0Var = (d69.g0) bVar.invoke();
            g1Var.K2.setValue(null);
            g1Var.KH = false;
            g1Var.K9 = null;
            num = g1Var.KV;
            if (num != null) {
                g1Var.KS = ((Number) g1Var.CK.invoke()).longValue();
                g1Var.KT = (g29.j) g1Var.JZ.invoke();
            } else {
                g1Var.KS = ((Number) g1Var.CK.invoke()).longValue();
                g1Var.KT = (g29.j) g1Var.JZ.invoke();
            }
            g1Var.KV = null;
            if (g1Var.X()) {
                g1Var.KP = g1Var.X();
            } else {
                g1Var.KP = g1Var.X();
            }
            h9.cj cjVar2 = g1Var.KN;
            Boolean bool2 = Boolean.FALSE;
            cjVar2.setValue(bool2);
            g1Var.KX = i;
            g1Var.L0++;
            g1Var.L2 = g1Var.L1;
            g1Var.L1 = false;
            g1Var.BM();
            z = g1Var.KL;
            g1Var.KL = false;
            if (g1Var.MT == 2) {
            }
            g1Var.MT = 3;
            g1Var.L4 = false;
            g1Var.KR = false;
            g1Var.K1.setValue(d69.fs.CF);
            d69.g2.C = g1Var;
            g59.b1.B("loading", "viewer_phase");
            g1Var.KZ.P(g1Var.KZ.N() + 1);
            g1Var.KC.setValue(bool2);
            g1Var.L5.setValue(null);
            g1Var.L6.setValue(bool2);
            g1Var.LV.setValue(null);
            g1Var.LJ.setValue(bool2);
            g1Var.LL = null;
            g1Var.LX.setValue(null);
            g1Var.KD = false;
            if (g0Var instanceof d69.fw) {
                if (z8) {
                    d69.g1.L(g1Var, c70.hj.WEBVIEW_UNAVAILABLE, null, null, null, 28);
                    return b2Var;
                }
                if (!z) {
                    cxVar = g1Var.L3;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    g1Var.L3 = p90.b9.BF(g1Var.CL, null, 0, new d37.c5(30000 - (((Number) g1Var.CK.invoke()).longValue() - g1Var.KS), (Object) g1Var, (byte) 1), 3);
                }
                i33.b5 b5Var2 = new i33.b5(h9.j.BX(new d68.ch(g1Var, (byte) 15)), (byte) 17);
                kbVar.CK = g1Var;
                kbVar.CL = fcVar;
                kbVar.CM = null;
                kbVar.CN = bVar2;
                kbVar.CP = null;
                kbVar.JX = jVar;
                kbVar.JZ = kVar;
                kbVar.CG = i;
                kbVar.CJ = (byte) 3;
                objB7 = p93.v.B6(b5Var2, kbVar);
                if (objB7 != bVar3) {
                    if (fcVar.D == null) {
                    }
                    if (g1Var.KP) {
                        p94.m mVarB3 = p93.br.B(h9.j.BX(new kc(g1Var, objB7)), new d37.fk((Object) jVar, objB7, fVar, (byte) 4));
                        kbVar.CK = g1Var;
                        kbVar.CL = fcVar;
                        kbVar.CM = null;
                        kbVar.CN = bVar2;
                        kbVar.CP = null;
                        kbVar.JX = null;
                        kbVar.JZ = kVar;
                        kbVar.CH = objB7;
                        kbVar.CG = i;
                        kbVar.CJ = (byte) 4;
                        objB6 = p93.v.B6(mVarB3, kbVar);
                        obj = objB7;
                        if (objB6 != bVar3) {
                            objB7 = objB6;
                            boolean zBooleanValue2 = ((Boolean) objB7).booleanValue();
                            if (!g1Var.B9()) {
                            }
                            return b2Var;
                        }
                    }
                    dvVar = (d69.dv) bVar2.invoke();
                    if (dvVar instanceof d69.dq) {
                        dqVar = (d69.dq) dvVar;
                        boolean z13 = dqVar.C;
                        g1Var.L7 = z13;
                        g1Var.L8 = z13;
                        gcVar = null;
                        if (g1Var.L7) {
                            gcVar = new d69.gc(g1Var.M0.contains(d68.bg.PlainPageInCard), new d68.ch(g1Var, (byte) 5));
                        }
                        g1Var.L9 = gcVar;
                        g1Var.LB.setValue(Boolean.FALSE);
                        g1Var.LC = g1Var.L0 + 1;
                        g1Var.LP = dqVar.C;
                        if (dqVar.C) {
                            strConcat = j69.h.J(fcVar.C, g1Var.M0, "&via=preload");
                        } else {
                            String strJ4 = j69.h.J(fcVar.C, g1Var.M0, fcVar.G ? "&via=auto_preview" : "");
                            d68.f8 f8Var4 = fcVar.D;
                            if (f8Var4 != null) {
                            }
                            strConcat = strJ4.concat(strV != null ? strV : "");
                        }
                        kVar.invoke(objB7, dqVar, strConcat);
                        return b2Var;
                    }
                    if (p70.q.H(dvVar, d69.ds.CH)) {
                        d69.g1.L(g1Var, hjVar, null, null, null, 28);
                        return b2Var;
                    }
                    if (p70.q.H(dvVar, d69.dt.CH)) {
                        g1Var.BH();
                        return b2Var;
                    }
                    if (p70.q.H(dvVar, d69.dr.CH)) {
                        return b2Var;
                    }
                    o80.k.X();
                }
            } else {
                if (g0Var.equals(d69.fx.CH)) {
                    d69.g1.L(g1Var, hjVar, null, null, null, 28);
                    return b2Var;
                }
                if (g0Var.equals(d69.fz.CH)) {
                    g1Var.BH();
                    return b2Var;
                }
                o80.k.X();
            }
            return null;
        }
        return bVar3;
    }
}
