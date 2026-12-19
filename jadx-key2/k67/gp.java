package k67;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class gp {
    public static final gp CF;
    public static final gp CG;
    public static final gp CH;
    public static final /* synthetic */ gp[] CJ;

    static {
        gp gpVar = new gp("LEFT_FOREGROUND", 0);
        CF = gpVar;
        gp gpVar2 = new gp("SCREEN_OFF", 1);
        CG = gpVar2;
        gp gpVar3 = new gp("OTHER", 2);
        CH = gpVar3;
        CJ = new gp[]{gpVar, gpVar2, gpVar3};
    }

    public static gp[] values() {
        return (gp[]) CJ.clone();
    }
}
