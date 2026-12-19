package d44;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.anthropic.claude.api.errors.ResponseJsonParseException;
import com.anthropic.claude.networking.sse.SseStreamException;
import f16.df1;
import j18.mc;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l19.b48;
import l19.kt;

/* JADX INFO: loaded from: classes6.dex */
public final class bl extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(p69.b bVar, h9.c6 c6Var, p69.b bVar2, p58.f fVar) {
        super(3, fVar);
        this.CF = (byte) 6;
        this.CG = bVar;
        this.CH = c6Var;
        this.CJ = bVar2;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj4 = this.CJ;
        byte b44 = 0;
        switch (b) {
            case 0:
                ((Number) obj2).longValue();
                bl blVar = new bl((fl) this.CH, (bm) obj4, (p58.f) obj3, b44);
                blVar.CG = (fl) obj;
                return blVar.invokeSuspend(b2Var);
            case 1:
                bl blVar2 = new bl(this.CH, obj4, (p58.f) obj3, (byte) 1);
                blVar2.CG = (Map) obj;
                return blVar2.invokeSuspend(b2Var);
            case 2:
                bl blVar3 = new bl(this.CH, obj4, (p58.f) obj3, (byte) 2);
                blVar3.CG = (Throwable) obj2;
                blVar3.invokeSuspend(b2Var);
                throw null;
            case 3:
                bl blVar4 = new bl((df1) obj4, (p58.f) obj3, (byte) 3);
                blVar4.CG = (k42.t) obj;
                blVar4.CH = (String) obj2;
                blVar4.invokeSuspend(b2Var);
                return b2Var;
            case 4:
                ((Boolean) obj2).getClass();
                bl blVar5 = new bl(this.CH, obj4, (p58.f) obj3, (byte) 4);
                blVar5.CG = (d21.h) obj;
                blVar5.invokeSuspend(b2Var);
                return b2Var;
            case 5:
                bl blVar6 = new bl(this.CH, obj4, (p58.f) obj3, (byte) 5);
                blVar6.CG = (Throwable) obj2;
                blVar6.invokeSuspend(b2Var);
                return b2Var;
            case 6:
                long j = ((k2.d) obj2).B;
                new bl((p69.b) this.CG, (h9.c6) this.CH, (p69.b) obj4, (p58.f) obj3).invokeSuspend(b2Var);
                return b2Var;
            default:
                bl blVar7 = new bl((kt) obj4, (p58.f) obj3, (byte) 7);
                blVar7.CG = (l15.s) obj;
                blVar7.CH = obj2;
                return blVar7.invokeSuspend(b2Var);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        d27.d dVar;
        AudioDeviceInfo audioDeviceInfo;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CJ;
        switch (b) {
            case 0:
                fl flVar = (fl) this.CG;
                p51.j.F(obj);
                boolean z = true;
                if (flVar != null) {
                    long j = flVar.F;
                    fl flVar2 = (fl) this.CH;
                    if (j == flVar2.F && !((bm) obj2).C(flVar2)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                Map map = (Map) this.CG;
                p51.j.F(obj);
                return Boolean.valueOf(((e92.cj) this.CH).F(map, (String) obj2));
            case 2:
                Throwable th = (Throwable) this.CG;
                p51.j.F(obj);
                Set set = f14.d7.C;
                SseStreamException sseStreamException = th instanceof SseStreamException ? (SseStreamException) th : null;
                boolean zBQ = false;
                if (sseStreamException != null && (dVar = sseStreamException.CF) != null) {
                    if (dVar instanceof d27.b) {
                        d27.b bVar = (d27.b) dVar;
                        if (f14.d7.C.contains(Integer.valueOf(bVar.CF)) && f07.bv.BG(dVar) && j69.h.P(dVar) == null && !c98.l.F(bVar.CG)) {
                            zBQ = true;
                        }
                    } else {
                        Set set2 = f14.d7.D;
                        d27.c cVar = dVar instanceof d27.c ? (d27.c) dVar : null;
                        Throwable th2 = cVar != null ? cVar.B : null;
                        ResponseJsonParseException responseJsonParseException = th2 instanceof ResponseJsonParseException ? (ResponseJsonParseException) th2 : null;
                        zBQ = p52.b2.BQ(set2, responseJsonParseException != null ? responseJsonParseException.CG : null);
                    }
                }
                if (!zBQ) {
                    throw th;
                }
                ((f15.h3) ((f14.q) ((f14.d6) this.CH).D.getValue())).F((String) obj2);
                throw th;
            case 3:
                k42.t tVar = (k42.t) this.CG;
                String str = (String) this.CH;
                p51.j.F(obj);
                ((df1) obj2).QB(str, tVar);
                return b2Var;
            case 4:
                d21.h hVar = (d21.h) this.CG;
                p51.j.F(obj);
                i88.ck ckVar = (i88.ck) this.CH;
                String str2 = (String) obj2;
                List list = i88.ck.CB;
                c68.bf bfVar = ckVar.H;
                int length = hVar.C.length();
                String str3 = hVar.D;
                c68.m.H(bfVar, new c70.gj(str2, length, str3 != null ? str3.length() : 0, (byte) 10));
                return b2Var;
            case 5:
                Throwable th3 = (Throwable) this.CG;
                p51.j.F(obj);
                ((p70.b2) this.CH).CF = true;
                com.anthropic.claude.sessions.store.f fVar = (com.anthropic.claude.sessions.store.f) obj2;
                fVar.B2(new mc(th3, fVar.B0, null, null, 12));
                return b2Var;
            case 6:
                p51.j.F(obj);
                if (!((Boolean) ((p69.b) this.CG).invoke()).booleanValue()) {
                    ((h9.c6) this.CH).setValue(((p69.b) obj2).invoke());
                }
                return b2Var;
            default:
                l15.s sVar = (l15.s) this.CG;
                Object obj3 = this.CH;
                p51.j.F(obj);
                if (sVar == null) {
                    sVar = null;
                    int i = 0;
                    if (obj3 != null) {
                        l18.v vVar = (l18.v) ((kt) obj2).CF;
                        AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj3;
                        if (audioDeviceInfo2.getType() != 15) {
                            sVar = l18.w.C(audioDeviceInfo2);
                        } else {
                            AudioManager audioManager = vVar.F;
                            Integer numValueOf = null;
                            if (audioManager != null) {
                                if (audioManager.isSpeakerphoneOn()) {
                                    numValueOf = 2;
                                } else {
                                    AudioDeviceInfo[] devices = audioManager.getDevices(2);
                                    devices.getClass();
                                    int length2 = devices.length;
                                    while (true) {
                                        audioDeviceInfo = null;
                                        if (i < length2) {
                                            audioDeviceInfo = devices[i];
                                            if (!l18.v.K.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                                                i++;
                                            }
                                        }
                                    }
                                    numValueOf = Integer.valueOf(audioDeviceInfo != null ? audioDeviceInfo.getType() : 1);
                                }
                            }
                            String strB = l18.w.B(audioDeviceInfo2.getType());
                            String strB2 = numValueOf != null ? l18.w.B(numValueOf.intValue()) : null;
                            if (strB2 == null) {
                                strB2 = "";
                            }
                            sVar = new l15.s(strB, strB2, null);
                        }
                    }
                }
                String str4 = sVar != null ? sVar.B : null;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = sVar != null ? sVar.C : null;
                return new b48(str4, str5 != null ? str5 : "", sVar != null ? sVar.D : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl(Object obj, Object obj2, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl(Object obj, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CJ = obj;
    }
}
