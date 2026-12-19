package d37;

import android.os.storage.StorageManager;
import com.anthropic.claude.madewidget.ui.WidgetPickerActivity;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class h7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ int CK;
    public Object CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(WidgetPickerActivity widgetPickerActivity, int i, String str, boolean z) {
        super(2, null);
        this.CH = (byte) 17;
        this.CL = widgetPickerActivity;
        this.CK = i;
        this.CM = str;
        this.CJ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [k00.bm] */
    /* JADX WARN: Type inference failed for: r3v1, types: [k00.bk] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    private final Object K(Object obj) {
        Long l;
        Long l52;
        k00.db dbVarD;
        k00.bf bfVar = (k00.bf) this.CM;
        ?? r6 = bfVar.B;
        try {
            if (this.CJ) {
                k00.bk bkVar = (k00.bk) this.CL;
                p51.j.F(obj);
                r6 = bkVar;
            } else {
                p51.j.F(obj);
                try {
                    l = new Long(((k00.h) r6).B().getTotalBytes(StorageManager.UUID_DEFAULT));
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    l = null;
                }
                try {
                    l52 = new Long(((k00.h) r6).B().getFreeBytes(StorageManager.UUID_DEFAULT));
                } catch (CancellationException e14) {
                    throw e14;
                } catch (Exception unused2) {
                    l52 = null;
                }
                try {
                    dbVarD = ((k00.h) r6).D();
                } catch (CancellationException e97) {
                    throw e97;
                } catch (Exception unused3) {
                    dbVarD = null;
                }
                k00.bk bkVar2 = new k00.bk(l, l52, dbVarD != null ? new Long(dbVarD.B + dbVarD.C) : null);
                if (!bfVar.C.B()) {
                    return bkVar2;
                }
                int i = this.CK;
                this.CL = bkVar2;
                this.CJ = true;
                obj = bfVar.B(bkVar2, dbVarD, i, this);
                p59.b bVar = p59.b.CF;
                r6 = bkVar2;
                if (obj == bVar) {
                    return bVar;
                }
            }
            return (k00.bl) obj;
        } catch (SecurityException unused4) {
            return r6;
        } catch (CancellationException e100) {
            throw e100;
        } catch (Exception unused5) {
            return new k00.bh(r6.B, r6.C, r6.D);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(int i, h9.c6 c6Var, h9.cf cfVar) {
        super(2, null);
        this.CH = (byte) 15;
        this.CK = i;
        this.CL = c6Var;
        this.CM = cfVar;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0303 A[PHI: r15
      0x0303: PHI (r15v33 java.lang.Object) = (r15v0 java.lang.Object), (r15v35 java.lang.Object) binds: [B:156:0x02eb, B:158:0x0301] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:161:0x0308  */
    /* JADX WARN: Code duplicated, block: B:163:0x030c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0352  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:305:0x058b A[PHI: r15
      0x058b: PHI (r15v21 java.lang.Object) = (r15v0 java.lang.Object), (r15v23 java.lang.Object) binds: [B:302:0x0576, B:304:0x0589] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:315:0x05b7 A[PHI: r15
      0x05b7: PHI (r15v16 java.lang.Object) = (r15v0 java.lang.Object), (r15v20 java.lang.Object) binds: [B:312:0x05a9, B:314:0x05b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:317:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:318:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:397:0x0757  */
    /* JADX WARN: Code duplicated, block: B:470:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:84:0x0184  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x06fb: IGET (r0 I:boolean) = (r3 I:p70.b2) (LINE:354) p70.b2.CF boolean, block:B:383:0x06fb */
    /* JADX WARN: Type inference failed for: r3v10, types: [p70.b2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0122 -> B:55:0x0103). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:53:0x00fc
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 2170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.h7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7(Object obj, int i, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CK = i;
        this.CM = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7(Object obj, Object obj2, int i, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = obj;
        this.CM = obj2;
        this.CK = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h7(Object obj, int i, byte b) {
        super(2, null);
        this.CH = b;
        this.CM = obj;
        this.CK = i;
    }
}
