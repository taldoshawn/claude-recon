package com.anthropic.claude.bardhub.mutations;

import c61.ch6;
import c78.f1;
import com.anthropic.claude.bardhub.BardError;
import com.anthropic.claude.bardhub.HubSendDeadlineException;
import com.anthropic.claude.networking.rpc.contract.ConnectException;
import d38.p;
import d54.n7;
import d64.dx;
import d71.ml;
import d72.jf;
import d72.pf;
import d74.b7;
import d85.w;
import d87.b6;
import d87.b8;
import d87.bb;
import d87.bc_;
import d87.bd;
import d87.bf;
import d87.bg;
import d87.bj;
import d87.bk;
import d87.bl;
import d98.fq;
import e4.f7;
import f62.c5;
import f62.cb;
import f62.cd;
import f62.d4;
import f62.d5;
import i33.b5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import m90.jm;
import p51.b2;
import p51.j;
import p51.m;
import p69.g;
import p78.t;
import p90.b9;
import p90.c7;
import p90.cx;
import p92.k;
import p92.s;
import p93.d1;
import p93.v;
import p96.f;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final d87.b B;
    public bc_ B0;
    public final f7 C;
    public final c5 D;
    public final cd F;
    public final cd G;
    public final d5 H;
    public final c5 J;
    public final c5 K;
    public final cb L;
    public final c5 M;
    public final c5 N;
    public final g62.d P;
    public final d4 Q;
    public int T;
    public final cx Z;
    public final k R = jm.B(Integer.MAX_VALUE, 0, null, 6);
    public final d1 S = v.D(null);
    public final k V = jm.B(-1, 0, null, 6);
    public final d1 W = v.D(0);
    public final ArrayList X = new ArrayList();

    public d(f fVar, d87.b bVar, f7 f7Var, c5 c5Var, cd cdVar, cd cdVar2, d5 d5Var, c5 c5Var2, c5 c5Var3, cb cbVar, c5 c5Var4, c5 c5Var5, g62.d dVar, d4 d4Var) {
        this.B = bVar;
        this.C = f7Var;
        this.D = c5Var;
        this.F = cdVar;
        this.G = cdVar2;
        this.H = d5Var;
        this.J = c5Var2;
        this.K = c5Var3;
        this.L = cbVar;
        this.M = c5Var4;
        this.N = c5Var5;
        this.P = dVar;
        this.Q = d4Var;
        cx cxVarBF = b9.BF(fVar, null, 0, new p(this, null, (byte) 3), 3);
        this.Z = cxVarBF;
        cxVarBF.BM(new n7(this, (byte) 21));
    }

    public static boolean B(Throwable th) {
        ConnectException connectExceptionL = L(th);
        if (connectExceptionL == null) {
            return th.getCause() instanceof w;
        }
        i28.b bVarB = connectExceptionL.B();
        if (bVarB != i28.b.UNKNOWN) {
            return !bl.B().contains(bVarB);
        }
        Iterator it = t.C8(t.BZ(connectExceptionL.getCause(), new b7((byte) 28)), 100).iterator();
        while (it.hasNext()) {
            if (((Throwable) it.next()) instanceof IOException) {
                return false;
            }
        }
        return true;
    }

    public static ConnectException L(Throwable th) {
        Iterator it = t.C8(t.BZ(th, new b7((byte) 29)), 100).iterator();
        while (it.hasNext()) {
            ConnectException connectExceptionBF = pf.BF((Throwable) it.next());
            if (connectExceptionBF != null) {
                return connectExceptionBF;
            }
        }
        return null;
    }

    public final Object C(ch6 ch6Var, int i, bd bdVar) {
        Object objT = bdVar.CG;
        boolean z = bdVar.CJ;
        j.F(objT);
        if (!z) {
            bf bfVar = new bf(this, ch6Var, i, null);
            bdVar.CJ = true;
            objT = b9.T(bfVar, bdVar);
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        j.F(((m) objT).CF);
        return b2.B;
    }

    public final Enum D(int i, bd bdVar) {
        Object objB7 = bdVar.CG;
        j.F(objB7);
        if (!bdVar.CJ) {
            b5 b5Var = new b5(this.S, (byte) 17);
            d55.p pVar = new d55.p(i, (byte) 1);
            bdVar.CJ = true;
            objB7 = v.B7(b5Var, pVar, bdVar);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return ((b6) objB7).B38();
    }

    public final Object F(long j, int i, bd bdVar) {
        j.F(bdVar.CG);
        if (!bdVar.CJ) {
            bg bgVar = new bg(this, i, (byte) 1);
            bdVar.CJ = true;
            Object objC1 = b9.C1(j, bgVar, bdVar);
            p59.b bVar = p59.b.CF;
            if (objC1 == bVar) {
                return bVar;
            }
        }
        return b2.B;
    }

    public final void G(d87.b5 b5Var) {
        d1 d1Var;
        Object value;
        b6 b6Var;
        do {
            d1Var = this.S;
            value = d1Var.getValue();
            b6Var = (b6) value;
        } while (!d1Var.P(value, new b6((b6Var != null ? b6Var.getCount() : 0) + 1, b5Var)));
    }

    public final Object H(ch6 ch6Var, bc_ bc_Var, jf jfVar) {
        p70.b2 b2Var;
        p70.b7 b7Var;
        p70.b7 b7Var2;
        long jLongValue;
        j.F(jfVar.CH);
        if (jfVar.CJ) {
            jLongValue = jfVar.CG;
            b7Var2 = (p70.b7) jfVar.CM;
            b7Var = (p70.b7) jfVar.CL;
            b2Var = (p70.b2) jfVar.CK;
        } else {
            b2Var = new p70.b2();
            b7Var = new p70.b7();
            b7Var2 = new p70.b7();
            p70.b2 b2Var2 = new p70.b2();
            boolean zBooleanValue = ((Boolean) this.J.invoke(ch6Var)).booleanValue();
            d87.b bVar = this.B;
            Long l = bVar.G;
            if (l == null || (ch6Var.CL == null && !zBooleanValue)) {
                l = null;
            }
            jLongValue = l != null ? l.longValue() : bVar.F;
            c cVar = new c(b2Var, b7Var, l, this.P.B(), zBooleanValue, b7Var2, this, bc_Var, b2Var2, ch6Var, l != null ? bVar.H : bVar.C, null);
            jfVar.CK = b2Var;
            jfVar.CL = b7Var;
            jfVar.CM = b7Var2;
            jfVar.CG = jLongValue;
            jfVar.CJ = true;
            Object objC1 = b9.C1(jLongValue, cVar, jfVar);
            p59.b bVar2 = p59.b.CF;
            if (objC1 == bVar2) {
                return bVar2;
            }
        }
        Throwable terminal = (Throwable) b7Var.CF;
        if (b2Var.CF) {
            return d87.b7.CH;
        }
        if ((terminal instanceof BardError.Terminal) && B(terminal)) {
            return new d87.b9((BardError.Terminal) terminal);
        }
        if (terminal == null) {
            Throwable th = (Throwable) b7Var2.CF;
            long j = jLongValue;
            terminal = new BardError.Terminal(th != null ? new IllegalStateException(fq.K(j, "send deadline (", "ms) exceeded"), th) : new HubSendDeadlineException(j));
        }
        return new b8(terminal);
    }

    public final Object J(ch6 ch6Var, bc_ bc_Var, bd bdVar) {
        Object objT = bdVar.CG;
        try {
            if (bdVar.CJ) {
                j.F(objT);
            } else {
                j.F(objT);
                bj bjVar = new bj((Object) bc_Var, (Object) this, (Object) ch6Var, (p58.f) null, (byte) 0);
                bdVar.CJ = true;
                objT = b9.T(bjVar, bdVar);
                p59.b bVar = p59.b.CF;
                if (objT == bVar) {
                    return bVar;
                }
            }
            return (bb) objT;
        } catch (HubMutationQueue$GivenUpHere e) {
            return new b8(e.CF);
        } catch (HubMutationQueue$Landed unused) {
            return d87.b7.CH;
        }
    }

    public final void K(ch6 ch6Var) {
        if (!this.Z.F() || (this.R.G(ch6Var) instanceof s)) {
            this.C.invoke(ch6Var, new IllegalStateException("mutation queue is closed"));
        } else {
            this.T++;
            this.V.G(b2.B);
            Q();
        }
    }

    public final void M(long j, BardError.Terminal terminal) {
        Long lD;
        bc_ bc_Var = this.B0;
        if (bc_Var == null || (lD = bc_Var.D()) == null || lD.longValue() != j) {
            bc_Var = null;
        }
        if (bc_Var != null) {
            c7 c7VarB = bc_Var.B();
            if (c7VarB != null) {
                c7VarB.J(new HubMutationQueue$GivenUpHere(terminal));
                return;
            }
            return;
        }
        ArrayList arrayList = (ArrayList) S(new c17.bc_(j, (byte) 5));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            this.C.invoke((ch6) obj, terminal);
        }
    }

    public final void N(long j, BardError.Terminal terminal) {
        Object obj;
        c7 c7VarB;
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayList.get(i);
            i++;
            Long lD = ((bc_) obj).D();
            if (lD != null && lD.longValue() == j) {
                break;
            }
        }
        bc_ bc_Var = (bc_) obj;
        if (bc_Var == null || (c7VarB = bc_Var.B()) == null) {
            return;
        }
        c7VarB.J(new HubMutationQueue$GivenUpHere(terminal));
    }

    public final void P(long j) {
        Object obj;
        c7 c7VarB;
        ArrayList arrayListCZ = p52.b2.CZ(this.X, p52.v.V(this.B0));
        int size = arrayListCZ.size();
        int i = 0;
        while (true) {
            obj = null;
            if (i >= size) {
                break;
            }
            obj = arrayListCZ.get(i);
            i++;
            Long lD = ((bc_) obj).D();
            if (lD != null && lD.longValue() == j) {
                break;
            }
        }
        bc_ bc_Var = (bc_) obj;
        if (bc_Var == null || (c7VarB = bc_Var.B()) == null) {
            return;
        }
        c7VarB.J(new HubMutationQueue$Landed("the request has landed"));
    }

    public final void Q() {
        d1 d1Var;
        Object value;
        do {
            d1Var = this.W;
            value = d1Var.getValue();
        } while (!d37.b5.B4((Number) value, 1, d1Var, value));
    }

    public final Object R(ch6 ch6Var, BardError.Terminal terminal, List list, bk bkVar) {
        boolean zBooleanValue;
        Object objInvoke = bkVar.CG;
        try {
            if (bkVar.CJ) {
                terminal = bkVar.CF;
                j.F(objInvoke);
            } else {
                j.F(objInvoke);
                d5 d5Var = this.H;
                bkVar.CF = terminal;
                bkVar.CJ = true;
                objInvoke = d5Var.invoke(ch6Var, terminal, list, bkVar);
                p59.b bVar = p59.b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            }
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                b9.X(bkVar.getContext());
            }
            l58.b.C(terminal, th);
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final List S(g gVar) {
        List listCB = t.CB(t.C0(new dx(this, (byte) 23)));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listCB) {
            if (((Boolean) gVar.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            this.R.G((ch6) obj2);
        }
        this.T -= arrayList.size();
        Q();
        return arrayList;
    }

    public final Object T(p90.b8 b8Var, ch6 ch6Var, bc_ bc_Var, f1 f1Var) {
        cx cxVarBF;
        j.F(f1Var.CK);
        if (f1Var.CL) {
            cxVarBF = (cx) f1Var.CJ;
            bc_Var = (bc_) f1Var.CH;
            ch6Var = (ch6) f1Var.CG;
        } else {
            cxVarBF = b9.BF(b8Var, null, 4, new d67.v(this, ch6Var, bc_Var, (byte) 29), 1);
            cxVarBF.BM(new ml(this, (byte) 16));
            c76.f fVar = new c76.f(cxVarBF, bc_Var, this, (byte) 15);
            f1Var.CG = ch6Var;
            f1Var.CH = bc_Var;
            f1Var.CJ = cxVarBF;
            f1Var.CL = true;
            Object objB7 = v.B7(this.W, fVar, f1Var);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        boolean zF = cxVarBF.F();
        b2 b2Var = b2.B;
        if (!zF) {
            return b2Var;
        }
        bc_Var.G();
        bc_Var.H(cxVarBF);
        this.X.add(bc_Var);
        this.N.invoke(ch6Var);
        return b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0070 A[PHI: r3 r4 r5 r12 r13
      0x0070: PHI (r3v5 d87.bb) = (r3v8 d87.bb), (r3v12 d87.bb) binds: [B:16:0x006e, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r4v3 java.lang.Object) = (r4v7 java.lang.Object), (r4v0 java.lang.Object) binds: [B:16:0x006e, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r5v1 java.util.List) = (r5v2 java.util.List), (r5v5 java.util.List) binds: [B:16:0x006e, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r12v3 c61.ch6) = (r12v4 c61.ch6), (r12v9 c61.ch6) binds: [B:16:0x006e, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r13v2 d87.bc_) = (r13v3 d87.bc_), (r13v8 d87.bc_) binds: [B:16:0x006e, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d8 A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:29:0x00d0, B:31:0x00d8, B:34:0x00e0, B:37:0x00e6, B:38:0x00f0, B:40:0x00f4, B:43:0x0100, B:44:0x0105), top: B:47:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0 A[Catch: all -> 0x00de, TRY_LEAVE, TryCatch #0 {all -> 0x00de, blocks: (B:29:0x00d0, B:31:0x00d8, B:34:0x00e0, B:37:0x00e6, B:38:0x00f0, B:40:0x00f4, B:43:0x0100, B:44:0x0105), top: B:47:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6 A[Catch: all -> 0x00de, TRY_ENTER, TryCatch #0 {all -> 0x00de, blocks: (B:29:0x00d0, B:31:0x00d8, B:34:0x00e0, B:37:0x00e6, B:38:0x00f0, B:40:0x00f4, B:43:0x0100, B:44:0x0105), top: B:47:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0 A[Catch: all -> 0x00de, TryCatch #0 {all -> 0x00de, blocks: (B:29:0x00d0, B:31:0x00d8, B:34:0x00e0, B:37:0x00e6, B:38:0x00f0, B:40:0x00f4, B:43:0x0100, B:44:0x0105), top: B:47:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f4 A[Catch: all -> 0x00de, TRY_LEAVE, TryCatch #0 {all -> 0x00de, blocks: (B:29:0x00d0, B:31:0x00d8, B:34:0x00e0, B:37:0x00e6, B:38:0x00f0, B:40:0x00f4, B:43:0x0100, B:44:0x0105), top: B:47:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0100 A[Catch: all -> 0x00de, TRY_ENTER, TryCatch #0 {all -> 0x00de, blocks: (B:29:0x00d0, B:31:0x00d8, B:34:0x00e0, B:37:0x00e6, B:38:0x00f0, B:40:0x00f4, B:43:0x0100, B:44:0x0105), top: B:47:0x00d0 }] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r4 != r6) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
    
        if (r4 == r6) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c2 -> B:27:0x00c5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V(c61.ch6 r12, d87.bc_ r13, d70.v r14) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bardhub.mutations.d.V(c61.ch6, d87.bc_, d70.v):java.lang.Object");
    }
}
