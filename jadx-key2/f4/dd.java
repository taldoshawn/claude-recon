package f4;

/* JADX INFO: loaded from: classes2.dex */
public final class dd {
    public e98.bk B;
    public e98.bk C;
    public int D;
    public Long F;
    public boolean G;

    public final void B(n9.b4 b4Var) {
        e98.bk bkVar;
        n4.l lVar = b4Var.B;
        this.G = false;
        e98.bk bkVar2 = this.B;
        if (b4Var.equals(bkVar2 != null ? (n9.b4) bkVar2.CG : null)) {
            return;
        }
        String str = lVar.CG;
        e98.bk bkVar3 = this.B;
        boolean zH = p70.q.H(str, bkVar3 != null ? ((n9.b4) bkVar3.CG).B.CG : null);
        e98.bk bkVar4 = this.B;
        if (zH) {
            if (bkVar4 != null) {
                bkVar4.CG = b4Var;
                return;
            }
            return;
        }
        this.B = new e98.bk(bkVar4, b4Var);
        this.C = null;
        int length = this.D + lVar.CG.length();
        this.D = length;
        if (length > 100000) {
            e98.bk bkVar5 = this.B;
            if ((bkVar5 != null ? (e98.bk) bkVar5.CF : null) != null) {
                while (true) {
                    e98.bk bkVar6 = null;
                    if (bkVar5 != null && (bkVar = (e98.bk) bkVar5.CF) != null) {
                        bkVar6 = (e98.bk) bkVar.CF;
                    }
                    if (bkVar6 == null) {
                        break;
                    } else {
                        bkVar5 = (e98.bk) bkVar5.CF;
                    }
                }
                if (bkVar5 != null) {
                    bkVar5.CF = null;
                }
            }
        }
    }
}
