package j10;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class pw {
    public static final pw CF;
    public static final pw CG;
    public static final /* synthetic */ pw[] CH;

    static {
        pw pwVar = new pw("RECONNECT", 0);
        CF = pwVar;
        pw pwVar2 = new pw("STOP", 1);
        CG = pwVar2;
        CH = new pw[]{pwVar, pwVar2};
    }

    public static pw[] values() {
        return (pw[]) CH.clone();
    }
}
