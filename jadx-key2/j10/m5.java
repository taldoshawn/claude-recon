package j10;

import d98.c09;
import i97.vk;
import j18.bl3;
import j18.bl5;
import j18.bl6;
import j18.bl7;
import j18.cc0;
import j18.cc3;
import j18.cf6;
import j18.d10;
import j18.dm2;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class m5 implements ls, lb {
    public static final List M = p52.v.T("assistant", "user", "result", "control_request", "control_response");
    public final jv B;
    public final j9 C;
    public final p51.p D;
    public final q14.c F;
    public final g12.j G;
    public final j11.c7 H;
    public final g62.c J;
    public final g73.b K;
    public final p93.d1 L = p93.v.D(p52.bc_.CF);

    public m5(jv jvVar, j9 j9Var, p51.p pVar, q14.c cVar, g12.j jVar, j11.c7 c7Var, g62.c cVar2, g73.b bVar) {
        this.B = jvVar;
        this.C = j9Var;
        this.D = pVar;
        this.F = cVar;
        this.G = jVar;
        this.H = c7Var;
        this.J = cVar2;
        this.K = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0025 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:6:0x0023 -> B:8:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object C(p92.p r5, java.lang.String r6, i97.vk r7) {
        /*
            java.lang.Object r2 = r7.CG
            p51.j.F(r2)
            boolean r0 = r7.CH
            if (r0 == 0) goto L16
            java.lang.Object r6 = r7.CK
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r7.CJ
            p92.p r5 = (p92.p) r5
            p92.t r2 = (p92.t) r2
            java.lang.Object r0 = r2.B
            goto L26
        L16:
            r7.CJ = r5
            r7.CK = r6
            r0 = 1
            r7.CH = r0
            java.lang.Object r0 = r5.C(r7)
            p59.b r1 = p59.b.CF
            if (r0 != r1) goto L26
            return r1
        L26:
            java.lang.Object r2 = p92.t.C(r0)
            j10.mg r2 = (j10.mg) r2
            if (r2 == 0) goto L94
            boolean r4 = r2 instanceof j10.m9
            if (r4 == 0) goto L46
            j10.m9 r2 = (j10.m9) r2
            j18.cc3 r3 = r2.B38()
            java.lang.String r0 = r2.Z()
            java.lang.String r1 = "worker"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != 0) goto L6a
        L44:
            r3 = 0
            goto L6a
        L46:
            boolean r0 = r2 instanceof j10.mc
            if (r0 == 0) goto L51
            j10.mc r2 = (j10.mc) r2
            j18.cc3 r3 = r2.B38()
            goto L6a
        L51:
            j10.md r0 = j10.md.CH
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L44
            boolean r0 = r2 instanceof j10.mb
            if (r0 != 0) goto L44
            boolean r0 = r2 instanceof j10.mf
            if (r0 != 0) goto L44
            boolean r0 = r2 instanceof j10.m8
            if (r0 != 0) goto L44
            o80.k.X()
            r0 = 0
            return r0
        L6a:
            boolean r0 = r3 instanceof j18.cc0
            if (r0 == 0) goto L72
            j18.cc0 r3 = (j18.cc0) r3
            goto L73
        L72:
            r3 = 0
        L73:
            if (r3 == 0) goto L16
            j18.cc0$b r2 = r3.C()
            if (r2 == 0) goto L16
            java.lang.String r0 = r2.B40()
            boolean r0 = p70.q.H(r0, r6)
            if (r0 != 0) goto L86
            r2 = 0
        L86:
            if (r2 == 0) goto L16
            java.lang.Boolean r0 = r3.D()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto L97
        L94:
            j10.lv r0 = j10.lv.CH
            return r0
        L97:
            j10.lw r0 = new j10.lw
            r0.<init>(r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.m5.C(p92.p, java.lang.String, i97.vk):java.lang.Object");
    }

    public static boolean L(cc3 cc3Var) {
        if (!(cc3Var instanceof cf6)) {
            return false;
        }
        cf6 cf6Var = (cf6) cc3Var;
        return p70.q.H(cf6Var.D(), "init") && cf6Var.F() && cf6Var.B() == null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    public final Object B(lx lxVar, lz lzVar) {
        d10 d10Var;
        q14.n nVarB41;
        Object objD = lzVar.CG;
        p51.j.F(objD);
        if (lzVar.CJ) {
            d10Var = (d10) objD;
            if (d10Var != null) {
                return new bl6(d10Var);
            }
        } else {
            if (p70.q.H(lxVar, lv.CH)) {
                return bl5.CH;
            }
            if (lxVar instanceof lt) {
                return new bl3(((lt) lxVar).C(), true);
            }
            if (!(lxVar instanceof lw)) {
                o80.k.X();
                return null;
            }
            cc0.b bVarB = ((lw) lxVar).B();
            if (!bVarB.B42()) {
                bVarB = null;
            }
            if (bVarB != null && (nVarB41 = bVarB.B41()) != null) {
                g51.n nVarC5 = i93.p.C5();
                lzVar.CJ = true;
                objD = D(nVarB41, nVarC5, "SessionFileContent", new vk(this, lzVar, (byte) 13));
                p59.b bVar = p59.b.CF;
                if (objD == bVar) {
                    return bVar;
                }
                d10Var = (d10) objD;
                if (d10Var != null) {
                    return new bl6(d10Var);
                }
            }
        }
        return new bl3(null);
    }

    public final Object D(q14.n nVar, g51.n nVar2, String str, vk vkVar) {
        Object obj = vkVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (vkVar.CH) {
                p51.j.F(obj);
                return obj;
            }
            p51.j.F(obj);
            p90.b4 b4Var = this.G.getDefault();
            i98.dq dqVar = new i98.dq(this, nVar2, nVar, (byte) 4);
            vkVar.CJ = str;
            vkVar.CH = true;
            Object objBX = p90.b9.BX(b4Var, dqVar, vkVar);
            return objBX == bVar ? bVar : objBX;
        } catch (IllegalArgumentException e) {
            c92.h hVar = c92.k.B;
            c92.k.B(c92.j.CJ, str, p70.b8.B(e.getClass()).D());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        if (r3 == r10) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(java.lang.String r12, java.lang.String r13, java.lang.String r14, j08.r r15) {
        /*
            r11 = this;
            java.lang.Object r3 = r15.CH
            p51.j.F(r3)
            byte r0 = r15.CJ
            g12.j r4 = r11.G
            p59.b r10 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L1e
            if (r0 == r1) goto L15
            java.lang.Object r6 = r15.CL
            d27.f r6 = (d27.f) r6
            goto L7e
        L15:
            java.lang.Object r14 = r15.CK
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r13 = r15.CG
            java.lang.String r13 = (java.lang.String) r13
            goto L42
        L1e:
            i97.xd r7 = new i97.xd
            r0 = 24
            r7.<init>(r11, r0)
            i98.b8 r8 = new i98.b8
            r0 = 16
            r8.<init>(r13, r0)
            r15.CG = r13
            r15.CK = r14
            r15.CJ = r1
            j10.jv r0 = r11.B
            q14.c r3 = r11.F
            j11.c7 r5 = r11.H
            r1 = r12
            r2 = r14
            r9 = r15
            r6 = 1
            java.lang.Object r3 = i93.b3.X(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r3 == r10) goto L7d
        L42:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            r8 = 0
            if (r0 == r1) goto L88
            if (r0 == 0) goto L4f
            return r3
        L4f:
            r6 = r3
            d27.f r6 = (d27.f) r6
            java.lang.Object r2 = r6.CG
            j10.x r2 = (j10.x) r2
            if (r2 != 0) goto L60
            d27.f r0 = new d27.f
            int r1 = r6.CF
            r0.<init>(r1, r8)
            return r0
        L60:
            p90.b4 r7 = r4.getDefault()
            f36.v6 r0 = new f36.v6
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = 15
            r0.<init>(r1, r2, r3, r4, r5)
            r15.CG = r8
            r15.CK = r8
            r15.CL = r6
            r1 = 2
            r15.CJ = r1
            java.lang.Object r3 = p90.b9.BX(r7, r0, r15)
            if (r3 != r10) goto L7e
        L7d:
            return r10
        L7e:
            j10.fw r3 = (j10.fw) r3
            d27.f r0 = new d27.f
            int r1 = r6.CF
            r0.<init>(r1, r3)
            return r0
        L88:
            o80.k.X()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.m5.F(java.lang.String, java.lang.String, java.lang.String, j08.r):java.lang.Object");
    }

    public final Object G(String str, lz lzVar) {
        cf6 cf6Var;
        Object objD = lzVar.CG;
        p51.j.F(objD);
        if (!lzVar.CJ) {
            l lVar = new l(this, (byte) 10);
            if (!((j11.bk) this.H).D()) {
                lVar = null;
            }
            fq fqVar = new fq(this.F, (p69.g) lVar, false, false, M, 44);
            String strC1 = j77.z.C1(str);
            lzVar.CJ = true;
            objD = jv.D(this.B, strC1, null, "desc", 1000, fqVar, lzVar);
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        fp fpVar = (fp) d27.n.Z((d27.g) objD);
        if (fpVar == null) {
            return null;
        }
        Iterator it = fpVar.C().iterator();
        do {
            cf6Var = null;
            if (!it.hasNext()) {
                break;
            }
            Object objB = ((fn) it.next()).B();
            if (objB instanceof p51.l) {
                objB = null;
            }
            cf6Var = objB instanceof cf6 ? (cf6) objB : null;
            if (cf6Var == null || !L(cf6Var)) {
                cf6Var = null;
            }
        } while (cf6Var == null);
        boolean z = true;
        if (cf6Var != null) {
            List listC = cf6Var.C();
            if (listC == null) {
                listC = p52.b9.CF;
            }
            if (!listC.contains("read_file_live_reply_v1")) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (r3 == r9) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(java.lang.String r11, j10.fw r12, i97.k2 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.m5.H(java.lang.String, j10.fw, i97.k2):java.lang.Object");
    }

    public final Object J(String str, dm2 dm2Var, String str2, lz lzVar) {
        Object objF = lzVar.CG;
        try {
            if (lzVar.CJ) {
                p51.j.F(objF);
            } else {
                p51.j.F(objF);
                j9 j9Var = this.C;
                List listS = p52.v.S(dm2Var);
                lzVar.CJ = true;
                objF = j9Var.F(str, listS, str2, lzVar);
                p59.b bVar = p59.b.CF;
                if (objF == bVar) {
                    return bVar;
                }
            }
            return (d27.g) objF;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            return new d27.c(e14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x012d  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0125, code lost:
    
        if (r2 == r7) goto L37;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x00d5, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(java.lang.String r11, java.lang.String r12, j18.bl1 r13, int r14, boolean r15, boolean r16, boolean r17, p69.j r18, j10.m0 r19) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.m5.K(java.lang.String, java.lang.String, j18.bl1, int, boolean, boolean, boolean, p69.j, j10.m0):java.lang.Object");
    }

    public final Object M(String str, fw fwVar, int i, lz lzVar) throws Throwable {
        Object objN = lzVar.CG;
        p51.j.F(objN);
        if (!lzVar.CJ) {
            String strB40 = fwVar.B41().B40();
            if (strB40 == null) {
                return null;
            }
            if (!fwVar.B39() || d37.b5.B5(str, (Set) this.L.getValue())) {
                strB40 = null;
            }
            if (strB40 == null) {
                return null;
            }
            long jB38 = fwVar.B38();
            m3 m3Var = new m3(strB40, i, this, str);
            lzVar.CJ = true;
            objN = N(str, jB38, null, 45000L, m3Var, new c09(this, lzVar, (byte) 1));
            p59.b bVar = p59.b.CF;
            if (objN == bVar) {
                return bVar;
            }
        }
        bl7 bl7Var = (bl7) objN;
        return bl7Var == null ? bl5.CH : bl7Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c1, code lost:
    
        if (r3 == r11) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [j10.m7] */
    /* JADX WARN: Type inference failed for: r1v4, types: [p69.j] */
    /* JADX WARN: Type inference failed for: r6v1, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, p92.k] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, p92.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r8v3, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r8v5, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r8v7, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(java.lang.String r11, long r12, java.lang.String r14, long r15, p69.j r17, d98.c09 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.m5.N(java.lang.String, long, java.lang.String, long, p69.j, d98.c09):java.lang.Object");
    }
}
