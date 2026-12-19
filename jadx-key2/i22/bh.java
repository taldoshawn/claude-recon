package i22;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bh {
    public static final bh CF;
    public static final bh CG;
    public static final bh CH;
    public static final bh CJ;
    public static final bh CK;
    public static final /* synthetic */ bh[] CL;
    public static final /* synthetic */ p61.c CM;

    static {
        bh bhVar = new bh("GET", 0);
        CF = bhVar;
        bh bhVar2 = new bh("POST", 1);
        CG = bhVar2;
        bh bhVar3 = new bh("PUT", 2);
        CH = bhVar3;
        bh bhVar4 = new bh("PATCH", 3);
        CJ = bhVar4;
        bh bhVar5 = new bh("DELETE", 4);
        CK = bhVar5;
        bh[] bhVarArr = {bhVar, bhVar2, bhVar3, bhVar4, bhVar5};
        CL = bhVarArr;
        CM = new p61.c(bhVarArr);
    }

    public static bh[] values() {
        return (bh[]) CL.clone();
    }
}
