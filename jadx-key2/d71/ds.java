package d71;

import com.anthropic.claude.artifact.frame.ui.ArtifactCommentsDestination;

/* JADX INFO: loaded from: classes3.dex */
public final class ds implements p69.b {
    public static final ds CG = new ds(0);
    public static final ds CH = new ds(1);
    public static final ds CJ = new ds(2);
    public static final ds CK = new ds(3);
    public final /* synthetic */ byte CF;

    public /* synthetic */ ds(byte b) {
        this.CF = b;
    }

    @Override // p69.b
    public final Object invoke() {
        switch (this.CF) {
            case 0:
                return h14.cq.CH;
            case 1:
                return Boolean.FALSE;
            case 2:
                return p51.b2.B;
            case 3:
                return null;
            default:
                return p52.v.S(ArtifactCommentsDestination.Dismissed.CH);
        }
    }
}
