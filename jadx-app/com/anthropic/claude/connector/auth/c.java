package com.anthropic.claude.connector.auth;

import android.content.Context;
import b06.f;
import b7.m;
import c68.b1;
import c70.nc;
import c72.bb;
import c72.bf;
import c72.bs;
import c72.bt;
import c72.bv;
import c72.c1;
import c72.c3;
import com.anthropic.claude.core.telemetry.SilentException;
import d08.bq;
import d08.c6;
import d08.ck;
import d2.fn;
import d38.gt;
import d54.ss;
import d55.jz;
import d98.d28;
import e32.gf;
import e36.b9;
import e92.gs;
import f04.f0;
import f04.f2;
import f04.fs;
import f33.cb2;
import f41.cd;
import f41.d2;
import f41.k7;
import f41.kn;
import f44.q2;
import f49.j;
import f49.p;
import f52.b2;
import f52.b3;
import f52.b7;
import f52.b8;
import f52.bj;
import f52.bn;
import f52.bp;
import f52.c0;
import f52.c2;
import f52.c5;
import f52.h;
import f52.l;
import f52.s;
import f52.t;
import f52.w;
import g12.z;
import g66.bg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k08.bk;
import k32.cz;
import m90.jk;
import p69.g;
import p70.q;
import p90.bd;
import p90.c7;
import p90.cr;
import p90.cx;
import p92.k;
import p93.cf;
import p93.d1;
import p93.v;
import q00.d;
import z9.x;

/* JADX INFO: loaded from: classes.dex */
public final class c implements bp {
    public final b1 B;
    public final cf B0;
    public final k B1;
    public final d1 B2;
    public final cf B3;
    public final d1 B4;
    public f B5;
    public c0 B6;
    public boolean B7;
    public p51.k B8;
    public boolean B9;
    public cx BB;
    public cx BC;
    public c0 BD;
    public String BF;
    public p51.k BG;
    public final bb C;
    public final d08.bb D;
    public final bk F;
    public final bg G;
    public final z H;
    public final h J;
    public final b7 K;
    public final f52.bb L;
    public final j M;
    public final g62.c N;
    public final g73.b P;
    public final g12.j Q;
    public final bn R;
    public final bq S;
    public final p T;
    public final c2 V;
    public final d W = new d();
    public final d1 X = v.D(p52.bb.CF);
    public final d1 Z;

    public c(b1 b1Var, bb bbVar, d08.bb bbVar2, bk bkVar, bg bgVar, z zVar, h hVar, b7 b7Var, f52.bb bbVar3, j jVar, g62.c cVar, g73.b bVar, g12.j jVar2, bn bnVar, bq bqVar, p pVar, c2 c2Var) {
        this.B = b1Var;
        this.C = bbVar;
        this.D = bbVar2;
        this.F = bkVar;
        this.G = bgVar;
        this.H = zVar;
        this.J = hVar;
        this.K = b7Var;
        this.L = bbVar3;
        this.M = jVar;
        this.N = cVar;
        this.P = bVar;
        this.Q = jVar2;
        this.R = bnVar;
        this.S = bqVar;
        this.T = pVar;
        this.V = c2Var;
        d1 d1VarD = v.D(null);
        this.Z = d1VarD;
        this.B0 = v.G(d1VarD);
        this.B1 = f89.p.L(1);
        d1 d1VarD2 = v.D(null);
        this.B2 = d1VarD2;
        this.B3 = v.G(d1VarD2);
        this.B4 = v.D(null);
    }

    public static Object BB(c cVar, k09.c2 c2Var, Context context, b8 b8Var, String str, boolean z, g gVar, g74.b1 b1Var, c5 c5Var, p58.f fVar, int i) {
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            gVar = null;
        }
        if ((i & 128) != 0) {
            c5Var = null;
        }
        cVar.getClass();
        return cVar.B9(c2Var, context, b8Var, str, z, gVar, b1Var, c5Var, new f52.b1(cVar, fVar));
    }

    public static Object BD(c cVar, String str, Context context, String str2, String str3, b8 b8Var, String str4, String str5, boolean z, boolean z8, boolean z10, boolean z11, g gVar, g74.b1 b1Var, p69.b bVar, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        if ((i & 512) != 0) {
            z10 = true;
        }
        if ((i & 1024) != 0) {
            z11 = false;
        }
        if ((i & 2048) != 0) {
            gVar = null;
        }
        if ((i & 4096) != 0) {
            b1Var = null;
        }
        if ((i & 8192) != 0) {
            bVar = new m((byte) 27);
        }
        return cVar.BC(str, context, str2, str3, b8Var, str4, str5, z, z8, z10, z11, gVar, b1Var, bVar, new b2(cVar, fVar));
    }

    public static /* synthetic */ void BL(c cVar, String str, String str2, int i, String str3, c72.c2 c2Var, int i24) {
        if ((i24 & 4) != 0) {
            i = 0;
        }
        if ((i24 & 8) != 0) {
            str3 = null;
        }
        if ((i24 & 16) != 0) {
            c2Var = null;
        }
        cVar.BK(str, str2, i, str3, c2Var);
    }

    public static Object C(c cVar, String str, Context context, x xVar, b8 b8Var, String str2, String str3, boolean z, gf gfVar, b9 b9Var, p58.f fVar, int i) {
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        p69.b c3Var = gfVar;
        if ((i & 256) != 0) {
            c3Var = new c3((byte) 16);
        }
        p69.b mVar = b9Var;
        if ((i & 512) != 0) {
            mVar = new m((byte) 27);
        }
        cVar.getClass();
        t tVar = new t(cVar, fVar);
        return cVar.B(str, context, xVar, b8Var, str2, str3, z, true, c3Var, mVar, tVar);
    }

    public static Object L(c cVar, d08.x xVar, Context context, b8 b8Var, jz jzVar, g gVar, g74.b1 b1Var, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            b8Var = b8.Directory;
        }
        if ((i & 8) != 0) {
            jzVar = null;
        }
        cVar.getClass();
        return cVar.K(xVar, context, b8Var, jzVar, gVar, b1Var, new w(cVar, fVar, (byte) 0));
    }

    public static Object T(String str, String str2, d27.b bVar, cb2 cb2Var) {
        Object objB5 = cb2Var.CH;
        p51.j.F(objB5);
        if (cb2Var.CJ) {
            bVar = (d27.b) cb2Var.CL;
            str2 = (String) cb2Var.CK;
            str = (String) cb2Var.CG;
        } else {
            if (q.H(bVar.CG.D(), "mcp_additional_install_same_account")) {
                return new f52.c(str, bVar);
            }
            com.anthropic.claude.api.errors.b bVar2 = bVar.CG;
            cb2Var.CG = str;
            cb2Var.CK = str2;
            cb2Var.CL = bVar;
            cb2Var.CJ = true;
            objB5 = f2.B5(bVar2);
            Object obj = p59.b.CF;
            if (objB5 == obj) {
                return obj;
            }
        }
        String str3 = (String) objB5;
        if (str3 != null) {
            return new f52.b(16, str, str3, str2);
        }
        String strB = bVar.CG.B();
        if (strB != null) {
            return new f52.b(20, str, strB, str2);
        }
        return null;
    }

    public static int V(McpAuthException mcpAuthException) {
        int iW = f52.f.W(mcpAuthException);
        if (iW == -1) {
            o80.k.X();
            return 0;
        }
        if (iW == 0 || iW == 1) {
            return 0;
        }
        if (iW == 2) {
            return 2;
        }
        if (iW != 3) {
            return iW != 4 ? 6 : 5;
        }
        return 4;
    }

    public static String W(McpAuthException mcpAuthException) {
        int iF = f52.f.F(mcpAuthException);
        if (iF == -1) {
            o80.k.X();
            return null;
        }
        if (iF != 0) {
            return (iF == 1 || iF == 2) ? "start_error" : "end_error";
        }
        return "cancelled";
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007d, code lost:
    
        if (p90.b9.T(r0, r15) == r1) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.lang.String r5, android.content.Context r6, z9.x r7, f52.b8 r8, java.lang.String r9, java.lang.String r10, boolean r11, boolean r12, p69.b r13, p69.b r14, f52.t r15) {
        /*
            r4 = this;
            r3 = r15
            java.lang.Object r15 = r15.K0
            byte r0 = r3.K2
            p59.b r1 = p59.b.CF
            if (r0 == 0) goto L2e
            boolean r12 = r3.JZ
            r2 = 1
            if (r0 == r2) goto L16
            q00.b r2 = r3.CP
            p51.j.F(r15)     // Catch: java.lang.Throwable -> L14
            goto L80
        L14:
            r0 = move-exception
            goto L87
        L16:
            boolean r11 = r3.JX
            q00.b r2 = r3.CP
            p69.b r14 = r3.CN
            p69.b r13 = r3.CM
            java.lang.String r10 = r3.CL
            java.lang.String r9 = r3.CK
            f52.b8 r8 = r3.CJ
            z9.x r7 = r3.CH
            android.content.Context r6 = r3.CG
            java.lang.String r5 = r3.CF
            p51.j.F(r15)
            goto L53
        L2e:
            p51.j.F(r15)
            r3.CF = r5
            r3.CG = r6
            r3.CH = r7
            r3.CJ = r8
            r3.CK = r9
            r3.CL = r10
            r3.CM = r13
            r3.CN = r14
            q00.d r2 = r4.W
            r3.CP = r2
            r3.JX = r11
            r3.JZ = r12
            r0 = 1
            r3.K2 = r0
            r0 = 0
            java.lang.Object r0 = r2.B(r0, r3)
            if (r0 == r1) goto L7f
        L53:
            com.anthropic.claude.connector.auth.b r0 = new com.anthropic.claude.connector.auth.b     // Catch: java.lang.Throwable -> L14
            r15 = r13
            r13 = r14
            r14 = r7
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L14
            r4 = 0
            r3.CF = r4     // Catch: java.lang.Throwable -> L14
            r3.CG = r4     // Catch: java.lang.Throwable -> L14
            r3.CH = r4     // Catch: java.lang.Throwable -> L14
            r3.CJ = r4     // Catch: java.lang.Throwable -> L14
            r3.CK = r4     // Catch: java.lang.Throwable -> L14
            r3.CL = r4     // Catch: java.lang.Throwable -> L14
            r3.CM = r4     // Catch: java.lang.Throwable -> L14
            r3.CN = r4     // Catch: java.lang.Throwable -> L14
            r3.CP = r2     // Catch: java.lang.Throwable -> L14
            r3.JX = r11     // Catch: java.lang.Throwable -> L14
            r3.JZ = r12     // Catch: java.lang.Throwable -> L14
            r4 = 2
            r3.K2 = r4     // Catch: java.lang.Throwable -> L14
            java.lang.Object r3 = p90.b9.T(r0, r3)     // Catch: java.lang.Throwable -> L14
            if (r3 != r1) goto L80
        L7f:
            return r1
        L80:
            p51.b2 r0 = p51.b2.B     // Catch: java.lang.Throwable -> L14
            r1 = 0
            r2.S(r1)
            return r0
        L87:
            r1 = 0
            r2.S(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.B(java.lang.String, android.content.Context, z9.x, f52.b8, java.lang.String, java.lang.String, boolean, boolean, p69.b, p69.b, f52.t):java.lang.Object");
    }

    public final boolean B0() {
        g21.k kVar = this.M.B;
        f49.g.C.getClass();
        return !g21.p.N(kVar, f49.g.S());
    }

    public final void B1(f52.p pVar, String str, boolean z, g gVar) {
        boolean z8 = pVar instanceof l;
        if (z8) {
            BL(this, str, "cancelled", 0, null, b3.G, 12);
        }
        F();
        if (!z8 || gVar == null) {
            return;
        }
        gVar.invoke(new f52.bk(z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (((p90.c7) r3).C6(r9) == r4) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B2(java.lang.String r7, p69.g r8, f34.m9 r9) {
        /*
            r6 = this;
            java.lang.Object r3 = r9.CH
            byte r0 = r9.CJ
            f52.bf r5 = f52.bf.CH
            p59.b r4 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L1b
            java.lang.Object r8 = r9.CG
            p69.g r8 = (p69.g) r8
            if (r0 == r1) goto L17
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L15
            goto L3d
        L15:
            r0 = move-exception
            goto L45
        L17:
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L15
            goto L2f
        L1b:
            p51.j.F(r3)
            r9.CG = r8     // Catch: java.lang.Throwable -> L15
            r9.CJ = r1     // Catch: java.lang.Throwable -> L15
            d71.l r0 = new d71.l     // Catch: java.lang.Throwable -> L15
            r2 = 8
            r0.<init>(r6, r9, r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r3 = r6.BJ(r7, r1, r0)     // Catch: java.lang.Throwable -> L15
            if (r3 == r4) goto L3c
        L2f:
            p90.c7 r3 = (p90.c7) r3     // Catch: java.lang.Throwable -> L15
            r9.CG = r8     // Catch: java.lang.Throwable -> L15
            r0 = 2
            r9.CJ = r0     // Catch: java.lang.Throwable -> L15
            java.lang.Object r9 = r3.C6(r9)     // Catch: java.lang.Throwable -> L15
            if (r9 != r4) goto L3d
        L3c:
            return r4
        L3d:
            if (r8 == 0) goto L42
            r8.invoke(r5)
        L42:
            p51.b2 r0 = p51.b2.B
            return r0
        L45:
            if (r8 == 0) goto L4a
            r8.invoke(r5)
        L4a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.B2(java.lang.String, p69.g, f34.m9):java.lang.Object");
    }

    public final Object B3(s sVar, f52.z zVar) {
        c6 c6VarJ;
        p51.j.F(zVar.CH);
        if (zVar.CK) {
            sVar = zVar.CG;
        } else {
            bd bdVarD = sVar.D();
            zVar.CG = sVar;
            zVar.CK = true;
            Object objB = bdVarD.B(zVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        boolean z = false;
        if (sVar.K() && (c6VarJ = this.F.J(sVar.F())) != null && fs.BP(c6VarJ)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final Object B4(String str, String str2, boolean z, g gVar, g74.b1 b1Var, d28 d28Var) {
        c0 c0Var;
        p51.j.F(d28Var.CG);
        if (d28Var.CJ) {
            z = d28Var.CH;
            c0Var = (c0) d28Var.CM;
            b1Var = (g74.b1) d28Var.CL;
            gVar = (g) d28Var.CK;
        } else {
            f fVar = this.B5;
            if (fVar != null) {
                if (q.H(fVar.B7(), b1Var)) {
                    fVar = null;
                }
                if (fVar != null) {
                    BL(this, fVar.B6().B38(), "cancelled", 0, null, new bt("other_window"), 12);
                    g gVarB5 = fVar.B5();
                    if (gVarB5 != null) {
                        gVarB5.invoke(new f52.bk(fVar.B2()));
                    }
                }
            }
            f fVar2 = this.B5;
            if (fVar2 != null) {
                if (q.H(fVar2.B7(), b1Var)) {
                    BM(fVar2);
                }
                this.V.B(fVar2.B6().B40());
            }
            c0Var = new c0(0, this.N.D(), str, str2);
            this.B5 = null;
            this.B6 = null;
            this.B7 = true;
            p58.k kVarC9 = jk.C9(cr.CG, this.Q.C());
            cd cdVar = new cd((Object) this, (Object) c0Var, (byte) 10);
            d28Var.CK = gVar;
            d28Var.CL = b1Var;
            d28Var.CM = c0Var;
            d28Var.CH = z;
            d28Var.CJ = true;
            Object objBX = p90.b9.BX(kVarC9, cdVar, d28Var);
            p59.b bVar = p59.b.CF;
            if (objBX == bVar) {
                return bVar;
            }
        }
        byte b = 12;
        this.B5 = new f(b, c0Var, gVar, b1Var, z);
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0051, code lost:
    
        if (r4 == r6) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B5(f41.d2 r9) {
        /*
            r8 = this;
            java.lang.Object r4 = r9.CG
            p51.j.F(r4)
            byte r0 = r9.CH
            p59.b r6 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto L17
            if (r0 == r2) goto L2c
            java.lang.Object r5 = r9.CK
            k32.cz r5 = (k32.cz) r5
            java.lang.Object r3 = r9.CJ
            f52.c0 r3 = (f52.c0) r3
            goto L54
        L17:
            g12.j r0 = r8.Q
            p90.b4 r0 = r0.C()
            f19.d8 r1 = new f19.d8
            r3 = 22
            r1.<init>(r8, r3)
            r9.CH = r2
            java.lang.Object r4 = p90.b9.BX(r0, r1, r9)
            if (r4 == r6) goto L53
        L2c:
            r3 = r4
            f52.c0 r3 = (f52.c0) r3
            r7 = 0
            if (r3 == 0) goto L59
            java.lang.String r0 = r3.B38()
            k32.cz r5 = new k32.cz
            r5.<init>(r0)
            java.lang.String r4 = r3.B40()
            r9.CJ = r3
            r9.CK = r5
            r0 = 2
            r9.CH = r0
            f52.c1 r0 = new f52.c1
            f52.c2 r1 = r8.V
            r0.<init>(r1, r9, r7)
            java.lang.Object r4 = r1.D(r4, r0)
            if (r4 != r6) goto L54
        L53:
            return r6
        L54:
            p51.k r7 = new p51.k
            r7.<init>(r5, r4)
        L59:
            boolean r0 = r8.B7
            p51.b2 r4 = p51.b2.B
            if (r0 != 0) goto L78
            r8.B7 = r2
            r8.B8 = r7
            if (r3 == 0) goto L6c
            boolean r0 = r8.Z(r3)
            r1 = r3
            if (r0 == 0) goto L6d
        L6c:
            r1 = 0
        L6d:
            r8.B6 = r1
            if (r3 == 0) goto L78
            if (r1 != 0) goto L78
            f52.b7 r8 = r8.K
            r8.B()
        L78:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.B5(f41.d2):java.lang.Object");
    }

    public final Object B6(String str, String str2, d2 d2Var) {
        p51.j.F(d2Var.CG);
        byte b = d2Var.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (!B0()) {
                if (!this.B7) {
                    d2Var.CK = str;
                    d2Var.CJ = str2;
                    d2Var.CH = (byte) 1;
                    if (B5(new d2(this, d2Var, (byte) 7)) != bVar) {
                    }
                    return bVar;
                }
            }
            return b2Var;
        }
        str2 = (String) d2Var.CJ;
        str = (String) d2Var.CK;
        if (b != 1) {
            return b2Var;
        }
        c0 c0VarQ = Q();
        if (c0VarQ == null || q.H(c0VarQ.B38(), str)) {
            this.B9 = true;
            p58.k kVarC9 = jk.C9(cr.CG, this.Q.C());
            k7 k7Var = new k7((Object) this, (Object) str, (Object) str2, (byte) 2);
            d2Var.CK = null;
            d2Var.CJ = null;
            d2Var.CH = (byte) 2;
            if (p90.b9.BX(kVarC9, k7Var, d2Var) == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public final void B7(McpAuthException mcpAuthException, String str, String str2, g gVar) {
        s sVarB8;
        if (!(mcpAuthException instanceof McpAuthException.Cancelled) || ((McpAuthException.Cancelled) mcpAuthException).C() || (sVarB8 = B8(str)) == null) {
            return;
        }
        p90.b9.BF(this.H, null, 0, new kn((Object) this, (Object) sVarB8, str2, (Object) gVar, (byte) 7), 3);
    }

    public final s B8(String str) {
        s sVar = (s) ((Map) this.X.getValue()).get(new cz(str));
        if (sVar == null) {
            return null;
        }
        c6 c6VarJ = this.F.J(str);
        if (c6VarJ != null ? q.H(c6VarJ.G, Boolean.TRUE) : false) {
            return null;
        }
        if (c6VarJ != null && c6VarJ.B3) {
            return null;
        }
        p pVar = this.T;
        if (pVar.C == null) {
            return null;
        }
        g21.k kVar = pVar.B.B;
        f49.g.C.getClass();
        if (g21.p.C(kVar, f49.g.X())) {
            return sVar;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c0 A[Catch: all -> 0x0030, TryCatch #6 {all -> 0x0030, blocks: (B:8:0x002b, B:60:0x0167, B:93:0x01aa, B:95:0x01af, B:99:0x01bc, B:101:0x01c0, B:103:0x01c7, B:102:0x01c4, B:15:0x0044), top: B:112:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01c4 A[Catch: all -> 0x0030, TryCatch #6 {all -> 0x0030, blocks: (B:8:0x002b, B:60:0x0167, B:93:0x01aa, B:95:0x01af, B:99:0x01bc, B:101:0x01c0, B:103:0x01c7, B:102:0x01c4, B:15:0x0044), top: B:112:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x010d A[Catch: all -> 0x0123, CancellationException -> 0x016c, TRY_LEAVE, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0129 A[Catch: all -> 0x0123, CancellationException -> 0x016c, TRY_ENTER, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0135 A[Catch: all -> 0x0123, CancellationException -> 0x016c, TRY_LEAVE, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016e A[Catch: all -> 0x0123, CancellationException -> 0x017b, TRY_ENTER, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:73:0x017d A[Catch: all -> 0x0123, CancellationException -> 0x017b, TRY_ENTER, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0182 A[Catch: all -> 0x0123, CancellationException -> 0x017b, TRY_LEAVE, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195 A[Catch: all -> 0x0123, CancellationException -> 0x017b, TRY_ENTER, TryCatch #1 {all -> 0x0123, blocks: (B:43:0x00fe, B:46:0x010d, B:48:0x0119, B:54:0x0129, B:56:0x0135, B:66:0x016e, B:68:0x0174, B:73:0x017d, B:75:0x0182, B:80:0x0195, B:81:0x019a), top: B:106:0x00fe }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01bc A[Catch: all -> 0x0030, TryCatch #6 {all -> 0x0030, blocks: (B:8:0x002b, B:60:0x0167, B:93:0x01aa, B:95:0x01af, B:99:0x01bc, B:101:0x01c0, B:103:0x01c7, B:102:0x01c4, B:15:0x0044), top: B:112:0x0015 }] */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0163, code lost:
    
        if (B2(r3, r14, new f34.m9(r32, r41, 11)) == r6) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B9(k09.c2 r33, android.content.Context r34, f52.b8 r35, java.lang.String r36, boolean r37, p69.g r38, g74.b1 r39, f52.c5 r40, f52.b1 r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.B9(k09.c2, android.content.Context, f52.b8, java.lang.String, boolean, p69.g, g74.b1, f52.c5, f52.b1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x03cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x03cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:108:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:110:0x0407  */
    /* JADX WARN: Code duplicated, block: B:112:0x040d  */
    /* JADX WARN: Code duplicated, block: B:113:0x040f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x054d A[Catch: CancellationException -> 0x071f, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x071f, blocks: (B:157:0x053a, B:159:0x054d), top: B:300:0x053a }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0557 A[DONT_INVERT, PHI: r1 r2 r3 r4 r7 r10 r11 r12 r14 r15 r16 r17 r18 r20 r21 r23 r24 r28 r41 r42
      0x0557: PHI (r1v33 ??) = (r1v30 ??), (r1v56 ??) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r2v13 java.lang.String) = (r2v10 java.lang.String), (r2v14 java.lang.String) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r3v15 android.content.Context) = (r3v12 android.content.Context), (r3v16 android.content.Context) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r4v29 ??) = (r4v41 ??), (r4v42 ??) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r7v13 java.lang.String) = (r7v10 java.lang.String), (r7v14 java.lang.String) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r10v14 f52.b8) = (r10v11 f52.b8), (r10v16 f52.b8) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r11v10 java.lang.String) = (r11v7 java.lang.String), (r11v11 java.lang.String) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r12v17 java.lang.String) = (r12v13 java.lang.String), (r12v19 java.lang.String) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r14v12 f52.s) = (r14v9 f52.s), (r14v13 f52.s) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r15v12 d27.g) = (r15v8 d27.g), (r15v14 d27.g) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r16v25 ??) = (r16v22 ??), (r16v30 ??) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r17v10 boolean) = (r17v7 boolean), (r17v11 boolean) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r18v10 f52.b8) = (r18v6 f52.b8), (r18v11 f52.b8) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r20v7 f52.b6) = (r20v4 f52.b6), (r20v9 f52.b6) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r21v7 java.lang.String) = (r21v4 java.lang.String), (r21v9 java.lang.String) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r23v8 boolean) = (r23v5 boolean), (r23v9 boolean) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r24v8 boolean) = (r24v5 boolean), (r24v9 boolean) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r28v8 boolean) = (r28v5 boolean), (r28v9 boolean) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r41v8 p69.g) = (r41v5 p69.g), (r41v9 p69.g) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]
      0x0557: PHI (r42v8 g74.b1) = (r42v5 g74.b1), (r42v9 g74.b1) binds: [B:161:0x0555, B:18:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x0633 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0695  */
    /* JADX WARN: Code duplicated, block: B:210:0x0699 A[Catch: Exception -> 0x069e, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x069e, blocks: (B:210:0x0699, B:214:0x06a0), top: B:320:0x0697 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x06a0 A[Catch: Exception -> 0x069e, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x069e, blocks: (B:210:0x0699, B:214:0x06a0), top: B:320:0x0697 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x06cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:225:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:227:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:231:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:233:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:234:0x0700  */
    /* JADX WARN: Code duplicated, block: B:237:0x0709 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x0711  */
    /* JADX WARN: Code duplicated, block: B:249:0x0728  */
    /* JADX WARN: Code duplicated, block: B:252:0x0733 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:255:0x073d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0761  */
    /* JADX WARN: Code duplicated, block: B:275:0x076c  */
    /* JADX WARN: Code duplicated, block: B:283:0x077f  */
    /* JADX WARN: Code duplicated, block: B:286:0x078e  */
    /* JADX WARN: Code duplicated, block: B:297:0x079d  */
    /* JADX WARN: Code duplicated, block: B:315:0x05d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x055e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x04ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0635 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0559 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x036f  */
    /* JADX WARN: Code duplicated, block: B:99:0x03c1 A[PHI: r1 r2 r3 r4 r5 r6 r7 r10 r11 r12 r14 r23 r24 r28 r39 r41 r42
      0x03c1: PHI (r1v6 ??) = (r1v59 ??), (r1v60 ??) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r2v3 p69.b) = (r2v1 p69.b), (r2v5 p69.b) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r3v3 android.content.Context) = (r3v1 android.content.Context), (r3v8 android.content.Context) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r4v11 boolean) = (r4v8 boolean), (r4v24 boolean) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r5v6 com.anthropic.claude.connector.auth.c) = (r5v4 com.anthropic.claude.connector.auth.c), (r5v16 com.anthropic.claude.connector.auth.c) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r6v11 java.lang.Object) = (r6v10 java.lang.Object), (r6v0 java.lang.Object) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r7v3 java.lang.String) = (r7v1 java.lang.String), (r7v4 java.lang.String) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r10v5 f52.b8) = (r10v3 f52.b8), (r10v6 f52.b8) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r11v3 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r12v4 f52.b8) = (r12v2 f52.b8), (r12v11 f52.b8) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r14v5 f52.s) = (r14v3 f52.s), (r14v6 f52.s) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r23v3 boolean) = (r23v1 boolean), (r23v4 boolean) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r24v3 boolean) = (r24v1 boolean), (r24v4 boolean) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r28v3 boolean) = (r28v1 boolean), (r28v4 boolean) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r39v5 java.lang.String) = (r39v2 java.lang.String), (r39v6 java.lang.String) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r41v3 p69.g) = (r41v1 p69.g), (r41v4 p69.g) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]
      0x03c1: PHI (r42v3 g74.b1) = (r42v1 g74.b1), (r42v4 g74.b1) binds: [B:98:0x03bf, B:41:0x025d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x04c0, code lost:
    
        if (r6 != r25) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x062a, code lost:
    
        if (B4(r11, r2, r28, r41, r42, new d98.d28(r29, r44, 2)) == r25) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0684, code lost:
    
        if (B6(r11, r2, new f41.d2(r29, r44, r6)) == r25) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0221, code lost:
    
        if (B4(r4, r5, r12, r0, r0, new d98.d28(r29, r44, 2)) != r25) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v145, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v152, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v171, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v30 */
    /* JADX WARN: Type inference failed for: r16v31 */
    /* JADX WARN: Type inference failed for: r16v36 */
    /* JADX WARN: Type inference failed for: r16v37 */
    /* JADX WARN: Type inference failed for: r16v38 */
    /* JADX WARN: Type inference failed for: r16v39 */
    /* JADX WARN: Type inference failed for: r16v40 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.anthropic.claude.connector.auth.c] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v40, types: [com.anthropic.claude.connector.auth.c] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [f52.c2] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BC(java.lang.String r30, android.content.Context r31, java.lang.String r32, java.lang.String r33, f52.b8 r34, java.lang.String r35, java.lang.String r36, boolean r37, boolean r38, boolean r39, boolean r40, p69.g r41, g74.b1 r42, p69.b r43, f52.b2 r44) throws com.anthropic.claude.connector.auth.McpAuthException.Cancelled {
        /*
            Method dump skipped, instruction units count: 1980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.BC(java.lang.String, android.content.Context, java.lang.String, java.lang.String, f52.b8, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, p69.g, g74.b1, p69.b, f52.b2):java.lang.Object");
    }

    public final void BF() {
        f fVar = this.B5;
        k09.c2 c2Var = null;
        if (fVar != null) {
            if (!B0()) {
                fVar = null;
            }
            if (fVar != null) {
                c2Var = new k09.c2(fVar.B6().B38(), 0);
            }
        }
        this.Z.Q(c2Var);
    }

    public final s BG(String str) {
        Object next;
        Iterator it = ((Map) this.X.getValue()).values().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!q.H(((s) next).G(), str));
        s sVar = (s) next;
        if (sVar == null) {
            return null;
        }
        sVar.L(null);
        return sVar;
    }

    public final void BH(b8 b8Var, String str) {
        if (p90.b9.BC(this.H)) {
            bf bfVarG = bb.G(this.C, c72.h.CONNECTOR_AUTH, null, null, null, null, 30);
            bfVarG.P(b8Var != null ? b8Var.B() : null);
            bfVarG.M(new bt(str));
        }
    }

    public final Object BJ(String str, boolean z, d71.l lVar) {
        Object objB1 = lVar.CH;
        p51.j.F(objB1);
        byte b = 1;
        if (lVar.CJ) {
            z = lVar.CG;
            str = (String) lVar.CK;
        } else {
            this.S.B(str, false);
            lVar.CK = str;
            lVar.CG = z;
            lVar.CJ = true;
            bk bkVar = this.F;
            objB1 = bkVar.B1(!z, new d38.k(bkVar, lVar, (byte) 3));
            p59.b bVar = p59.b.CF;
            if (objB1 == bVar) {
                return bVar;
            }
        }
        ((c7) objB1).BM(new q2(this, str, z, b));
        return objB1;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00cc  */
    public final void BK(String str, String str2, int i, String str3, c72.c2 c2Var) {
        String strB;
        String str4;
        z zVar = this.H;
        if (p90.b9.BC(zVar)) {
            c6 c6VarJ = this.F.J(str);
            if (c6VarJ == null || (strB = io.sentry.config.b.B2(c6VarJ)) == null) {
                strB = null;
                if (str3 != null) {
                    strB = ck.B(str3);
                }
            }
            c68.m.H(this.B, new c70.cf(str2, str, strB, i, (byte) 3));
            s sVar = (s) ((Map) this.X.getValue()).get(new cz(str));
            String strB2 = null;
            bf bfVarG = bb.G(this.C, c72.h.CONNECTOR_AUTH, null, null, null, null, 30);
            if (sVar != null) {
                b8 b8VarB = sVar.B();
                if (b8VarB != null) {
                    strB2 = b8VarB.B();
                }
            } else {
                p51.k kVar = this.B8;
                if (kVar != null) {
                    if (!q.H(((cz) kVar.CF).B, str)) {
                        kVar = null;
                    }
                    if (kVar != null) {
                        strB2 = (String) kVar.CG;
                    }
                }
            }
            bfVarG.P(strB2);
            bt btVar = b3.B;
            if (q.H(c2Var, btVar) && sVar != null) {
                if (sVar.J()) {
                    btVar = b3.C;
                }
                if (sVar.H()) {
                    p90.b9.BF(zVar, null, 0, new f29.g((Object) bfVarG, (Object) this, (Object) sVar, (Object) btVar, (byte) 18), 3);
                    return;
                } else {
                    bfVarG.M(btVar);
                    return;
                }
            }
            if (c2Var == null) {
                if (str2.equals("success")) {
                    c2Var = c1.CH;
                } else if (str2.equals("cancelled")) {
                    c2Var = bs.CH;
                } else {
                    if (i == 0) {
                        str4 = null;
                    } else {
                        int iX = fn.X(i);
                        if (iX == 3) {
                            str4 = "provider_error";
                        } else if (iX == 5) {
                            str4 = "api_error";
                        } else {
                            str4 = null;
                        }
                    }
                    c2Var = new bv(12, str4, false, i != 0 ? nc.B(i) : null);
                }
            }
            bfVarG.M(c2Var);
        }
    }

    public final void BM(f fVar) {
        s sVar = (s) ((Map) this.X.getValue()).get(new cz(fVar.B6().B38()));
        BH(sVar != null ? sVar.B() : null, "started_again");
    }

    public final Object BN(gs gsVar) {
        p51.j.F(gsVar.CG);
        if (!gsVar.CH && this.BD != null) {
            long j = b3.K;
            gsVar.CH = true;
            Object objW = p90.b9.W(j, gsVar);
            p59.b bVar = p59.b.CF;
            if (objW == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public final void D(String str) {
        d1 d1Var;
        Object value;
        String str2;
        do {
            d1Var = this.B2;
            value = d1Var.getValue();
            cz czVar = (cz) value;
            String str3 = czVar != null ? czVar.B : null;
            str2 = null;
            if (str3 != null) {
                cz czVar2 = new cz(str3);
                if (q.H(czVar2.B, str)) {
                    czVar2 = null;
                }
                if (czVar2 != null) {
                    str2 = czVar2.B;
                }
            }
        } while (!d1Var.P(value, str2 != null ? new cz(str2) : null));
    }

    public final void F() {
        f fVar = this.B5;
        if (fVar != null) {
            this.B5 = null;
            this.K.B();
            this.V.B(fVar.B6().B40());
        }
        this.Z.Q(null);
    }

    public final void G(g74.b1 b1Var) {
        f fVar;
        f fVar2 = this.B5;
        if (fVar2 != null && !q.H(fVar2.B7(), b1Var)) {
            BF();
            return;
        }
        cx cxVar = this.BC;
        if ((cxVar == null || !cxVar.F()) && (fVar = this.B5) != null) {
            BM(fVar);
        }
        F();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0171 A[Catch: all -> 0x0159, TryCatch #19 {all -> 0x0159, blocks: (B:87:0x014b, B:89:0x0156, B:92:0x015b, B:94:0x0162, B:96:0x0168, B:100:0x0171, B:101:0x017a, B:97:0x016b), top: B:143:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0106 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #2 {all -> 0x0126, blocks: (B:73:0x0100, B:75:0x0106), top: B:124:0x0100 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0135  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156 A[Catch: all -> 0x0159, TryCatch #19 {all -> 0x0159, blocks: (B:87:0x014b, B:89:0x0156, B:92:0x015b, B:94:0x0162, B:96:0x0168, B:100:0x0171, B:101:0x017a, B:97:0x016b), top: B:143:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0162 A[Catch: all -> 0x0159, TryCatch #19 {all -> 0x0159, blocks: (B:87:0x014b, B:89:0x0156, B:92:0x015b, B:94:0x0162, B:96:0x0168, B:100:0x0171, B:101:0x017a, B:97:0x016b), top: B:143:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0168 A[Catch: all -> 0x0159, TryCatch #19 {all -> 0x0159, blocks: (B:87:0x014b, B:89:0x0156, B:92:0x015b, B:94:0x0162, B:96:0x0168, B:100:0x0171, B:101:0x017a, B:97:0x016b), top: B:143:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:97:0x016b A[Catch: all -> 0x0159, TryCatch #19 {all -> 0x0159, blocks: (B:87:0x014b, B:89:0x0156, B:92:0x015b, B:94:0x0162, B:96:0x0168, B:100:0x0171, B:101:0x017a, B:97:0x016b), top: B:143:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:99:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e2, code lost:
    
        if (J(r16, r17, r18, r19, r20, true, r22, new d38.gw(r25, r27, 15)) == r5) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(f52.b4 r26, d51.bb r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.H(f52.b4, d51.bb):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (BJ(r8, r3, new d71.l(r7, r15, 8)) == r6) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.List r11, p69.b r12, boolean r13, p69.g r14, d38.gw r15) throws com.anthropic.claude.connector.auth.McpAuthException.ExchangeFailed {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.J(java.lang.String, java.lang.String, java.lang.String, java.util.List, p69.b, boolean, p69.g, d38.gw):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r3 != r11) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
    
        if (r3 != r11) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
    
        if ((r3 instanceof d27.d) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b6, code lost:
    
        return (d27.d) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d4, code lost:
    
        if (r3 == r11) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00dd, code lost:
    
        return ((f52.bz) r3).M1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r0 != 2) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(d08.x r10, android.content.Context r11, f52.b8 r12, p69.g r13, p69.g r14, g74.b1 r15, f52.w r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.K(d08.x, android.content.Context, f52.b8, p69.g, p69.g, g74.b1, f52.w):java.lang.Object");
    }

    public final Object M(String str, String str2, Context context, b8 b8Var, g gVar, g74.b1 b1Var, gt gtVar) {
        Object objC = gtVar.CH;
        p51.j.F(objC);
        byte b = gtVar.CJ;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            g21.k kVar = this.M.B;
            f49.g.C.getClass();
            f49.b bVar2 = (f49.b) g21.p.J(kVar, f49.g.K(), f0.D2(), g59.z.CH);
            List list = bVar2 != null ? bVar2.B : null;
            if (list == null) {
                list = p52.b9.CF;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!p79.x.D1((String) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                return new d27.c(new IllegalStateException("The connector directory is not available to this org"));
            }
            String strC9 = p52.b2.C9(arrayList, ",", null, null, null, 62);
            gtVar.CG = str;
            gtVar.CL = str2;
            gtVar.CK = context;
            gtVar.CM = b8Var;
            gtVar.CN = gVar;
            gtVar.CP = b1Var;
            gtVar.CJ = (byte) 1;
            objC = this.D.C(str, strC9, gtVar);
            if (objC != bVar) {
            }
        }
        b1Var = (g74.b1) gtVar.CP;
        if (b != 1) {
            return objC;
        }
        gVar = (g) gtVar.CN;
        b8Var = (b8) gtVar.CM;
        context = (Context) gtVar.CK;
        str2 = (String) gtVar.CL;
        str = (String) gtVar.CG;
        d27.g gVar2 = (d27.g) objC;
        int iB2 = c68.p.B2(gVar2);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return (d27.d) gVar2;
        }
        d27.f fVar = (d27.f) gVar2;
        if (!b3.C((d08.x) fVar.CG, str2)) {
            SilentException silentException = new SilentException(ss.N("Refusing to install directory entry ", str, ": its name is not the one the card showed"));
            SilentException.B(silentException, g59.z.CG, null, 6);
            return new d27.c(silentException);
        }
        d08.x xVar = (d08.x) fVar.CG;
        gtVar.CG = null;
        gtVar.CL = null;
        gtVar.CK = null;
        gtVar.CM = null;
        gtVar.CN = null;
        gtVar.CP = null;
        gtVar.CJ = (byte) 2;
        Object objL = L(this, xVar, context, b8Var, null, gVar, b1Var, gtVar, 8);
        return objL == bVar ? bVar : objL;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (r3 != r4) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, android.content.Context r11, g74.b1 r12, f52.c5 r13, e00.gb r14, f52.w r15) {
        /*
            r6 = this;
            java.lang.Object r3 = r15.CG
            p51.j.F(r3)
            byte r0 = r15.CJ
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            if (r0 == r2) goto L2a
            return r3
        Le:
            f52.b8 r3 = f52.b8.Suggestion
            p59.b r4 = p59.b.CF
            if (r7 == 0) goto L32
            k09.c2 r0 = new k09.c2
            r0.<init>(r7, r1)
            r15.CJ = r2
            r5 = r6
            r6 = r0
            r7 = r11
            r8 = r3
            r14 = r15
            r10 = 0
            r11 = 0
            r15 = 48
            java.lang.Object r3 = BB(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            if (r3 == r4) goto L46
        L2a:
            boolean r0 = r3 instanceof d27.d
            if (r0 == 0) goto L31
            d27.d r3 = (d27.d) r3
            return r3
        L31:
            return r1
        L32:
            r0 = 2
            r15.CJ = r0
            d38.gt r13 = new d38.gt
            r0 = 6
            r13.<init>(r6, r15, r0)
            r7 = r8
            r8 = r10
            r9 = r11
            r10 = r3
            r11 = r14
            java.lang.Object r0 = r6.M(r7, r8, r9, r10, r11, r12, r13)
            if (r0 != r4) goto L47
        L46:
            return r4
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.N(java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.content.Context, g74.b1, f52.c5, e00.gb, f52.w):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02a9 A[PHI: r4 r5 r7 r9 r10 r11 r12 r13 r14
      0x02a9: PHI (r4v12 java.lang.Object) = (r4v8 java.lang.Object), (r4v0 java.lang.Object) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r5v8 int) = (r5v26 int), (r5v27 int) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r7v5 p69.g) = (r7v3 p69.g), (r7v6 p69.g) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r9v5 g74.b1) = (r9v3 g74.b1), (r9v6 g74.b1) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r11v5 p70.b2) = (r11v3 p70.b2), (r11v6 p70.b2) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r12v7 com.anthropic.claude.connector.auth.c) = (r12v5 com.anthropic.claude.connector.auth.c), (r12v8 com.anthropic.claude.connector.auth.c) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r13v6 q00.b) = (r13v4 q00.b), (r13v7 q00.b) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x02a9: PHI (r14v7 g74.b1) = (r14v5 g74.b1), (r14v8 g74.b1) binds: [B:108:0x02a7, B:32:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x02b8 A[Catch: all -> 0x00a8, CancellationException -> 0x030d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00a8, blocks: (B:32:0x00a3, B:110:0x02aa, B:113:0x02b8, B:131:0x0310, B:133:0x0314, B:137:0x034c, B:139:0x0363, B:148:0x03a3, B:150:0x03a9, B:152:0x03af, B:158:0x03e1), top: B:213:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0310 A[Catch: all -> 0x00a8, CancellationException -> 0x03a0, TRY_ENTER, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x03a0, blocks: (B:110:0x02aa, B:131:0x0310, B:137:0x034c, B:139:0x0363), top: B:206:0x02aa }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0314 A[Catch: all -> 0x00a8, CancellationException -> 0x030d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00a8, blocks: (B:32:0x00a3, B:110:0x02aa, B:113:0x02b8, B:131:0x0310, B:133:0x0314, B:137:0x034c, B:139:0x0363, B:148:0x03a3, B:150:0x03a9, B:152:0x03af, B:158:0x03e1), top: B:213:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x034c A[Catch: all -> 0x00a8, CancellationException -> 0x03a0, TRY_ENTER, TryCatch #1 {CancellationException -> 0x03a0, blocks: (B:110:0x02aa, B:131:0x0310, B:137:0x034c, B:139:0x0363), top: B:206:0x02aa }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0363 A[Catch: all -> 0x00a8, CancellationException -> 0x03a0, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x03a0, blocks: (B:110:0x02aa, B:131:0x0310, B:137:0x034c, B:139:0x0363), top: B:206:0x02aa }] */
    /* JADX WARN: Code duplicated, block: B:150:0x03a9 A[Catch: all -> 0x00a8, CancellationException -> 0x03df, TryCatch #0 {CancellationException -> 0x03df, blocks: (B:148:0x03a3, B:150:0x03a9, B:152:0x03af, B:158:0x03e1), top: B:204:0x03a3 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x03e1 A[Catch: all -> 0x00a8, CancellationException -> 0x03df, TRY_ENTER, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x03df, blocks: (B:148:0x03a3, B:150:0x03a9, B:152:0x03af, B:158:0x03e1), top: B:204:0x03a3 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x042b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0447 A[Catch: all -> 0x002e, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0454 A[Catch: all -> 0x002e, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0458 A[Catch: all -> 0x002e, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x045c A[Catch: all -> 0x002e, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x03a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x01be A[EXC_TOP_SPLITTER, PHI: r3 r4 r5 r7 r9 r11 r12 r13 r14 r34 r36 r37
      0x01be: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v7 java.lang.String) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r4v5 java.lang.Object) = (r4v2 java.lang.Object), (r4v0 java.lang.Object) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r5v3 c72.bf) = (r5v0 c72.bf), (r5v7 c72.bf) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r7v3 p69.g) = (r7v1 p69.g), (r7v4 p69.g) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r9v3 g74.b1) = (r9v1 g74.b1), (r9v4 g74.b1) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r11v3 p70.b2) = (r11v1 p70.b2), (r11v4 p70.b2) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r12v5 com.anthropic.claude.connector.auth.c) = (r12v3 com.anthropic.claude.connector.auth.c), (r12v6 com.anthropic.claude.connector.auth.c) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r13v4 q00.b) = (r13v2 q00.b), (r13v5 q00.b) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r14v5 g74.b1) = (r14v3 g74.b1), (r14v6 g74.b1) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r34v3 java.lang.String) = (r34v1 java.lang.String), (r34v4 java.lang.String) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r36v3 android.content.Context) = (r36v1 android.content.Context), (r36v4 android.content.Context) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r37v3 f52.b8) = (r37v1 f52.b8), (r37v4 f52.b8) binds: [B:73:0x01bc, B:39:0x00ca] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0439 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0136 A[Catch: all -> 0x0130, CancellationException -> 0x0441, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x013d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140 A[Catch: all -> 0x0130, CancellationException -> 0x0133, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0144 A[Catch: all -> 0x0130, CancellationException -> 0x0441, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014a A[Catch: all -> 0x0130, CancellationException -> 0x0133, TRY_ENTER, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x015d A[Catch: all -> 0x0130, CancellationException -> 0x0133, TRY_LEAVE, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x017a A[Catch: all -> 0x0130, CancellationException -> 0x0133, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x017d A[Catch: all -> 0x0130, CancellationException -> 0x0441, TRY_ENTER, TryCatch #7 {all -> 0x0130, blocks: (B:46:0x0123, B:48:0x0127, B:59:0x0140, B:61:0x0144, B:63:0x014a, B:65:0x015d, B:67:0x016e, B:69:0x017a, B:72:0x017f, B:71:0x017d, B:54:0x0136), top: B:215:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01cd A[Catch: all -> 0x0433, CancellationException -> 0x0437, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0433, blocks: (B:74:0x01be, B:80:0x01cd, B:96:0x01fd, B:102:0x023e, B:104:0x025a), top: B:218:0x01be }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6 A[Catch: all -> 0x002e, CancellationException -> 0x01ca, TRY_ENTER, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e4 A[Catch: all -> 0x002e, CancellationException -> 0x01ca, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01eb A[Catch: all -> 0x002e, CancellationException -> 0x01ca, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0211 A[Catch: all -> 0x002e, CancellationException -> 0x01ca, TRY_ENTER, TryCatch #5 {all -> 0x002e, blocks: (B:5:0x0029, B:154:0x03d9, B:190:0x0442, B:192:0x0447, B:196:0x0454, B:198:0x0458, B:200:0x045f, B:199:0x045c, B:19:0x005d, B:142:0x0394, B:39:0x00ca, B:76:0x01c6, B:84:0x01d6, B:86:0x01e4, B:90:0x01eb, B:92:0x01ef, B:93:0x01f3, B:98:0x0211, B:100:0x0217), top: B:211:0x0019 }] */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02df, code lost:
    
        if (k08.bk.B2(r4, r41) != r32) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x033e, code lost:
    
        if (k08.bk.B2(r4, r41) != r32) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0391, code lost:
    
        if (B2(r10, r7, new f34.m9(r33, r41, 11)) != r32) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03d7, code lost:
    
        if (k08.bk.B2(r4, r41) != r32) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0408, code lost:
    
        if (k08.bk.B2(r4, r41) == r32) goto L203;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P(java.lang.String r34, java.lang.String r35, android.content.Context r36, f52.b8 r37, d08.bv r38, p69.g r39, g74.b1 r40, f52.x r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.P(java.lang.String, java.lang.String, android.content.Context, f52.b8, d08.bv, p69.g, g74.b1, f52.x):java.lang.Object");
    }

    public final c0 Q() {
        c0 c0VarB6;
        f fVar = this.B5;
        if (fVar != null && (c0VarB6 = fVar.B6()) != null) {
            return c0VarB6;
        }
        c0 c0Var = this.B6;
        if (c0Var == null || Z(c0Var)) {
            return null;
        }
        return c0Var;
    }

    public final Object R(s sVar, f52.z zVar) {
        Object objB = zVar.CH;
        p51.j.F(objB);
        if (zVar.CK) {
            sVar = zVar.CG;
        } else {
            bd bdVarD = sVar.D();
            zVar.CG = sVar;
            zVar.CK = true;
            objB = bdVarD.B(zVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        k08.b7 b7Var = objB instanceof k08.b7 ? (k08.b7) objB : null;
        if (b7Var == null || !sVar.K() || this.B5 != null || this.W.J()) {
            return null;
        }
        if (!fs.BP(b7Var.B8())) {
            return bj.CH;
        }
        this.S.B(sVar.F(), false);
        return f52.bf.CH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0104, code lost:
    
        if (r1 == r21) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S(java.lang.String r23, java.lang.String r24, java.lang.String r25, java.util.List r26, p69.b r27, boolean r28, e37.b1 r29) throws com.anthropic.claude.connector.auth.McpAuthException.ExchangeFailed {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.connector.auth.c.S(java.lang.String, java.lang.String, java.lang.String, java.util.List, p69.b, boolean, e37.b1):java.lang.Object");
    }

    public final boolean X() {
        return p90.b9.BC(this.H);
    }

    public final boolean Z(c0 c0Var) {
        return this.N.D() - c0Var.B39() > 1800000;
    }
}
