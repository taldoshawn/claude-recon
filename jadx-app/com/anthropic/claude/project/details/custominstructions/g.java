package com.anthropic.claude.project.details.custominstructions;

import c68.b1;
import c68.b8;
import c68.c5;
import d55.fc;
import g06.t;
import g3.w;
import g90.d4;
import h14.bc_;
import h9.cj;
import i50.cv;
import i88.ck;
import p70.q;
import p79.x;
import p90.b9;
import p92.k;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends t {
    public final CustomInstructionsDialogRoute.EditCustomInstructions CG;
    public final ck CH;
    public final k CJ;
    public final cj CK;
    public final w CL;
    public String CM;
    public boolean CN;
    public final b8 CP;
    public int JX;
    public final bc_ JZ;
    public final d4 K0;
    public final cj K1;

    public g(CustomInstructionsDialogRoute.EditCustomInstructions editCustomInstructions, ck ckVar, g12.j jVar, boolean z, b1 b1Var, String str) {
        super(jVar);
        this.CG = editCustomInstructions;
        this.CH = ckVar;
        this.CJ = i3.b.J();
        this.CK = h9.j.BH(i76.b.CF);
        d21.h hVarC = ckVar.K.C(editCustomInstructions.B);
        String str2 = hVarC != null ? hVarC.S : null;
        str2 = str2 == null ? "" : str2;
        this.CL = new w(str != null ? str : str2, 2);
        this.CM = x.FG(str2).toString();
        this.CN = str != null;
        b8 b8Var = new b8(2, b1Var, editCustomInstructions.B);
        this.CP = b8Var;
        this.JX = 1;
        byte b = 0;
        this.JZ = new bc_(new c(this, g.class, "holdsUnsavedInput", "getHoldsUnsavedInput()Z", 0), new cv((Object) this, (byte) 10), new d(0, b8Var, null, "", "52a49c439167", 0));
        this.K0 = z ? new d4(j.C, true, new c5(b1Var, 5, b), 4) : null;
        this.K1 = h9.j.BH(null);
        b9.BF(this.CF, null, 0, new b(this, str), 3);
    }

    public final i76.b NZ() {
        return (i76.b) this.CK.getValue();
    }

    public final boolean P0() {
        return !q.H(fc.L(this.CL.G().CH), this.CM);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        if (r7.N(r0, r11) == r4) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P1(boolean r10, d37.hj r11) {
        /*
            r9 = this;
            java.lang.Object r3 = r11.CH
            p51.j.F(r3)
            byte r5 = r11.CJ
            p51.b2 r6 = p51.b2.B
            p92.k r7 = r9.CJ
            p59.b r4 = p59.b.CF
            r1 = 1
            r2 = 3
            r8 = 2
            if (r5 == 0) goto L1f
            if (r5 == r1) goto L1c
            if (r5 == r8) goto L19
            if (r5 != r2) goto L95
            return r6
        L19:
            boolean r10 = r11.CG
            goto L58
        L1c:
            boolean r10 = r11.CG
            goto L39
        L1f:
            com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute$EditCustomInstructions r0 = r9.CG
            java.lang.String r3 = r0.B
            r11.CG = r10
            r11.CJ = r1
            i88.ck r0 = r9.CH
            r0.getClass()
            h91.f3 r1 = new h91.f3
            r5 = 21
            r1.<init>(r0, r11, r5)
            java.lang.Object r3 = r0.BS(r3, r1)
            if (r3 == r4) goto L94
        L39:
            java.lang.String r3 = (java.lang.String) r3
            if (r10 == 0) goto L4a
            if (r3 == 0) goto L95
            java.lang.CharSequence r0 = p79.x.FG(r3)
            java.lang.String r0 = r0.toString()
            r9.CM = r0
            goto L95
        L4a:
            if (r3 != 0) goto L65
            r11.CG = r10
            r11.CJ = r8
            i76.d r0 = i76.d.CH
            java.lang.Object r0 = r7.N(r0, r11)
            if (r0 == r4) goto L94
        L58:
            r11.CG = r10
            r11.CJ = r2
            i76.c r0 = i76.c.CH
            java.lang.Object r11 = r7.N(r0, r11)
            if (r11 == r4) goto L94
            return r6
        L65:
            java.lang.CharSequence r0 = p79.x.FG(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r9.CM
            boolean r0 = p70.q.H(r0, r1)
            if (r0 != 0) goto L95
            java.lang.CharSequence r0 = p79.x.FG(r3)
            java.lang.String r0 = r0.toString()
            r9.CM = r0
            g3.w r0 = r9.CL
            k67.fx.C(r0, r3)
            i76.f r0 = new i76.f
            r0.<init>(r3)
            r11.CG = r10
            r1 = 4
            r11.CJ = r1
            java.lang.Object r11 = r7.N(r0, r11)
            if (r11 != r4) goto L95
        L94:
            return r4
        L95:
            i76.b r0 = i76.b.CG
            h9.cj r9 = r9.CK
            r9.setValue(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.project.details.custominstructions.g.P1(boolean, d37.hj):java.lang.Object");
    }
}
