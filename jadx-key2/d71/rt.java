package d71;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class rt {
    public static final rt CF;
    public static final rt CG;
    public static final rt CH;
    public static final /* synthetic */ rt[] CJ;
    public static final /* synthetic */ p61.c CK;

    static {
        rt rtVar = new rt("CountAndName", 0);
        CF = rtVar;
        rt rtVar2 = new rt("Name", 1);
        rt rtVar3 = new rt("Tabs", 2);
        CG = rtVar3;
        rt rtVar4 = new rt("Icon", 3);
        CH = rtVar4;
        rt[] rtVarArr = {rtVar, rtVar2, rtVar3, rtVar4};
        CJ = rtVarArr;
        CK = new p61.c(rtVarArr);
    }

    public static rt[] values() {
        return (rt[]) CJ.clone();
    }
}
