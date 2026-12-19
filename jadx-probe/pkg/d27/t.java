package d27;

import android.net.Uri;
import com.anthropic.claude.networking.http.TransportException;
import d38.dx;
import d38.f1;
import d38.f2;
import d54.bq8;
import d55.d3;
import d68.hg;
import d69.fs;
import d69.gh;
import d69.gk;
import d77.d8;
import d77.d9;
import d89.dr;
import d98.dn0;
import h9.cq;
import i20.bh;
import i22.bl;
import java.io.IOException;
import k3.bd;
import l04.cp;
import l09.d0;
import l09.d2;
import l09.d5;
import l09.d6;
import l09.d7;
import p51.b2;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(byte b) {
        super(2, null);
        this.CJ = b;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws IOException {
        long jCC;
        byte b = this.CJ;
        Object obj2 = this.CH;
        switch (b) {
            case 0:
                g gVar = (g) obj2;
                p51.j.F(obj);
                return gVar;
            case 1:
                p51.j.F(obj);
                return Boolean.valueOf(((z9.w) obj2).B(z9.w.CK));
            case 2:
                f2 f2Var = (f2) obj2;
                p51.j.F(obj);
                return Boolean.valueOf((f2Var instanceof f1) || (f2Var instanceof dx));
            case 3:
                p51.j.F(obj);
                return Boolean.valueOf(bq8.B(((cp) obj2).D));
            case 4:
                bd bdVar = (bd) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(bdVar != null);
            case 5:
                p51.j.F(obj);
                return Boolean.valueOf(!bq8.B(((cp) obj2).D));
            case 6:
                bd bdVar2 = (bd) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(bdVar2 != null);
            case 7:
                dn0 dn0Var = (dn0) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(dn0Var != dn0.CF);
            case 8:
                dn0 dn0Var2 = (dn0) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(dn0Var2 != dn0.CG);
            case 9:
                dn0 dn0Var3 = (dn0) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(dn0Var3 == dn0.CJ || dn0Var3 == dn0.CH);
            case 10:
                p51.j.F(obj);
                d3 d3Var = d3.B;
                return Boolean.valueOf(((cp) obj2).V("chats") != null);
            case 11:
                p51.j.F(obj);
                return Boolean.valueOf(!((cp) obj2).B.isEmpty());
            case 12:
                bh bhVar = (bh) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(bhVar != bh.CF);
            case 13:
                p51.j.F(obj);
                return Boolean.valueOf(((z9.w) obj2).B(z9.w.CJ));
            case 14:
                p51.j.F(obj);
                return Boolean.valueOf(!((Boolean) ((p51.k) obj2).CG).booleanValue());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                return Boolean.valueOf(!((Boolean) ((p51.q) obj2).CF).booleanValue());
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                fs fsVar = (fs) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(fsVar != fs.CF);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                bl blVar = (bl) obj2;
                p51.j.F(obj);
                Integer num = new Integer(blVar.T());
                q41.n nVarF2 = blVar.F2();
                if (blVar.T() != 200 || nVarF2.CR(1048577L)) {
                    nVarF2 = null;
                }
                return new hg(nVarF2 != null ? nVarF2.DV() : null, num);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                gk gkVar = (gk) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(gkVar == gk.CG);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                gk gkVar2 = (gk) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(gkVar2 != gk.CF);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                ((cq) obj2).setValue(Boolean.FALSE);
                return b2.B;
            case 21:
                p51.j.F(obj);
                return new k35.b((Uri) obj2);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                gh ghVar = (gh) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(ghVar == gh.CF);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                return Boolean.valueOf(!(((d9) obj2) instanceof d8));
            case 24:
                bl blVar2 = (bl) obj2;
                p51.j.F(obj);
                if (!h04.h.BX(blVar2)) {
                    p99.d.B7(e8.l.P(blVar2.T(), "Unexpected response ", " fetching voice sample"));
                    return null;
                }
                q41.n nVarF3 = blVar2.F2();
                q41.l lVar = new q41.l();
                long j = 16777216;
                do {
                    jCC = nVarF3.CC(lVar, 8192L);
                    j -= jCC;
                    if (j < 0) {
                        throw new TransportException(8, 4, (IOException) null);
                    }
                } while (jCC != -1);
                byte[] bArrCW = lVar.CW(lVar.CG);
                Long lB = blVar2.B();
                if (lB == null || lB.longValue() == bArrCW.length) {
                    return bArrCW;
                }
                p99.d.B7("The body isn't as long as stated");
                return null;
            case 25:
                dr drVar = (dr) obj2;
                p51.j.F(obj);
                return Boolean.valueOf(drVar == null);
            case 26:
                d7 d7Var = (d7) obj2;
                p51.j.F(obj);
                return Boolean.valueOf((d7Var instanceof d2) || (d7Var instanceof d6) || (d7Var instanceof d5));
            case 27:
                p51.j.F(obj);
                return Boolean.valueOf(((d7) obj2) instanceof d0);
            case 28:
                p51.j.F(obj);
                Boolean bool = (Boolean) ((p51.k) obj2).CF;
                bool.booleanValue();
                return bool;
            default:
                p51.j.F(obj);
                Boolean bool2 = (Boolean) ((p51.k) obj2).CG;
                bool2.booleanValue();
                return bool2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CJ = b;
    }
}
