package f4;

/* JADX INFO: loaded from: classes2.dex */
public abstract class df {
    public static final b42.g B = new b42.g(n9.v.B, 0, 0);

    public static final n9.bb B(n9.bd bdVar, n4.l lVar) {
        n9.bb bbVarJ = bdVar.J(lVar);
        int length = lVar.CG.length();
        n4.l lVar2 = bbVarJ.B;
        n9.w wVar = bbVarJ.C;
        int length2 = lVar2.CG.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            C(wVar.S(i), length2, i);
        }
        C(wVar.S(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i24 = 0; i24 < iMin2; i24++) {
            D(wVar.P(i24), length, i24);
        }
        D(wVar.P(length2), length, length2);
        return new n9.bb(lVar2, new b42.g(wVar, lVar.CG.length(), lVar2.CG.length()));
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0005  */
    public static final void C(int i, int i24, int i39) {
        boolean z;
        if (i >= 0) {
            z = i <= i24;
        }
        if (z) {
            return;
        }
        StringBuilder sbR = c68.p.R("OffsetMapping.originalToTransformed returned invalid mapping: ", i39, i, " -> ", " is not in range of transformed text [0, ");
        sbR.append(i24);
        sbR.append("]");
        e3.c.D(sbR.toString());
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0005  */
    public static final void D(int i, int i24, int i39) {
        boolean z;
        if (i >= 0) {
            z = i <= i24;
        }
        if (z) {
            return;
        }
        StringBuilder sbR = c68.p.R("OffsetMapping.transformedToOriginal returned invalid mapping: ", i39, i, " -> ", " is not in range of original text [0, ");
        sbR.append(i24);
        sbR.append("]");
        e3.c.D(sbR.toString());
    }
}
