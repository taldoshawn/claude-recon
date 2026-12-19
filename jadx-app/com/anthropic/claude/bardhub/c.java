package com.anthropic.claude.bardhub;

import c61.bf7;
import c61.bm6;
import c61.bq8;
import c61.br0;
import c61.cc0;
import c61.ch6;
import c61.ch8;
import c61.ck0;
import c61.ck2;
import c61.ck4;
import c61.cq4;
import c61.cr0;
import c61.cr6;
import c61.cx4;
import c61.d08;
import c61.d34;
import c61.d46;
import c61.dt6;
import c61.dv0;
import c61.dw;
import c61.fb6;
import c67.bq;
import d50.dq;
import d51.bb;
import d64.fd;
import d85.b0;
import d85.b1;
import d85.d;
import d85.s;
import e92.bl;
import f15.gb;
import f41.kp;
import f78.bg;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import m90.jk;
import p51.b2;
import p51.k;
import p52.b3;
import p52.b9;
import p52.t;
import p52.v;
import p58.f;
import p69.g;
import p70.q;
import p79.x;
import p80.h;
import p80.j;
import p80.l;
import p80.m;
import q14.b4;
import q41.p;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements d {
    public static final long M;
    public final d85.c B;
    public final gb C;
    public final g62.d D;
    public final bl F;
    public final AtomicReference G = new AtomicReference(null);
    public final AtomicReference H = new AtomicReference(null);
    public final AtomicReference J = new AtomicReference(null);
    public volatile boolean K;
    public volatile boolean L;

    static {
        h hVar = j.CG;
        M = l.W(2, m.MINUTES);
    }

    public c(d85.c cVar, gb gbVar, g62.d dVar, bl blVar) {
        this.B = cVar;
        this.C = gbVar;
        this.D = dVar;
        this.F = blVar;
    }

    public static Object B2(g gVar, bq bqVar) {
        Object obj = bqVar.CG;
        try {
            if (bqVar.CH) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                bqVar.CH = true;
                Object objInvoke = gVar.invoke(bqVar);
                p59.b bVar = p59.b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return b2.B;
    }

    public static boolean W(fb6 fb6Var) {
        String str = fb6Var.CJ;
        String str2 = fb6Var.CK;
        if (x.D1(str) || x.D1(str2) || fb6Var.CL.L() != 32) {
            return true;
        }
        String strB8 = e8.l.B8(fb6Var.CJ, str2);
        for (int i = 0; i < strB8.length(); i++) {
            if (Character.isISOControl(strB8.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // d85.d
    public final Object B(dt6 dt6Var, Long l, f fVar) {
        return this.B.B(dt6Var, l, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (r3 == r6) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(java.lang.String r10, java.lang.String r11, c61.dw r12, d51.bb r13) {
        /*
            r9 = this;
            p51.b2 r7 = p51.b2.B
            java.lang.Object r3 = r13.CG
            p59.b r6 = p59.b.CF
            byte r0 = r13.CH
            r8 = 1
            if (r0 == 0) goto L2b
            if (r0 == r8) goto L1b
            java.lang.Object r0 = r13.CN
            c61.ck0 r0 = (c61.ck0) r0
            java.lang.Object r4 = r13.CM
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
            p51.j.F(r3)     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            goto L7a
        L19:
            r0 = move-exception
            goto L83
        L1b:
            java.lang.Object r12 = r13.CL
            c61.dw r12 = (c61.dw) r12
            java.lang.Object r11 = r13.CK
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r13.CJ
            java.lang.String r10 = (java.lang.String) r10
            p51.j.F(r3)
            goto L42
        L2b:
            p51.j.F(r3)
            boolean r0 = r9.L
            if (r0 != 0) goto L9e
            f15.gb r0 = r9.C
            r13.CJ = r10
            r13.CK = r11
            r13.CL = r12
            r13.CH = r8
            java.lang.Object r3 = r0.BB(r13)
            if (r3 == r6) goto L79
        L42:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto L9e
            c61.ck0 r0 = new c61.ck0
            e92.bl r1 = r9.F
            java.lang.Object r2 = r1.invoke()
            java.lang.String r2 = (java.lang.String) r2
            r1 = r10
            r3 = r11
            r4 = r12
            r5 = 972(0x3cc, float:1.362E-42)
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.concurrent.atomic.AtomicReference r4 = r9.J     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            d85.c r3 = r9.B     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r1 = 0
            r13.CJ = r1     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r13.CK = r1     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r13.CL = r1     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r13.CM = r4     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r13.CN = r0     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r1 = 2
            r13.CH = r1     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            d85.b r1 = new d85.b     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r1.<init>(r3, r13, r8)     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            java.io.Serializable r3 = r3.V(r0, r1)     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            if (r3 != r6) goto L7a
        L79:
            return r6
        L7a:
            p51.k r1 = new p51.k     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r1.<init>(r0, r3)     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            r4.set(r1)     // Catch: com.anthropic.claude.bardhub.BardError -> L19
            return r7
        L83:
            java.lang.Throwable r0 = r0.getCause()
            r1 = 0
            if (r0 == 0) goto L92
            com.anthropic.claude.networking.rpc.contract.ConnectException r0 = d72.pf.BF(r0)
            if (r0 == 0) goto L92
            i28.b r1 = r0.CF
        L92:
            i28.b r0 = i28.b.FAILED_PRECONDITION
            r2 = 1
            if (r1 == r0) goto L9c
            i28.b r0 = i28.b.UNIMPLEMENTED
            if (r1 == r0) goto L9c
            r2 = 0
        L9c:
            r9.L = r2
        L9e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bardhub.c.B0(java.lang.String, java.lang.String, c61.dw, d51.bb):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0091, code lost:
    
        if (r3 == r7) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B1(java.lang.String r12, java.lang.String r13, d70.v r14) {
        /*
            r11 = this;
            p51.b2 r8 = p51.b2.B
            java.lang.Object r3 = r14.CG
            p59.b r7 = p59.b.CF
            byte r0 = r14.CH
            r10 = 1
            if (r0 == 0) goto L2a
            if (r0 == r10) goto L1e
            java.lang.Object r6 = r14.CM
            p80.t r6 = (p80.t) r6
            p80.t r6 = (p80.t) r6
            java.lang.Object r2 = r14.CL
            java.lang.String r2 = (java.lang.String) r2
            p51.j.F(r3)     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            goto L94
        L1b:
            r0 = move-exception
            goto La1
        L1e:
            java.lang.Object r13 = r14.CK
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r12 = r14.CJ
            java.lang.String r12 = (java.lang.String) r12
            p51.j.F(r3)
            goto L53
        L2a:
            p51.j.F(r3)
            boolean r0 = r11.K
            if (r0 != 0) goto Lbc
            java.util.concurrent.atomic.AtomicReference r0 = r11.G
            java.lang.Object r0 = r0.get()
            d85.b0 r0 = (d85.b0) r0
            if (r0 == 0) goto L45
            p80.t r0 = r0.D
            if (r0 == 0) goto L45
            boolean r0 = r0.F()
            if (r0 == r10) goto Lbc
        L45:
            f15.gb r0 = r11.C
            r14.CJ = r12
            r14.CK = r13
            r14.CH = r10
            java.lang.Object r3 = r0.BB(r14)
            if (r3 == r7) goto L93
        L53:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto Lbc
            e92.bl r0 = r11.F
            java.lang.Object r2 = r0.invoke()
            java.lang.String r2 = (java.lang.String) r2
            g62.d r0 = r11.D
            p80.g r0 = r0.B()
            long r3 = com.anthropic.claude.bardhub.c.M
            p80.b r0 = (p80.b) r0
            p80.g r6 = r0.D7(r3)
            d85.c r9 = r11.B     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            c61.ck0 r0 = new c61.ck0     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r1 = r12
            r3 = r13
            r4 = 0
            r5 = 1004(0x3ec, float:1.407E-42)
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r14.CJ = r4     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r14.CK = r4     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r14.CL = r2     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r14.CM = r6     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r1 = 2
            r14.CH = r1     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            d85.b r1 = new d85.b     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r1.<init>(r9, r14, r10)     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            java.io.Serializable r3 = r9.V(r0, r1)     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            if (r3 != r7) goto L94
        L93:
            return r7
        L94:
            c61.ck2 r3 = (c61.ck2) r3     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            java.util.concurrent.atomic.AtomicReference r0 = r11.G     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            d85.b0 r1 = new d85.b0     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r1.<init>(r2, r3, r6)     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            r0.set(r1)     // Catch: com.anthropic.claude.bardhub.BardError -> L1b
            return r8
        La1:
            java.lang.Throwable r0 = r0.getCause()
            r1 = 0
            if (r0 == 0) goto Lb0
            com.anthropic.claude.networking.rpc.contract.ConnectException r0 = d72.pf.BF(r0)
            if (r0 == 0) goto Lb0
            i28.b r1 = r0.CF
        Lb0:
            i28.b r0 = i28.b.FAILED_PRECONDITION
            r2 = 1
            if (r1 == r0) goto Lba
            i28.b r0 = i28.b.UNIMPLEMENTED
            if (r1 == r0) goto Lba
            r2 = 0
        Lba:
            r11.K = r2
        Lbc:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bardhub.c.B1(java.lang.String, java.lang.String, d70.v):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    public final Object B3(ch6 ch6Var, fd fdVar) {
        fb6 fb6VarD;
        List list;
        Object objC4 = fdVar.CG;
        try {
            if (!fdVar.CH) {
                p51.j.F(objC4);
                c61.h hVar = ch6Var.CK;
                if (hVar == null) {
                    p99.d.Q("Required value was null.");
                    return null;
                }
                String str = hVar.CL;
                cc0 cc0Var = hVar.CK;
                if (cc0Var == null) {
                    p99.d.Q("Required value was null.");
                    return null;
                }
                d46 d46Var = ch6Var.CL;
                if (d46Var == null || (fb6VarD = J(d46Var, cc0Var)) == null) {
                    d08 d08Var = ch6Var.CN;
                    fb6VarD = null;
                    if (d08Var != null) {
                        fb6VarD = D(d08Var, str, cc0Var);
                    }
                }
                if (fb6VarD != null) {
                    if (W(fb6VarD)) {
                        fb6VarD = null;
                    }
                    if (fb6VarD != null) {
                        gb gbVar = this.C;
                        List listS = v.S(fb6VarD);
                        fdVar.CJ = fb6VarD;
                        fdVar.CH = true;
                        objC4 = gbVar.C4(str, listS, fdVar);
                        p59.b bVar = p59.b.CF;
                        if (objC4 == bVar) {
                            return bVar;
                        }
                    }
                }
                return b9.CF;
            }
            fb6VarD = (fb6) fdVar.CJ;
            p51.j.F(objC4);
            s sVar = objC4 instanceof s ? (s) objC4 : null;
            if (sVar == null || (list = sVar.B) == null) {
                list = null;
            } else {
                ArrayList arrayList = new ArrayList(b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bf7) it.next()).CJ);
                }
                if (!arrayList.equals(v.S(fb6VarD))) {
                    list = null;
                }
            }
            if (list != null) {
                return list;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return b9.CF;
    }

    @Override // d85.d
    public final Object C(br0 br0Var, f fVar) {
        return this.B.C(br0Var, fVar);
    }

    public final fb6 D(d08 d08Var, String str, cc0 cc0Var) {
        Object next;
        fb6 fb6Var;
        AtomicReference atomicReference = this.J;
        k kVar = (k) atomicReference.get();
        if (kVar == null) {
            return null;
        }
        ck0 ck0Var = (ck0) kVar.CF;
        ck2 ck2Var = (ck2) kVar.CG;
        dw dwVar = ck0Var.CP;
        if (dwVar == null) {
            return null;
        }
        String str2 = ck0Var.CN;
        if (str2 == null) {
            str2 = "";
        }
        if (!new cc0(str2, dwVar.CL).equals(cc0Var)) {
            return null;
        }
        while (!atomicReference.compareAndSet(kVar, null)) {
            if (atomicReference.get() != kVar) {
                return null;
            }
        }
        if (!q.H(ck2Var.CL, str)) {
            return null;
        }
        Iterator it = ck2Var.CP.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!new d08(dwVar.CJ, new bm6(v.S(new bq8("decision", ((ck4) next).CJ, (Boolean) null, (dv0) null, 60)), dwVar.CK, null, null, null, 1020), dwVar.CK).equals(d08Var));
        ck4 ck4Var = (ck4) next;
        if (ck4Var == null || (fb6Var = ck4Var.CK) == null || !q.H(fb6Var.CK, "control_response")) {
            return null;
        }
        return fb6Var;
    }

    @Override // d85.d
    public final Object F(cq4 cq4Var, f fVar) {
        return this.B.F(cq4Var, fVar);
    }

    @Override // d85.d
    public final Object G(d34 d34Var, kp kpVar) {
        return this.B.G(d34Var, kpVar);
    }

    @Override // d85.d
    public final Object H(ch6 ch6Var, Map map, f fVar) {
        return Z(ch6Var, map, new b1(this, fVar, (byte) 0));
    }

    public final fb6 J(d46 d46Var, cc0 cc0Var) {
        byte[] bArrC;
        AtomicReference atomicReference = this.H;
        b0 b0Var = (b0) atomicReference.get();
        if (b0Var == null) {
            return null;
        }
        if (!q.H(b0Var.B, d46Var.CK)) {
            b0Var = null;
            break;
        }
        while (true) {
            if (atomicReference.compareAndSet(b0Var, null)) {
                if (!b0Var.D.F()) {
                    break;
                }
                break;
            }
            if (atomicReference.get() != b0Var) {
            }
            b0Var = null;
            break;
        }
        if (b0Var == null) {
            return null;
        }
        ck2 ck2Var = b0Var.C;
        o98.d dVar = (o98.d) this.C.CF;
        b4 b4VarB = bg.B(d46Var, cc0Var, ck2Var);
        if (b4VarB == null || (bArrC = ((f78.b0) dVar.CF).C(b4VarB)) == null) {
            return null;
        }
        String str = ck2Var.CK;
        int length = bArrC.length;
        jk.BL(bArrC.length, 0L, length);
        return new fb6(str, "user", new p(t.BN(bArrC, 0, length)), (p) null, 24);
    }

    @Override // d85.d
    public final Object K(cr0 cr0Var, f fVar) {
        return this.B.K(cr0Var, fVar);
    }

    @Override // d85.d
    public final Object L(cx4 cx4Var, g51.l lVar) {
        return this.B.L(cx4Var, lVar);
    }

    @Override // d85.d
    public final Object N(ch6 ch6Var, Map map, f fVar) {
        return X(ch6Var, map, new d70.bg(this, fVar, (byte) 25));
    }

    @Override // d85.d
    public final String P() {
        b0 b0Var = (b0) this.G.getAndSet(null);
        if (b0Var == null) {
            return null;
        }
        this.H.set(b0Var);
        return b0Var.B;
    }

    @Override // d85.d
    public final Object Q(String str, String str2, e77.t tVar) {
        return B1(str, str2, new d70.v(this, tVar, (byte) 2));
    }

    @Override // d85.d
    public final Object R(String str, String str2, dw dwVar, f fVar) {
        return B0(str, str2, dwVar, new bb(this, fVar, (byte) 5));
    }

    @Override // d85.d
    public final Object S(cr6 cr6Var, f fVar) {
        return this.B.S(cr6Var, fVar);
    }

    public final void T(d85.q qVar, fd fdVar) {
        p51.j.F(fdVar.CG);
        if (fdVar.CH) {
            qVar = (d85.q) fdVar.CJ;
        } else {
            dq dqVar = new dq(this, qVar, (byte) 8);
            fdVar.CJ = qVar;
            fdVar.CH = true;
            if (B2(dqVar, new bq(this, fdVar, (byte) 24)) == p59.b.CF) {
                return;
            }
        }
        throw new BardError.Terminal(new DeviceSigningGaveUp(qVar));
    }

    public final void V(d85.q qVar, f fVar) {
        T(qVar, new fd(this, fVar, (byte) 12));
    }

    public final Serializable X(ch6 ch6Var, Map map, d70.bg bgVar) {
        Object objH = bgVar.CG;
        p51.j.F(objH);
        if (!bgVar.CH) {
            bgVar.CH = true;
            objH = H(ch6Var, map, bgVar);
            p59.b bVar = p59.b.CF;
            if (objH == bVar) {
                return bVar;
            }
        }
        return ((ch8) objH).CK;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:85|(3:87|(3:90|(1:170)(1:171)|88)|169)|93|(2:95|(3:98|(3:174|104|105)(2:177|175)|96))|166|106) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:14|163|15|108|167|109|(3:116|(6:118|(2:121|119)|178|122|(1:124)|(2:126|127)(3:128|(1:130)|131))(2:134|(1:136)(1:(2:151|152)(6:142|(1:144)|145|(1:147)|148|(1:150))))|161)(2:153|154)) */
    /* JADX WARN: Code duplicated, block: B:116:0x034f  */
    /* JADX WARN: Code duplicated, block: B:118:0x035f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0378 A[LOOP:2: B:119:0x0372->B:121:0x0378, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x038c  */
    /* JADX WARN: Code duplicated, block: B:126:0x038f  */
    /* JADX WARN: Code duplicated, block: B:128:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:130:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:134:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0401  */
    /* JADX WARN: Code duplicated, block: B:139:0x043a A[DONT_INVERT, PHI: r3 r9 r15
      0x043a: PHI (r3v9 c61.ch8) = (r3v12 c61.ch8), (r3v13 c61.ch8) binds: [B:138:0x0438, B:135:0x03ff] A[DONT_GENERATE, DONT_INLINE]
      0x043a: PHI (r9v4 int) = (r9v5 int), (r9v6 int) binds: [B:138:0x0438, B:135:0x03ff] A[DONT_GENERATE, DONT_INLINE]
      0x043a: PHI (r15v8 d85.t) = (r15v10 d85.t), (r15v11 d85.t) binds: [B:138:0x0438, B:135:0x03ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x043c  */
    /* JADX WARN: Code duplicated, block: B:153:0x049b  */
    /* JADX WARN: Code duplicated, block: B:159:0x04bf A[PHI: r11 r14
      0x04bf: PHI (r11v1 c61.ch6) = (r11v0 c61.ch6), (r11v2 c61.ch6) binds: [B:37:0x0140, B:41:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x04bf: PHI (r14v1 java.util.Map) = (r14v0 java.util.Map), (r14v2 java.util.Map) binds: [B:37:0x0140, B:41:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x04cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:0: B:88:0x02be->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x015c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0175 A[PHI: r3 r11 r12 r14
      0x0175: PHI (r3v5 java.lang.Object) = (r3v4 java.lang.Object), (r3v0 java.lang.Object) binds: [B:43:0x0173, B:30:0x0108] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r11v5 c61.ch6) = (r11v2 c61.ch6), (r11v7 c61.ch6) binds: [B:43:0x0173, B:30:0x0108] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r12v4 c61.h) = (r12v1 c61.h), (r12v6 c61.h) binds: [B:43:0x0173, B:30:0x0108] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r14v6 java.util.Map) = (r14v2 java.util.Map), (r14v9 java.util.Map) binds: [B:43:0x0173, B:30:0x0108] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0200 A[PHI: r4 r9 r15
      0x0200: PHI (r4v9 c61.ch8) = (r4v4 c61.ch8), (r4v4 c61.ch8), (r4v4 c61.ch8), (r4v4 c61.ch8), (r4v4 c61.ch8), (r4v4 c61.ch8), (r4v11 c61.ch8) binds: [B:52:0x01c4, B:54:0x01c8, B:56:0x01cc, B:58:0x01d0, B:60:0x01d4, B:62:0x01fe, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r9v12 int) = (r9v8 int), (r9v8 int), (r9v8 int), (r9v8 int), (r9v8 int), (r9v8 int), (r9v13 int) binds: [B:52:0x01c4, B:54:0x01c8, B:56:0x01cc, B:58:0x01d0, B:60:0x01d4, B:62:0x01fe, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0200: PHI (r15v21 java.lang.String) = 
      (r15v18 java.lang.String)
      (r15v18 java.lang.String)
      (r15v18 java.lang.String)
      (r15v18 java.lang.String)
      (r15v18 java.lang.String)
      (r15v18 java.lang.String)
      (r15v22 java.lang.String)
     binds: [B:52:0x01c4, B:54:0x01c8, B:56:0x01cc, B:58:0x01d0, B:60:0x01d4, B:62:0x01fe, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0204  */
    /* JADX WARN: Code duplicated, block: B:71:0x0238  */
    /* JADX WARN: Code duplicated, block: B:73:0x023f  */
    /* JADX WARN: Code duplicated, block: B:75:0x025f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0267  */
    /* JADX WARN: Code duplicated, block: B:79:0x0284  */
    /* JADX WARN: Code duplicated, block: B:81:0x028a  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:85:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:98:0x02e2  */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x033f, code lost:
    
        if (r3 != r13) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0345, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0347, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x03f0, code lost:
    
        if (r3 != r13) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0436, code lost:
    
        if (r3 != r13) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ad, code lost:
    
        if (r3 != r13) goto L46;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x03ad, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x03f0 -> B:133:0x03f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z(c61.ch6 r28, java.util.Map r29, d85.b1 r30) {
        /*
            Method dump skipped, instruction units count: 1270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bardhub.c.Z(c61.ch6, java.util.Map, d85.b1):java.lang.Object");
    }
}
