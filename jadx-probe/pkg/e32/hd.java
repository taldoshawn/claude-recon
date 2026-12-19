package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class hd {
    public static final hd CF;
    public static final hd CG;
    public static final /* synthetic */ hd[] CH;

    static {
        hd hdVar = new hd("SHARED", 0);
        CF = hdVar;
        hd hdVar2 = new hd("ADDED_BEFORE_LEAVING", 1);
        CG = hdVar2;
        CH = new hd[]{hdVar, hdVar2};
    }

    public static hd[] values() {
        return (hd[]) CH.clone();
    }
}
