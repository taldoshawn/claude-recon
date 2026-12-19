package d37;

/* JADX INFO: loaded from: classes.dex */
public final class cf {
    public static final cf B = new cf();

    public final void B(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-93091792);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            j35.d dVar = j35.d.B;
            com.anthropic.claude.settings.internal.c.B(bVar, bfVar, (iG5 & 14) | 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cd(this, bVar, i, (byte) 1);
        }
    }

    public final void C(p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1221885092);
        int iG5 = g51.d.G5(bfVar, bVar, i, i);
        if (g51.d.J9(bfVar, iG5)) {
            j32.b2.C(null, bVar, bfVar, iG5 & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cd(this, bVar, i, (byte) 0);
        }
    }
}
