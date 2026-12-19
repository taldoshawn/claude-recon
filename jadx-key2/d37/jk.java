package d37;

import d54.b09;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jk extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ int CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jk(Object obj, int i, Object obj2, Object obj3, Object obj4, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CH = i;
        this.CK = obj2;
        this.CL = obj3;
        this.CM = obj4;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CM;
        Object obj3 = this.CL;
        Object obj4 = this.CK;
        switch (b) {
            case 0:
                return new jk((j63.bb) this.CJ, this.CH, (g66.bg) obj4, (g74.b0) obj3, (b09) obj2, fVar, (byte) 0);
            case 1:
                return new jk((g12.s) this.CJ, this.CH, (h9.c6) obj4, (e00.ck) obj3, (m4.dt) obj2, fVar, (byte) 1);
            default:
                jk jkVar = new jk((i22.c) obj4, (List) obj3, this.CH, (p69.g) obj2, fVar);
                jkVar.CJ = obj;
                return jkVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x011f A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:32:0x00d4, B:33:0x00df, B:35:0x00e9, B:37:0x00f6, B:39:0x00fd, B:41:0x0103, B:44:0x010a, B:46:0x0112, B:48:0x0118, B:50:0x011f, B:52:0x0130, B:54:0x0134, B:55:0x0139, B:57:0x0147, B:59:0x0153, B:60:0x0165, B:61:0x016a), top: B:79:0x00d4, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0134 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:32:0x00d4, B:33:0x00df, B:35:0x00e9, B:37:0x00f6, B:39:0x00fd, B:41:0x0103, B:44:0x010a, B:46:0x0112, B:48:0x0118, B:50:0x011f, B:52:0x0130, B:54:0x0134, B:55:0x0139, B:57:0x0147, B:59:0x0153, B:60:0x0165, B:61:0x016a), top: B:79:0x00d4, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[LOOP:1: B:49:0x011d->B:94:?, LOOP_END, SYNTHETIC] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x017c -> B:25:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x017e -> B:25:0x0090). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.jk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk(i22.c cVar, List list, int i, p69.g gVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 2;
        this.CK = cVar;
        this.CL = list;
        this.CH = i;
        this.CM = gVar;
    }
}
