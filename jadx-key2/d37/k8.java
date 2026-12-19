package d37;

import f16.ch4;
import i97.p3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class k8 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ = 6;
    public byte CK;
    public final /* synthetic */ Object CL;
    public boolean CM;
    public Object CN;
    public Object CP;
    public Object JX;
    public Object JZ;
    public final /* synthetic */ Object K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(p69.b bVar, boolean z, e81.jz jzVar, d23.t tVar, ArrayList arrayList, e81.h2 h2Var, Map map) {
        super(2, null);
        this.CL = bVar;
        this.CM = z;
        this.CN = jzVar;
        this.CP = tVar;
        this.JX = arrayList;
        this.JZ = h2Var;
        this.K0 = map;
    }

    public static final ArrayList K(List list) {
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (k9.B.B42(((j15.h) obj).F)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x026d  */
    /* JADX WARN: Code duplicated, block: B:106:0x028f A[Catch: all -> 0x024b, TRY_ENTER, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0295 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0615  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:290:0x0709  */
    /* JADX WARN: Code duplicated, block: B:292:0x0718 A[PHI: r3 r5
      0x0718: PHI (r3v4 java.util.List) = (r3v3 java.util.List), (r3v8 java.util.List) binds: [B:291:0x0716, B:272:0x06b5] A[DONT_GENERATE, DONT_INLINE]
      0x0718: PHI (r5v7 java.lang.Object) = (r5v6 java.lang.Object), (r5v0 java.lang.Object) binds: [B:291:0x0716, B:272:0x06b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:294:0x071d  */
    /* JADX WARN: Code duplicated, block: B:296:0x0721  */
    /* JADX WARN: Code duplicated, block: B:299:0x072b  */
    /* JADX WARN: Code duplicated, block: B:306:0x076a  */
    /* JADX WARN: Code duplicated, block: B:327:0x040b A[EXC_TOP_SPLITTER, PHI: r5 r9 r10
      0x040b: PHI (r5v26 java.lang.Object) = (r5v23 java.lang.Object), (r5v0 java.lang.Object) binds: [B:173:0x0409, B:124:0x031d] A[DONT_GENERATE, DONT_INLINE]
      0x040b: PHI (r9v14 h77.bf) = (r9v12 h77.bf), (r9v17 h77.bf) binds: [B:173:0x0409, B:124:0x031d] A[DONT_GENERATE, DONT_INLINE]
      0x040b: PHI (r10v10 d27.g) = (r10v7 d27.g), (r10v15 d27.g) binds: [B:173:0x0409, B:124:0x031d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01c4 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c9 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d4 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0201 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0206 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x020b  */
    /* JADX WARN: Code duplicated, block: B:90:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0211 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:93:0x022d, B:95:0x0233, B:97:0x0239, B:100:0x024d, B:81:0x01f4, B:83:0x0201, B:85:0x0206, B:91:0x0211, B:106:0x028f, B:107:0x0294, B:69:0x01b6, B:71:0x01c4, B:73:0x01c9, B:79:0x01d4, B:108:0x0295, B:109:0x029a, B:67:0x017f), top: B:319:0x017f }] */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x042b, code lost:
    
        if (p90.b9.BX(r5, r4, r26) != r11) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x05a5, code lost:
    
        if (e81.fh.N(r0, r1, r2, null, r4, false, r26, 20) != r17) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x05e2, code lost:
    
        if (r0.BB(r1, r2, r3, r26) == r17) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x077a, code lost:
    
        if (r5 == r4) goto L308;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.k8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(h14.cx cxVar, p69.g gVar, h0.jh jhVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3) {
        super(2, null);
        this.CN = cxVar;
        this.JZ = gVar;
        this.CL = jhVar;
        this.CP = c6Var;
        this.JX = c6Var2;
        this.K0 = c6Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(i97.hb hbVar, String str, p3 p3Var, i97.d6 d6Var, p69.b bVar, boolean z) {
        super(2, null);
        this.CP = hbVar;
        this.JX = str;
        this.JZ = p3Var;
        this.K0 = d6Var;
        this.CL = bVar;
        this.CM = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(j15.k kVar, boolean z, h9.c6 c6Var, p69.b bVar, ch4 ch4Var) {
        super(2, null);
        this.JZ = kVar;
        this.CM = z;
        this.JX = c6Var;
        this.CL = bVar;
        this.K0 = ch4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(h50.cr crVar, String str, d23.b2 b2Var, boolean z) {
        super(2, null);
        this.JZ = crVar;
        this.CL = str;
        this.K0 = b2Var;
        this.CM = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(i88.ck ckVar, boolean z, String str) {
        super(2, null);
        this.CL = ckVar;
        this.K0 = str;
        this.CM = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(p69.j jVar, h77.bf bfVar, p70.b2 b2Var) {
        super(2, null);
        this.JZ = jVar;
        this.CL = bfVar;
        this.K0 = b2Var;
    }
}
