package f92;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class h {
    public static final h CF;
    public static final h CG;
    public static final h CH;
    public static final h CJ;
    public static final h CK;
    public static final h CL;
    public static final /* synthetic */ h[] CM;
    public static final /* synthetic */ p61.c CN;

    static {
        h hVar = new h("SETTINGS", 0);
        CF = hVar;
        h hVar2 = new h("MCP_TOOLS", 1);
        CG = hVar2;
        h hVar3 = new h("ULTRACODE", 2);
        CH = hVar3;
        h hVar4 = new h("SPEND_TAGS", 3);
        CJ = hVar4;
        h hVar5 = new h("TITLE", 4);
        CK = hVar5;
        h hVar6 = new h("MODEL", 5);
        CL = hVar6;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6};
        CM = hVarArr;
        CN = new p61.c(hVarArr);
    }

    public static h[] values() {
        return (h[]) CM.clone();
    }
}
