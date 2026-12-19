package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class mj {
    public static final mj CF;
    public static final mj CG;
    public static final mj CH;
    public static final mj CJ;
    public static final mj CK;
    public static final /* synthetic */ mj[] CL;

    static {
        mj mjVar = new mj("ForTheBoxWithRoom", 0);
        CF = mjVar;
        mj mjVar2 = new mj("ForTheBoxWithoutRoom", 1);
        CG = mjVar2;
        mj mjVar3 = new mj("NotForTheBox", 2);
        CH = mjVar3;
        mj mjVar4 = new mj("Going", 3);
        CJ = mjVar4;
        mj mjVar5 = new mj("Down", 4);
        CK = mjVar5;
        CL = new mj[]{mjVar, mjVar2, mjVar3, mjVar4, mjVar5};
    }

    public static mj[] values() {
        return (mj[]) CL.clone();
    }
}
