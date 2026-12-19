package d71;

import android.content.Context;
import f33.ck5;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kc extends p70.n implements p69.b {
    public final /* synthetic */ byte CF = 3;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(Context context, String str) {
        super(0, null, "", "cfada7ca2e5c", 0);
        this.CG = str;
        this.CH = context;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CG;
        switch (b) {
            case 0:
                d69.g1 g1Var = (d69.g1) obj2;
                boolean z = false;
                if (!g1Var.B9() && g1Var.K3.getValue() == obj) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Boolean.valueOf(f15.ft.D((f15.ft) obj2, (f15.j7) obj));
            case 2:
                return f15.pj.Q((ck5) obj2, (f15.j7) obj);
            case 3:
                b86.c cVarB = b86.c.B((String) obj2, b86.d.B(b86.d.B), (Context) obj);
                cVarB.getAll();
                return cVarB;
            default:
                j85.hr.X((h14.h3) obj2, (p69.b) obj);
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(d69.g1 g1Var, Object obj) {
        super(0, null, "", "645fc84089d0", 0);
        this.CG = g1Var;
        this.CH = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(f15.ft ftVar, f15.j7 j7Var) {
        super(0, null, "", "a1d0a385c181", 0);
        this.CG = ftVar;
        this.CH = j7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(ck5 ck5Var, f15.j7 j7Var) {
        super(0, null, "", "c830387a5f42", 0);
        this.CG = ck5Var;
        this.CH = j7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc(h14.h3 h3Var, p69.b bVar) {
        super(0, null, "", "157e9d88a866", 0);
        this.CG = h3Var;
        this.CH = bVar;
    }
}
