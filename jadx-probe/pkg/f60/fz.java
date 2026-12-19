package f60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class fz {
    public static final fz CF;
    public static final fz CG;
    public static final /* synthetic */ fz[] CH;

    static {
        fz fzVar = new fz("AtOnce", 0);
        CF = fzVar;
        fz fzVar2 = new fz("WithNextSend", 1);
        CG = fzVar2;
        CH = new fz[]{fzVar, fzVar2};
    }

    public static fz[] values() {
        return (fz[]) CH.clone();
    }
}
