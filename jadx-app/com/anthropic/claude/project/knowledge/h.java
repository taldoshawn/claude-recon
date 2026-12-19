package com.anthropic.claude.project.knowledge;

import d37.b5;
import e4.dn;
import f53.cv;
import h02.b7;
import h34.fs;
import h34.g7;
import h39.b0;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import i63.b1;
import i88.ck;
import java.util.List;
import k67.gf;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends gf {
    public static final h C;

    static {
        int i = c.JX;
        C = new h(new b0("project_knowledge", b7.C4()));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0069  */
    @Override // k67.gf
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void B(c cVar, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(495523419);
        int iG7 = g51.d.G7(bfVar, gVar, i, g51.d.H4(bfVar, cVar, i, i));
        if (g51.d.J6(bfVar, iG7)) {
            String strB38 = cVar.B38();
            ProjectKnowledgePreviewDestination.Preview previewB39 = cVar.B39();
            ck ckVar = (ck) g17.b.C(ck.class, bfVar);
            p92.p pVar = (p92.p) bfVar.Q(k43.b.B);
            l08.j jVarG = p.G(bfVar);
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) g51.r.B(bfVar, new b1((byte) 15)), bfVar, 48);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                if (ckVar.X(strB38) != null) {
                    z = ckVar.M(strB38) != null;
                }
                objBV = b5.G(z, bfVar);
            }
            c6 c6Var2 = (c6) objBV;
            h9.j.L(bfVar, ckVar, (p69.j) g51.r.C(bfVar, bfVar.L(c6Var) | bfVar.N(jVarG) | bfVar.N(previewB39) | bfVar.N(ckVar) | bfVar.L(strB38) | g51.r.D(iG7, 32) | bfVar.N(pVar), new f(jVarG, previewB39, ckVar, strB38, gVar, pVar, c6Var, c6Var2)));
            h9.j.L(bfVar, ckVar, (p69.j) g51.r.C(bfVar, bfVar.N(ckVar) | bfVar.L(strB38) | bfVar.N(previewB39) | g51.r.D(iG7, 32), new g(ckVar, strB38, previewB39, gVar)));
            if (((Boolean) c6Var2.getValue()).booleanValue()) {
                bfVar.CD(336948039);
            } else {
                bfVar.CD(-543321866);
                h02.m.B(dn.B8(dn.F(j6.s.CF, 1.0f), null, 3), null, 0L, false, false, bfVar, 6, 30);
            }
            bfVar.Z(false);
            List listX = ckVar.X(strB38);
            List listM = ckVar.M(strB38);
            boolean zBooleanValue = ((Boolean) c6Var2.getValue()).booleanValue();
            g7 g7Var = (g7) bfVar.Q(fs.B());
            boolean zN = bfVar.N(ckVar) | bfVar.L(strB38);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new cv(ckVar, strB38, (byte) 28);
                bfVar.CQ(objBV2);
            }
            p.C(jVarG, listX, listM, zBooleanValue, false, g7Var, null, null, (p69.g) objBV2, bfVar, 24576, 192);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i63.c((Object) this, (Object) cVar, (Object) gVar, i, (byte) 11);
        }
    }
}
