package com.anthropic.claude.chat.share;

import b59.bl;
import c70.gs;
import com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination;
import d98.cm0;
import d98.mn;
import e00.bc_;
import e52.cn;
import e65.c5;
import e86.bj;
import e86.bm;
import e86.c3;
import e86.c4;
import e86.c7;
import e86.c8;
import e86.d8;
import e89.g6;
import e89.gd;
import e89.q5;
import e89.sw;
import e89.x0;
import e92.dg;
import e98.bk;
import e98.bn;
import e98.br;
import e99.f2;
import f00.n;
import f00.p;
import f00.q;
import f00.r;
import f00.s;
import f00.t;
import f00.v;
import f00.x;
import f00.z;
import f60.b4;
import h9.bf;
import h9.c6;
import h9.cs;
import h9.ct;
import h9.m;
import m4.cg;
import p25.bd;
import p69.l;
import p90.b8;
import p90.b9;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements v, p, f00.h, f00.k, f00.j, r {
    public final d8 CF;
    public final bm CG;
    public final l08.j CH;
    public final h99.f CJ;
    public final c6 CK;
    public final b8 CL;
    public final b4 CM = new b4(false, 0, false, false, false, false, false, null, false, false, false, false, 0, false, 0, false, false, false, false, false, 0, 0, false, false, null, false, 0, false, false, false, 0, false, false, null, false, null, false, false, false, false, false, false, false, false, null, null, false, false, false, false, false, null, -1, -1, 63);
    public final bj CN;
    public final c6.k CP;

    public f(d8 d8Var, bm bmVar, l08.j jVar, h99.f fVar, c6 c6Var, b8 b8Var) {
        this.CF = d8Var;
        this.CG = bmVar;
        this.CH = jVar;
        this.CJ = fVar;
        this.CK = c6Var;
        this.CL = b8Var;
        p69.j jVarC2 = d8Var.C2();
        this.CN = jVarC2 != null ? new bj(jVarC2) : null;
        this.CP = new c6.k(this, (byte) 15);
    }

    @Override // f00.k
    public final bd B(m mVar) {
        bf bfVar = (bf) mVar;
        bfVar.CD(-107443412);
        bfVar.Z(false);
        return this.CJ;
    }

    @Override // f00.h
    public final void B0(gs gsVar, String str) {
        this.CF.J1(gsVar, str);
    }

    @Override // f00.p
    public final q B1() {
        return null;
    }

    @Override // f00.h
    public final /* bridge */ /* synthetic */ p69.g B2(String str, String str2) {
        return null;
    }

    @Override // f00.p
    public final f00.m B3() {
        return this.CN;
    }

    @Override // f00.p
    public final q5 B4() {
        return null;
    }

    @Override // f00.p
    public final f00.k B5() {
        return this;
    }

    @Override // f00.h
    public final void B6() {
    }

    @Override // f00.p
    public final bk B7() {
        return null;
    }

    @Override // f00.h
    public final void B8(gs gsVar, String str, String str2, cg cgVar) {
        b9.BF(this.CL, null, 0, new e60.d((Object) this, cgVar, str, gsVar, str2, (byte) 5), 3);
    }

    @Override // f00.h
    public final void B9(String str) {
        this.CF.J4(gs.RIGHT_CLICK, str);
    }

    @Override // f00.h
    public final void BB(String str) {
        this.CF.F0(gs.FOOTER_ACTION_BAR, str);
    }

    @Override // f00.p
    public final f00.h BC() {
        return this;
    }

    @Override // f00.p
    public final bn BD() {
        return null;
    }

    @Override // f00.p
    public final void BF() {
    }

    @Override // f00.p
    public final z BG() {
        return null;
    }

    @Override // f00.h
    public final boolean BH() {
        return false;
    }

    @Override // f00.p
    public final x BJ() {
        return null;
    }

    @Override // f00.j
    public final void BK(c5 c5Var, f2 f2Var, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(1022130138);
        int iBB = g51.d.BB(bfVar, this, i, g51.d.V(bfVar, f2Var, i, g51.d.F(bfVar, c5Var, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            e79.j.D(c5Var, (e79.b) this.CK.getValue(), f2Var, bfVar, (iBB & 14) | ((iBB << 3) & 896));
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cn((Object) this, (Object) c5Var, (Object) f2Var, i, (byte) 26);
        }
    }

    @Override // f00.p
    public final f00.d BL() {
        return this.CP;
    }

    @Override // f00.p
    public final t BM() {
        return null;
    }

    @Override // f00.r
    public final boolean BN(String str, boolean z) {
        return false;
    }

    @Override // f00.r
    public final cs[] BP(m mVar) {
        bf bfVar = (bf) mVar;
        bfVar.CD(2003308593);
        cs[] csVarArrD = bc_.D(this.CF.F3(), bfVar);
        bfVar.Z(false);
        return csVarArrD;
    }

    @Override // f00.h
    public final void BQ(String str) {
    }

    @Override // f00.p
    public final f00.g BR() {
        return null;
    }

    @Override // f00.r
    public final boolean BS() {
        return false;
    }

    @Override // f00.p
    public final r BT() {
        return this;
    }

    @Override // f00.j
    public final p69.g BV(bf bfVar) {
        bfVar.CD(-1391820378);
        p69.g gVar = (p69.g) g51.r.C(bfVar, false, new e56.h(this, (byte) 25));
        bfVar.Z(false);
        return gVar;
    }

    @Override // f00.p
    public final void BW() {
    }

    @Override // f00.p
    public final l BX() {
        return null;
    }

    @Override // f00.p
    public final b76.v BZ() {
        return null;
    }

    @Override // f00.v
    public final b4 C() {
        return this.CM;
    }

    @Override // f00.p
    public final bl C0() {
        return null;
    }

    @Override // f00.p
    public final x0 C9() {
        return this.CF.D0();
    }

    @Override // f00.v
    public final gd D() {
        gd.B.getClass();
        return g6.C;
    }

    @Override // f00.v
    public final sw F() {
        return null;
    }

    @Override // f00.p
    public final f00.l G() {
        return null;
    }

    @Override // f00.p
    public final f00.c H() {
        return null;
    }

    @Override // f00.p
    public final br J() {
        return null;
    }

    @Override // f00.p
    public final f00.b K() {
        return null;
    }

    @Override // f00.p
    public final f00.j L() {
        return this;
    }

    @Override // f00.p
    public final mn M() {
        return null;
    }

    @Override // f00.p
    public final n N() {
        return null;
    }

    @Override // f00.p
    public final s P() {
        return null;
    }

    @Override // f00.p
    public final f00.f Q() {
        return null;
    }

    @Override // f00.p
    public final p69.j R() {
        return null;
    }

    @Override // f00.v
    public final void T(ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination) {
        boolean z = chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCombinedSources;
        l08.j jVar = this.CH;
        if (z) {
            ChatScreenModalBottomSheetDestination.ViewCombinedSources viewCombinedSources = (ChatScreenModalBottomSheetDestination.ViewCombinedSources) chatScreenModalBottomSheetDestination;
            jVar.H(new e86.ct((byte) 14), new c4(new SharedChatModalBottomSheetDestination.ViewCombinedSources(viewCombinedSources.B, viewCombinedSources.C), (byte) 0));
            return;
        }
        if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCollapsedTools) {
            jVar.H(new e86.ct((byte) 15), new e86.c5(new SharedChatModalBottomSheetDestination.ViewCollapsedTools(((ChatScreenModalBottomSheetDestination.ViewCollapsedTools) chatScreenModalBottomSheetDestination).B), (byte) 0));
            return;
        }
        if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ViewCode) {
            ChatScreenModalBottomSheetDestination.ViewCode viewCode = (ChatScreenModalBottomSheetDestination.ViewCode) chatScreenModalBottomSheetDestination;
            jVar.H(new e86.ct((byte) 16), new e86.c6(new SharedChatModalBottomSheetDestination.ViewCode(viewCode.B, viewCode.C), (byte) 0));
        } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ReplyLabelHelp) {
            jVar.H(new e86.ct((byte) 17), new c7(new SharedChatModalBottomSheetDestination.ReplyLabelHelp(((ChatScreenModalBottomSheetDestination.ReplyLabelHelp) chatScreenModalBottomSheetDestination).B), (byte) 0));
        } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ChannelEvent) {
            jVar.H(new e86.ct((byte) 12), new c8(new SharedChatModalBottomSheetDestination.ViewEvent(((ChatScreenModalBottomSheetDestination.ChannelEvent) chatScreenModalBottomSheetDestination).B), (byte) 0));
        } else if (chatScreenModalBottomSheetDestination instanceof ChatScreenModalBottomSheetDestination.ChannelEvents) {
            jVar.H(new e86.ct((byte) 13), new c3(new SharedChatModalBottomSheetDestination.ViewEvents(((ChatScreenModalBottomSheetDestination.ChannelEvents) chatScreenModalBottomSheetDestination).B), (byte) 0));
        }
    }

    @Override // f00.h
    public final void V(gs gsVar, String str) {
        k.H(new g59.m("onSelect"));
    }

    @Override // f00.h
    public final void W(String str) {
    }

    @Override // f00.r
    public final cm0 X() {
        return null;
    }

    @Override // f00.v
    public final String Z(dg dgVar) {
        bm bmVar = this.CG;
        String str = (String) bmVar.C.invoke();
        bmVar.C = dgVar;
        return str;
    }
}
