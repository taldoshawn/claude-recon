package e19;

import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d2.fs;
import d98.b79;
import f88.hn;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ b79 CG;
    public final /* synthetic */ hn CH;

    public /* synthetic */ c1(b79 b79Var, hn hnVar, byte b) {
        this.CF = b;
        this.CG = b79Var;
        this.CH = hnVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        hn hnVar = this.CH;
        b79 b79Var = this.CG;
        switch (b) {
            case 0:
                hn hnVarT = b79Var.B.B54.T(hnVar.B);
                return Boolean.valueOf(p70.q.H(hnVarT != null ? hnVarT.B38() : null, hnVar.B38()));
            default:
                b79Var.K.H(new bp((byte) 4), new fs(new ChatScreenModalBottomSheetDestination.ApprovalDiffDetail(hnVar.B), (byte) 25));
                return p51.b2.B;
        }
    }
}
