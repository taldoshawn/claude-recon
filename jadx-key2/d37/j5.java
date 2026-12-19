package d37;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j5 implements d38.v {
    public final i58.q CF;
    public final ArrayList CG;

    public j5(i58.q qVar) {
        this.CF = qVar;
        p61.c cVar = g08.b.JX;
        ArrayList arrayList = new ArrayList(p52.b3.B5(cVar, 10));
        p52.d dVar = new p52.d(cVar, (byte) 0);
        while (dVar.hasNext()) {
            arrayList.add(new j4(this.CF, (g08.b) dVar.next()));
        }
        this.CG = arrayList;
    }

    @Override // d38.v
    public final void C(g21.k kVar) {
        ArrayList arrayList = this.CG;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((j4) obj).C(kVar);
        }
    }
}
