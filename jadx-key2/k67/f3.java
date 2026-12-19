package k67;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import m90.jm;

/* JADX INFO: loaded from: classes6.dex */
public final class f3 {
    public static final long L;
    public static final long M;
    public static final long N;
    public static final /* synthetic */ int P = 0;
    public final h9.cf B = new h9.cf(0);
    public final k57.b C = new k57.b((byte) 3, false);
    public boolean D = true;
    public final p92.k F = jm.B(-1, 0, null, 6);
    public boolean G;
    public int H;
    public k2.d J;
    public boolean K;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.MILLISECONDS;
        L = p80.l.W(500, mVar);
        M = p80.l.W(5, p80.m.SECONDS);
        N = p80.l.W(50, mVar);
    }

    public final void B() {
        this.G = false;
        k57.b bVar = this.C;
        if (((LinkedHashMap) bVar.CG) == null) {
            return;
        }
        bVar.CG = null;
        h9.cf cfVar = this.B;
        cfVar.P(cfVar.N() + 1);
    }

    public final Object C(k58.bf bfVar) {
        Object obj = bfVar.CG;
        try {
            if (bfVar.CH) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                p93.j jVarBH = p93.v.BH(this.F);
                h50.cv cvVar = new h50.cv((Object) this, (byte) 24);
                bfVar.CH = true;
                Object objP = p93.v.P(jVarBH, cvVar, bfVar);
                p59.b bVar = p59.b.CF;
                if (objP == bVar) {
                    return bVar;
                }
            }
            B();
            return p51.b2.B;
        } catch (Throwable th) {
            B();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0075  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List D(List list, boolean z, p69.g gVar, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zN = bfVar.N(this);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        p58.f fVar = null;
        if (zN || objBV == bsVar) {
            objBV = new h34.gd((Object) this, fVar, (byte) 26);
            bfVar.CQ(objBV);
        }
        h9.j.L(bfVar, this, (p69.j) objBV);
        boolean zJ = bfVar.J(this.B.N()) | bfVar.L(this) | bfVar.L(list) | bfVar.M(z);
        Object objBV2 = bfVar.BV();
        if (zJ || objBV2 == bsVar) {
            boolean z10 = this.D;
            k57.b bVar = this.C;
            if (z != z10) {
                this.D = z;
                bVar.CG = null;
                bVar.CH = null;
            }
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(gVar.invoke(it.next()));
            }
            if (this.G) {
                z8 = z;
            }
            bVar.BB(arrayList, z8, true);
            LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.CG;
            if (linkedHashMap != null) {
                list = f6.D(list, gVar, linkedHashMap, true);
            }
            bfVar.CQ(list);
            objBV2 = list;
        }
        return (List) objBV2;
    }

    public final void F(k2.d dVar) {
        if (p70.q.H(dVar, this.J)) {
            return;
        }
        this.J = dVar;
        this.H++;
        if (dVar == null) {
            B();
        } else {
            if (this.G) {
                return;
            }
            this.G = true;
            this.F.G(p51.b2.B);
        }
    }
}
