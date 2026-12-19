package com.anthropic.claude.bardhub.mutations;

import c61.ch6;
import d87.bc_;
import g51.l;
import p58.f;
import p69.j;
import p70.b2;
import p70.b7;
import p80.g;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends l implements j {
    public int CF;
    public int CG;
    public int CH;
    public int CJ;
    public int CK;
    public Throwable CL;
    public byte CM;
    public final /* synthetic */ b2 CN;
    public final /* synthetic */ b7 CP;
    public final /* synthetic */ Long JX;
    public final /* synthetic */ g JZ;
    public final /* synthetic */ boolean K0;
    public final /* synthetic */ b7 K1;
    public final /* synthetic */ d K2;
    public final /* synthetic */ bc_ K3;
    public final /* synthetic */ b2 K4;
    public final /* synthetic */ ch6 K5;
    public final /* synthetic */ long K6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b2 b2Var, b7 b7Var, Long l, g gVar, boolean z, b7 b7Var2, d dVar, bc_ bc_Var, b2 b2Var2, ch6 ch6Var, long j, f fVar) {
        super(2, fVar);
        this.CN = b2Var;
        this.CP = b7Var;
        this.JX = l;
        this.JZ = gVar;
        this.K0 = z;
        this.K1 = b7Var2;
        this.K2 = dVar;
        this.K3 = bc_Var;
        this.K4 = b2Var2;
        this.K5 = ch6Var;
        this.K6 = j;
    }

    @Override // p60.b
    public final f create(Object obj, f fVar) {
        return new c(this.CN, this.CP, this.JX, this.JZ, this.K0, this.K1, this.K2, this.K3, this.K4, this.K5, this.K6, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0289  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x0282 -> B:181:0x0326). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:170:0x02e4 -> B:181:0x0326). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x02f4 -> B:176:0x0314). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x0311 -> B:176:0x0314). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0169 -> B:25:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:26:0x00a1
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.processExcHandler(ExcHandlersRegionMaker.java:154)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:77)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bardhub.mutations.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
