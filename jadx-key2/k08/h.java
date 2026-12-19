package k08;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static final h CF;
    public static final h CG;
    public static final h CH;
    public static final h CJ;
    public static final /* synthetic */ h[] CK;

    static {
        h hVar = new h("Base", 0);
        CF = hVar;
        h hVar2 = new h("Tools", 1);
        CG = hVar2;
        h hVar3 = new h("Resources", 2);
        CH = hVar3;
        h hVar4 = new h("Prompts", 3);
        CJ = hVar4;
        CK = new h[]{hVar, hVar2, hVar3, hVar4};
    }

    public static h[] values() {
        return (h[]) CK.clone();
    }
}
