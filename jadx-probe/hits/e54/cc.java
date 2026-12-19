package e54;

import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d2.fs;

/* JADX INFO: loaded from: classes4.dex */
public final class cc implements p69.g {
    public final /* synthetic */ l08.j CF;

    public cc(l08.j jVar) {
        this.CF = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        fs fsVar = new fs(new ChatScreenModalBottomSheetDestination.ChannelEvent(((k32.d5) obj).B, false), (byte) 28);
        this.CF.H(new c1((byte) 3), fsVar);
        return p51.b2.B;
    }
}
