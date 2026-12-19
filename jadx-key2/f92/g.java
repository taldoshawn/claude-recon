package f92;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    public static final int[] B = {32, 1, 245, 99, 69, 29, 147, 82, 107, 3, 103, 105, 41, 28, 22, 33, 2, 279, 43};
    public static final int[] C = {112, 91, 113, 110, 271, 38, 88, 111, 44};
    public static final List D;
    public static final List F;
    public static final List G;

    static {
        p51.k kVar = new p51.k(f62.dp.CG, 11);
        p51.k kVar2 = new p51.k(f62.dp.K0, 178);
        p51.k kVar3 = new p51.k(f62.dp.CF, 9);
        p51.k kVar4 = new p51.k(f62.dp.K3, 141);
        p51.k kVar5 = new p51.k(f62.dp.CP, 100);
        p51.k kVar6 = new p51.k(f62.dp.CK, 21);
        p51.k kVar7 = new p51.k(f62.dp.JZ, 157);
        p51.k kVar8 = new p51.k(f62.dp.K2, 214);
        p51.k kVar9 = new p51.k(f62.dp.K1, 152);
        p51.k kVar10 = new p51.k(f62.dp.CL, 79);
        p51.k kVar11 = new p51.k(f62.dp.CN, 39);
        p51.k kVar12 = new p51.k(f62.dp.CM, 144);
        f62.dp dpVar = f62.dp.CJ;
        p51.k kVar13 = new p51.k(dpVar, 280);
        p51.k kVar14 = new p51.k(dpVar, 59);
        p51.k kVar15 = new p51.k(f62.dp.K4, 173);
        f62.dp dpVar2 = f62.dp.CH;
        D = p52.v.T(kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8, kVar9, kVar10, kVar11, kVar12, kVar13, kVar14, kVar15, new p51.k(dpVar2, 9), new p51.k(dpVar2, 16));
        p51.k kVar16 = new p51.k(k16.s.IMAGE_ANNOTATION, 78);
        k16.s sVar = k16.s.QUIZ;
        p51.k kVar17 = new p51.k(sVar, 49);
        k16.s sVar2 = k16.s.TRANSLATION;
        p51.k kVar18 = new p51.k(sVar2, 50);
        k16.s sVar3 = k16.s.LINK_PREVIEW;
        F = p52.v.T(kVar16, kVar17, kVar18, new p51.k(sVar3, 51), new p51.k(k16.s.ITINERARY, 84), new p51.k(k16.s.COMPARISON_CARD, 85), new p51.k(k16.s.FEATURED_CARD, 86), new p51.k(k16.s.PRODUCT_CAROUSEL, 87));
        G = p52.v.T(new p51.k(sVar, 94), new p51.k(sVar2, 96), new p51.k(sVar3, 97));
    }

    public static void B(bm bmVar, int i, boolean z, int i24) {
        if ((i24 & 2) != 0) {
            z = true;
        }
        int i39 = (i24 & 4) != 0 ? 1 : 4;
        if (z) {
            bmVar.P(i << 3);
            bmVar.P(i39);
        }
    }
}
