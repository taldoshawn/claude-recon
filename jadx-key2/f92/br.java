package f92;

import f88.k3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class br {
    public k3 B;
    public final ArrayList C;
    public List D = p52.b9.CF;
    public boolean F;
    public boolean G;

    public br(k3 k3Var, ArrayList arrayList) {
        this.B = k3Var;
        this.C = arrayList;
    }

    public final ArrayList B() {
        ArrayList arrayList = this.C;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + this.D.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (m.P((f88.v) obj)) {
                arrayList2.add(obj);
            }
        }
        for (Object obj2 : this.D) {
            if (m.P((f88.v) obj2)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}
