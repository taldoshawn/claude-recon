package d27;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class z {
    public static final z CF;
    public static final z CG;
    public static final z CH;
    public static final /* synthetic */ z[] CJ;

    static {
        z zVar = new z("Offline", 0);
        CF = zVar;
        z zVar2 = new z("RegionRefused", 1);
        CG = zVar2;
        z zVar3 = new z("Other", 2);
        CH = zVar3;
        CJ = new z[]{zVar, zVar2, zVar3};
    }

    public static z[] values() {
        return (z[]) CJ.clone();
    }

    public final boolean B() {
        return this == CF;
    }

    public final boolean D() {
        return this == CG;
    }
}
