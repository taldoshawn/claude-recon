package i22;

import com.anthropic.claude.api.errors.NoRoomForAnswer;
import com.anthropic.claude.networking.http.ServerSentEventOutOfMemoryException;
import d48.cd;
import d54.ss;
import d98.fq;
import dalvik.annotation.optimization.NeverInline;
import f04.ds;
import h34.n3;
import h75.k5;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.SerializationException;
import q13.cm;

/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static final cm J = cm.C;
    public final bf B;
    public final q14.c C;
    public final c98.k D;
    public final List F;
    public final bn G;
    public final bz H;

    public k(bf bfVar, String str, q14.c cVar, c98.k kVar, List list, List list2, bn bnVar, g73.b bVar) {
        this.B = bfVar;
        this.C = cVar;
        this.D = kVar;
        this.F = list;
        this.G = bnVar;
        this.H = new bz(str, cVar, list2, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0037, please report this as an issue */
    public static Object J(n nVar, p69.j jVar, c62.b4 b4Var) {
        p70.b2 b2VarS;
        OutOfMemoryError e;
        Object objInvoke = b4Var.CH;
        if (b4Var.CK) {
            b2VarS = (p70.b2) b4Var.CG;
            nVar = (n) b4Var.CL;
            try {
                p51.j.F(objInvoke);
            } catch (OutOfMemoryError e14) {
                e = e14;
                if (b2VarS.CF) {
                    throw e;
                }
                g59.b1 b1Var = g59.b1.B;
                g59.b1.P(g59.z.CH, "Memory ran out while an event stream was read; the call failed in place of a crash", new g59.b2[0], p52.v.S("api_client_event_stream_out_of_memory"), nVar.N ? null : e, 32);
                p90.b9.X(b4Var.getContext());
                ServerSentEventOutOfMemoryException serverSentEventOutOfMemoryException = new ServerSentEventOutOfMemoryException();
                ds.BW(serverSentEventOutOfMemoryException, e);
                return new d27.c(serverSentEventOutOfMemoryException);
            }
        } else {
            b2VarS = fq.S(objInvoke);
            try {
                h81.b1 b1Var2 = new h81.b1(b2VarS, (byte) 16);
                b4Var.CL = nVar;
                b4Var.CG = b2VarS;
                b4Var.CK = true;
                objInvoke = jVar.invoke(b1Var2, b4Var);
                p59.b bVar = p59.b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            } catch (OutOfMemoryError e97) {
                e = e97;
                if (b2VarS.CF) {
                    throw e;
                }
                g59.b1 b1Var3 = g59.b1.B;
                g59.b1.P(g59.z.CH, "Memory ran out while an event stream was read; the call failed in place of a crash", new g59.b2[0], p52.v.S("api_client_event_stream_out_of_memory"), nVar.N ? null : e, 32);
                p90.b9.X(b4Var.getContext());
                ServerSentEventOutOfMemoryException serverSentEventOutOfMemoryException2 = new ServerSentEventOutOfMemoryException();
                ds.BW(serverSentEventOutOfMemoryException2, e);
                return new d27.c(serverSentEventOutOfMemoryException2);
            }
        }
        return (d27.g) objInvoke;
    }

    public static Object L(k kVar, n nVar, p69.g gVar, k5 k5Var, p69.g gVar2, p69.g gVar3, g51.l lVar, int i) {
        p69.g tVar = k5Var;
        if ((i & 4) != 0) {
            tVar = new i17.t((byte) 25);
        }
        if ((i & 8) != 0) {
            gVar2 = new i17.t((byte) 26);
        }
        return kVar.K(nVar, gVar, tVar, gVar2, gVar3, new d54.h(kVar, lVar, (byte) 14));
    }

    public final Object B(n nVar, bl blVar, q09.c cVar) throws Exception {
        if (cVar == J) {
            return p51.b2.B;
        }
        if (blVar.T() == 204 || blVar.T() == 205) {
            if (cVar.getDescriptor().C()) {
                return null;
            }
            f62.bs.H(z7.d.M(blVar.T(), "HTTP ", " has no body to decode into ", cVar.getDescriptor().DG(), "; if this endpoint can answer with no content, declare its response type nullable (or Unit when the body is never read)"));
            return null;
        }
        try {
            return this.G.B(this.C, cVar, blVar.F2());
        } catch (Exception e) {
            if (!nVar.L || (e instanceof IOException) || (e instanceof NoRoomForAnswer) || (e instanceof CancellationException)) {
                throw e;
            }
            String strDG = cVar.getDescriptor().DG();
            String strB4 = i3.b.B4(e);
            StringBuilder sb = new StringBuilder("The response to ");
            sb.append(nVar);
            sb.append(" could not be read as ");
            sb.append(strDG);
            sb.append(" (");
            SerializationException serializationException = new SerializationException(ss.P(sb, strB4, ")"));
            ds.BW(serializationException, e);
            throw serializationException;
        }
    }

    @NeverInline
    public final Object C(n nVar, q09.c cVar, p58.f fVar) {
        return G(nVar, new f(this, nVar, cVar, (byte) 1), fVar);
    }

    public final Object D(n nVar, p69.g gVar, p69.g gVar2, p58.f fVar) {
        return N(0, nVar, new g(this, gVar2, gVar, null, (byte) 0), fVar);
    }

    public final Object F(n nVar, p69.g gVar, n3 n3Var) {
        Object objH = n3Var.CG;
        p51.j.F(objH);
        if (!n3Var.CH) {
            n3Var.CH = true;
            objH = H(nVar, null, gVar, new c62.b2(this, n3Var, (byte) 26));
            p59.b bVar = p59.b.CF;
            if (objH == bVar) {
                return bVar;
            }
        }
        return ((d27.p) objH).B;
    }

    public final Object G(n nVar, p69.g gVar, p58.f fVar) {
        return F(nVar, gVar, new n3(this, fVar, (byte) 19));
    }

    public final Object H(n nVar, q09.c cVar, p69.g gVar, c62.b2 b2Var) {
        p70.b7 b7Var;
        Object objN = b2Var.CG;
        p51.j.F(objN);
        if (b2Var.CH) {
            b7Var = (p70.b7) b2Var.CJ;
        } else {
            b7Var = new p70.b7();
            cd cdVar = new cd(this, gVar, cVar, b7Var, null);
            b2Var.CJ = b7Var;
            b2Var.CH = true;
            objN = N(0, nVar, cdVar, b2Var);
            p59.b bVar = p59.b.CF;
            if (objN == bVar) {
                return bVar;
            }
        }
        d27.g gVar2 = (d27.g) objN;
        d27.p pVar = (d27.p) b7Var.CF;
        Object obj = null;
        if (pVar != null) {
            if (!p70.q.H(pVar.B, gVar2)) {
                pVar = null;
            }
            if (pVar != null) {
                obj = pVar.C;
            }
        }
        return new d27.p(gVar2, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r2 != r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r2 == r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(i22.n r9, p69.g r10, p69.g r11, p69.g r12, p69.g r13, d54.h r14) {
        /*
            r8 = this;
            java.lang.Object r2 = r14.CG
            byte r0 = r14.CH
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L17
            if (r0 == r1) goto Lf
            p51.j.F(r2)
            goto L73
        Lf:
            p51.j.F(r2)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            goto L35
        L13:
            r3 = move-exception
            goto L38
        L15:
            r0 = move-exception
            goto L61
        L17:
            p51.j.F(r2)
            i22.bz r0 = r8.H     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            i22.bk r5 = r0.B(r9)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            i22.bf r2 = r8.B     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            d37.l0 r4 = new d37.l0     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            r6 = r12
            r7 = r10
            r10 = r8
            r8 = r13
            r12 = 10
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            r14.CH = r1     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            java.lang.Object r2 = r2.B(r5, r4, r14)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            if (r2 == r3) goto L72
        L35:
            d27.g r2 = (d27.g) r2     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L15
            return r2
        L38:
            p58.k r14 = r14.getContext()
            p90.b9.X(r14)
            boolean r0 = r3 instanceof com.anthropic.claude.networking.http.TransportException
            r1 = 0
            if (r0 == 0) goto L47
            r1 = r3
            com.anthropic.claude.networking.http.TransportException r1 = (com.anthropic.claude.networking.http.TransportException) r1
        L47:
            r0 = 0
            if (r1 == 0) goto L4e
            java.lang.String r0 = r1.B()
        L4e:
            java.lang.String r1 = "POLICY_REFUSED"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto L5b
            d27.b r2 = h02.bk.BR()
            goto L75
        L5b:
            d27.c r2 = new d27.c
            r2.<init>(r3)
            goto L75
        L61:
            r1 = 2
            r14.CH = r1
            p58.k r14 = r14.getContext()
            p90.b9.X(r14)
            d27.c r2 = new d27.c
            r2.<init>(r0)
            if (r2 != r3) goto L73
        L72:
            return r3
        L73:
            d27.g r2 = (d27.g) r2
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i22.k.K(i22.n, p69.g, p69.g, p69.g, p69.g, d54.h):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if (r3 != r4) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r3 == r4) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(int r7, i22.n r8, p69.j r9, i22.j r10) {
        /*
            r6 = this;
            java.lang.Object r3 = r10.CH
            byte r0 = r10.CJ
            p59.b r4 = p59.b.CF
            r2 = 2
            r5 = 1
            if (r0 == 0) goto L20
            if (r0 == r5) goto L1c
            int r7 = r10.CG
            if (r0 == r2) goto L14
            p51.j.F(r3)
            goto L70
        L14:
            p51.j.F(r3)     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            goto L4c
        L18:
            r0 = move-exception
            goto L4f
        L1a:
            r5 = move-exception
            goto L5c
        L1c:
            p51.j.F(r3)
            return r3
        L20:
            p51.j.F(r3)
            java.util.List r0 = r6.F
            int r1 = r0.size()
            if (r7 != r1) goto L36
            r10.CG = r7
            r10.CJ = r5
            java.lang.Object r8 = r9.invoke(r8, r10)
            if (r8 == r4) goto L6f
            return r8
        L36:
            java.lang.Object r3 = r0.get(r7)     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            i22.b r3 = (i22.b) r3     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            d93.bb r5 = new d93.bb     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            r0 = 0
            r5.<init>(r6, r7, r9, r0)     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            r10.CG = r7     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            r10.CJ = r2     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            java.lang.Object r3 = r3.B(r8, r5, r10)     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            if (r3 == r4) goto L6f
        L4c:
            d27.g r3 = (d27.g) r3     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L1a
            return r3
        L4f:
            p58.k r10 = r10.getContext()
            p90.b9.X(r10)
            d27.c r3 = new d27.c
            r3.<init>(r0)
            goto L72
        L5c:
            r10.CG = r7
            r0 = 3
            r10.CJ = r0
            p58.k r10 = r10.getContext()
            p90.b9.X(r10)
            d27.c r3 = new d27.c
            r3.<init>(r5)
            if (r3 != r4) goto L70
        L6f:
            return r4
        L70:
            d27.g r3 = (d27.g) r3
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: i22.k.M(int, i22.n, p69.j, i22.j):java.lang.Object");
    }

    public final Object N(int i, n nVar, p69.j jVar, p58.f fVar) {
        return M(i, nVar, jVar, new j(this, fVar, (byte) 0));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k(bf bfVar, String str, q14.c cVar, c98.k kVar) {
        p52.b9 b9Var = p52.b9.CF;
        this(bfVar, str, cVar, kVar, b9Var, b9Var, v.D, null);
    }
}
