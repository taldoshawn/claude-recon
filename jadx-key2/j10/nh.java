package j10;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nh {
    public static final g16.b0 B;
    public static final g16.b0 C;
    public static final g16.b0 D;
    public static final g16.b0 F;
    public static final long G;

    static {
        g16.b0.B.getClass();
        B = g16.z.B("sessions_call_engines");
        C = nr.C;
        D = g16.z.B("sessions_streams_on_api_client");
        F = g16.z.B("sessions_stream_engines");
        p80.h hVar = p80.j.CG;
        G = p80.l.W(90, p80.m.SECONDS);
    }

    public static final i22.k B(g16.b2 b2Var, i22.bf bfVar, boolean z) {
        i13.c cVar = (i13.c) b2Var.G(i13.c.class, null);
        i14.f fVar = (i14.f) b2Var.G(i14.f.class, null);
        List listS = p52.v.S(new np(((k32.dg) b2Var.G(k32.dg.class, null)).B));
        nq nqVar = (nq) b2Var.J(nq.class, null);
        List list = nqVar != null ? nqVar.B : null;
        if (list == null) {
            list = p52.b9.CF;
        }
        ng ngVar = ng.CF;
        return i13.c.B(cVar, bfVar, fVar, listS, z, list, 16);
    }
}
