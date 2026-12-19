package d37;

import android.content.Context;
import d54.b00;
import d54.b01;
import d54.b09;
import d98.bb2;
import d98.dk3;
import d98.mm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class cc extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public Object CH;
    public Object CJ;
    public /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(boolean z, e32.k0 k0Var, h9.c6 c6Var, h9.c6 c6Var2, h9.c6 c6Var3, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 21;
        this.CG = z;
        this.CH = k0Var;
        this.CL = c6Var;
        this.CJ = c6Var2;
        this.CK = c6Var3;
    }

    public static final void H(b09 b09Var, b00.j jVar, b01 b01Var) throws Exception {
        Object value;
        ArrayList arrayList;
        b09Var.G.Q(null);
        jVar.invoke(b01Var);
        p93.d1 d1Var = b09Var.D;
        do {
            value = d1Var.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                if (((b00) obj).B() instanceof d54.ch) {
                    arrayList.add(obj);
                }
            }
        } while (!d1Var.P(value, arrayList));
        Iterator it = ((Iterable) value).iterator();
        while (it.hasNext()) {
            p90.z zVarC = ((b00) it.next()).C();
            if (zVarC != null) {
                ((p90.b0) zVarC).C5(p51.b2.B);
            }
        }
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.CL;
        boolean z = false;
        switch (b) {
            case 0:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 0);
            case 1:
                cc ccVar = new cc((d39.bh) obj2, fVar);
                ccVar.CK = obj;
                return ccVar;
            case 2:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 2);
            case 3:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 3);
            case 4:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 4);
            case 5:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 5);
            case 6:
                cc ccVar2 = new cc(this.CJ, this.CK, obj2, fVar, (byte) 6);
                ccVar2.CH = obj;
                return ccVar2;
            case 7:
                return new cc(this.CH, (h9.c6) obj2, this.CJ, this.CK, fVar, (byte) 7);
            case 8:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 8);
            case 9:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 9);
            case 10:
                cc ccVar3 = new cc(this.CJ, this.CK, obj2, fVar, (byte) 10);
                ccVar3.CH = obj;
                return ccVar3;
            case 11:
                cc ccVar4 = new cc(this.CJ, this.CK, obj2, fVar, (byte) 11);
                ccVar4.CH = obj;
                return ccVar4;
            case 12:
                return new cc((h9.c6) obj2, this.CH, this.CJ, this.CK, fVar, (byte) 12);
            case 13:
                return new cc(this.CH, (h9.c6) obj2, this.CJ, this.CK, fVar, (byte) 13);
            case 14:
                return new cc(this.CH, this.CJ, this.CK, obj2, fVar, (byte) 14);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new cc((String) this.CJ, (mm) this.CH, (bb2) this.CK, (l01.z) obj2, fVar);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new cc(this.CH, this.CJ, (h9.c6) obj2, (h9.c6) this.CK, fVar, (byte) 16);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new cc(this.CH, this.CJ, (h9.c6) obj2, (h9.c6) this.CK, fVar, (byte) 17);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new cc((p69.b) this.CH, this.CK, obj2, (String) this.CJ, fVar, (byte) 18);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new cc((h9.c6) obj2, this.CH, this.CJ, this.CK, fVar, (byte) 19);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                cc ccVar5 = new cc((dk3) this.CK, (String) this.CJ, (p96.f) obj2, fVar);
                ccVar5.CH = obj;
                return ccVar5;
            case 21:
                return new cc(this.CG, (e32.k0) this.CH, (h9.c6) obj2, (h9.c6) this.CJ, (h9.c6) this.CK, fVar);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new cc(this.CK, obj2, (String) this.CJ, fVar, (byte) 22);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                cc ccVar6 = new cc((byte) 23, this.CH, this.CK, obj2, fVar, z);
                k32.d5 d5Var = (k32.d5) obj;
                ccVar6.CJ = d5Var != null ? d5Var.B : null;
                return ccVar6;
            case 24:
                return new cc(this.CH, (h9.c6) obj2, this.CJ, this.CK, fVar, (byte) 24);
            case 25:
                cc ccVar7 = new cc((byte) 25, this.CH, this.CK, obj2, fVar, z);
                ccVar7.CJ = ((k32.bp) obj).B;
                return ccVar7;
            case 26:
                cc ccVar8 = new cc((byte) 26, this.CH, this.CK, obj2, fVar, z);
                ccVar8.CJ = ((k32.bp) obj).B;
                return ccVar8;
            case 27:
                return new cc((p69.b) this.CH, this.CK, obj2, (String) this.CJ, fVar, (byte) 27);
            case 28:
                cc ccVar9 = new cc(this.CK, obj2, (String) this.CJ, fVar, (byte) 28);
                ccVar9.CH = obj;
                return ccVar9;
            default:
                cc ccVar10 = new cc((g12.j) this.CK, (Context) obj2, fVar);
                ccVar10.CJ = obj;
                return ccVar10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:243:0x0949 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:248:0x0964 A[Catch: all -> 0x0974, LOOP:0: B:247:0x0962->B:248:0x0964, LOOP_END, TryCatch #0 {all -> 0x0974, blocks: (B:246:0x0959, B:248:0x0964, B:251:0x0977, B:253:0x0980, B:254:0x099e, B:256:0x09a4, B:259:0x09b2, B:260:0x09c0, B:261:0x09c5, B:263:0x09d4, B:265:0x09e0, B:266:0x09fc, B:267:0x0a02), top: B:301:0x0959 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0980 A[Catch: all -> 0x0974, TryCatch #0 {all -> 0x0974, blocks: (B:246:0x0959, B:248:0x0964, B:251:0x0977, B:253:0x0980, B:254:0x099e, B:256:0x09a4, B:259:0x09b2, B:260:0x09c0, B:261:0x09c5, B:263:0x09d4, B:265:0x09e0, B:266:0x09fc, B:267:0x0a02), top: B:301:0x0959 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x09a4 A[Catch: all -> 0x0974, TryCatch #0 {all -> 0x0974, blocks: (B:246:0x0959, B:248:0x0964, B:251:0x0977, B:253:0x0980, B:254:0x099e, B:256:0x09a4, B:259:0x09b2, B:260:0x09c0, B:261:0x09c5, B:263:0x09d4, B:265:0x09e0, B:266:0x09fc, B:267:0x0a02), top: B:301:0x0959 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:263:0x09d4 A[Catch: all -> 0x0974, TryCatch #0 {all -> 0x0974, blocks: (B:246:0x0959, B:248:0x0964, B:251:0x0977, B:253:0x0980, B:254:0x099e, B:256:0x09a4, B:259:0x09b2, B:260:0x09c0, B:261:0x09c5, B:263:0x09d4, B:265:0x09e0, B:266:0x09fc, B:267:0x0a02), top: B:301:0x0959 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x09e0 A[Catch: all -> 0x0974, TryCatch #0 {all -> 0x0974, blocks: (B:246:0x0959, B:248:0x0964, B:251:0x0977, B:253:0x0980, B:254:0x099e, B:256:0x09a4, B:259:0x09b2, B:260:0x09c0, B:261:0x09c5, B:263:0x09d4, B:265:0x09e0, B:266:0x09fc, B:267:0x0a02), top: B:301:0x0959 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0959 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x09b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x09fc A[SYNTHETIC] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x034d -> B:115:0x0316). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:268:0x0a07 -> B:241:0x091e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 2814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d37.cc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(String str, mm mmVar, bb2 bb2Var, l01.z zVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 15;
        this.CJ = str;
        this.CH = mmVar;
        this.CK = bb2Var;
        this.CL = zVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(dk3 dk3Var, String str, p96.f fVar, p58.f fVar2) {
        super(2, fVar2);
        this.CF = (byte) 20;
        this.CK = dk3Var;
        this.CJ = str;
        this.CL = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(h9.c6 c6Var, Object obj, Object obj2, Object obj3, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CL = c6Var;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(Object obj, h9.c6 c6Var, Object obj2, Object obj3, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = obj;
        this.CL = c6Var;
        this.CJ = obj2;
        this.CK = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(Object obj, Object obj2, h9.c6 c6Var, h9.c6 c6Var2, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CL = c6Var;
        this.CK = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(Object obj, Object obj2, Object obj3, Object obj4, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CK = obj3;
        this.CL = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(p69.b bVar, Object obj, Object obj2, String str, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = bVar;
        this.CK = obj;
        this.CL = obj2;
        this.CJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(byte b, Object obj, Object obj2, Object obj3, p58.f fVar, boolean z) {
        super(2, fVar);
        this.CF = b;
        this.CH = obj;
        this.CK = obj2;
        this.CL = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(g12.j jVar, Context context, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 29;
        this.CK = jVar;
        this.CL = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(Object obj, Object obj2, Object obj3, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc(Object obj, Object obj2, String str, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
        this.CJ = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(d39.bh bhVar, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 1;
        this.CL = bhVar;
    }
}
