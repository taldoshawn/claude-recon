package i22;

import com.anthropic.claude.core.telemetry.SilentException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g51.l implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public boolean CG;
    public final /* synthetic */ long CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p90.z zVar, j07.g gVar, g59.d dVar, long j, String str, p58.f fVar) {
        super(2, fVar);
        this.CJ = zVar;
        this.CK = gVar;
        this.CL = dVar;
        this.CH = j;
        this.CM = str;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CM;
        Object obj3 = this.CL;
        Object obj4 = this.CK;
        switch (b) {
            case 0:
                h hVar = new h((k) obj4, (n) obj3, (f62.b8) obj2, this.CH, fVar);
                hVar.CJ = obj;
                return hVar;
            default:
                return new h((p90.z) this.CJ, (j07.g) obj4, (g59.d) obj3, this.CH, (String) obj2, fVar);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        switch (this.CF) {
            case 0:
                p69.b bVar = (p69.b) this.CJ;
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                k kVar = (k) this.CK;
                n nVar = (n) this.CL;
                i17.t tVar = new i17.t((byte) 28);
                e19.b6 b6Var = new e19.b6(bVar, (f62.b8) this.CM, this.CH, (byte) 3);
                this.CJ = null;
                this.CG = true;
                Object objL = k.L(kVar, nVar, tVar, null, null, b6Var, this, 12);
                return objL == bVar2 ? bVar2 : objL;
            default:
                p51.b2 b2Var = p51.b2.B;
                p59.b bVar3 = p59.b.CF;
                try {
                    if (this.CG) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        p90.z zVar = (p90.z) this.CJ;
                        this.CG = true;
                        obj = ((p90.b0) zVar).V(this);
                        if (obj == bVar3) {
                            return bVar3;
                        }
                    }
                    p51.k kVar2 = (p51.k) obj;
                    c70.b0 b0Var = (c70.b0) kVar2.CF;
                    long jLongValue = ((Number) kVar2.CG).longValue();
                    if (((j07.g) this.CK).B1) {
                        return b2Var;
                    }
                    g59.b1 b1Var = g59.b1.B;
                    if (g59.b1.G()) {
                        return b2Var;
                    }
                    g59.p pVar = ((j07.g) this.CK).P;
                    p80.h hVar = p80.j.CG;
                    if (!pVar.B(p80.j.Q(p80.l.X(jLongValue, p80.m.MILLISECONDS)))) {
                        return b2Var;
                    }
                    c68.b1 b1Var2 = (c68.b1) ((j07.g) this.CK).C.getValue();
                    c70.b3 b3Var = b0Var.B;
                    int iOrdinal = ((g59.c) ((g59.d) this.CL).C).ordinal();
                    int i = 2;
                    if (iOrdinal != 0) {
                        i = 3;
                        if (iOrdinal != 1) {
                            i = 4;
                            if (iOrdinal != 2) {
                                i = 5;
                                if (iOrdinal != 3) {
                                    i = 6;
                                }
                            }
                        }
                    }
                    long j = b0Var.C;
                    Long lF = j07.c4.F(new Long(jLongValue), (Long) ((g59.d) this.CL).F);
                    Long lF2 = j07.c4.F(new Long(jLongValue), (Long) ((g59.d) this.CL).G);
                    Long l = new Long(this.CH - jLongValue);
                    g59.d dVar = (g59.d) this.CL;
                    if (((Long) dVar.G) != null) {
                        l = null;
                    }
                    int i24 = dVar.B;
                    int i39 = 2;
                    if (i24 >= 600) {
                        i39 = 3;
                        if (i24 >= 840) {
                            i39 = 4;
                            if (i24 >= 1200) {
                                i39 = 5;
                                if (i24 >= 1600) {
                                    i39 = 6;
                                }
                            }
                        }
                    }
                    int i100 = b0Var.C2;
                    Boolean bool = b0Var.BM;
                    Integer num = b0Var.B6;
                    c70.bb bbVar = b0Var.K;
                    c70.bb bbVar2 = b0Var.L;
                    Boolean bool2 = b0Var.B7;
                    g34.f fVarB = ((g34.c) ((g34.g) ((j07.g) this.CK).H.getValue())).B();
                    c68.m.H(b1Var2, new c70.b1(b3Var, i, j, lF, lF2, l, (String) this.CM, i39, fVarB != null ? f81.b9.C0(fVarB) : 0, i100, bool, num, bbVar, bbVar2, bool2));
                    return b2Var;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    SilentException.B(new SilentException("App launch follow-up row failed: ".concat(i3.b.B4(th))), null, null, 7);
                    return b2Var;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, n nVar, f62.b8 b8Var, long j, p58.f fVar) {
        super(2, fVar);
        this.CK = kVar;
        this.CL = nVar;
        this.CM = b8Var;
        this.CH = j;
    }
}
