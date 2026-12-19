package f92;

import com.anthropic.claude.conversation.rust.NativeChatCore;
import e92.kl;

/* JADX INFO: loaded from: classes.dex */
public final class ck {
    public static final ck B = new ck();

    public final dk B(k26.g gVar, f62.n nVar, kl klVar, f62.h3 h3Var, p69.b bVar) {
        g08.b bVar2;
        if (!(gVar instanceof k26.c)) {
            bVar2 = g08.b.SESSIONS;
        } else if (nVar.equals(f62.x.CH)) {
            bVar2 = g08.b.CHAT_ENGINE;
        } else {
            bVar2 = null;
            if (nVar.LK().contains(f62.dp.K0)) {
                bVar2 = g08.b.PROJECTS;
            }
        }
        NativeChatCore nativeChatCore = null;
        if (bVar2 != null && i3.b.BN(bVar2)) {
            nativeChatCore = NativeChatCore.B;
        }
        if (nativeChatCore != null) {
            return m.C(new cj(nativeChatCore, (f62.b6) bVar.invoke(), gVar, nVar, klVar, h3Var));
        }
        return null;
    }
}
