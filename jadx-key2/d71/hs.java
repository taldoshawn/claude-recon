package d71;

import android.content.SharedPreferences;
import android.os.Build;
import com.anthropic.claude.mainactivity.MainActivity;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class hs extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs() {
        super(2, null);
        this.CF = (byte) 3;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = 2;
        switch (this.CF) {
            case 0:
                hs hsVar = new hs((byte) 0, (int) b, fVar);
                hsVar.CG = (k3.b1) obj;
                return hsVar;
            case 1:
                return new hs(this.CG, fVar, (byte) 1);
            case 2:
                return new hs((e38.cm) this.CG, fVar, b);
            case 3:
                hs hsVar2 = new hs((byte) 3, (int) b, fVar);
                k32.c7 c7Var = (k32.c7) obj;
                hsVar2.CG = c7Var != null ? c7Var.B : null;
                return hsVar2;
            case 4:
                return new hs(this.CG, fVar, (byte) 4);
            case 5:
                return new hs(this.CG, fVar, (byte) 5);
            case 6:
                return new hs(this.CG, fVar, (byte) 6);
            case 7:
                return new hs(this.CG, fVar, (byte) 7);
            case 8:
                return new hs(this.CG, fVar, (byte) 8);
            case 9:
                hs hsVar3 = new hs(this.CG, fVar, (byte) 9);
                String str = ((k32.c) obj).B;
                return hsVar3;
            case 10:
                return new hs(this.CG, fVar, (byte) 10);
            case 11:
                return new hs(this.CG, fVar, (byte) 11);
            case 12:
                return new hs(this.CG, fVar, (byte) 12);
            case 13:
                return new hs(this.CG, fVar, (byte) 13);
            case 14:
                return new hs(this.CG, fVar, (byte) 14);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new hs(this.CG, fVar, (byte) 15);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                hs hsVar4 = new hs((byte) 16, (int) b, fVar);
                hsVar4.CG = (l4.b) obj;
                return hsVar4;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new hs(this.CG, fVar, (byte) 17);
            default:
                return new hs(this.CG, fVar, (byte) 18);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p90.cx cxVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                k3.b1 b1Var = (k3.b1) this.CG;
                p51.j.F(obj);
                return Boolean.valueOf(b1Var != null);
            case 1:
                p51.j.F(obj);
                d69.g1.L(((q) this.CG).B, c70.hj.HTTP_ERROR, 403, null, null, 28);
                return b2Var;
            case 2:
                p51.j.F(obj);
                j4.l lVarB1 = j4.s.K().B1(null);
                try {
                    e38.cm cmVar = (e38.cm) this.CG;
                    j4.l lVarN = lVarB1.N();
                    try {
                        k42.g gVar = e38.cm.C2;
                        boolean zBQ = cmVar.BQ();
                        j4.l.W(lVarN);
                        lVarB1.D();
                        return Boolean.valueOf(zBQ);
                    } catch (Throwable th) {
                        j4.l.W(lVarN);
                        throw th;
                    }
                } catch (Throwable th2) {
                    lVarB1.D();
                    throw th2;
                }
            case 3:
                String str = (String) this.CG;
                p51.j.F(obj);
                return Boolean.valueOf(str != null);
            case 4:
                p51.j.F(obj);
                p69.g gVar2 = (p69.g) this.CG;
                if (gVar2 != null) {
                    gVar2.invoke(e28.r.CF);
                }
                return b2Var;
            case 5:
                p51.j.F(obj);
                i58.v vVar = (i58.v) this.CG;
                SharedPreferences sharedPreferences = vVar.B.getSharedPreferences(vVar.C.concat("offline_prefetch_history"), 0);
                sharedPreferences.getClass();
                Map<String, ?> all = sharedPreferences.getAll();
                all.getClass();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    String str2 = value instanceof String ? (String) value : null;
                    p51.k kVar = str2 != null ? new p51.k(key, str2) : null;
                    if (kVar != null) {
                        arrayList.add(kVar);
                    }
                }
                return p52.bk.BQ(arrayList);
            case 6:
                p51.j.F(obj);
                return Boolean.valueOf(h69.p.C(((f29.b) this.CG).B));
            case 7:
                p51.j.F(obj);
                ((f33.s) this.CG).B.invoke();
                return b2Var;
            case 8:
                p51.j.F(obj);
                ((k1.b2) this.CG).B(7);
                return b2Var;
            case 9:
                p51.j.F(obj);
                int i = h77.bf.KR;
                return b2Var;
            case 10:
                p51.j.F(obj);
                MainActivity mainActivity = (MainActivity) this.CG;
                int i24 = MainActivity.LM;
                i58.p pVarB = mainActivity.B3().B();
                pVarB.H("listed_own_task_on_build", Build.FINGERPRINT);
                pVarB.C();
                return b2Var;
            case 11:
                p51.j.F(obj);
                ((i98.d1) this.CG).GG();
                return b2Var;
            case 12:
                p51.j.F(obj);
                i99.bx bxVar = (i99.bx) this.CG;
                if (bxVar.F == 0 && (cxVar = bxVar.G) != null) {
                    cxVar.J(null);
                }
                return b2Var;
            case 13:
                p51.j.F(obj);
                q41.p pVar = j00.c5.Q;
                j00.j jVar = ((i99.dr) this.CG).KD;
                try {
                    i93.cc.B7(jVar, q41.bd.B("046b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c2964fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5"), q41.p.CJ, (byte) 0, null);
                    ((j00.cd) jVar).B(new byte[16], new byte[12], new byte[0], new byte[32]);
                    break;
                } catch (Throwable unused) {
                }
                return b2Var;
            case 14:
                p51.j.F(obj);
                j88.bj bjVar = (j88.bj) this.CG;
                return Boolean.valueOf(bjVar.CH.H(bjVar.JX) != null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                ((k51.bz) this.CG).D();
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                l4.b bVar = (l4.b) this.CG;
                p51.j.F(obj);
                boolean z = false;
                if (bVar != null && bVar.B == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                k51.fw fwVar = (k51.fw) this.CG;
                if (((l4.c) m3.d.F(fwVar, m4.cm.M)).B() != 2) {
                    ((k1.p) m3.d.F(fwVar, m4.cm.J)).C(true);
                }
                return b2Var;
            default:
                p51.j.F(obj);
                k88.c3 c3Var = (k88.c3) this.CG;
                return Boolean.valueOf(k88.c4.G(c3Var.C, c3Var.G));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hs(Object obj, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hs(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }
}
