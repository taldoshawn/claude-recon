package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class n8 {
    public final k65.bb B;
    public final k65.bd C;
    public final k65.bd D;
    public final boolean F;
    public final h9.dq G;
    public final j6.w H;
    public final p2 J;
    public final j6.w K;

    public n8(k65.bb bbVar, k65.bd bdVar, k65.bd bdVar2, boolean z, h9.c6 c6Var) {
        j6.w wVarTS;
        j6.w wVar;
        j6.w wVarTS2;
        this.B = bbVar;
        this.C = bdVar;
        this.D = bdVar2;
        this.F = z;
        this.G = c6Var;
        j6.w wVar2 = j6.s.CF;
        this.H = ((bdVar == null || (wVarTS2 = bdVar.BF.TS(bdVar.BK)) == null) ? wVar2 : wVarTS2).TS((bdVar2 == null || (wVar = bdVar2.BG) == null) ? wVar2 : wVar);
        this.J = bdVar != null ? new p2(bdVar.BD) : null;
        if (bdVar2 != null && (wVarTS = m1.x.P(bdVar2.BH, new d37.cr((byte) 20)).TS(bdVar2.BJ)) != null) {
            wVar2 = wVarTS;
        }
        this.K = wVar2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0011  */
    public final void B(boolean z) {
        k65.bb bbVar = this.B;
        if (bbVar != null) {
            k65.bd bdVar = this.D;
            if (bdVar == null) {
                bdVar = this.C;
            } else {
                if (!z || !this.F) {
                    bdVar = null;
                }
                if (bdVar == null) {
                    bdVar = this.C;
                }
            }
            h9.dq dqVar = this.G;
            if (dqVar != null && ((Boolean) dqVar.getValue()).booleanValue()) {
                bdVar = null;
            }
            bbVar.C(bdVar);
        }
    }
}
