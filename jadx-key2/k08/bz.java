package k08;

import d08.c7;
import kotlinx.serialization.SerializationException;
import m90.kq;

/* JADX INFO: loaded from: classes2.dex */
public final class bz implements q09.d {
    public static final bz B = new bz();
    public static final q11.m C = kq.D("com.anthropic.claude.tool.mcp.ToolEntry", g51.p.B(c7.class).C());

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        q15.bh bhVar = (q15.bh) fVar;
        q14.n nVarF = bhVar.F();
        q14.b4 b4Var = nVarF instanceof q14.b4 ? (q14.b4) nVarF : null;
        if (b4Var == null) {
            return new bw("not an object");
        }
        try {
            q14.c cVarD = bhVar.D();
            g51.n nVarB = g51.p.B(c7.class);
            cVarD.getClass();
            return new bv((c7) q15.b1.B0(cVarD, b4Var, nVarB, null));
        } catch (SerializationException e) {
            String strD = p70.b8.B(e.getClass()).D();
            if (strD == null) {
                strD = "SerializationException";
            }
            return new bw(strD);
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        throw new SerializationException("ToolEntrySerializer cannot encode: a tools frame is only ever decoded");
    }
}
