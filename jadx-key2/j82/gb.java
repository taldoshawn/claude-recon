package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class gb {
    public static final gb CF;
    public static final gb CG;
    public static final /* synthetic */ gb[] CH;

    static {
        gb gbVar = new gb("Cancel", 0);
        CF = gbVar;
        gb gbVar2 = new gb("Answer", 1);
        CG = gbVar2;
        CH = new gb[]{gbVar, gbVar2};
    }

    public static gb[] values() {
        return (gb[]) CH.clone();
    }
}
