package d54;

import j18.dq0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class bs9 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public byte CK;
    public Object CL;
    public Object CM;
    public Object CN;
    public Object CP;
    public final /* synthetic */ Object JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs9(p70.b2 b2Var, p69.j jVar, p69.g gVar, String str, p70.b2 b2Var2) {
        super(2, null);
        this.CJ = (byte) 1;
        this.CM = b2Var;
        this.CN = jVar;
        this.CL = gVar;
        this.CP = str;
        this.JX = b2Var2;
    }

    private final Object B0(Object obj) {
        p90.cx cxVarBF;
        p90.b8 b8Var = (p90.b8) this.CH;
        p51.j.F(obj);
        byte b = this.CK;
        p59.b bVar = p59.b.CF;
        byte b44 = 0;
        if (b == 0) {
            cxVarBF = p90.b9.BF(b8Var, null, 0, new i02.b9((i02.bb) this.CP, (p93.p) this.CL, b44), 3);
            p90.c7 c7Var = (p90.c7) this.JX;
            p58.k kVar = this.CG;
            kVar.getClass();
            p99.h hVar = new p99.h(kVar);
            hVar.K(cxVarBF.D2(), new f81.n((byte) 17, 1, null));
            hVar.K(c7Var.D2(), new f31.h4(c7Var, (byte) 13));
            this.CH = null;
            this.CM = cxVarBF;
            this.CN = null;
            this.CK = (byte) 1;
            obj = p99.h.F(hVar, this);
            if (obj != bVar) {
            }
            return bVar;
        }
        Object obj2 = this.CN;
        if (b != 1) {
            return obj2;
        }
        cxVarBF = (p90.cx) this.CM;
        if (((Boolean) obj).booleanValue()) {
            this.CH = null;
            this.CM = null;
            this.CN = obj;
            this.CK = (byte) 2;
            if (p90.b9.R(cxVarBF, this) == bVar) {
                return bVar;
            }
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
    
        if (r3.emit(r9, r8) == r4) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B1(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r3 = r8.CH
            p93.q r3 = (p93.q) r3
            p51.j.F(r9)
            byte r0 = r8.CK
            p59.b r4 = p59.b.CF
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L16
            if (r0 != r2) goto L4c
            java.lang.Object r3 = r8.CM
            p93.q r3 = (p93.q) r3
            goto L3e
        L16:
            java.lang.Object r0 = r8.CN
            m06.d r0 = (m06.d) r0
            java.lang.Object r6 = r0.CJ
            e48.bw r6 = (e48.bw) r6
            java.lang.Object r7 = r8.CP
            byte[] r7 = (byte[]) r7
            java.lang.Object r0 = r8.CL
            java.lang.String r0 = (java.lang.String) r0
            r5 = 0
            if (r0 == 0) goto L2e
            k32.cz r5 = new k32.cz
            r5.<init>(r0)
        L2e:
            java.lang.Object r0 = r8.JX
            java.lang.String r0 = (java.lang.String) r0
            r8.CH = r1
            r8.CM = r3
            r8.CK = r2
            java.lang.Object r9 = r6.invoke(r7, r5, r0, r8)
            if (r9 == r4) goto L4b
        L3e:
            r8.CH = r1
            r8.CM = r1
            r0 = 2
            r8.CK = r0
            java.lang.Object r0 = r3.emit(r9, r8)
            if (r0 != r4) goto L4c
        L4b:
            return r4
        L4c:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B1(java.lang.Object):java.lang.Object");
    }

    private final Object B2(Object obj) throws Exception {
        p90.bf bfVar;
        Object obj2;
        i62.bj bjVar = (i62.bj) this.CP;
        p90.b8 b8Var = (p90.b8) this.CH;
        p51.j.F(obj);
        byte b = this.CK;
        p59.b bVar = p59.b.CF;
        if (b != 0) {
            if (b != 1) {
                obj2 = this.CN;
            } else {
                bfVar = (p90.bf) this.CM;
            }
            return new p51.k(obj2, obj);
        }
        p90.bf bfVarM = p90.b9.M(b8Var, null, 0, new i62.b5(bjVar, (byte) 0), 3);
        i62.t tVar = (i62.t) this.CL;
        String strW9 = ((i62.d8) this.JX).W9();
        this.CH = null;
        this.CM = bfVarM;
        this.CK = (byte) 1;
        Object objBQ = bjVar.BQ(tVar, strW9, new f67.x(bjVar, this, (byte) 19));
        if (objBQ != bVar) {
            bfVar = bfVarM;
            obj = objBQ;
        }
        return bVar;
        this.CH = null;
        this.CM = null;
        this.CN = obj;
        this.CK = (byte) 2;
        Object objB = bfVar.B(this);
        if (objB != bVar) {
            Object obj3 = obj;
            obj = objB;
            obj2 = obj3;
            return new p51.k(obj2, obj);
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:33:0x0128  */
    /* JADX WARN: Code duplicated, block: B:35:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x011f, code lost:
    
        if (r4.N(r3, r27) == r14) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B3(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B3(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:60:0x016d  */
    /* JADX WARN: Code duplicated, block: B:63:0x018a  */
    /* JADX WARN: Code duplicated, block: B:65:0x019b  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0187, code lost:
    
        if (r4.N(r3, r15) == r13) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B4(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B4(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0172, code lost:
    
        if (p93.v.B4(r9, r0, r24) == r23) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B5(java.lang.Object r25) throws com.anthropic.claude.networking.sse.SseStreamException {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B5(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r5.invoke(r4, r9) == r6) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B6(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.Object r4 = r9.CH
            j25.r r4 = (j25.r) r4
            byte r0 = r9.CK
            p51.b2 r7 = p51.b2.B
            p59.b r6 = p59.b.CF
            r1 = 1
            r8 = 0
            if (r0 == 0) goto L30
            if (r0 == r1) goto L1e
            java.lang.Object r3 = r9.CN
            j25.v r3 = (j25.v) r3
            java.lang.Object r2 = r9.CM
            q00.b r2 = (q00.b) r2
            p51.j.F(r10)     // Catch: java.lang.Throwable -> L1c
            goto L68
        L1c:
            r0 = move-exception
            goto L73
        L1e:
            java.lang.Object r5 = r9.CP
            p69.j r5 = (p69.j) r5
            p69.j r5 = (p69.j) r5
            java.lang.Object r3 = r9.CN
            j25.v r3 = (j25.v) r3
            java.lang.Object r2 = r9.CM
            q00.b r2 = (q00.b) r2
            p51.j.F(r10)
            goto L50
        L30:
            p51.j.F(r10)
            java.lang.Object r3 = r9.CL
            j25.v r3 = (j25.v) r3
            q00.d r2 = r3.G
            java.lang.Object r5 = r9.JX
            p69.j r5 = (p69.j) r5
            r9.CH = r4
            r9.CM = r2
            r9.CN = r3
            r0 = r5
            p69.j r0 = (p69.j) r0
            r9.CP = r0
            r9.CK = r1
            java.lang.Object r0 = r2.B(r8, r9)
            if (r0 == r6) goto L67
        L50:
            if (r4 == 0) goto L77
            j25.r r0 = r3.F     // Catch: java.lang.Throwable -> L72
            if (r0 != r4) goto L77
            r9.CH = r4     // Catch: java.lang.Throwable -> L72
            r9.CM = r2     // Catch: java.lang.Throwable -> L72
            r9.CN = r3     // Catch: java.lang.Throwable -> L72
            r9.CP = r8     // Catch: java.lang.Throwable -> L72
            r0 = 2
            r9.CK = r0     // Catch: java.lang.Throwable -> L72
            java.lang.Object r9 = r5.invoke(r4, r9)     // Catch: java.lang.Throwable -> L72
            if (r9 != r6) goto L68
        L67:
            return r6
        L68:
            j25.r r0 = r3.F     // Catch: java.lang.Throwable -> L1c
            if (r0 != r4) goto L6e
            r3.F = r8     // Catch: java.lang.Throwable -> L1c
        L6e:
            r2.S(r8)
            return r7
        L72:
            r0 = move-exception
        L73:
            r2.S(r8)
            throw r0
        L77:
            r2.S(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B6(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r9 == r3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (p90.b9.BX(r6, r5, r8) == r3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B7(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.CH
            p90.b8 r0 = (p90.b8) r0
            byte r0 = r8.CK
            p59.b r3 = p59.b.CF
            r2 = 0
            r5 = 1
            if (r0 == 0) goto L1c
            java.lang.Object r1 = r8.CM
            if (r0 == r5) goto L14
            p51.j.F(r9)
            goto L63
        L14:
            p90.b8 r1 = (p90.b8) r1
            p51.j.F(r9)     // Catch: java.lang.Throwable -> L1a
            goto L35
        L1a:
            r0 = move-exception
            goto L30
        L1c:
            p51.j.F(r9)
            java.lang.Object r4 = r8.JX
            p69.g r4 = (p69.g) r4
            r8.CH = r2     // Catch: java.lang.Throwable -> L1a
            r8.CM = r2     // Catch: java.lang.Throwable -> L1a
            r8.CK = r5     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r9 = r4.invoke(r8)     // Catch: java.lang.Throwable -> L1a
            if (r9 != r3) goto L35
            goto L62
        L30:
            p51.l r9 = new p51.l
            r9.<init>(r0)
        L35:
            java.lang.Object r0 = r8.CN
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            boolean r0 = r0.compareAndSet(r2, r5)
            r1 = r9
            if (r0 != 0) goto L63
            boolean r0 = r9 instanceof p51.l
            if (r0 != 0) goto L63
            java.lang.Object r4 = r8.CL
            p69.g r4 = (p69.g) r4
            if (r4 == 0) goto L63
            p90.cr r6 = p90.cr.CG
            d27.x r5 = new d27.x
            java.lang.Object r0 = r8.CP
            p69.g r0 = (p69.g) r0
            r7 = 2
            r5.<init>(r0, r4, r7)
            r8.CH = r2
            r8.CM = r9
            r8.CK = r7
            java.lang.Object r8 = p90.b9.BX(r6, r5, r8)
            if (r8 != r3) goto L63
        L62:
            return r3
        L63:
            p51.m r0 = new p51.m
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B7(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r6.B(r7, r8) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r9 == r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B8(java.lang.Object r9) throws java.io.IOException {
        /*
            r8 = this;
            java.lang.Object r3 = r8.CL
            com.anthropic.voice.internal.parts.d r3 = (com.anthropic.voice.internal.parts.d) r3
            java.lang.Object r4 = r8.CH
            p90.b8 r4 = (p90.b8) r4
            byte r0 = r8.CK
            p59.b r5 = p59.b.CF
            r1 = 1
            r2 = 2
            if (r0 == 0) goto L22
            if (r0 == r1) goto L1c
            if (r0 == r2) goto L1c
            java.lang.Object r3 = r8.CM
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
            p51.j.F(r9)
            goto L72
        L1c:
            p51.j.F(r9)     // Catch: java.util.concurrent.CancellationException -> L20
            goto L74
        L20:
            r3 = move-exception
            goto L53
        L22:
            p51.j.F(r9)
            java.lang.Object r6 = r8.CN     // Catch: java.util.concurrent.CancellationException -> L20
            p93.p r6 = (p93.p) r6     // Catch: java.util.concurrent.CancellationException -> L20
            if (r6 != 0) goto L43
            java.lang.Object r0 = r8.CP     // Catch: java.util.concurrent.CancellationException -> L20
            l09.km r0 = (l09.km) r0     // Catch: java.util.concurrent.CancellationException -> L20
            l31.b3 r0 = (l31.b3) r0     // Catch: java.util.concurrent.CancellationException -> L20
            l31.b1 r7 = r0.K     // Catch: java.util.concurrent.CancellationException -> L20
            l24.b6 r6 = new l24.b6     // Catch: java.util.concurrent.CancellationException -> L20
            r6.<init>(r3, r1)     // Catch: java.util.concurrent.CancellationException -> L20
            r8.CH = r4     // Catch: java.util.concurrent.CancellationException -> L20
            r8.CK = r1     // Catch: java.util.concurrent.CancellationException -> L20
            java.lang.Object r8 = r7.B(r6, r8)     // Catch: java.util.concurrent.CancellationException -> L20
            if (r8 != r5) goto L74
            goto L71
        L43:
            l24.b6 r7 = new l24.b6     // Catch: java.util.concurrent.CancellationException -> L20
            r7.<init>(r3, r2)     // Catch: java.util.concurrent.CancellationException -> L20
            r8.CH = r4     // Catch: java.util.concurrent.CancellationException -> L20
            r8.CK = r2     // Catch: java.util.concurrent.CancellationException -> L20
            java.lang.Object r8 = r6.B(r7, r8)     // Catch: java.util.concurrent.CancellationException -> L20
            if (r8 != r5) goto L74
            goto L71
        L53:
            p90.b9.Z(r4)
            long r6 = com.anthropic.voice.internal.parts.d.M
            d37.k6 r4 = new d37.k6
            java.lang.Object r0 = r8.JX
            p90.bf r0 = (p90.bf) r0
            r1 = 21
            r4.<init>(r0, r1)
            r0 = 0
            r8.CH = r0
            r8.CM = r3
            r0 = 3
            r8.CK = r0
            java.lang.Object r9 = p90.b9.C2(r6, r4, r8)
            if (r9 != r5) goto L72
        L71:
            return r5
        L72:
            if (r9 == 0) goto L77
        L74:
            p51.b2 r0 = p51.b2.B
            return r0
        L77:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "The transport's session cancelled its own messages."
            r0.<init>(r1, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.B8(java.lang.Object):java.lang.Object");
    }

    public static final LinkedHashMap BB(List list, String str) {
        if (list == null) {
            list = p52.b9.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((j18.bj9) obj).B57()) {
                arrayList.add(obj);
            }
        }
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            linkedHashMap.put(new dq0(str, ((j18.bj9) obj2).JZ), obj2);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    public static final int K(List list, f14.cz czVar, f14.c9 c9Var, dq0 dq0Var) {
        int i;
        int i24 = list != null ? 1 : 0;
        if (czVar != null) {
            int i39 = f14.c9.X;
            j18.bj9 bj9Var = (j18.bj9) c9Var.D().get(dq0Var);
            i = 2;
            if (!czVar.C) {
                if (bj9Var != null) {
                    Iterator it = czVar.B.iterator();
                    p80.n nVar = null;
                    if (it.hasNext()) {
                        nVar = ((j18.bj9) it.next()).K5;
                        while (it.hasNext()) {
                            p80.n nVar2 = ((j18.bj9) it.next()).K5;
                            nVar.getClass();
                            if (nVar.compareTo(nVar2) > 0) {
                                nVar = nVar2;
                            }
                        }
                    }
                    if (nVar == null || bj9Var.K5.compareTo(nVar) <= 0) {
                        i = 0;
                    }
                } else {
                    i = 0;
                }
            }
        } else {
            i = 0;
        }
        return i | i24;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005e, code lost:
    
        if (r11 == r6) goto L13;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005e -> B:14:0x0061). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object L(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = r10.CP
            p70.b7 r4 = (p70.b7) r4
            java.lang.Object r5 = r10.CN
            q00.k r5 = (q00.k) r5
            java.lang.Object r3 = r10.CH
            p90.b8 r3 = (p90.b8) r3
            p51.j.F(r11)
            byte r0 = r10.CK
            p59.b r6 = p59.b.CF
            r1 = 1
            r7 = 2
            r8 = 3
            if (r0 == 0) goto L21
            if (r0 == r1) goto L2b
            if (r0 == r7) goto L4f
            java.lang.Object r0 = r10.CM
            p70.b7 r0 = (p70.b7) r0
            goto L61
        L21:
            r10.CH = r3
            r10.CK = r1
            java.lang.Object r0 = r5.C(r10)
            if (r0 == r6) goto L60
        L2b:
            java.lang.Object r0 = r4.CF
            g82.fh r1 = new g82.fh
            java.lang.Object r2 = r10.JX
            p69.j r2 = (p69.j) r2
            r9 = 20
            r1.<init>(r2, r0, r5, r9)
            r2 = 0
            p90.b9.BF(r3, r2, r2, r1, r8)
            p58.k r0 = r3.CG()
            p90.b9.X(r0)
            r10.CH = r3
            r10.CM = r2
            r10.CK = r7
            java.lang.Object r0 = r5.C(r10)
            if (r0 == r6) goto L60
        L4f:
            java.lang.Object r0 = r10.CL
            p69.g r0 = (p69.g) r0
            r10.CH = r3
            r10.CM = r4
            r10.CK = r8
            java.lang.Object r11 = r0.invoke(r10)
            r0 = r4
            if (r11 != r6) goto L61
        L60:
            return r6
        L61:
            if (r11 != 0) goto L66
            p51.b2 r0 = p51.b2.B
            return r0
        L66:
            r0.CF = r11
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.L(java.lang.Object):java.lang.Object");
    }

    private final Object M(Object obj) {
        h76.w wVar = (h76.w) this.CN;
        h75.k0 k0Var = (h75.k0) this.CH;
        p51.j.F(obj);
        byte b = this.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            d06.t tVar = k0Var.B;
            d06.bq bqVarF = wVar.F((d06.bm) this.CP);
            this.CH = k0Var;
            this.CK = (byte) 1;
            obj = ((d06.x) tVar).C("auth/verify_magic_link", new b63.b(bqVarF, (byte) 12), this);
            if (obj != bVar) {
            }
            return bVar;
        }
        if (b != 1) {
            return (d27.g) this.CM;
        }
        d27.g gVar = (d27.g) obj;
        h75.h1 h1Var = (h75.h1) this.CL;
        c67.p pVar = (c67.p) this.JX;
        p58.f fVar = null;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            d06.bz bzVar = (d06.bz) ((d27.f) gVar).CG;
            h75.jc jcVar = h1Var.CL;
            jcVar.D = 0;
            jcVar.F = false;
            h1Var.CH.F();
            c09.b6 b6Var = h1Var.K7;
            d06.b9 b9VarD = wVar.D();
            f16.bk2 bk2Var = new f16.bk2(h1Var, (byte) 20);
            h75.k4 k4Var = h1Var.K4;
            h75.gz gzVar = new h75.gz(pVar, (byte) 0);
            f23.b6 b6Var2 = new f23.b6(h1Var, wVar, (byte) 4);
            g32.b bVar2 = h1Var.K2 ? new g32.b((Object) h1Var, (Object) pVar, false, fVar, (byte) 6) : null;
            this.CH = null;
            this.CM = gVar;
            this.CK = (byte) 2;
            if (c09.b6.T(b6Var, k0Var, bzVar, h75.g0.EMAIL, b9VarD, bk2Var, k4Var, gzVar, b6Var2, bVar2, null, null, this, 3200) == bVar) {
                return bVar;
            }
        }
        return gVar;
    }

    private final Object N(Object obj) {
        h76.w wVar = (h76.w) this.CN;
        h75.k0 k0Var = (h75.k0) this.CH;
        p51.j.F(obj);
        byte b = this.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            d06.t tVar = k0Var.B;
            d06.bq bqVarF = wVar.F((d06.bn) this.CP);
            this.CH = k0Var;
            this.CK = (byte) 1;
            obj = ((d06.x) tVar).C("auth/verify_magic_link", new b63.b(bqVarF, (byte) 12), this);
            if (obj != bVar) {
            }
            return bVar;
        }
        if (b != 1) {
            return (d27.g) this.CM;
        }
        d27.g gVar = (d27.g) obj;
        h75.hf hfVar = (h75.hf) this.CL;
        c67.p pVar = (c67.p) this.JX;
        p58.f fVar = null;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            d06.bz bzVar = (d06.bz) ((d27.f) gVar).CG;
            h75.jc jcVar = hfVar.CK;
            jcVar.D = 0;
            jcVar.F = false;
            hfVar.CG.F();
            c09.b6 b6Var = hfVar.K3;
            d06.b9 b9VarD = wVar.D();
            f16.bk2 bk2Var = new f16.bk2(hfVar, (byte) 21);
            h75.k4 k4Var = hfVar.K1;
            h75.gz gzVar = new h75.gz(pVar, (byte) 1);
            f23.b6 b6Var2 = new f23.b6(hfVar, wVar, (byte) 5);
            g32.b bVar2 = hfVar.JZ ? new g32.b((Object) hfVar, (Object) pVar, false, fVar, (byte) 7) : null;
            this.CH = null;
            this.CM = gVar;
            this.CK = (byte) 2;
            if (c09.b6.T(b6Var, k0Var, bzVar, h75.g0.EMAIL, b9VarD, bk2Var, k4Var, gzVar, b6Var2, bVar2, null, null, this, 3200) == bVar) {
                return bVar;
            }
        }
        return gVar;
    }

    private final Object P(Object obj) {
        d06.b9 b9Var;
        h76.k kVar = (h76.k) this.CN;
        h75.k0 k0Var = (h75.k0) this.CH;
        p51.j.F(obj);
        byte b = this.CK;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            d06.t tVar = k0Var.B;
            d06.bl blVar = kVar.B;
            this.CH = k0Var;
            this.CK = (byte) 1;
            obj = blVar instanceof d06.bj ? ((d06.x) tVar).C("auth/verify_google_mobile", new b63.b((d06.bj) blVar, (byte) 14), this) : ((d06.x) tVar).C("auth/verify_google", new b63.b((d06.bk) blVar, (byte) 13), this);
            if (obj != bVar) {
            }
            return bVar;
        }
        if (b != 1) {
            return (d27.g) this.CM;
        }
        d27.g gVar = (d27.g) obj;
        h75.m3 m3Var = (h75.m3) this.CP;
        c67.p pVar = (c67.p) this.CL;
        c70.n5 n5Var = (c70.n5) this.JX;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            d06.bz bzVar = (d06.bz) ((d27.f) gVar).CG;
            h75.jc jcVar = m3Var.K0;
            jcVar.D = 0;
            jcVar.F = false;
            f4.bg bgVar = new f4.bg(m3Var, n5Var, (byte) 5);
            h76.bt btVar = kVar.D;
            boolean z = true;
            if (!((btVar != null ? btVar.B : null) instanceof h52.p)) {
                h76.bv bvVar = kVar.C;
                if (!((bvVar != null ? bvVar.JX : null) instanceof h52.p)) {
                    z = false;
                }
            }
            h76.bt btVar2 = kVar.F;
            boolean z8 = (btVar2 != null ? btVar2.B : null) instanceof h52.p;
            if (z) {
                b9Var = d06.b9.CLASSIC;
            } else {
                b9Var = z8 ? d06.b9.STANDARD_ONLY : d06.b9.NONE;
            }
            this.CH = null;
            this.CM = gVar;
            this.CK = (byte) 2;
            if (m3Var.P6(k0Var, bzVar, pVar, bgVar, h77.f.CH, b9Var, n5Var, this) == bVar) {
                return bVar;
            }
        }
        return gVar;
    }

    private final Object R(Object obj) {
        h75.k0 k0Var = (h75.k0) this.CH;
        p51.j.F(obj);
        byte b = this.CK;
        p59.b bVar = p59.b.CF;
        byte b44 = 1;
        if (b == 0) {
            d06.t tVar = k0Var.B;
            String str = (String) this.CN;
            String str2 = (String) this.CP;
            this.CH = k0Var;
            this.CK = (byte) 1;
            d06.x xVar = (d06.x) tVar;
            obj = d06.x.B(p52.t.C0(new String[]{"mfa_email_v1", xVar.C.B() ? "mfa_key_v1" : null}), new d06.w(xVar, str, str2, b44), new c63.c(xVar, this));
            if (obj != bVar) {
            }
            return bVar;
        }
        if (b != 1) {
            return (d27.g) this.CM;
        }
        d27.g gVar = (d27.g) obj;
        h75.m3 m3Var = (h75.m3) this.CL;
        c67.p pVar = (c67.p) this.JX;
        if (gVar == null) {
            o80.k.X();
            return null;
        }
        if (gVar instanceof d27.f) {
            d06.bz bzVar = (d06.bz) ((d27.f) gVar).CG;
            h75.jc jcVar = m3Var.K0;
            jcVar.D = 0;
            jcVar.F = false;
            f16.bk2 bk2Var = new f16.bk2(m3Var, (byte) 22);
            this.CH = null;
            this.CM = gVar;
            this.CK = (byte) 2;
            if (m3Var.P6(k0Var, bzVar, pVar, bk2Var, h77.f.CL, null, null, this) == bVar) {
                return bVar;
            }
        }
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004d, code lost:
    
        if (r10 != r7) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        if (r10 == r7) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object S(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r6 = r9.JX
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r9.CL
            h76.d r5 = (h76.d) r5
            java.lang.Object r4 = r9.CP
            h76.f r4 = (h76.f) r4
            java.lang.Object r3 = r9.CH
            p90.b8 r3 = (p90.b8) r3
            p51.j.F(r10)
            byte r0 = r9.CK
            p59.b r7 = p59.b.CF
            r2 = 0
            r8 = 1
            if (r0 == 0) goto L27
            if (r0 == r8) goto L22
            java.lang.Object r4 = r9.CN
            h76.bt r4 = (h76.bt) r4
            goto L62
        L22:
            java.lang.Object r3 = r9.CM
            p90.bf r3 = (p90.bf) r3
            goto L4f
        L27:
            h75.h9 r0 = new h75.h9
            r0.<init>(r4, r5, r6, r8)
            r1 = 3
            p90.bf r3 = p90.b9.M(r3, r2, r2, r0, r1)
            java.lang.String r0 = r4.C
            java.lang.String r1 = "standard"
            boolean r0 = p70.q.H(r0, r1)
            r4 = 0
            if (r0 != 0) goto L52
            g62.c r0 = r5.L
            h76.c r1 = new h76.c
            r1.<init>(r5, r6, r2)
            r9.CH = r2
            r9.CM = r3
            r9.CK = r8
            java.lang.Object r10 = h01.bb.C6(r0, r1, r9)
            if (r10 == r7) goto L61
        L4f:
            r4 = r10
            h76.bt r4 = (h76.bt) r4
        L52:
            r9.CH = r2
            r9.CM = r2
            r9.CN = r4
            r0 = 2
            r9.CK = r0
            java.lang.Object r10 = r3.B(r9)
            if (r10 != r7) goto L62
        L61:
            return r7
        L62:
            p51.k r0 = new p51.k
            r0.<init>(r4, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.S(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x005a A[PHI: r3 r13
      0x005a: PHI (r3v1 java.util.List) = (r3v4 java.util.List), (r3v11 java.util.List) binds: [B:15:0x0058, B:6:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r13v1 java.lang.Object) = (r13v3 java.lang.Object), (r13v0 java.lang.Object) binds: [B:15:0x0058, B:6:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd A[DONT_INVERT, PHI: r3 r7 r13
      0x00bd: PHI (r3v5 java.util.List) = (r3v1 java.util.List), (r3v9 java.util.List) binds: [B:17:0x005e, B:38:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r7v4 h52.m) = (r7v0 h52.m), (r7v5 h52.m) binds: [B:17:0x005e, B:38:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r13v4 p51.k) = (r13v2 p51.k), (r13v5 p51.k) binds: [B:17:0x005e, B:38:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005e -> B:39:0x00bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a0 -> B:8:0x0029). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b9 -> B:38:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object V(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.V(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:384:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:386:0x08c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:388:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:390:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:393:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:395:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:493:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:295:0x068c -> B:296:0x068e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:386:0x08c9 -> B:396:0x08fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:391:0x08e8 -> B:396:0x08fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:394:0x08f9 -> B:396:0x08fe). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 2380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d54.bs9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs9(bt0 bt0Var, p69.b bVar, p69.b bVar2, p69.g gVar, p69.g gVar2) {
        super(2, null);
        this.CJ = (byte) 0;
        this.CM = bt0Var;
        this.CN = bVar;
        this.CP = bVar2;
        this.CL = gVar;
        this.JX = gVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs9(AtomicBoolean atomicBoolean, p69.g gVar, p69.g gVar2, p69.g gVar3) {
        super(2, null);
        this.CJ = (byte) 23;
        this.CN = atomicBoolean;
        this.CL = gVar;
        this.JX = gVar2;
        this.CP = gVar3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs9(j10.q8 q8Var, j10.n2 n2Var, p69.b bVar) {
        super(2, null);
        this.CJ = (byte) 21;
        this.CL = q8Var;
        this.JX = n2Var;
        this.CN = bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs9(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CJ = b;
        this.CN = obj;
        this.CP = obj2;
        this.CL = obj3;
        this.JX = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs9(h76.br brVar, p69.g gVar) {
        super(2, null);
        this.CJ = (byte) 15;
        this.JX = brVar;
        this.CL = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs9(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CJ = b;
        this.CP = obj;
        this.CL = obj2;
        this.JX = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs9(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = obj;
        this.JX = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs9(Object obj, byte b) {
        super(2, null);
        this.CJ = b;
        this.JX = obj;
    }
}
