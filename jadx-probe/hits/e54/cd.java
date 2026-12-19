package e54;

import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d2.fs;

/* JADX INFO: loaded from: classes4.dex */
public final class cd implements p69.j {
    public final /* synthetic */ l08.j CF;

    public cd(l08.j jVar) {
        this.CF = jVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        fs fsVar = new fs(new ChatScreenModalBottomSheetDestination.ReceivedMessage(((k32.d5) obj).B, ((Number) obj2).intValue()), (byte) 29);
        this.CF.H(new c1((byte) 4), fsVar);
        return p51.b2.B;
    }
}
