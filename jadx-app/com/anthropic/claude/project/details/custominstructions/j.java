package com.anthropic.claude.project.details.custominstructions;

import f44.q2;
import g16.b2;
import g51.r;
import g90.cq;
import h9.bf;
import h9.l;
import k67.bc_;
import p70.b8;
import p70.m;
import p76.n;
import q13.c5;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j {
    public static final n B = new n(5, 8, 1);
    public static final n C;

    static {
        n nVar = cq.B;
        C = new n(5, cq.B.CG, 1);
    }

    public static final g B(CustomInstructionsDialogRoute.EditCustomInstructions editCustomInstructions, bf bfVar, int i) {
        b2 b2Var = (b2) bfVar.Q(g17.b.B);
        boolean zBN = bc_.BN(false, bfVar, 1);
        p70.h hVarB = b8.B(g.class);
        c5 c5Var = c5.B;
        Object objBV = bfVar.BV();
        if (objBV == l.B) {
            objBV = h.CF;
            bfVar.CQ(objBV);
        }
        p69.g gVar = (p69.g) ((m) objBV);
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.N(editCustomInstructions)) && (i & 6) != 4) {
            z = false;
        }
        return (g) l01.b.R(hVarB, "edit_custom_instructions_typed", c5Var, gVar, null, (p69.g) r.C(bfVar, bfVar.N(b2Var) | z | bfVar.M(zBN), new q2((Object) editCustomInstructions, (Object) b2Var, zBN, (byte) 23)), bfVar, 3120, 16);
    }
}
