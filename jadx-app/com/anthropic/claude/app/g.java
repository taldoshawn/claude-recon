package com.anthropic.claude.app;

import d37.bg;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import i94.ch;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final p79.v B = new p79.v("/mobile/anthropic-interviewer/[a-z0-9]([a-z0-9_-]*[a-z0-9])?");

    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    public static final void B(ClaudeAppOverlay.AuthenticatedWeb authenticatedWeb, p69.b bVar, p69.j jVar, p69.j jVar2, h9.m mVar, int i) {
        p69.b bVar2;
        bf bfVar = (bf) mVar;
        bfVar.CG(970674603);
        int iGF = g51.d.GF(bfVar, jVar2, i, g51.d.GB(bfVar, jVar, i, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, authenticatedWeb, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            c6 c6Var = (c6) objBV;
            p69.b bVar3 = (p69.b) g51.r.C(bfVar, g51.r.D(iGF, 32), new d37.bf(bVar, c6Var, (byte) 0));
            String str = authenticatedWeb.D;
            if (str == null) {
                str = null;
            } else {
                if (!g65.b.B(str)) {
                    str = null;
                }
                if (str == null) {
                    str = null;
                }
            }
            if (str == null) {
                bfVar.CD(-646929847);
                bfVar.Z(false);
                bVar2 = null;
            } else {
                bfVar.CD(-646929846);
                bVar2 = (p69.b) g51.r.C(bfVar, g51.r.D(iGF, 2048) | bfVar.L(str) | bfVar.L(bVar3), new c18.t(jVar2, str, bVar3, c6Var, (byte) 2));
                bfVar.Z(false);
            }
            String str2 = authenticatedWeb.B;
            String str3 = authenticatedWeb.C;
            boolean zD = g51.r.D(iGF, 256) | bfVar.L(bVar3);
            Object objBV2 = bfVar.BV();
            if (zD || objBV2 == bsVar) {
                objBV2 = new f(bVar3, jVar);
                bfVar.CQ(objBV2);
            }
            ch.F(str2, str3, bVar3, (p69.g) objBV2, bVar2, authenticatedWeb.F, B.H(k26.b8.C(authenticatedWeb.B)), null, null, null, null, bfVar, 0, 0, 1920);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg((Object) authenticatedWeb, (Object) bVar, (Object) jVar, (Object) jVar2, i, (byte) 0);
        }
    }
}
