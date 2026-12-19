package l09;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class fs {
    public static final fs CF;
    public static final fs CG;
    public static final /* synthetic */ fs[] CH;

    static {
        fs fsVar = new fs("User", 0);
        CF = fsVar;
        fs fsVar2 = new fs("System", 1);
        CG = fsVar2;
        CH = new fs[]{fsVar, fsVar2};
    }

    public static fs[] values() {
        return (fs[]) CH.clone();
    }
}
