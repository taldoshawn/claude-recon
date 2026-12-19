package com.anthropic.claude.pro.referral;

import g32.s;
import g51.d;
import h75.j6;
import h9.bf;
import h9.ct;
import h9.j;
import h9.m;
import i63.c;
import i68.f;
import i68.g;
import i9.k;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {
    public static final b B = new b();

    public final void B(g gVar, p69.b bVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1749844042);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.J(gVar.ordinal()) ? 4 : 2) | i;
        }
        if (d.JF(bfVar, d.BB(bfVar, this, i, d.G7(bfVar, bVar, i, i24)))) {
            j.C(s.K(GuestPass.CF, true, null, bfVar, 4), k.G(493643018, new j6((byte) 24, (Object) gVar, bVar), bfVar), bfVar, 48);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c((Object) this, (Object) gVar, (Object) bVar, i, (byte) 4);
        }
    }
}
