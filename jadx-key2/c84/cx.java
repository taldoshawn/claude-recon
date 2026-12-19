package c84;

import d09.sz;
import java.util.List;
import m90.kq;

/* JADX INFO: loaded from: classes3.dex */
public final class cx implements q09.d {
    public final /* synthetic */ byte B;
    public final Object C;
    public final Object D;

    public cx(String str) {
        this.B = (byte) 1;
        this.C = str;
        this.D = kq.K("com.anthropic.claude.api.mcp.institutions.CardFilters", new q11.g[0]);
    }

    public Integer C(q12.f fVar) {
        Long lC = sz.B.deserialize(fVar);
        long jLongValue = lC.longValue();
        p76.n nVar = (p76.n) this.C;
        int i = nVar.CF;
        if (jLongValue <= nVar.CG && i <= jLongValue) {
            return Integer.valueOf((int) lC.longValue());
        }
        p99.d.B3("Failed requirement.");
        return null;
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        switch (this.B) {
            case 0:
                return (x) ((p69.g) this.D).invoke(g51.p.B(x.class).deserialize(fVar));
            case 1:
                q14.b4 b4Var = (q14.b4) fVar.B2(q14.b4.Companion.serializer());
                List<String> listT = p52.v.T("chart", "bars", "category");
                if (!listT.isEmpty()) {
                    for (String str : listT) {
                        Object obj = (q14.n) b4Var.get(str);
                        if (obj == null) {
                            obj = q14.b1.INSTANCE;
                        }
                        if (obj instanceof q14.b9) {
                            if (obj instanceof q14.b1) {
                                continue;
                            } else {
                                q14.b9 b9Var = (q14.b9) obj;
                                if (!b9Var.D() && (!p70.q.H(str, "chart") || q14.p.H(b9Var) == null)) {
                                    c92.h hVar = c92.k.B;
                                    c92.k.B(c92.j.CJ, (String) this.C, null);
                                }
                            }
                        } else if (!p70.q.H(str, "category") || !(obj instanceof q14.f)) {
                            c92.h hVar2 = c92.k.B;
                            c92.k.B(c92.j.CJ, (String) this.C, null);
                        }
                    }
                }
                return new d09.bj(b4Var);
            default:
                return C(fVar);
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        byte b = this.B;
        Object obj = this.D;
        switch (b) {
            case 0:
                return ((g51.n) this.C).C();
            case 1:
                return (q11.h) obj;
            default:
                return (q13.bx) obj;
        }
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) throws IllegalAccessException, NoSuchFieldException {
        switch (this.B) {
            case 0:
                ((g51.n) this.C).serialize(gVar, (x) obj);
                break;
            case 1:
                gVar.B7(((d09.bj) obj).B, q14.b4.Companion.serializer());
                break;
            default:
                gVar.B8(((Number) obj).intValue());
                break;
        }
    }

    public cx(p76.n nVar) {
        this.B = (byte) 2;
        this.C = nVar;
        this.D = kq.C("com.anthropic.claude.api.mcp.institutions.WholeNumberIn", q11.f.J);
    }

    public cx(p69.g gVar) {
        this.B = (byte) 0;
        this.D = gVar;
        this.C = g51.p.B(x.class);
    }
}
