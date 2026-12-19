package d71;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l4 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ h9.c6 CH;
    public final /* synthetic */ h9.c6 CJ;

    public /* synthetic */ l4(h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, byte b) {
        this.CF = b;
        this.CG = c6Var;
        this.CH = c6Var2;
        this.CJ = c6Var3;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h9.c6 c6Var = this.CJ;
        h9.c6 c6Var2 = this.CH;
        h9.c6 c6Var3 = this.CG;
        switch (b) {
            case 0:
                Set set = (Set) obj;
                if (p52.b2.BQ(set, (w) c6Var3.getValue()) && !p52.b2.BQ((Set) c6Var2.getValue(), (w) c6Var3.getValue())) {
                    c6Var.setValue(Boolean.TRUE);
                }
                c6Var2.setValue(set);
                return b2Var;
            case 1:
                c27.j jVar = (c27.j) obj;
                c6Var3.setValue(e31.s.LOADED);
                c6Var2.setValue(jVar.C.F);
                c6Var.setValue(jVar.B);
                return b2Var;
            case 2:
                m1.bh bhVar = (m1.bh) obj;
                m1.bh bhVarD = bhVar.D();
                c6Var3.setValue(new o6.m(bhVarD != null ? o6.p.P(bhVarD.P()) : 0L));
                c6Var2.setValue(m1.x.G(bhVar));
                c6Var.setValue(new k2.d(((k2.f) c6Var2.getValue()).H()));
                return b2Var;
            case 3:
                if (((Boolean) ((p69.b) c6Var2.getValue()).invoke()).booleanValue()) {
                    ((p69.b) c6Var.getValue()).invoke();
                }
                c6Var3.setValue(Boolean.FALSE);
                return new k56.j6((byte) 0);
            default:
                k2.d dVar = (k2.d) obj;
                m3.cf cfVar = (m3.cf) c6Var2.getValue();
                if (cfVar != null) {
                    h9.b7 b7Var = p26.b2.B;
                    Iterator<E> it = p52.b9.CF.iterator();
                    if (it.hasNext()) {
                        ((p26.c) it.next()).getClass();
                        long j = dVar.B;
                        throw null;
                    }
                }
                return null;
        }
    }
}
