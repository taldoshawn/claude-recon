package e87;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final c CF;
    public static final c CG;
    public static final c CH;
    public static final c CJ;
    public static final /* synthetic */ c[] CK;

    static {
        c cVar = new c("SHOWN_REFUSAL", 0);
        CF = cVar;
        c cVar2 = new c("LOCKED", 1);
        CG = cVar2;
        c cVar3 = new c("TURNED_OFF", 2);
        CH = cVar3;
        c cVar4 = new c("NEW_LINK", 3);
        CJ = cVar4;
        CK = new c[]{cVar, cVar2, cVar3, cVar4};
    }

    public static c[] values() {
        return (c[]) CK.clone();
    }
}
