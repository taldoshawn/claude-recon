package f94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class z {
    public static final z CF;
    public static final z CG;
    public static final /* synthetic */ z[] CH;

    static {
        z zVar = new z("TURN_IN_FLIGHT", 0);
        CF = zVar;
        z zVar2 = new z("RECOVERY_POLLING", 1);
        CG = zVar2;
        CH = new z[]{zVar, zVar2};
    }

    public static z[] values() {
        return (z[]) CH.clone();
    }
}
