package f92;

import com.anthropic.claude.conversation.rust.NativeChatCore;

/* JADX INFO: loaded from: classes.dex */
public final class cm {
    public final /* synthetic */ p90.b4 B;

    public cm(p90.b4 b4Var) {
        this.B = b4Var;
    }

    public final Object B(e92.gs gsVar) {
        NativeChatCore nativeChatCore;
        Object objBX = gsVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(objBX);
        if (gsVar.CH) {
            nativeChatCore = (NativeChatCore) objBX;
        } else {
            g08.b bVar2 = g08.b.CHAT_LISTS;
            if (bVar2.CG) {
                p90.b4 b4Var = this.B;
                ch chVar = new ch((byte) 1);
                gsVar.CH = true;
                objBX = p90.b9.BX(b4Var, chVar, gsVar);
                if (objBX == bVar) {
                    return bVar;
                }
                nativeChatCore = (NativeChatCore) objBX;
            } else {
                nativeChatCore = null;
                if (i3.b.BN(bVar2)) {
                    nativeChatCore = NativeChatCore.B;
                }
            }
        }
        if (nativeChatCore != null) {
            return new fw(nativeChatCore, this.B);
        }
        return null;
    }
}
