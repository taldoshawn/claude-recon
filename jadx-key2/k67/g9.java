package k67;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g9 implements p93.q {
    public final /* synthetic */ p93.q CF;
    public final /* synthetic */ boolean CG;

    public g9(p93.q qVar, boolean z) {
        this.CF = qVar;
        this.CG = z;
    }

    public final Object B(Object obj, k47.dj djVar) {
        p51.j.F(djVar.CG);
        if (!djVar.CH) {
            List list = ((c02.m) obj).B;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof c02.d) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            Object obj3 = null;
            int i = 0;
            boolean z = false;
            while (true) {
                if (i >= size) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                Object obj4 = arrayList.get(i);
                i++;
                c02.f fVar = (c02.f) ((c02.d) obj4);
                if (fVar.G() && (this.CG || fVar.D() == c02.c.G)) {
                    obj3 = obj4;
                    if (!z) {
                        z = true;
                    }
                }
                obj3 = null;
                break;
            }
            c02.d dVar = (c02.d) obj3;
            k2.f fVarB9 = dVar != null ? k3.k.B9(((c02.f) dVar).B()) : null;
            djVar.CH = true;
            Object objEmit = this.CF.emit(fVarB9, djVar);
            p59.b bVar = p59.b.CF;
            if (objEmit == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        return B(obj, new k47.dj(this, fVar, (byte) 19));
    }
}
