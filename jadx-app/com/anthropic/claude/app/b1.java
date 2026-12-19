package com.anthropic.claude.app;

import c67.bg;
import h9.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements p93.q {
    public final /* synthetic */ c6 CF;
    public final /* synthetic */ j29.c CG;
    public final /* synthetic */ c6 CH;
    public final /* synthetic */ p69.j CJ;
    public final /* synthetic */ c6 CK;

    public b1(c6 c6Var, j29.c cVar, c6 c6Var2, p69.j jVar, c6 c6Var3) {
        this.CF = c6Var;
        this.CG = cVar;
        this.CH = c6Var2;
        this.CJ = jVar;
        this.CK = c6Var3;
    }

    public final Object B(String str, c69.h hVar) throws Throwable {
        Object objB;
        Object objC = hVar.CG;
        p51.j.F(objC);
        byte b = hVar.CH;
        j29.c cVar = this.CG;
        c6 c6Var = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        byte b44 = 1;
        if (b == 0) {
            if (!((Boolean) ((p69.b) c6Var.getValue()).invoke()).booleanValue()) {
                hVar.CJ = str;
                hVar.CH = (byte) 1;
                objC = b4.C(cVar, this.CH, this.CJ, new bg(hVar, b44));
                if (objC != bVar) {
                }
            }
        }
        str = (String) hVar.CJ;
        if (b != 1) {
            return b2Var;
        }
        ClaudeAppOverlay.FeedbackSheet feedbackSheetB38 = ClaudeAppOverlay.FeedbackSheet.B38((ClaudeAppOverlay.FeedbackSheet) objC, null, false, str, 127);
        if (!((Boolean) ((p69.b) c6Var.getValue()).invoke()).booleanValue()) {
            ((p69.g) this.CK.getValue()).invoke(feedbackSheetB38);
            return b2Var;
        }
        hVar.CJ = null;
        hVar.CH = (byte) 2;
        String str2 = feedbackSheetB38.B;
        if (str2 == null || (objB = cVar.B(str2, hVar)) != bVar) {
            objB = b2Var;
        }
        return objB == bVar ? bVar : b2Var;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        return B(((k32.f) obj).B, new c69.h(this, fVar, (byte) 1));
    }
}
