package d71;

import f33.c29;
import f33.c30;
import f33.cq1;
import f33.zg;
import j18.bc0;
import j83.tt;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class pz extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public Object CJ;
    public byte CK;
    public boolean CL;
    public Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(tt ttVar, String str, String str2, boolean z, String str3) {
        super(2, null);
        this.CH = (byte) 13;
        this.CM = ttVar;
        this.CJ = str;
        this.CN = str2;
        this.CL = z;
        this.CP = str3;
    }

    public static Serializable K(p70.b7 b7Var, j11.cs csVar, String str, j11.ck ckVar) {
        Object obj;
        Object objC = ckVar.CH;
        p51.j.F(objC);
        if (ckVar.CJ) {
            obj = ckVar.CG;
        } else {
            obj = b7Var.CF;
            d32.z zVar = csVar.B;
            j11.b8 b8Var = (j11.b8) obj;
            d32.c cVar = new d32.c(str, b8Var != null ? b8Var.B : null, b8Var != null ? b8Var.C : null, obj != null ? "android" : null);
            ckVar.CG = obj;
            ckVar.CJ = true;
            i22.k kVar = ((d32.b0) zVar).B;
            i22.m mVar = new i22.m(i22.bh.CG, "auth/trusted_devices");
            mVar.K(cVar, g51.p.B(d32.c.class));
            objC = kVar.C(mVar.C(), g51.p.B(d32.d.class), ckVar);
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        return new p51.k(obj, objC);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(String str, boolean z, f84.dp dpVar, String str2, f84.bs bsVar) {
        super(2, null);
        this.CH = (byte) 8;
        this.CJ = str;
        this.CL = z;
        this.CM = dpVar;
        this.CN = str2;
        this.CP = bsVar;
    }

    /* JADX WARN: Code duplicated, block: B:406:0x082f  */
    /* JADX WARN: Code duplicated, block: B:408:0x0833  */
    /* JADX WARN: Code duplicated, block: B:409:0x0836  */
    /* JADX WARN: Code duplicated, block: B:412:0x0848  */
    /* JADX WARN: Code duplicated, block: B:464:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:403:0x0825 -> B:404:0x0827). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 2154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.pz.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(k61.h hVar, boolean z, i82.ct ctVar, String str, m4.dt dtVar) {
        super(2, null);
        this.CH = (byte) 11;
        this.CM = hVar;
        this.CL = z;
        this.CN = ctVar;
        this.CJ = str;
        this.CP = dtVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(boolean z, f16.h1 h1Var, String str, c70.lf lfVar, f15.qc qcVar, f16.jl jlVar) {
        super(2, null);
        this.CH = (byte) 3;
        this.CL = z;
        this.CM = h1Var;
        this.CJ = str;
        this.CN = lfVar;
        this.CP = jlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(boolean z, cq1 cq1Var, bc0 bc0Var, zg zgVar, String str) {
        super(2, null);
        this.CH = (byte) 7;
        this.CL = z;
        this.CM = cq1Var;
        this.CN = bc0Var;
        this.CP = zgVar;
        this.CJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(q qVar, Object obj, String str, boolean z, d69.g1 g1Var) {
        super(2, null);
        this.CH = (byte) 0;
        this.CM = qVar;
        this.CN = obj;
        this.CJ = str;
        this.CL = z;
        this.CP = g1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(j11.b8 b8Var, j11.cs csVar, boolean z, String str) {
        super(2, null);
        this.CH = (byte) 12;
        this.CN = b8Var;
        this.CP = csVar;
        this.CL = z;
        this.CJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pz(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        super(2, null);
        this.CH = b;
        this.CM = obj;
        this.CN = obj2;
        this.CJ = obj3;
        this.CP = obj4;
        this.CL = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pz(boolean z, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = z;
        this.CM = obj;
        this.CN = obj2;
        this.CJ = obj3;
        this.CP = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(f26.b4 b4Var, f26.n nVar, f34.b4 b4Var2, boolean z) {
        super(2, null);
        this.CH = (byte) 5;
        this.CN = b4Var;
        this.CJ = nVar;
        this.CP = b4Var2;
        this.CL = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(c30 c30Var, String str, c29 c29Var, p69.b bVar) {
        super(2, null);
        this.CH = (byte) 6;
        this.CM = c30Var;
        this.CJ = str;
        this.CN = c29Var;
        this.CP = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(d89.mz mzVar, d89.dl dlVar, boolean z) {
        super(2, null);
        this.CH = (byte) 1;
        this.CN = mzVar;
        this.CP = dlVar;
        this.CL = z;
    }
}
