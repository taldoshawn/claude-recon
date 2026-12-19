package com.anthropic.claude.chat.bottomsheet;

import d98.bb2;
import d98.bg6;
import d98.br7;
import d98.bx1;
import d98.bx2;
import e81.h3;
import e81.hr;
import e81.hs;
import e81.jh;
import h34.hl;

/* JADX INFO: loaded from: classes4.dex */
public final class bb implements e64.b3 {
    public final /* synthetic */ dr B;
    public final /* synthetic */ bg6 C;
    public final /* synthetic */ p69.b D;
    public final /* synthetic */ m4.dt F;
    public final /* synthetic */ h35.c3 G;
    public final /* synthetic */ p69.b H;
    public final /* synthetic */ k51.bk J;
    public final /* synthetic */ h9.c6 K;
    public final /* synthetic */ h9.c6 L;
    public final /* synthetic */ h9.c6 M;
    public final /* synthetic */ h9.c6 N;
    public final /* synthetic */ jh P;
    public final /* synthetic */ bb2 Q;
    public final /* synthetic */ ChatScreenFileSheetDestination R;
    public final /* synthetic */ p69.g S;

    public bb(dr drVar, bg6 bg6Var, p69.b bVar, m4.dt dtVar, h35.c3 c3Var, p69.b bVar2, k51.bk bkVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, jh jhVar, bb2 bb2Var, ChatScreenFileSheetDestination chatScreenFileSheetDestination, p69.g gVar) {
        this.B = drVar;
        this.C = bg6Var;
        this.D = bVar;
        this.F = dtVar;
        this.G = c3Var;
        this.H = bVar2;
        this.J = bkVar;
        this.K = c6Var;
        this.L = c6Var2;
        this.M = c6Var3;
        this.N = c6Var4;
        this.P = jhVar;
        this.Q = bb2Var;
        this.R = chatScreenFileSheetDestination;
        this.S = gVar;
    }

    @Override // e64.b3
    public final Enum B(Object obj, p58.f fVar) {
        return J((ChatScreenFileSheetDestination.OfficeFile) obj, new b9(this, fVar));
    }

    @Override // e64.b3
    public final d73.h C() {
        return ((ChatScreenFileSheetDestination.OfficeFile) this.B.B()).G;
    }

    @Override // e64.b3
    public final boolean D(br7 br7Var) {
        d73.h hVar = ((ChatScreenFileSheetDestination.OfficeFile) this.B.F()).G;
        return hVar != null && d74.x.BD(hVar, br7Var.B51((String) this.C.B.CM));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0023  */
    @Override // e64.b3
    public final boolean F() {
        boolean z;
        k51.bk bkVar;
        if (!((Boolean) this.K.getValue()).booleanValue()) {
            z = ((Boolean) ((p69.b) this.L.getValue()).invoke()).booleanValue();
        }
        return ((((Boolean) this.M.getValue()).booleanValue() || z) && (((Boolean) this.D.invoke()).booleanValue() || !this.F.C())) || (this.G.C() && ((Boolean) this.H.invoke()).booleanValue()) || ((Boolean) ((p69.g) this.N.getValue()).invoke(Boolean.valueOf(z))).booleanValue() || ((bkVar = this.J) != null && bkVar.B());
    }

    @Override // e64.b3
    public final Object G(br7 br7Var) {
        ChatScreenFileSheetDestination.OfficeFile officeFile = (ChatScreenFileSheetDestination.OfficeFile) this.B.F();
        bg6 bg6Var = this.C;
        p51.k kVarS = d98.dm.S(bg6Var, br7Var);
        d73.h hVar = (d73.h) kVarS.CF;
        bx2 bx2Var = (bx2) kVarS.CG;
        bx1 bx1Var = bx2Var instanceof bx1 ? (bx1) bx2Var : null;
        if (bx1Var == null) {
            return null;
        }
        if (bx1Var.JZ != 2) {
            bx1Var = null;
        }
        if (bx1Var == null) {
            return null;
        }
        k26.bb bbVar = bx1Var.JX;
        h34.w wVarF = d98.dm.F(bg6Var, bbVar);
        hl hlVarBD = h36.b.BD(bbVar.getName(), bbVar.B39(), bg6Var.H);
        if (hlVarBD == null || !h36.b.BB(hlVarBD, wVarF)) {
            return null;
        }
        return new ChatScreenFileSheetDestination.OfficeFile(bbVar, wVarF, officeFile.D, bx1Var.K0, hVar, officeFile.H);
    }

    @Override // e64.b3
    public final boolean H(Object obj) {
        ChatScreenFileSheetDestination.OfficeFile officeFile = (ChatScreenFileSheetDestination.OfficeFile) obj;
        ChatScreenFileSheetDestination chatScreenFileSheetDestinationL = this.Q.L();
        if (!p70.q.H(chatScreenFileSheetDestinationL instanceof ChatScreenFileSheetDestination.OfficeFile ? (ChatScreenFileSheetDestination.OfficeFile) chatScreenFileSheetDestinationL : null, this.R)) {
            return false;
        }
        dr drVar = this.B;
        drVar.CH.invoke(officeFile);
        drVar.CJ.setValue(officeFile);
        drVar.CK.add(officeFile);
        drVar.CL.setValue(Boolean.TRUE);
        this.S.invoke(officeFile.B.C);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public final Enum J(ChatScreenFileSheetDestination.OfficeFile officeFile, b9 b9Var) throws Throwable {
        int iOrdinal;
        hr hrVar;
        Object objG = b9Var.CF;
        p51.j.F(objG);
        if (b9Var.CH) {
            iOrdinal = ((hs) objG).ordinal();
            if (iOrdinal != 0) {
                return e64.b6.CF;
            }
            if (iOrdinal == 1) {
                return e64.b6.CH;
            }
        } else {
            k26.bb bbVar = officeFile.B;
            String name = bbVar.getName();
            Long lB39 = bbVar.B39();
            bg6 bg6Var = this.C;
            hl hlVarBD = h36.b.BD(name, lB39, bg6Var.H);
            if (hlVarBD != null) {
                h3 h3VarF = bg6Var.F(officeFile.D, officeFile.F);
                k26.bb bbVar2 = officeFile.B;
                long jD = hlVarBD.D();
                int iOrdinal2 = hlVarBD.ordinal();
                if (iOrdinal2 != 0) {
                    hrVar = iOrdinal2 != 1 ? hr.None : hr.NotAnOleContainer;
                } else {
                    hrVar = hr.WholeZip;
                }
                b9Var.CH = true;
                jh jhVar = this.P;
                jhVar.getClass();
                objG = jhVar.G(h3VarF, bbVar2, jD, hrVar, new e39.bc_(jhVar, b9Var, (byte) 5));
                p59.b bVar = p59.b.CF;
                if (objG == bVar) {
                    return bVar;
                }
                iOrdinal = ((hs) objG).ordinal();
                if (iOrdinal != 0) {
                    return e64.b6.CF;
                }
                if (iOrdinal == 1) {
                    return e64.b6.CH;
                }
            }
        }
        return e64.b6.CG;
    }
}
