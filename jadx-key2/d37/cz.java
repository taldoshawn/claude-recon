package d37;

import d98.b79;
import d98.mm;

/* JADX INFO: loaded from: classes.dex */
public final class cz extends g51.l implements p69.j {
    public final /* synthetic */ byte CF = 1;
    public p69.b CG;
    public int CH;
    public int CJ;
    public byte CK;
    public p69.b CL;
    public Object CM;
    public Object CN;
    public /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;
    public final /* synthetic */ Object K0;
    public final /* synthetic */ Object K1;
    public final /* synthetic */ Object K2;
    public final /* synthetic */ Object K3;
    public final /* synthetic */ Object K4;
    public final /* synthetic */ Object K5;
    public final /* synthetic */ Object K6;
    public final /* synthetic */ Object K7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(z9.x xVar, p69.g gVar, p69.b bVar, p69.b bVar2, g20.b bVar3, e59.h hVar, e59.j jVar, d44.bw bwVar, l04.f2 f2Var, d44.h4 h4Var, d44.fp fpVar, p69.b bVar4, p58.f fVar) {
        super(2, fVar);
        this.JZ = xVar;
        this.K0 = gVar;
        this.CN = bVar;
        this.CP = bVar2;
        this.K1 = bVar3;
        this.K2 = hVar;
        this.K3 = jVar;
        this.K4 = bwVar;
        this.K5 = f2Var;
        this.K6 = h4Var;
        this.K7 = fpVar;
        this.JX = bVar4;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.K7;
        Object obj3 = this.K6;
        Object obj4 = this.K5;
        Object obj5 = this.K4;
        Object obj6 = this.K3;
        Object obj7 = this.K2;
        Object obj8 = this.K1;
        Object obj9 = this.K0;
        Object obj10 = this.JZ;
        Object obj11 = this.JX;
        switch (b) {
            case 0:
                return new cz((z9.x) obj10, (p69.g) obj9, (p69.b) this.CN, (p69.b) this.CP, (g20.b) obj8, (e59.h) obj7, (e59.j) obj6, (d44.bw) obj5, (l04.f2) obj4, (d44.h4) obj3, (d44.fp) obj2, (p69.b) obj11, fVar);
            default:
                cz czVar = new cz((e32.k0) obj11, (e19.dp) obj10, (b79) obj9, (mm) obj8, (k61.h) obj7, (m4.dt) obj6, this.CL, (h9.dq) obj5, (h9.c6) obj4, (h9.c6) obj3, (h9.c6) obj2, fVar);
                czVar.CP = obj;
                return czVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x055a  */
    /* JADX WARN: Code duplicated, block: B:168:0x057c  */
    /* JADX WARN: Code duplicated, block: B:169:0x057f  */
    /* JADX WARN: Code duplicated, block: B:174:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:176:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:177:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:183:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:185:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x05ac -> B:157:0x0523). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x05f0 -> B:157:0x0523). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x05fd -> B:157:0x0523). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x0612 -> B:187:0x0614). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 1614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.cz.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(e32.k0 k0Var, e19.dp dpVar, b79 b79Var, mm mmVar, k61.h hVar, m4.dt dtVar, p69.b bVar, h9.dq dqVar, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, p58.f fVar) {
        super(2, fVar);
        this.JX = k0Var;
        this.JZ = dpVar;
        this.K0 = b79Var;
        this.K1 = mmVar;
        this.K2 = hVar;
        this.K3 = dtVar;
        this.CL = bVar;
        this.K4 = dqVar;
        this.K5 = c6Var;
        this.K6 = c6Var2;
        this.K7 = c6Var3;
    }
}
