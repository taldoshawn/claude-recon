package d71;

import android.content.Context;
import com.anthropic.claude.artifactapp.ArtifactAppActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ml implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ ml(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b A[PHI: r4
      0x007b: PHI (r4v8 int) = (r4v7 int), (r4v10 int), (r4v11 int) binds: [B:23:0x0073, B:25:0x0076, B:27:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        String title;
        Boolean bool;
        int i;
        short[] sArrD;
        byte b = this.CF;
        Object obj2 = this.CG;
        byte b44 = 2;
        switch (b) {
            case 0:
                ((j93.b1) obj2).getClass();
                return j93.b1.P;
            case 1:
                return new d3.d7((mz) obj2, (byte) 17);
            case 2:
                ((k3.bx) obj).L(((k68.bb) obj2).D ? 1 : 0);
                return p51.b2.B;
            case 3:
                ((Boolean) obj).getClass();
                return new d07.c(obj2, (byte) 14);
            case 4:
                n1.b9 b9Var = (n1.b9) obj;
                if (((g35.h) obj2) == null) {
                    n1.b6.M(b9Var);
                } else {
                    n1.b6.BD(b9Var, 0);
                }
                return p51.b2.B;
            case 5:
                return Boolean.valueOf(((d72.kz) obj) != ((d72.l0) obj2).JZ);
            case 6:
                d72.nl nlVar = (d72.nl) obj2;
                if (((l8.l) obj).H == 1) {
                    nlVar.C.invoke();
                }
                return p51.b2.B;
            case 7:
                h29.b7 b7Var = (h29.b7) obj;
                return h29.b7.S(b7Var, b7Var.B3, new h29.g(((Boolean) ((d37.gd) obj2).get()).booleanValue(), false), b7Var.Q.B(), null, null, null, 56);
            case 8:
                e81.n nVar = (e81.n) obj2;
                c79.bs bsVar = (c79.bs) obj;
                if (!(bsVar instanceof c79.bl)) {
                    return bsVar;
                }
                c79.bl blVar = (c79.bl) bsVar;
                if (!p70.q.H(blVar.ZL(), nVar.RP())) {
                    return bsVar;
                }
                e81.m mVar = nVar instanceof e81.m ? (e81.m) nVar : null;
                if (mVar == null || (title = mVar.C) == null) {
                    title = blVar.getTitle();
                }
                e81.l lVar = !(nVar instanceof e81.l) ? null : (e81.l) nVar;
                return d72.rt.B3(blVar, title, lVar != null ? lVar.C : blVar.P2());
            case 9:
                h98.g gVar = (h98.g) obj2;
                d76.s sVar = (d76.s) obj;
                d76.q qVar = d76.q.B;
                String strC9 = p52.b2.C9(sVar.D, "", null, null, new d74.b7((byte) 4), 30);
                boolean z = sVar.C;
                String str = sVar.B;
                return z ? j7.b.V("<div class=\"artifact-markdown persons\">", strC9, d76.q.F(qVar, str, d76.q.M, 0, false, 20), "</div>") : j7.b.V("<div class=\"artifact-markdown\">", d76.q.F(qVar, str, gVar, 0, true, 12), strC9, "</div>");
            case 10:
                return (String) ((d76.l) obj2).C.get((q81.b0) obj);
            case 11:
                return (String) ((b24.n) obj2).B.get((i00.bv) obj);
            case 12:
                ((ArtifactAppActivity) obj2).KT.setValue((String) obj);
                return p51.b2.B;
            case 13:
                d79.r rVar = ((d79.s) obj2).B;
                return Boolean.valueOf(((d79.r) obj).equals(new d79.r(rVar.B, rVar.C, rVar.D, true)));
            case 14:
                ((AtomicBoolean) obj2).set(true);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                ((d81.bm) obj2).F.setValue(Boolean.valueOf(((k1.b6) obj).D()));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((com.anthropic.claude.bardhub.mutations.d) obj2).Q();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                com.anthropic.claude.ui.components.snackbar.b.B((d27.d) obj, (p92.k) obj2);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((d89.bf) obj2).B = true;
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((d89.fp) obj2).H.setValue(null);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((d89.h0) obj2).C.invoke();
                return p51.b2.B;
            case 21:
                ((d89.h7) obj2).B.setValue((h33.b) obj);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new b7.l((b00.x) obj, (d89.m1) obj2, b44);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d89.mm mmVar = (d89.mm) obj2;
                n1.b9 b9Var2 = (n1.b9) obj;
                n1.b6.BS(b9Var2, d89.mr.H(mmVar.G, mmVar));
                n1.b6.L(b9Var2);
                return p51.b2.B;
            case 24:
                d83.b bVar = (d83.b) obj2;
                l09.c cVar = (l09.c) obj;
                cVar.B = d72.nr.C7(bVar.B, 8.0f);
                cVar.C = p72.c.D(d72.nr.C7(bVar.C, 1000.0f));
                int iD = p72.c.D(d72.nr.C7(bVar.D, 50.0f));
                if (iD < 0) {
                    iD = 0;
                }
                cVar.D = iD;
                cVar.F = d72.nr.C7(bVar.F, 0.4f);
                cVar.G = d72.nr.C7(bVar.G, 0.6f);
                cVar.H = d72.nr.C7(bVar.H, 0.0f);
                cVar.J = bVar.J;
                return p51.b2.B;
            case 25:
                p80.h hVar = p80.j.CG;
                return new p80.j(p80.l.X(((Number) ((ml) obj2).invoke(Long.valueOf(p80.j.P(((p80.j) obj).CF)))).longValue(), p80.m.MILLISECONDS));
            case 26:
                d92.w wVar = (d92.w) obj2;
                l35.bk bkVar = (l35.bk) obj;
                if (wVar != null) {
                    int iOrdinal = bkVar.ordinal();
                    int i24 = 2;
                    if (iOrdinal != 0) {
                        i24 = 3;
                        if (iOrdinal != 1) {
                            i24 = 4;
                            if (iOrdinal == 2) {
                                Integer num = wVar.J;
                                bool = (Boolean) wVar.F.invoke(0L);
                                i = 0;
                                if (bool != null) {
                                    i = 4;
                                    if (!bool.booleanValue()) {
                                        i = 2;
                                    }
                                }
                                int i39 = ((Boolean) wVar.D.invoke()).booleanValue() ? 3 : 2;
                                d94.bl blVar2 = (d94.bl) ((d94.f) wVar.B.CF);
                                p90.b9.BF(blVar2.C, blVar2.D.C(), 0, new d77.fr(new d94.bh(blVar2.B, d92.w.K, new d64.dx(wVar, (byte) 29)), new d92.v(wVar, num, i24, i, i39), (byte) 19), 2);
                            }
                        } else {
                            Integer num2 = wVar.J;
                            bool = (Boolean) wVar.F.invoke(0L);
                            i = 0;
                            if (bool != null) {
                                i = 4;
                                if (!bool.booleanValue()) {
                                    i = 2;
                                }
                            }
                            if (((Boolean) wVar.D.invoke()).booleanValue()) {
                            }
                            d94.bl blVar3 = (d94.bl) ((d94.f) wVar.B.CF);
                            p90.b9.BF(blVar3.C, blVar3.D.C(), 0, new d77.fr(new d94.bh(blVar3.B, d92.w.K, new d64.dx(wVar, (byte) 29)), new d92.v(wVar, num2, i24, i, i39), (byte) 19), 2);
                        }
                    } else {
                        Integer num3 = wVar.J;
                        bool = (Boolean) wVar.F.invoke(0L);
                        i = 0;
                        if (bool != null) {
                            i = 4;
                            if (!bool.booleanValue()) {
                                i = 2;
                            }
                        }
                        if (((Boolean) wVar.D.invoke()).booleanValue()) {
                        }
                        d94.bl blVar4 = (d94.bl) ((d94.f) wVar.B.CF);
                        p90.b9.BF(blVar4.C, blVar4.D.C(), 0, new d77.fr(new d94.bh(blVar4.B, d92.w.K, new d64.dx(wVar, (byte) 29)), new d92.v(wVar, num3, i24, i, i39), (byte) 19), 2);
                    }
                }
                return p51.b2.B;
            case 27:
                d92.c cVar2 = (d92.c) obj2;
                d89.d dVar = (d89.d) obj;
                boolean z8 = false;
                if (cVar2 != null && (sArrD = cVar2.B.D(dVar)) != null) {
                    if (!(sArrD.length == 0)) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            case 28:
                long jLongValue = ((Long) obj).longValue();
                k61.c cVar3 = ((d92.c6) obj2).B;
                int iM = (int) p76.v.M(jLongValue, 0L, 2147483647L);
                Object value = cVar3.B.getValue();
                value.getClass();
                return Long.valueOf(k67.fq.BV((Context) value, iM, true));
            default:
                l10.c cVar4 = (l10.c) obj;
                ((j19.c) obj2).D.X5(cVar4.B, cVar4.C, cVar4.D, cVar4.F, cVar4.G);
                return p51.b2.B;
        }
    }
}
