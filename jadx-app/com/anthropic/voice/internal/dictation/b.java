package com.anthropic.voice.internal.dictation;

import com.anthropic.voice.VoiceError;
import g51.f;
import java.util.Map;
import k67.fh;
import l21.b4;
import l21.d;
import l21.n;
import p51.j;
import p69.g;
import p90.b9;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends f implements g {
    public boolean CH;
    public final /* synthetic */ b4 CJ;
    public final /* synthetic */ d CK;
    public final /* synthetic */ n CL;
    public final /* synthetic */ d CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(b4 b4Var, d dVar, n nVar, d dVar2) {
        super(1, null);
        this.CJ = b4Var;
        this.CK = dVar;
        this.CL = nVar;
        this.CM = dVar2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws DictationImplementation$NothingToDialWith, VoiceError, SpeakerHasLeft {
        Map map;
        boolean z = this.CH;
        d dVar = this.CK;
        d dVar2 = this.CM;
        try {
            if (z) {
                j.F(obj);
            } else {
                j.F(obj);
                b4 b4Var = this.CJ;
                long j = b4Var.T.B;
                fh fhVar = new fh((Object) b4Var, (Object) this.CL, (Object) dVar2, (Object) dVar, (byte) 11);
                this.CH = true;
                obj = b9.C2(j, fhVar, this);
                p59.b bVar = p59.b.CF;
                if (obj == bVar) {
                    return bVar;
                }
            }
            map = (Map) obj;
        } catch (VoiceError e) {
            map = null;
            if (!e.CG) {
                throw e;
            }
        }
        if (!((Boolean) dVar.invoke()).booleanValue()) {
            throw new SpeakerHasLeft();
        }
        if (map != null) {
            if (!((Boolean) dVar2.invoke()).booleanValue()) {
                map = null;
            }
            if (map != null) {
                return map;
            }
        }
        throw new DictationImplementation$NothingToDialWith();
    }
}
