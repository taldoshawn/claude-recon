package f78;

import i13.bs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bd {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(15, p80.m.SECONDS);
    }

    public static final q20.bf B(String str) {
        q20.bf bfVarC;
        try {
            q20.bd bdVar = new q20.bd();
            bdVar.H(null, str);
            bfVarC = bdVar.C();
        } catch (IllegalArgumentException unused) {
            bfVarC = null;
        }
        if (bfVarC != null) {
            return bfVarC;
        }
        p99.d.B3("API base URL does not parse");
        return null;
    }

    public static final void C(q20.bn bnVar, q20.s sVar) {
        bnVar.C = sVar;
        bnVar.B6 = q21.l.D(B);
        i27.c cVar = new i27.c();
        ArrayList arrayList = bnVar.F;
        arrayList.add(cVar);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bnVar.B2 = q21.l.C("timeout", 0L, timeUnit);
        bnVar.B4 = q21.l.C("timeout", 0L, timeUnit);
        bnVar.B5 = q21.l.C("timeout", 0L, timeUnit);
        bnVar.B4 = q21.l.C("timeout", 50000L, timeUnit);
        bnVar.D.add(0, bl.B);
        arrayList.add(com.anthropic.claude.conversation.bardhub.transport.b.B);
    }

    public static final boolean D(String str) {
        if (str != null) {
            List listDR = p79.x.DR(str, new String[]{"; "}, 0, 6);
            if (!listDR.isEmpty()) {
                Iterator it = listDR.iterator();
                while (it.hasNext()) {
                    if (p79.b5.C5((String) it.next(), "sessionKey=", false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean F(String str, q20.bf bfVar, q20.bf bfVar2) {
        return (str == null || p79.x.D1(str)) && i3.b.B2(bfVar, bfVar2);
    }

    public static final i22.bf G(g16.b2 b2Var, OkHttpClient okHttpClient, q20.s sVar, p69.b bVar) {
        q20.bn bnVarC = okHttpClient.C();
        bnVarC.N = new s(okHttpClient.M, new f76.bq((byte) 11));
        C(bnVarC, sVar);
        bnVarC.D.add(new bc_((byte) 0));
        bnVarC.F.add(new f47.w(bVar, (byte) 1));
        return bs.F(b2Var, new OkHttpClient(bnVarC), false);
    }
}
