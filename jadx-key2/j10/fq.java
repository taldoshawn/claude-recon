package j10;

import j18.zb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class fq implements q09.c {
    public final q14.c B;
    public final p69.g C;
    public final boolean D;
    public final boolean F;
    public final List G;
    public final p69.j H;
    public final q11.g J;
    public final c84.cz K;

    public fq(q14.c cVar, p69.g gVar, boolean z, boolean z8, List list, p69.j jVar) {
        this.B = cVar;
        this.C = gVar;
        this.D = z;
        this.F = z8;
        this.G = list;
        this.H = jVar;
        this.J = g51.p.B(zb.class).C();
        this.K = new c84.cz(this);
    }

    public final List C() {
        return this.G;
    }

    public final boolean D() {
        return this.F;
    }

    public final fn F(j18.lq lqVar) throws Throwable {
        Object objBG = i94.b.BG(lqVar, this.B);
        Throwable thB = p51.m.B(objBG);
        if (thB != null && this.D && (thB instanceof OutOfMemoryError)) {
            throw thB;
        }
        p69.g gVar = this.C;
        Object objInvoke = objBG;
        if (gVar != null && !(objBG instanceof p51.l)) {
            objInvoke = gVar.invoke(objBG);
        }
        String str = lqVar.B;
        long j = lqVar.C;
        String str2 = lqVar.F;
        Object obj = objInvoke instanceof p51.l ? null : objInvoke;
        if (objBG instanceof p51.l) {
            objBG = null;
        }
        boolean z = obj != objBG;
        if (lqVar.J == null) {
            p80.n nVar = lqVar.K;
        }
        return new fn(str, j, str2, objInvoke, z);
    }

    public final fq G(p69.j jVar) {
        return new fq(this.B, this.C, this.D, this.F, this.G, new i75.cl((Object) this, (Object) jVar, (byte) 14));
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        ArrayList arrayList;
        p69.g gVar = this.C;
        if (gVar == null) {
            zb zbVar = (zb) g51.p.B(zb.class).deserialize(fVar);
            if (gVar == null) {
                List list = zbVar.B;
                arrayList = new ArrayList(p52.b3.B5(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(F((j18.lq) it.next()));
                }
            } else {
                f80.d dVar = new f80.d(this);
                Iterator it2 = zbVar.B.iterator();
                while (it2.hasNext()) {
                    dVar.R((j18.lq) it2.next());
                }
                dVar.BR();
                arrayList = (ArrayList) dVar.CF;
            }
            return new fp(arrayList, zbVar.C);
        }
        q11.g gVar2 = this.J;
        q12.c cVarC = fVar.C(gVar2);
        Object objBF = p52.b9.CF;
        Object objBF2 = null;
        while (true) {
            int iR = cVarC.R(gVar2);
            if (iR == -1) {
                cVarC.B5(gVar2);
                return new fp((List) objBF, (String) objBF2);
            }
            if (iR == 0) {
                objBF = cVarC.BF(gVar2, iR, this.K, null);
            } else if (iR == 1) {
                objBF2 = cVarC.BF(gVar2, iR, q10.b.C(q13.c5.B), null);
            }
        }
    }

    @Override // q09.c
    public final q11.g getDescriptor() {
        return this.J;
    }

    public /* synthetic */ fq(q14.c cVar, p69.g gVar, boolean z, boolean z8, List list, int i) {
        this(cVar, gVar, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z8, (i & 16) != 0 ? p52.b9.CF : list, new i79.ch((byte) 27));
    }
}
