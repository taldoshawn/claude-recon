package com.anthropic.claude.app.main;

import d38.f9;
import d38.g9;
import d47.ct;
import d47.cv;
import d48.x;
import g56.b9;
import g59.b2;
import g67.w;
import h75.jw;
import h80.b1;
import i36.b7;
import j78.cf;
import java.util.List;
import org.chromium.net.R;
import p52.v;

/* JADX INFO: loaded from: classes.dex */
public final class l extends g51.g implements p69.j {
    public cv CJ;
    public p69.b CK;
    public String CL;
    public String CM;
    public c78.j CN;
    public int CP;
    public int JX;
    public long JZ;
    public byte K0;
    public final /* synthetic */ ct K1;
    public final /* synthetic */ MainAppScreens K2;
    public final /* synthetic */ g62.c K3;
    public final /* synthetic */ g67.l K4;
    public final /* synthetic */ k64.n K5;
    public final /* synthetic */ List K6;
    public final /* synthetic */ g56.d K7;
    public final /* synthetic */ g53.m K8;
    public final /* synthetic */ d45.d K9;
    public final /* synthetic */ f9 KB;
    public final /* synthetic */ x KC;
    public final /* synthetic */ g9 KD;
    public final /* synthetic */ d47.l KF;
    public final /* synthetic */ p69.g KG;
    public final /* synthetic */ b1 KH;
    public final /* synthetic */ b9 KJ;
    public final /* synthetic */ l08.j KK;
    public final /* synthetic */ b7 KL;
    public final /* synthetic */ jw KM;
    public final /* synthetic */ d45.g KN;
    public final /* synthetic */ w KP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ct ctVar, MainAppScreens mainAppScreens, g62.c cVar, g67.l lVar, k64.n nVar, List list, g56.d dVar, g53.m mVar, d45.d dVar2, f9 f9Var, x xVar, g9 g9Var, d47.l lVar2, p69.g gVar, b1 b1Var, b9 b9Var, l08.j jVar, b7 b7Var, jw jwVar, d45.g gVar2, w wVar) {
        super(2, null);
        this.K1 = ctVar;
        this.K2 = mainAppScreens;
        this.K3 = cVar;
        this.K4 = lVar;
        this.K5 = nVar;
        this.K6 = list;
        this.K7 = dVar;
        this.K8 = mVar;
        this.K9 = dVar2;
        this.KB = f9Var;
        this.KC = xVar;
        this.KD = g9Var;
        this.KF = lVar2;
        this.KG = gVar;
        this.KH = b1Var;
        this.KJ = b9Var;
        this.KK = jVar;
        this.KL = b7Var;
        this.KM = jwVar;
        this.KN = gVar2;
        this.KP = wVar;
    }

    public static final boolean K(b1 b1Var, g67.j jVar, b9 b9Var, boolean z, p69.b bVar, k64.n nVar) {
        if (!b1Var.D(jVar.VD()).C && z7.d.B6(b9Var.BT(), jVar.VD())) {
            return false;
        }
        g59.b1 b1Var2 = g59.b1.B;
        g59.b1.C("Ignoring a switch to an account that is signed out or being signed out", new b2[0], "Log");
        if (!z) {
            return true;
        }
        String str = (String) bVar.invoke();
        if (str != null) {
            cf.CK(nVar, R.string._0_resource_name_obfuscated_res_0x7f1413aa, v.S(str), null, null, false, 28);
            return true;
        }
        cf.CK(nVar, R.string._0_resource_name_obfuscated_res_0x7f1413ab, null, null, null, false, 30);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x021a A[Catch: all -> 0x02f0, TRY_ENTER, TryCatch #12 {all -> 0x02f0, blocks: (B:101:0x01fd, B:103:0x0205, B:118:0x0247, B:133:0x028f, B:136:0x02a5, B:112:0x021a, B:113:0x021e), top: B:212:0x01fd }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0224 A[Catch: all -> 0x0217, TRY_ENTER, TryCatch #19 {all -> 0x0217, blocks: (B:107:0x020e, B:125:0x025d, B:127:0x0263, B:130:0x026a, B:132:0x028d, B:115:0x0224, B:117:0x023c), top: B:226:0x020e }] */
    /* JADX WARN: Code duplicated, block: B:239:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:? A[LOOP:0: B:113:0x021e->B:240:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0156, code lost:
    
        if (r38 != r30) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ac, code lost:
    
        if (r38 == r30) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        return r30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [g56.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.main.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
