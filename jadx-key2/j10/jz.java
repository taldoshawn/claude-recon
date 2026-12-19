package j10;

import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.z1;
import i97.vk;
import j18.dm2;
import j18.dm4;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes2.dex */
public final class jz implements j2, j9 {
    public final i22.k B;
    public final jv C;
    public final jb D;
    public final q14.c F;
    public final g12.j G;
    public final g73.b H;
    public final pf J;

    public jz(i22.k kVar, jv jvVar, jb jbVar, q14.c cVar, g12.j jVar, g73.b bVar, pf pfVar) {
        this.B = kVar;
        this.C = jvVar;
        this.D = jbVar;
        this.F = cVar;
        this.G = jVar;
        this.H = bVar;
        this.J = pfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0101, code lost:
    
        if (r3 == r16) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0101 -> B:21:0x0104). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object P(p70.b5 r11, p70.b5 r12, j10.jz r13, java.lang.String r14, p70.b7 r15, f80.m r16, p70.b5 r17, p70.b7 r18, j10.jx r19) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.jz.P(p70.b5, p70.b5, j10.jz, java.lang.String, p70.b7, f80.m, p70.b5, p70.b7, j10.jx):java.lang.Object");
    }

    @Override // j10.j2
    public final Object B(String str, String str2, String str3, String str4, f52.b0 b0Var) {
        return N(str, str2, str3, str4, new f67.x(this, b0Var, (byte) 25));
    }

    @Override // j10.j2
    public final Object BG(String str, p58.f fVar) {
        g73.b bVar = this.H;
        return F(str, p52.v.S(new dm2(bVar.B().D(), bVar.B().D(), j18.pn.C())), null, fVar);
    }

    @Override // j10.j2
    public final Object BS(String str, p58.f fVar) {
        return M(str, new jw(this, fVar, (byte) 3));
    }

    @Override // j10.j9
    public final Object C(String str, i97.l1 l1Var) {
        return R(str, new jw(this, l1Var, (byte) 5));
    }

    @Override // j10.j2
    public final Object CR(String str, String str2, String str3, p58.f fVar) {
        return F(str, p52.v.S(new dm4(str3, new j18.bc_(new j18.bf(str2)), null, null, null, null, false, false, null, null, 32761)), null, fVar);
    }

    @Override // j10.j9
    public final Object D(String str, String str2, i97.l3 l3Var) {
        i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/files");
        mVar.N("sessionId", j77.z.C1(str));
        mVar.K(new j18.j(str2), i93.h.BG());
        return this.B.C(mVar.C(), i93.m.BL(), l3Var);
    }

    @Override // j10.j2
    public final Object DZ(String str, String str2, i97.l3 l3Var) {
        g73.b bVar = this.H;
        return F(str, p52.v.S(new dm2(bVar.B().D(), bVar.B().D(), j18.pn.L(str2))), null, l3Var);
    }

    @Override // j10.j9
    public final Object F(String str, List list, String str2, p58.f fVar) {
        return Q(str, list, str2, new jw(this, fVar, (byte) 4));
    }

    @Override // j10.j2
    public final Object F6(String str, String str2, String str3, String str4, Map map, p58.f fVar) {
        return G(str, str2, str3, str4, map, new jw(this, fVar, (byte) 0));
    }

    @Override // j10.j2
    public final Object FF(String str, String str2, String str3, String str4, String str5, p58.f fVar) {
        return J(str, str2, str3, str4, str5, new jw(this, fVar, (byte) 1));
    }

    public final Object G(String str, String str2, String str3, String str4, Map map, jw jwVar) {
        Object objB = jwVar.CG;
        p51.j.F(objB);
        if (!jwVar.CJ) {
            d27.c cVar = new d27.c(new IllegalStateException("Only its own card can allow this request"));
            if (!this.J.C(str, str2)) {
                cVar = null;
            }
            if (cVar != null) {
                return cVar;
            }
            List listS = p52.v.S(m.G(this.H, str2, str3, str4, true, map, null, null, false, true, null, null, false, null, null, null, 129152));
            jwVar.CJ = true;
            jc jcVar = (jc) this.D;
            objB = jcVar.B(str, listS, null, new z1(jcVar, jwVar, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        return new d27.f(i, p51.b2.B);
    }

    @Override // j10.j2
    public final Object GF(String str, String str2, p58.f fVar) {
        return K(str, str2, new jw(this, fVar, (byte) 2));
    }

    public final Object H(String str, String str2, String str3, String str4, Map map, String str5, vk vkVar) {
        String str6 = str5;
        Object cVar = vkVar.CG;
        p51.j.F(cVar);
        if (vkVar.CH) {
            str6 = (String) vkVar.CJ;
        } else {
            vkVar.CJ = str6;
            vkVar.CH = true;
            cVar = new d27.c(new IllegalStateException("Only its own card can allow this request"));
            if (!this.J.C(str, str2)) {
                cVar = null;
            }
            if (cVar == null) {
                List listS = p52.v.S(m.G(this.H, str2, str3, str4, true, map, null, null, false, false, null, null, false, str6, null, null, 69760));
                jc jcVar = (jc) this.D;
                cVar = jcVar.B(str, listS, null, new z1(jcVar, vkVar, (byte) 12));
            }
            p59.b bVar = p59.b.CF;
            if (cVar == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) cVar;
        if (str6 != null && (gVar instanceof d27.f)) {
            d27.f fVar = (d27.f) gVar;
            j18.cb cbVar = (j18.cb) fVar.CG;
            if (cbVar != null ? p70.q.H(cbVar.B38(), Boolean.TRUE) : false) {
                int i = fVar.CF;
                return new d27.b(i, new ClaudeApiError$OtherApiError(null, "the server did not know the key the Approve was signed with", new Integer(i), null, null, null, null, null, null, null, null, 8184), (p80.j) null, 12);
            }
        }
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar2 = (d27.f) gVar;
        int i24 = fVar2.CF;
        return new d27.f(i24, p51.b2.B);
    }

    public final Object J(String str, String str2, String str3, String str4, String str5, jw jwVar) {
        Object objB = jwVar.CG;
        p51.j.F(objB);
        if (!jwVar.CJ) {
            jwVar.CJ = true;
            List listS = p52.v.S(m.G(this.H, str2, str3, str5, false, p52.bb.CF, null, str4, false, false, null, null, str5 != null, null, null, null, 108544));
            jc jcVar = (jc) this.D;
            objB = jcVar.B(str, listS, null, new z1(jcVar, jwVar, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        return new d27.f(i, p51.b2.B);
    }

    public final Object K(String str, String str2, jw jwVar) {
        int i;
        Object objC = jwVar.CG;
        p51.j.F(objC);
        if (!jwVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CG, "v1/code/sessions/{sessionId}/composer_notices/{noticeId}/dismiss");
            mVar.N("sessionId", j77.z.C1(str));
            mVar.N("noticeId", str2);
            i22.n nVarC = mVar.C();
            q13.cm cmVar = q13.cm.C;
            jwVar.CJ = true;
            objC = this.B.C(nVarC, cmVar, jwVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objC;
        return ((gVar instanceof d27.b) && (i = ((d27.b) gVar).CF) == 404) ? new d27.f(i, p51.b2.B) : gVar;
    }

    @Override // j10.j2
    public final Object L(String str, String str2, String str3, String str4, Map map, String str5, p58.f fVar) {
        return H(str, str2, str3, str4, map, str5, new vk(this, fVar, (byte) 9));
    }

    public final Object M(String str, jw jwVar) {
        g31.j jVar = g31.j.CG;
        Object objF = jwVar.CG;
        p59.b bVar = p59.b.CF;
        try {
            if (jwVar.CJ) {
                p51.j.F(objF);
            } else {
                p51.j.F(objF);
                List listS = p52.v.S(new dm2(this.H.B().D(), this.H.B().D(), j18.pn.J()));
                jwVar.CJ = true;
                objF = F(str, listS, null, jwVar);
                if (objF == bVar) {
                    return bVar;
                }
            }
            d27.g gVar = (d27.g) objF;
            int iB2 = c68.p.B2(gVar);
            if (iB2 == -1) {
                throw new NoWhenBranchMatchedException();
            }
            if (iB2 != 0) {
                d27.d dVar = (d27.d) gVar;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(jVar)) {
                    mVar.J(jVar, "Claude", "Interrupt not sent: ".concat(i93.x.BV(dVar)));
                }
            }
            return gVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            c48.m mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(jVar)) {
                d55.fc.P("Interrupt not sent: ", c68.p.N(e14), mVar2, jVar, "Claude");
            }
            return new d27.c(e14);
        }
    }

    public final Object N(String str, String str2, String str3, String str4, f67.x xVar) {
        p70.b5 b5Var;
        p70.b5 b5Var2;
        p70.b7 b7Var;
        Object objP = xVar.CG;
        p51.j.F(objP);
        if (xVar.CH) {
            b7Var = (p70.b7) xVar.CL;
            b5Var2 = (p70.b5) xVar.CK;
            b5Var = (p70.b5) xVar.CJ;
        } else {
            if (str2.length() == 0 || str3.length() == 0 || str4.length() == 0) {
                return new d27.f(200, null);
            }
            String strC1 = j77.z.C1(str);
            f80.m mVar = new f80.m(str2, str3, str4);
            p70.b7 b7Var2 = new p70.b7();
            b5Var = new p70.b5();
            p70.b5 b5Var3 = new p70.b5();
            b5Var2 = new p70.b5();
            b7Var = new p70.b7();
            xVar.CJ = b5Var;
            xVar.CK = b5Var2;
            xVar.CL = b7Var;
            xVar.CH = true;
            objP = P(b5Var, b5Var3, this, strC1, b7Var2, mVar, b5Var2, b7Var, new jx(xVar));
            p59.b bVar = p59.b.CF;
            if (objP == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objP;
        if (b5Var2.CF > 0) {
            g59.b1 b1Var = g59.b1.B;
            SilentException silentException = new SilentException("Dropped undecodable session events while reading a pending tool-permission request's input");
            p51.k kVar = new p51.k("dropped_events", new Integer(b5Var2.CF));
            p51.k kVar2 = new p51.k("total_events", new Integer(b5Var.CF));
            String str5 = (String) b7Var.CF;
            if (str5 == null) {
                str5 = "";
            }
            g59.b1.M(b1Var, silentException, null, g59.z.CG, p52.bk.BC(kVar, kVar2, new p51.k("first_class", str5)), p52.v.S("parked-request-input-event-decode-drop"), 18);
        }
        return gVar;
    }

    public final Object Q(String str, List list, String str2, jw jwVar) {
        Object objB = jwVar.CG;
        p51.j.F(objB);
        if (!jwVar.CJ) {
            jwVar.CJ = true;
            jc jcVar = (jc) this.D;
            objB = jcVar.B(str, list, str2, new z1(jcVar, jwVar, (byte) 12));
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        d27.g gVar = (d27.g) objB;
        int iB2 = c68.p.B2(gVar);
        if (iB2 == -1) {
            o80.k.X();
            return null;
        }
        if (iB2 != 0) {
            return gVar;
        }
        d27.f fVar = (d27.f) gVar;
        int i = fVar.CF;
        return new d27.f(i, p51.b2.B);
    }

    public final Object R(String str, jw jwVar) {
        Object objG = jwVar.CG;
        p51.j.F(objG);
        if (!jwVar.CJ) {
            i22.m mVar = new i22.m(i22.bh.CF, "v1/code/sessions/{sessionId}");
            mVar.P = true;
            mVar.H("Cache-Control", "no-cache, no-store");
            mVar.N("sessionId", j77.z.C1(str));
            i22.n nVarC = mVar.C();
            l lVar = new l((byte) 9);
            jwVar.CJ = true;
            objG = this.B.G(nVarC, lVar, jwVar);
            p59.b bVar = p59.b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        d27.f fVar = objG instanceof d27.f ? (d27.f) objG : null;
        if (fVar != null) {
            return (p80.n) fVar.CG;
        }
        return null;
    }
}
