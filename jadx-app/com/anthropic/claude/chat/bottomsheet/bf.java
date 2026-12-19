package com.anthropic.claude.chat.bottomsheet;

import d38.gr;
import d98.bb2;
import d98.bg6;
import d98.br7;
import e81.h3;
import e81.jh;

/* JADX INFO: loaded from: classes4.dex */
public final class bf implements e64.b3 {
    public final /* synthetic */ ds B;
    public final /* synthetic */ bg6 C;
    public final /* synthetic */ h35.c3 D;
    public final /* synthetic */ p69.b F;
    public final /* synthetic */ k51.bk G;
    public final /* synthetic */ h9.c6 H;
    public final /* synthetic */ jh J;
    public final /* synthetic */ bb2 K;
    public final /* synthetic */ ChatScreenFileSheetDestination L;
    public final /* synthetic */ p69.g M;

    public bf(ds dsVar, bg6 bg6Var, h35.c3 c3Var, p69.b bVar, k51.bk bkVar, h9.c6 c6Var, jh jhVar, bb2 bb2Var, ChatScreenFileSheetDestination chatScreenFileSheetDestination, p69.g gVar) {
        this.B = dsVar;
        this.C = bg6Var;
        this.D = c3Var;
        this.F = bVar;
        this.G = bkVar;
        this.H = c6Var;
        this.J = jhVar;
        this.K = bb2Var;
        this.L = chatScreenFileSheetDestination;
        this.M = gVar;
    }

    @Override // e64.b3
    public final Enum B(Object obj, p58.f fVar) {
        return J((ChatScreenFileSheetDestination.TextFile) obj, new bd(this, fVar));
    }

    @Override // e64.b3
    public final d73.h C() {
        return ((ChatScreenFileSheetDestination.TextFile) this.B.B()).F;
    }

    @Override // e64.b3
    public final boolean D(br7 br7Var) {
        d73.h hVar;
        ds dsVar = this.B;
        d73.h hVar2 = ((ChatScreenFileSheetDestination.TextFile) dsVar.F()).F;
        if (hVar2 == null) {
            return false;
        }
        ChatScreenFileSheetDestination.TextFile textFileW = d98.dm.W(this.C, (ChatScreenFileSheetDestination.TextFile) dsVar.F(), br7Var);
        Boolean boolValueOf = null;
        if (textFileW != null && (hVar = textFileW.F) != null) {
            boolValueOf = Boolean.valueOf(d74.x.BD(hVar2, hVar));
        }
        return p70.q.H(boolValueOf, Boolean.TRUE);
    }

    @Override // e64.b3
    public final boolean F() {
        k51.bk bkVar;
        return ((Boolean) this.H.getValue()).booleanValue() || (this.D.C() && ((Boolean) this.F.invoke()).booleanValue()) || ((bkVar = this.G) != null && bkVar.B());
    }

    @Override // e64.b3
    public final Object G(br7 br7Var) {
        return d98.dm.W(this.C, (ChatScreenFileSheetDestination.TextFile) this.B.F(), br7Var);
    }

    @Override // e64.b3
    public final boolean H(Object obj) {
        ChatScreenFileSheetDestination.TextFile textFile = (ChatScreenFileSheetDestination.TextFile) obj;
        ChatScreenFileSheetDestination chatScreenFileSheetDestinationL = this.K.L();
        ChatScreenFileSheetDestination.TextFile textFile2 = chatScreenFileSheetDestinationL instanceof ChatScreenFileSheetDestination.TextFile ? (ChatScreenFileSheetDestination.TextFile) chatScreenFileSheetDestinationL : null;
        ChatScreenFileSheetDestination chatScreenFileSheetDestination = this.L;
        if (!p70.q.H(textFile2, chatScreenFileSheetDestination)) {
            return false;
        }
        ds dsVar = this.B;
        String str = ((ChatScreenFileSheetDestination.TextFile) dsVar.F()).B.B;
        dsVar.CH.invoke(textFile);
        dsVar.CJ.setValue(textFile);
        dsVar.CK.add(textFile);
        dsVar.CL.setValue(Boolean.TRUE);
        if (str != null) {
            String str2 = ((ChatScreenFileSheetDestination.TextFile) chatScreenFileSheetDestination).B.B;
            if (!(str2 != null ? str.equals(str2) : false)) {
                this.J.D.B.BS(new k32.cp(str));
            }
        }
        this.M.invoke(textFile.B.C);
        return true;
    }

    public final Enum J(ChatScreenFileSheetDestination.TextFile textFile, bd bdVar) throws Throwable {
        Object objD = bdVar.CF;
        p51.j.F(objD);
        if (!bdVar.CH) {
            h3 h3VarF = this.C.F(textFile.VZ(), textFile.HX());
            k26.bb bbVar = textFile.B;
            bdVar.CH = true;
            jh jhVar = this.J;
            jhVar.getClass();
            objD = jhVar.D(h3VarF, bbVar, false, new gr(jhVar, bdVar, (byte) 6));
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        e81.b2 b2Var = (e81.b2) objD;
        if (b2Var instanceof e81.t) {
            return e64.b6.CF;
        }
        if ((b2Var instanceof e81.w) || p70.q.H(b2Var, e81.z.CH)) {
            return e64.b6.CH;
        }
        if (p70.q.H(b2Var, e81.b0.CH) || p70.q.H(b2Var, e81.v.CH) || p70.q.H(b2Var, e81.x.CH)) {
            return e64.b6.CG;
        }
        o80.k.X();
        return null;
    }
}
