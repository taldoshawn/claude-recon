package d71;

import c70.vv;
import j83.vk;
import j83.vr;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class pv extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public Object JX;
    public Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(d68.bm bmVar, d69.g1 g1Var, q qVar, h9.c6 c6Var, h9.dq dqVar, h9.dq dqVar2, Object obj, Object obj2, p69.j jVar) {
        super(2, null);
        this.CJ = (byte) 0;
        this.CP = obj;
        this.CM = g1Var;
        this.JZ = qVar;
        this.JX = obj2;
        this.K0 = bmVar;
        this.K1 = dqVar;
        this.K2 = c6Var;
        this.K4 = jVar;
        this.K3 = (h9.c6) dqVar2;
    }

    public static final void K(j08.q qVar, vr vrVar, p70.b7 b7Var, p70.b7 b7Var2, Map map, boolean z) {
        int i = vrVar.B;
        Iterable<p51.k> iterable = (Iterable) b7Var.CF;
        ArrayList arrayList = new ArrayList(p52.b3.B5(iterable, 10));
        for (p51.k kVar : iterable) {
            g25.v vVar = (g25.v) kVar.CF;
            String str = vVar.B;
            String str2 = (String) kVar.CG;
            j81.pl plVar = (j81.pl) map.get(vVar);
            if (plVar == null) {
                plVar = j81.pl.CF;
            }
            arrayList.add(new vk(str, str2, plVar));
        }
        qVar.N(new vr(i, arrayList, vrVar.D, (String) b7Var2.CF, z));
    }

    /* JADX WARN: Code duplicated, block: B:152:0x03bf A[Catch: all -> 0x03cd, TryCatch #8 {, blocks: (B:150:0x03bb, B:152:0x03bf, B:154:0x03c7), top: B:392:0x03bb, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x03d3 A[Catch: all -> 0x02e0, TRY_LEAVE, TryCatch #0 {all -> 0x02e0, blocks: (B:111:0x02db, B:148:0x03b0, B:149:0x03ba, B:158:0x03d0, B:160:0x03d3, B:223:0x0501, B:224:0x0502, B:150:0x03bb, B:152:0x03bf, B:154:0x03c7), top: B:379:0x02db, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x040c A[Catch: all -> 0x045a, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0411 A[Catch: all -> 0x045a, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0416  */
    /* JADX WARN: Code duplicated, block: B:174:0x041a  */
    /* JADX WARN: Code duplicated, block: B:175:0x041c A[Catch: all -> 0x045a, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0429  */
    /* JADX WARN: Code duplicated, block: B:179:0x042c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x042e A[Catch: all -> 0x045a, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0437 A[Catch: all -> 0x045a, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x043b A[Catch: all -> 0x045a, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0450 A[Catch: all -> 0x045a, TRY_LEAVE, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0487 A[Catch: all -> 0x045a, TRY_ENTER, TryCatch #13 {, blocks: (B:165:0x0405, B:167:0x040c, B:169:0x0411, B:175:0x041c, B:180:0x042e, B:183:0x0437, B:185:0x043b, B:186:0x043d, B:187:0x0446, B:189:0x0450, B:198:0x0487, B:199:0x048c), top: B:402:0x0405, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x049e  */
    /* JADX WARN: Code duplicated, block: B:209:0x04c0 A[Catch: all -> 0x04dc, TRY_LEAVE, TryCatch #15 {all -> 0x04dc, blocks: (B:207:0x04bc, B:209:0x04c0, B:215:0x04de, B:216:0x04e5), top: B:405:0x04bc }] */
    /* JADX WARN: Code duplicated, block: B:215:0x04de A[Catch: all -> 0x04dc, TRY_ENTER, TryCatch #15 {all -> 0x04dc, blocks: (B:207:0x04bc, B:209:0x04c0, B:215:0x04de, B:216:0x04e5), top: B:405:0x04bc }] */
    /* JADX WARN: Code duplicated, block: B:220:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:221:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:232:0x051a  */
    /* JADX WARN: Code duplicated, block: B:235:0x051e A[Catch: all -> 0x052b, TRY_LEAVE, TryCatch #5 {, blocks: (B:230:0x0511, B:235:0x051e), top: B:388:0x0511, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0530 A[Catch: all -> 0x054c, TRY_LEAVE, TryCatch #7 {all -> 0x054c, blocks: (B:228:0x0506, B:229:0x0510, B:239:0x052d, B:241:0x0530, B:248:0x0554, B:249:0x0555, B:230:0x0511, B:235:0x051e), top: B:391:0x0506, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0608  */
    /* JADX WARN: Code duplicated, block: B:283:0x060f  */
    /* JADX WARN: Code duplicated, block: B:286:0x0618  */
    /* JADX WARN: Code duplicated, block: B:289:0x0625  */
    /* JADX WARN: Code duplicated, block: B:291:0x0632  */
    /* JADX WARN: Code duplicated, block: B:293:0x0636  */
    /* JADX WARN: Code duplicated, block: B:295:0x063a  */
    /* JADX WARN: Code duplicated, block: B:297:0x063d  */
    /* JADX WARN: Code duplicated, block: B:299:0x0645  */
    /* JADX WARN: Code duplicated, block: B:300:0x0647  */
    /* JADX WARN: Code duplicated, block: B:301:0x0649  */
    /* JADX WARN: Code duplicated, block: B:304:0x0655  */
    /* JADX WARN: Code duplicated, block: B:306:0x0658 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x065a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x065c  */
    /* JADX WARN: Code duplicated, block: B:309:0x065f  */
    /* JADX WARN: Code duplicated, block: B:310:0x0660  */
    /* JADX WARN: Code duplicated, block: B:311:0x0663  */
    /* JADX WARN: Code duplicated, block: B:312:0x0666  */
    /* JADX WARN: Code duplicated, block: B:315:0x0677  */
    /* JADX WARN: Code duplicated, block: B:316:0x067a  */
    /* JADX WARN: Code duplicated, block: B:318:0x067e  */
    /* JADX WARN: Code duplicated, block: B:319:0x0681  */
    /* JADX WARN: Code duplicated, block: B:321:0x0687  */
    /* JADX WARN: Code duplicated, block: B:323:0x068e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0691  */
    /* JADX WARN: Code duplicated, block: B:327:0x0695  */
    /* JADX WARN: Code duplicated, block: B:329:0x0699  */
    /* JADX WARN: Code duplicated, block: B:330:0x069c  */
    /* JADX WARN: Code duplicated, block: B:331:0x069f  */
    /* JADX WARN: Code duplicated, block: B:337:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:339:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:342:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:365:0x0753  */
    /* JADX WARN: Code duplicated, block: B:367:0x0774 A[PHI: r3 r4 r10
      0x0774: PHI (r3v6 d69.g1) = (r3v3 d69.g1), (r3v10 d69.g1) binds: [B:366:0x0772, B:350:0x06ec] A[DONT_GENERATE, DONT_INLINE]
      0x0774: PHI (r4v5 d69.gg) = (r4v2 d69.gg), (r4v7 d69.gg) binds: [B:366:0x0772, B:350:0x06ec] A[DONT_GENERATE, DONT_INLINE]
      0x0774: PHI (r10v11 java.lang.Object) = (r10v8 java.lang.Object), (r10v0 java.lang.Object) binds: [B:366:0x0772, B:350:0x06ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:369:0x077c  */
    /* JADX WARN: Code duplicated, block: B:375:0x07a4 A[PHI: r3 r4
      0x07a4: PHI (r3v5 d69.g1) = (r3v3 d69.g1), (r3v6 d69.g1) binds: [B:364:0x0751, B:368:0x077a] A[DONT_GENERATE, DONT_INLINE]
      0x07a4: PHI (r4v4 d69.gg) = (r4v2 d69.gg), (r4v5 d69.gg) binds: [B:364:0x0751, B:368:0x077a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:376:0x07a6 A[PHI: r5 r6
      0x07a6: PHI (r5v4 d69.gg) = (r5v1 d69.gg), (r5v2 d69.gg), (r5v5 d69.gg) binds: [B:360:0x0730, B:373:0x07a1, B:375:0x07a4] A[DONT_GENERATE, DONT_INLINE]
      0x07a6: PHI (r6v4 d69.g1) = (r6v1 d69.g1), (r6v2 d69.g1), (r6v5 d69.g1) binds: [B:360:0x0730, B:373:0x07a1, B:375:0x07a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:388:0x0511 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0129  */
    /* JADX WARN: Code duplicated, block: B:392:0x03bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x0405 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x04bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0139 A[LOOP:0: B:39:0x0137->B:40:0x0139, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0152  */
    /* JADX WARN: Code duplicated, block: B:421:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0156  */
    /* JADX WARN: Code duplicated, block: B:45:0x015f  */
    /* JADX WARN: Code duplicated, block: B:47:0x016c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0170  */
    /* JADX WARN: Code duplicated, block: B:50:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0202  */
    /* JADX WARN: Code duplicated, block: B:71:0x0217  */
    /* JADX WARN: Code duplicated, block: B:73:0x021b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0221  */
    /* JADX WARN: Code duplicated, block: B:77:0x023b  */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0793, code lost:
    
        if (r10 == r7) goto L371;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:281:0x0608, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:337:0x06aa, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object, p90.b0] */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v14, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v18, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v22, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v29, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v35, types: [p90.z] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [j81.ph, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v42, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r7v11, types: [p90.c7] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.pv.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(j19.p pVar, j19.h hVar, b04.f fVar, h70.b6 b6Var, vv vvVar, p69.g gVar, p69.g gVar2) {
        super(2, null);
        this.CJ = (byte) 1;
        this.JX = pVar;
        this.JZ = hVar;
        this.K0 = fVar;
        this.K1 = b6Var;
        this.K2 = vvVar;
        this.K3 = gVar;
        this.K4 = gVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pv(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        super(2, null);
        this.CJ = b;
        this.K0 = obj;
        this.K1 = obj2;
        this.K2 = obj3;
        this.K3 = obj4;
        this.K4 = obj5;
    }
}
