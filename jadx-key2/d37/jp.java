package d37;

import com.anthropic.claude.chat.navigation.Chat;
import com.anthropic.claude.code.remote.navigation.CodeRemoteSession;
import com.anthropic.router.model.Destination;
import d89.ln;
import d98.b55;
import f16.b09;
import f16.w6;

/* JADX INFO: loaded from: classes.dex */
public final class jp {
    public final b55 B;
    public final e59.h C;
    public final b09 D;
    public final n F;
    public final d6 G;
    public final f16.f0 H;
    public final f33.fw J;
    public final ln K;

    public jp(b55 b55Var, e59.h hVar, b09 b09Var, n nVar, d6 d6Var, f16.f0 f0Var, f33.fw fwVar, ln lnVar) {
        this.B = b55Var;
        this.C = hVar;
        this.D = b09Var;
        this.F = nVar;
        this.G = d6Var;
        this.H = f0Var;
        this.J = fwVar;
        this.K = lnVar;
    }

    public final j63.c0 B(Destination destination) {
        boolean zB7;
        String strCV;
        int iB5 = d26.g.B5(destination);
        f16.f0 f0Var = this.H;
        n nVar = this.F;
        d6 d6Var = this.G;
        if (iB5 == 0) {
            Chat chat = (Chat) destination;
            j63.c0 c0VarK = chat.B.K();
            int iB7 = d26.g.B7(c0VarK);
            if (iB7 == -1) {
                o80.k.X();
                return null;
            }
            if (iB7 == 0) {
                zB7 = this.B.B7(chat.B, new c38.q(this.C, (byte) 3));
            } else if (iB7 != 1) {
                zB7 = false;
                if (((d50.n) this.J).G(((j63.c2) c0VarK).B38()) != 0 && kc.B(true, d6Var, f0Var, nVar)) {
                    zB7 = true;
                }
            } else {
                zB7 = k9.F(nVar, d6Var);
            }
            if (zB7) {
                return c0VarK;
            }
        } else if (iB5 == 1) {
            CodeRemoteSession codeRemoteSession = (CodeRemoteSession) destination;
            w6 w6Var = codeRemoteSession.B;
            if (w6Var.B44() != null) {
                w6Var = null;
            }
            if (w6Var != null && (strCV = f16.cm.CV(w6Var, this.D)) != null) {
                String strB43 = codeRemoteSession.B.B43();
                if (strB43 != null) {
                    j63.c2 c2Var = new j63.c2(strB43, 0);
                    if (kc.B(true, d6Var, f0Var, nVar)) {
                        return c2Var;
                    }
                } else {
                    j63.c3 c3Var = new j63.c3(strCV, 0);
                    if (k9.F(nVar, d6Var)) {
                        return c3Var;
                    }
                }
            }
        }
        return null;
    }
}
