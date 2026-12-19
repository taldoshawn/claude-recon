package d71;

import d98.d07;
import d98.d75;
import d98.dd7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kl implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ h9.c6 CH;
    public final /* synthetic */ h9.c6 CJ;
    public final /* synthetic */ h9.c6 CK;

    public /* synthetic */ kl(h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, h9.c6 c6Var4, byte b) {
        this.CF = b;
        this.CG = c6Var;
        this.CH = c6Var2;
        this.CJ = c6Var3;
        this.CK = c6Var4;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        h9.c6 c6Var = this.CK;
        h9.c6 c6Var2 = this.CJ;
        h9.c6 c6Var3 = this.CH;
        h9.c6 c6Var4 = this.CG;
        switch (b) {
            case 0:
                if (!((Boolean) c6Var4.getValue()).booleanValue() && !((Boolean) ((p69.b) c6Var3.getValue()).invoke()).booleanValue() && !((Boolean) ((p69.b) c6Var2.getValue()).invoke()).booleanValue()) {
                    z = ((q) c6Var.getValue()).B.S() != null;
                }
                return Boolean.valueOf(z);
            default:
                List listDT = p52.b2.DT((List) c6Var4.getValue());
                ArrayList arrayListCZ = p52.b2.CZ(listDT, (List) c6Var3.getValue());
                int iF = dd7.F(arrayListCZ, c6Var2);
                Integer numValueOf = Integer.valueOf(iF);
                if (iF < 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : dd7.D(c6Var, listDT);
                if (iIntValue < 0) {
                    return p52.b9.CF;
                }
                List listBT = p52.b2.BT(arrayListCZ, iIntValue);
                ArrayList arrayList = new ArrayList(p52.b3.B5(listBT, 10));
                Iterator it = listBT.iterator();
                while (it.hasNext()) {
                    arrayList.add(d75.BN((d07) it.next()));
                }
                return p52.b2.CZ(arrayList, dd7.B);
        }
    }
}
