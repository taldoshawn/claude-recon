package d08;

import b05.dg;
import h75.g7;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import k59.hs;
import k59.ht;
import k59.jq;
import k59.jr;
import l04.fk;

/* JADX INFO: loaded from: classes2.dex */
public final class bp implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ bp(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Map map;
        k32.cz czVar;
        e48.bp bpVar;
        g53.f fVar;
        g16.b2 b2VarB2;
        i11.g gVar;
        l01.bd bdVar;
        switch (this.CF) {
            case 0:
                String str = ((k32.cz) obj).B;
                ((Boolean) obj2).getClass();
                ((p69.g) this.CG).invoke(new k32.cz(str));
                return p51.b2.B;
            case 1:
                String str2 = ((k32.cz) obj).B;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                e48.c1 c1Var = (e48.c1) this.CG;
                AtomicReference atomicReference = c1Var.BG;
                do {
                    obj3 = atomicReference.get();
                    map = (Map) obj3;
                    czVar = new k32.cz(str2);
                    bpVar = (e48.bp) map.get(new k32.cz(str2));
                } while (!dg.X(atomicReference, obj3, p52.bk.BL(map, new p51.k(czVar, new e48.bp((bpVar != null ? bpVar.getCount() : 0) + 1, zBooleanValue)))));
                p90.b9.BF(c1Var.K, c1Var.J.D(), 0, new e32.c8(c1Var, str2, (byte) 16), 2);
                return p51.b2.B;
            case 2:
                String str3 = ((k32.c) obj).B;
                g7.C = null;
                ((p69.j) this.CG).invoke(new k32.c(str3), (c67.p) obj2);
                return p51.b2.B;
            case 3:
                String str4 = ((k32.d7) obj).B;
                c72.b3 b3Var = (c72.b3) obj2;
                g53.m mVar = (g53.m) this.CG;
                if (b3Var == null) {
                    b2VarB2 = mVar.B2();
                } else {
                    String str5 = b3Var.B;
                    String str6 = b3Var.C;
                    g16.b9 b9Var = g16.b9.H;
                    b9Var.getClass();
                    String str7 = "UserScope:" + str5 + ":" + str6;
                    synchronized (mVar.V) {
                        g16.b4 b4VarN = mVar.B.N(b9Var, str7);
                        if (b4VarN == null) {
                            b4VarN = null;
                        }
                        fVar = b4VarN != null ? new g53.f(b4VarN) : null;
                        break;
                    }
                    b2VarB2 = null;
                    if (fVar != null) {
                        b2VarB2 = fVar.B;
                    }
                }
                return (b2VarB2 == null || (gVar = (i11.g) b2VarB2.L(i11.g.class, null)) == null) ? d12.s.B(str4, p52.bc_.CF) : gVar.B(str4);
            case 4:
                ((k10.g) ((k10.h) this.CG)).H(j99.f.HealthConnect, ((Boolean) obj2).booleanValue() ? j99.g.CG : j99.g.CF);
                return p51.b2.B;
            case 5:
                fk fkVar = (fk) obj;
                String str8 = fkVar != null ? fkVar.B : null;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                jr jrVar = (jr) this.CG;
                if (jrVar == null) {
                    return null;
                }
                if (zBooleanValue2 && ((Boolean) jrVar.M.getValue()).booleanValue() && jrVar.J(str8) == null) {
                    return null;
                }
                l07.g gVar2 = (l07.g) jrVar.Q.getValue();
                if (gVar2 == null || gVar2 != jrVar.J(str8)) {
                    if (!((Boolean) jrVar.B.invoke()).booleanValue()) {
                        return null;
                    }
                    if ((((Boolean) jrVar.C.invoke()).booleanValue() && jrVar.J(str8) == null) || !((Boolean) jrVar.D.invoke()).booleanValue()) {
                        return null;
                    }
                }
                LinkedHashMap linkedHashMap = jrVar.R;
                fk fkVar2 = str8 != null ? new fk(str8) : null;
                Object jqVar = linkedHashMap.get(fkVar2);
                if (jqVar == null) {
                    jqVar = new jq(jrVar, str8);
                    linkedHashMap.put(fkVar2, jqVar);
                }
                return (l07.h) jqVar;
            default:
                l39.b bVarC = ((ht) ((hs) this.CG).B4.N()).C(new k59.bb(((fk) obj).B, (l04.bb) obj2));
                boolean z = false;
                if (bVarC != null && (bdVar = (l01.bd) bVarC.C) != null && l01.bt.D(bdVar)) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
