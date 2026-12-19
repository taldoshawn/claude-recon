package g04;

import com.anthropic.claude.conversation.write.DeclineSignal;
import dalvik.annotation.optimization.NeverInline;
import f60.db;
import f88.dx;
import f88.kt;
import f88.kv;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bf {
    public final ArrayList B;
    public final db C;
    public final b64.q D;
    public final b3 F;
    public volatile boolean G;
    public bd H;

    public bf(db dbVar, ArrayList arrayList, b3 b3Var) {
        this.B = arrayList;
        this.C = dbVar;
        b64.q qVar = new b64.q();
        qVar.CF = dbVar.BL();
        qVar.CG = dbVar.DW();
        qVar.CH = dbVar.DS();
        qVar.CJ = dbVar.BC();
        qVar.CK = dbVar.CJ();
        this.D = qVar;
        this.F = b3Var;
    }

    @NeverInline
    public final void B() {
        if (this.G) {
            p99.d.Q("Access to an already closed transaction.");
        }
    }

    public final void C(bd bdVar) {
        B();
        if (this.H == null) {
            this.H = bdVar;
        }
        throw new DeclineSignal(bdVar);
    }

    public final void D(b6 b6Var) {
        B();
        this.B.add(b6Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    public final boolean F() {
        boolean z;
        boolean zEquals;
        db dbVar = this.C;
        dx dxVarBL = dbVar.BL();
        kt ktVarDW = dbVar.DW();
        kv kvVarDS = dbVar.DS();
        p83.l lVarBC = dbVar.BC();
        String strCJ = dbVar.CJ();
        b64.q qVar = this.D;
        if (dxVarBL == ((dx) qVar.CF) && ktVarDW == ((kt) qVar.CG) && kvVarDS == ((kv) qVar.CH) && lVarBC == ((p83.l) qVar.CJ)) {
            String str = (String) qVar.CK;
            if (strCJ == null) {
                zEquals = true;
                if (str != null) {
                    zEquals = false;
                }
            } else if (str != null) {
                zEquals = strCJ.equals(str);
            } else {
                zEquals = false;
            }
            z = zEquals;
        }
        return !z;
    }
}
