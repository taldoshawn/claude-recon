package d79;

import android.content.Context;
import d54.j8;
import f04.dp;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class cp implements cc {
    public final Context B;
    public final e66.c C;
    public final c84.c D;
    public final g12.j F;
    public final g12.z G;
    public final g66.bg H;
    public final i11.g J;
    public final g73.b K;
    public final g62.c L;
    public final c26.v M;

    public cp(Context context, e66.c cVar, c84.c cVar2, g12.j jVar, g12.z zVar, g66.bg bgVar, i11.g gVar, g73.b bVar, g62.c cVar3, c26.v vVar) {
        this.B = context;
        this.C = cVar;
        this.D = cVar2;
        this.F = jVar;
        this.G = zVar;
        this.H = bgVar;
        this.J = gVar;
        this.K = bVar;
        this.L = cVar3;
        this.M = vVar;
    }

    public final Object B(String str, String str2, long j, d70.bg bgVar) {
        Object objC2 = bgVar.CG;
        p51.j.F(objC2);
        if (!bgVar.CH) {
            j8 j8Var = new j8(this, str, str2);
            bgVar.CH = true;
            objC2 = p90.b9.C2(j, j8Var, bgVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        Object bzVar = (c2) objC2;
        if (bzVar == null) {
            bzVar = new bz(c9.CF, null);
        }
        if (bzVar instanceof bz) {
            bz bzVar2 = (bz) bzVar;
            String lowerCase = bzVar2.JX.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String str3 = bzVar2.JZ;
            String strConcat = str3 != null ? ", ".concat(str3) : null;
            if (strConcat == null) {
                strConcat = "";
            }
            dp.C8(p52.v.T("artifact_app", "icon_missed", lowerCase), g59.z.CG, j7.b.V("Artifact page icon not made (", lowerCase, strConcat, ")"), null, false, null, null, 248);
        }
        return bzVar;
    }

    public final Object C(String str, String str2, long j, p58.f fVar) {
        return B(str, str2, j, new d70.bg(this, fVar, (byte) 21));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:104:0x020e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0215  */
    /* JADX WARN: Code duplicated, block: B:108:0x0219  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x0106  */
    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    /* JADX WARN: Code duplicated, block: B:40:0x012b A[PHI: r3
      0x012b: PHI (r3v28 java.lang.Object) = (r3v26 java.lang.Object), (r3v0 java.lang.Object) binds: [B:39:0x0129, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133  */
    /* JADX WARN: Code duplicated, block: B:46:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0172  */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b6 A[Catch: all -> 0x01ad, TryCatch #8 {all -> 0x01ad, blocks: (B:87:0x01b0, B:89:0x01b6, B:90:0x01b9, B:93:0x01d3, B:73:0x018a, B:9:0x0041, B:26:0x00dc, B:19:0x00b7, B:20:0x00bb, B:22:0x00c3, B:23:0x00c6), top: B:114:0x0013, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b9 A[Catch: all -> 0x01ad, TryCatch #8 {all -> 0x01ad, blocks: (B:87:0x01b0, B:89:0x01b6, B:90:0x01b9, B:93:0x01d3, B:73:0x018a, B:9:0x0041, B:26:0x00dc, B:19:0x00b7, B:20:0x00bb, B:22:0x00c3, B:23:0x00c6), top: B:114:0x0013, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f7  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x015d, code lost:
    
        if (r3 == r32) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(java.lang.String r35, java.lang.String r36, d51.bb r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d79.cp.D(java.lang.String, java.lang.String, d51.bb):java.lang.Object");
    }
}
