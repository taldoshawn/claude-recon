package com.anthropic.claude.conversation.bardhub.sessions;

import c61.cs0;
import c61.dg4;
import c61.kw;
import c61.lv;
import com.anthropic.claude.core.telemetry.SilentException;
import f07.b3;
import f15.gb;
import f41.kp;
import f44.mp;
import f53.j;
import f60.fk;
import f60.fr;
import f60.g;
import f60.j2;
import f60.j3;
import f60.j4;
import f60.j5;
import f60.x;
import f62.br;
import f62.c2;
import f62.jg;
import g59.b1;
import g59.z;
import j10.k1;
import java.util.Collections;
import java.util.Map;
import k32.c3;
import p52.v;
import p58.f;
import p58.k;
import p80.h;
import p80.n;
import p90.b4;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements j5 {
    public final br B;
    public final c2 C;
    public final k D;
    public final jg F;
    public final k1 G = new k1((byte) 3);

    public d(br brVar, c2 c2Var, b4 b4Var, jg jgVar) {
        this.B = brVar;
        this.C = c2Var;
        this.D = b4Var;
        this.F = jgVar;
    }

    public static j2 B(Exception exc, i28.b bVar) {
        String strB4 = i3.b.B4(exc);
        b1 b1Var = b1.B;
        SilentException silentException = new SilentException("shared session read failed: ".concat(strB4));
        Map mapSingletonMap = Collections.singletonMap("code", bVar != null ? bVar.CF : "none");
        mapSingletonMap.getClass();
        b1.M(b1Var, silentException, null, z.CG, mapSingletonMap, v.T("shared-session-read-failed", bVar != null ? bVar.CF : "none", strB4), 18);
        return new j2(fk.CM, 6);
    }

    public final Object C(String str, c3 c3Var, f fVar) {
        return b9.BX(this.D, new kp((Object) this, (Object) str, (Object) c3Var, (byte) 19), fVar);
    }

    public final j4 D(cs0 cs0Var) {
        String str;
        dg4 dg4Var = cs0Var.CN;
        if (dg4Var == null) {
            return null;
        }
        n nVar = n.CH;
        n nVarB = h.B(((Number) this.C.invoke()).longValue());
        lv lvVar = cs0Var.CJ;
        if (lvVar != null) {
            gb gbVarCB = b3.CB(lvVar, nVarB, this.G, this.F, dg4Var.CK, new j((byte) 13));
            if (gbVarCB != null) {
                g gVar = (g) gbVarCB.CG;
                g04.f fVar = new g04.f(new fr(x.CH, false), 14);
                fVar.R(new mp(gVar, (byte) 27));
                kw kwVar = (kw) gbVarCB.CF;
                String strB = null;
                if (kwVar != null && (str = kwVar.CL) != null) {
                    strB = k33.h.B(str);
                }
                String str2 = dg4Var.CJ;
                return new j3(fVar, strB, str2 != null ? k33.h.B(str2) : null, nVarB, dg4Var.CK);
            }
        }
        return B(new HubSharedSessionReader$NotTheWholeSession("a shared session's answer did not state the whole session"), null);
    }
}
