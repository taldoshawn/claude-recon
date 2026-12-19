package j11;

import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;
import d68.dg;
import i98.dq;
import j18.s4;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements f {
    public final p B;
    public final c7 C;
    public final q14.c D;
    public final g12.j F;
    public final g62.c G;

    public g(p pVar, c7 c7Var, q14.c cVar, g12.j jVar, g62.c cVar2) {
        this.B = pVar;
        this.C = c7Var;
        this.D = cVar;
        this.F = jVar;
        this.G = cVar2;
    }

    public final s4 B(String str, q14.b4 b4Var, String str2, String str3) {
        if (!p79.x.D1(str2)) {
            n nVarB = ((j) this.B).B(new h50.bj((Object) str, (Object) str2, (Object) str3, (Object) new dg(b4Var, (byte) 1), (byte) 26));
            int iT = i97.bj.T(nVarB);
            if (iT == -1) {
                o80.k.X();
                return null;
            }
            if (iT == 0) {
                m mVar = (m) nVarB;
                String strB = mVar.B();
                byte[] bArr = h.B;
                return new s4(strB, h.G(mVar.C()));
            }
            if (iT != 1) {
                Throwable thB38 = ((k) nVarB).B38();
                g31.c cVar = g31.c.CG;
                c48.m mVar2 = g31.l.B;
                if (mVar2 != null && mVar2.H(cVar)) {
                    mVar2.J(cVar, "Claude", j7.b.V("Per-message attestation failed for ", str3, ": ", f07.bb.BN(thB38)));
                }
                SilentException.B(new SilentException(ss.N("ClientEventAttestation sign failed (", str3, ")"), thB38), g59.z.CG, p52.v.T("client_event_attestation_sign_failed", i3.b.B4(thB38)), 2);
            }
        }
        return null;
    }

    public final Object C(c0 c0Var, q14.b4 b4Var, p58.f fVar) {
        bk bkVar = (bk) this.C;
        if (!bkVar.C()) {
            return null;
        }
        g21.k kVar = bkVar.B;
        j09.b.C.getClass();
        if (g21.p.C(kVar, j09.b.B3())) {
            return p90.b9.BX(this.F.C(), new dq(this, c0Var, b4Var, (byte) 6), fVar);
        }
        return null;
    }
}
