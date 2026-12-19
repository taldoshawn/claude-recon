package d37;

import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class dh {
    public static final Set B = p52.t.D9(new String[]{"http", "https"});
    public static final Set C = p52.t.D9(new String[]{"mailto", "tel", "sms"});
    public static final Set D = p52.t.D9(new String[]{"project", "project_chat", "project_knowledge", "scheduled_task"});

    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    public static final void B(g90.fk fkVar, p69.g gVar, p69.b bVar, i9.d dVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1176884743);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(fkVar) : bfVar.N(fkVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(dVar) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            k64.n nVar = (k64.n) g17.b.C(k64.n.class, bfVar);
            m4.dm dmVarC = k54.v.C(bfVar);
            h9.cj cjVarK = K("ExternalLinkQuestion", bfVar);
            Object objQ = bfVar.Q(m4.cm.V);
            k54.p pVar = objQ instanceof k54.p ? (k54.p) objQ : null;
            boolean zL = bfVar.L(cjVarK) | bfVar.N(pVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = new b7.b2(pVar, cjVarK, (byte) 20);
                bfVar.CQ(objBV);
            }
            h9.j.J(pVar, (p69.g) objBV, bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new k54.bw();
                bfVar.CQ(objBV2);
            }
            k54.bw bwVar = (k54.bw) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = new k54.bw();
                bfVar.CQ(objBV3);
            }
            k54.bw bwVar2 = (k54.bw) objBV3;
            boolean zL2 = bfVar.L(nVar) | bfVar.L(dmVarC);
            if ((i24 & 14) != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.L(fkVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | zL2 | ((i24 & 112) == 32);
            Object objBV4 = bfVar.BV();
            if (z8 || objBV4 == bsVar) {
                objBV4 = new dg(fkVar, bwVar2, dmVarC, nVar, bwVar, gVar, cjVarK);
                bfVar.CQ(objBV4);
            }
            h9.cs csVarB = p25.g.D.B((dg) objBV4);
            h9.cs csVarB2 = g90.fl.B.B(fkVar);
            h9.cs csVarB3 = k54.bx.B.B(bwVar);
            h9.cs csVarB4 = k54.bx.C.B(bwVar2);
            h9.cs csVarB5 = g90.fg.B.B(bVar);
            h9.b7 b7Var = h95.bp.F;
            Object objBV5 = bfVar.BV();
            if (objBV5 == bsVar) {
                objBV5 = df.CF;
                bfVar.CQ(objBV5);
            }
            h9.j.D(new h9.cs[]{csVarB, csVarB2, csVarB3, csVarB4, csVarB5, b7Var.B((p70.m) objBV5)}, i9.k.G(403185337, new bn((Object) dVar, (Object) cjVarK, (Object) fkVar, (byte) 1), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new dd((Object) fkVar, (Object) gVar, (Object) bVar, (Object) dVar, i, (byte) 0);
        }
    }

    public static final void C(g90.fk fkVar, p69.g gVar, p69.b bVar, p69.b bVar2, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(750547368);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(fkVar) : bfVar.N(fkVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(dVar) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            h9.j.C(k54.v.B.B(bVar), i9.k.G(-954297112, new d2.bt(fkVar, gVar, bVar2, dVar, (byte) 3), bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.h((Object) fkVar, gVar, bVar, bVar2, (p51.d) dVar, i, (byte) 4);
        }
    }

    public static final String D(String str) {
        p51.k kVarL = L(str);
        if (kVarL == null) {
            return null;
        }
        String str2 = (String) kVarL.CF;
        if (str2.length() != 0) {
            for (int i = 0; i < str2.length(); i++) {
                if (str2.charAt(i) <= '~') {
                }
            }
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return lowerCase;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (p79.b5.C5(r0, "://", false) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (p79.x.D1(p79.x.DX(r8, ':', r8)) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r0 = L(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r1 = (java.lang.String) r0.CF;
        r4 = (java.lang.String) r0.CG;
        r3 = D(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r3 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r3.equals(r1) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (p70.q.H(p79.x.FG(r8).toString(), r8) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        r8 = e8.l.W(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r10 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r9 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (r9.B() == true) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        r3 = p79.x.DF(p79.x.DF(r8, "tel:"), "+");
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        if (p79.b5.C5(r8, "tel:", false) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r4 >= r3.length()) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        r0 = r3.charAt(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
    
        if ('0' > r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        if (r0 >= ':') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
    
        if (r5 >= r3.length()) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        r0 = r3.charAt(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a4, code lost:
    
        if ('0' > r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a6, code lost:
    
        if (r0 < ':') goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ae, code lost:
    
        if (p79.x.CG("-.() ", r0) == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b0, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b7, code lost:
    
        return new d37.f1(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b8, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ba, code lost:
    
        r3 = k54.bg.G(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (r3 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c5, code lost:
    
        return new d37.f0(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c6, code lost:
    
        if (r9 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c8, code lost:
    
        r4 = r9.C(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cc, code lost:
    
        if (r4 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00de, code lost:
    
        if (((k54.bp) r9.D.CG).B().contains(r4) == true) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ea, code lost:
    
        if (((java.lang.Boolean) r11.invoke(r3, r8)).booleanValue() == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f1, code lost:
    
        return new d37.f1(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
    
        return new d37.f0(r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final d37.f3 F(java.lang.String r8, g90.fk r9, boolean r10, p69.j r11) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.dh.F(java.lang.String, g90.fk, boolean, p69.j):d37.f3");
    }

    public static final boolean G(String str) {
        String strH = d54.cp.H(str);
        return strH != null && g65.m.X(strH, "https", false) && g65.m.N(strH) == null && g65.m.K(strH) == null && g28.n.J(strH) != null;
    }

    public static final p69.b H(h9.m mVar) {
        n nVar = (n) g17.b.C(n.class, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(nVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new l(nVar, (byte) 8);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final p69.b J(h9.m mVar) {
        n nVar = (n) g17.b.C(n.class, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(nVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new l(nVar, (byte) 9);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final h9.cj K(String str, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new d3.dd((byte) 17);
            bfVar.CQ(objBV);
        }
        List listBP = g04.b.BP(l01.b.L(p70.b8.B(dx.class)), str);
        return ((dx) l01.b.Q(p70.b8.B(dx.class), listBP, null, (p69.g) objBV, bfVar, 4)).CF;
    }

    public static final p51.k L(String str) {
        String string = p79.x.FG(str).toString();
        int iCW = p79.x.CW(string, ':', 0, 6);
        Integer numValueOf = Integer.valueOf(iCW);
        if (iCW < 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        return new p51.k(p79.x.F8(string, iIntValue), string.substring(iIntValue));
    }
}
