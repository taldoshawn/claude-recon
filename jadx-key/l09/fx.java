package l09;

import android.content.Context;
import com.anthropic.voice.SpeakerException;
import java.util.ArrayList;
import java.util.Set;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public abstract class fx {
    public static final l0 C = new l0();
    public final /* synthetic */ byte B = 3;

    public static final l11.b B(Context context, k73.gn gnVar) {
        Context contextM;
        cq cqVar = new cq();
        p80.h hVar = p80.j.CG;
        cqVar.S = p80.l.W(21, p80.m.MILLISECONDS);
        cqVar.T = (byte) 7;
        gnVar.invoke(cqVar);
        if (cqVar.G == null) {
            cqVar.G = C();
        }
        if (cqVar.H == null) {
            cqVar.H = F();
        }
        if (cqVar.J == null) {
            cqVar.J = D();
        }
        if (cqVar.K == null) {
            cqVar.K = N();
        }
        if (cqVar.L == null) {
            cqVar.L = new l17.f(new d94.bh());
        }
        if (cqVar.M == null) {
            cqVar.M = L();
        }
        if (context.getApplicationContext() == null) {
            p99.d.B3("The client needs a Context whose applicationContext is set. Make it in Application.onCreate() or later.");
            return null;
        }
        if (cqVar.N == null) {
            k87.bc_ bc_Var = new k87.bc_((byte) 29);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                p99.d.B3("ConversationProduct(context) needs a Context whose applicationContext is set. Call it from Application.onCreate() or later.");
                return null;
            }
            cqVar.N = new kz(applicationContext, bc_Var);
        }
        if (cqVar.P == null) {
            Context applicationContext2 = context.getApplicationContext();
            if (applicationContext2 == null) {
                p99.d.B3("ReadAloudProduct(context) needs a Context whose applicationContext is set. Call it from Application.onCreate() or later.");
                return null;
            }
            cqVar.P = new lk(applicationContext2);
        }
        if (cqVar.Q == null) {
            Context applicationContext3 = context.getApplicationContext();
            if (applicationContext3 == null) {
                p99.d.B3("DictationProduct(context) needs a Context whose applicationContext is set. Call it from Application.onCreate() or later.");
                return null;
            }
            cqVar.Q = new kz(applicationContext3);
        }
        cqVar.N.getClass();
        p79.v vVar = l11.c.B;
        kz kzVar = cqVar.N;
        if (kzVar == null) {
            kzVar = null;
        }
        lk lkVar = cqVar.P;
        if (lkVar == null) {
            lkVar = null;
        }
        kz kzVar2 = cqVar.Q;
        if (kzVar2 == null) {
            kzVar2 = null;
        }
        ArrayList arrayList = (ArrayList) p52.t.C0(new l11.p[]{kzVar, lkVar, kzVar2});
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((l11.p) obj).B(cqVar);
        }
        int size2 = arrayList.size();
        int i24 = 0;
        do {
            contextM = null;
            if (i24 >= size2) {
                break;
            }
            Object obj2 = arrayList.get(i24);
            i24++;
            contextM = ((l11.p) obj2).M();
        } while (contextM == null);
        return new l11.b(new l11.k(cqVar, contextM, new g65.f((byte) 15)), new j82.fw(kzVar != null ? l19.f1.B : null, lkVar != null ? lkVar.B : null, kzVar2 != null ? l21.j.C : null));
    }

    public static l15.d C() {
        fm fmVar = new fm();
        Set set = l15.b7.B;
        return new l15.d(fmVar);
    }

    public static k07.fk D() {
        new l04.fl((byte) 4).invoke(new g1());
        return new k07.fk((byte) 15);
    }

    public static l13.t F() {
        return new l13.t(new k07.fk());
    }

    public static final l13.q G(p69.g gVar) {
        jn jnVar = new jn();
        gVar.invoke(jnVar);
        return new l13.q(jnVar);
    }

    public static final l27.c H(p69.g gVar) {
        k57.b bVar = new k57.b((byte) 7, false);
        bVar.CG = new d37.db((byte) 26);
        gVar.invoke(bVar);
        k87.bj bjVar = new k87.bj(bVar, (byte) 16);
        l28.p pVar = l28.p.B;
        p98.f fVar = p90.bm.B;
        p98.d dVar = p98.d.CG;
        return new l27.c(bjVar, new l04.fl((byte) 5));
    }

    public static final Object J(byte[] bArr, j86.c0 c0Var) {
        return K(bArr, new k00.cg(c0Var, (byte) 26));
    }

    public static Object K(byte[] bArr, k00.cg cgVar) throws Exception {
        Object objBP = cgVar.CG;
        try {
            if (cgVar.CH) {
                p51.j.F(objBP);
            } else {
                p51.j.F(objBP);
                l28.p pVar = l28.p.B;
                p98.f fVar = p90.bm.B;
                p98.d dVar = p98.d.CG;
                k40.v vVar = new k40.v(bArr, (byte) 1);
                cgVar.CH = true;
                objBP = j78.c0.BP(dVar, vVar, new f71.k((p58.f) cgVar, (byte) 7));
                p59.b bVar = p59.b.CF;
                if (objBP == bVar) {
                    return bVar;
                }
            }
            return (l27.k) objBP;
        } catch (LinkageError e) {
            throw new SpeakerException(8, e);
        }
    }

    public static l18.c L() {
        b24.b0 b0Var = new b24.b0();
        p80.h hVar = p80.j.CG;
        b0Var.B = p80.l.W(20, p80.m.SECONDS);
        return new l18.c(b0Var);
    }

    public static final l31.s M(k07.fk fkVar, p69.g gVar) {
        lr lrVar = new lr();
        gVar.invoke(lrVar);
        return new l31.s(lrVar, (OkHttpClient) fkVar.CF, 28);
    }

    public static l31.s N() {
        return new l31.s(new lr(), null, 30);
    }

    public static final boolean P(cc ccVar) {
        return ccVar.equals(bj.CH);
    }

    public String toString() {
        switch (this.B) {
            case 3:
                return "ReplyEvent(***)";
            default:
                return super.toString();
        }
    }
}
