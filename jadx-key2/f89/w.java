package f89;

import d2.fn;
import f60.d4;
import f60.fk;
import f60.ft;
import f60.fv;
import f60.g6;
import f88.dx;
import f88.pg;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k32.d5;
import p52.b9;
import p52.bh;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final w B2;
    public final dx B;
    public final Long B0;
    public final boolean B1;
    public final String C;
    public final q D;
    public final d4 F;
    public final Long G;
    public final p83.l H;
    public final fv J;
    public final long K;
    public final f87.k L;
    public final boolean M;
    public final boolean N;
    public final List P;
    public final String Q;
    public final boolean R;
    public final List S;
    public final boolean T;
    public final g6 V;
    public final boolean W;
    public final fk X;
    public final pg Z;

    static {
        dx dxVar = dx.J;
        q qVar = q.F;
        p87.d dVar = p87.d.CL;
        dVar.getClass();
        g6 g6Var = new g6(null, 0, false, null, 15);
        pg pgVar = pg.D;
        ft ftVar = ft.CH;
        f87.b bVar = f87.b.CH;
        b9 b9Var = b9.CF;
        B2 = new w(dxVar, null, qVar, null, null, dVar, ftVar, 0L, bVar, false, false, b9Var, null, false, b9Var, false, g6Var, false, null, pgVar, null, false);
    }

    public w(dx dxVar, String str, q qVar, d4 d4Var, Long l, p83.l lVar, fv fvVar, long j, f87.k kVar, boolean z, boolean z8, List list, String str2, boolean z10, List list2, boolean z11, g6 g6Var, boolean z12, fk fkVar, pg pgVar, Long l52, boolean z13) {
        this.B = dxVar;
        this.C = str;
        this.D = qVar;
        this.F = d4Var;
        this.G = l;
        this.H = lVar;
        this.J = fvVar;
        this.K = j;
        this.L = kVar;
        this.M = z;
        this.N = z8;
        this.P = list;
        this.Q = str2;
        this.R = z10;
        this.S = list2;
        this.T = z11;
        this.V = g6Var;
        this.W = z12;
        this.X = fkVar;
        this.Z = pgVar;
        this.B0 = l52;
        this.B1 = z13;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    public final boolean B(w wVar) {
        boolean zEquals;
        if (this.B != wVar.B || this.F != wVar.F || !p70.q.H(this.G, wVar.G) || !p70.q.H(this.H, wVar.H) || !p70.q.H(this.J, wVar.J) || this.K != wVar.K || !this.L.equals(wVar.L) || this.M != wVar.M || this.N != wVar.N || !p70.q.H(this.P, wVar.P)) {
            return true;
        }
        String str = wVar.Q;
        String str2 = this.Q;
        if (str2 == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        return (zEquals && this.R == wVar.R && this.S.equals(wVar.S) && this.T == wVar.T && p70.q.H(this.V, wVar.V) && this.W == wVar.W && this.X == wVar.X && this.Z == wVar.Z && p70.q.H(this.B0, wVar.B0)) ? false : true;
    }

    public final String C() {
        String str = this.C;
        if (str == null) {
            return null;
        }
        d5 d5Var = new d5(str);
        if (!q33.k.BB(this.L)) {
            d5Var = null;
        }
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final boolean D(w wVar, String str) {
        q qVar = this.D;
        p83.j jVar = qVar.C;
        p83.j jVar2 = qVar.B;
        q qVar2 = wVar.D;
        p83.j jVar3 = qVar2.C;
        p83.j jVar4 = qVar2.B;
        if (jVar != jVar3 || B(wVar) || ((p52.b) jVar2).B() != ((p52.b) jVar4).B()) {
            return false;
        }
        Iterable iterableQ = p52.v.Q(jVar2);
        if ((iterableQ instanceof Collection) && ((Collection) iterableQ).isEmpty()) {
            return true;
        }
        Iterator it = iterableQ.iterator();
        while (((p76.m) it).CH) {
            int iNextInt = ((bh) it).nextInt();
            if (jVar2.get(iNextInt) != jVar4.get(iNextInt)) {
                if (!(str != null ? p70.q.H(((b) jVar2.get(iNextInt)).C(), str) : false) || !((b) jVar2.get(iNextInt)).G((b) jVar4.get(iNextInt))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final w F(q qVar) {
        return new w(this.B, this.C, qVar, this.F, this.G, this.H, this.J, this.K, this.L, this.M, this.N, this.P, this.Q, this.R, this.S, this.T, this.V, this.W, this.X, this.Z, this.B0, this.B1);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (!p70.q.H(this.B, wVar.B)) {
            return false;
        }
        String str = wVar.C;
        String str2 = this.C;
        if (str2 == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        if (!zEquals || !p70.q.H(this.D, wVar.D) || !p70.q.H(this.F, wVar.F) || !p70.q.H(this.G, wVar.G) || !p70.q.H(this.H, wVar.H) || !p70.q.H(this.J, wVar.J) || this.K != wVar.K || !this.L.equals(wVar.L) || this.M != wVar.M || this.N != wVar.N || !p70.q.H(this.P, wVar.P)) {
            return false;
        }
        String str3 = wVar.Q;
        String str4 = this.Q;
        if (str4 == null) {
            zEquals2 = true;
            if (str3 != null) {
                zEquals2 = false;
            }
        } else if (str3 != null) {
            zEquals2 = str4.equals(str3);
        } else {
            zEquals2 = false;
        }
        return zEquals2 && this.R == wVar.R && this.S.equals(wVar.S) && this.T == wVar.T && p70.q.H(this.V, wVar.V) && this.W == wVar.W && this.X == wVar.X && p70.q.H(this.Z, wVar.Z) && p70.q.H(this.B0, wVar.B0) && this.B1 == wVar.B1;
    }

    public final int hashCode() {
        int iHashCode = this.B.hashCode() * 31;
        String str = this.C;
        int iHashCode2 = (this.D.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        d4 d4Var = this.F;
        int iHashCode3 = (iHashCode2 + (d4Var == null ? 0 : d4Var.hashCode())) * 31;
        Long l = this.G;
        int iG = e8.l.G(fn.J(fn.J((this.L.hashCode() + fn.H((this.J.hashCode() + ((this.H.hashCode() + ((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31)) * 31)) * 31, 31, this.K)) * 31, 31, this.M), 31, this.N), 31, this.P);
        String str2 = this.Q;
        int iJ = fn.J((this.V.hashCode() + fn.J(e8.l.G(fn.J((iG + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.R), 31, this.S), 31, this.T)) * 31, 31, this.W);
        fk fkVar = this.X;
        int iHashCode4 = (this.Z.hashCode() + ((iJ + (fkVar == null ? 0 : fkVar.hashCode())) * 31)) * 31;
        Long l52 = this.B0;
        return Boolean.hashCode(this.B1) + ((iHashCode4 + (l52 != null ? l52.hashCode() : 0)) * 31);
    }
}
