package com.anthropic.claude.chat.navigation;

import d98.gd;
import e58.c7;
import e58.cd;
import h9.b7;
import h9.bf;
import h9.bs;
import h9.l;
import h9.m;
import k58.b0;
import k58.bb;
import k58.c6;
import k58.dm;
import k58.w;
import l04.b6;
import p69.g;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final gd B(bb bbVar, m mVar) {
        b6 b6Var = bbVar.B;
        b7 b7Var = b0.C;
        bf bfVar = (bf) mVar;
        w wVarM = dm.M(b6Var, b8.B(ChatArtifactHint.class), (l04.bf) bfVar.Q(b7Var), bfVar);
        Object objBV = bfVar.BV();
        bs bsVar = l.B;
        if (objBV == bsVar) {
            objBV = cd.CG;
            bfVar.CQ(objBV);
        }
        c6 c6VarB = dm.B(wVarM, (g) objBV, bfVar);
        l04.bf bfVar2 = (l04.bf) bfVar.Q(b7Var);
        if (bfVar2 == null) {
            bfVar.CD(1844217834);
            bfVar2 = (l04.bf) bfVar.Q(b0.D);
        } else {
            bfVar.CD(1844216563);
        }
        bfVar.Z(false);
        w wVarM2 = dm.M(b6Var, b8.B(ChatOpenedForTyping.class), bfVar2, bfVar);
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = new c7((byte) 1);
            bfVar.CQ(objBV2);
        }
        c6 c6VarB2 = dm.B(wVarM2, (g) objBV2, bfVar);
        w wVarM3 = dm.M(b6Var, b8.B(ChatMessageHint.class), (l04.bf) bfVar.Q(b7Var), bfVar);
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = cd.CH;
            bfVar.CQ(objBV3);
        }
        c6 c6VarB3 = dm.B(wVarM3, (g) objBV3, bfVar);
        w wVarM4 = dm.M(b6Var, b8.B(ChatNamedAgain.class), (l04.bf) bfVar.Q(b7Var), bfVar);
        Object objBV4 = bfVar.BV();
        if (objBV4 == bsVar) {
            objBV4 = new c7((byte) 2);
            bfVar.CQ(objBV4);
        }
        return new gd(c6VarB, c6VarB2, c6VarB3, dm.B(wVarM4, (g) objBV4, bfVar));
    }
}
