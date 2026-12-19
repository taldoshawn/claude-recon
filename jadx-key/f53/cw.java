package f53;

import e00.k8;
import f04.f2;
import f16.cs6;
import f36.bh6;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class cw {
    public static final Set B = p52.t.D9(new String[]{"https://gmailmcp.googleapis.com", "https://calendarmcp.googleapis.com", "https://drivemcp.googleapis.com", "https://gmail.mcp.claude.com", "https://gcal.mcp.claude.com", "https://gdrive.mcp.claude.com"});
    public static final Set C = p52.t.D9(new String[]{"https://api.anthropic.com/mcp/gdrive", "https://api.anthropic.com/mcp/gdrive/mcp", "https://api.anthropic.com/mcp/gdrive/sse"});

    public static final void B(p69.b bVar, j6.w wVar, boolean z, p69.k kVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1924256406);
        if (g51.d.JC(bfVar, g51.d.GH(bfVar, kVar, i, 6, g51.d.BP(bfVar, z, i, 6, g51.d.B5(bfVar, wVar, i, 6, g51.d.G5(bfVar, bVar, i, i)))))) {
            h12.r.C(384, 3, bfVar, i9.k.G(-88720716, new k8(bVar, kVar), bfVar), null, false);
            wVar = j6.s.CF;
            z = true;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bh6((Object) bVar, (Object) wVar, z, (Object) kVar, i, (byte) 10);
        }
    }

    public static final void C(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2123613943);
        if (g51.d.J9(bfVar, g51.d.P(bfVar, wVar, i, 1, i))) {
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140fba, bfVar);
            float f = h12.c.B;
            wVar = j6.s.CF;
            f2.F(0, 0, bfVar, e4.q.B8(wVar, f, 0.0f, 2), strS);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cs6(wVar, i, (byte) 25);
        }
    }

    public static final void D(String str, String str2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-172084852);
        if (g51.d.J6(bfVar, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)))) {
            h12.r.N(48, 0, bfVar, i9.k.G(2127820191, new e01.d(str2, str, (byte) 5), bfVar), h13.t.G(j6.s.CF, h12.c.P(bfVar), 0.0f));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.c5((byte) 11, i, str, str2);
        }
    }

    public static final String F(d08.c6 c6Var, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        if (d08.bx.B6(c6Var)) {
            return d37.b5.Q(bfVar, -383320684, R.string._0_resource_name_obfuscated_res_0x7f140fb9, bfVar, false);
        }
        bfVar.CD(1002023460);
        bfVar.Z(false);
        return null;
    }

    public static final boolean G(String str) {
        g65.g gVarB5 = g65.g.M.B5(str);
        if (gVarB5 == null) {
            return false;
        }
        g65.g gVarG = gVarB5.F().D().G();
        return B.contains(gVarG.C()) || C.contains(gVarG.L);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    public static final i9.d H(d08.c6 c6Var, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        String str;
        c8 c8VarBS;
        p69.g gVar2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1312928401);
        if (d08.bx.V(c6Var) == null) {
            bfVar.CD(-817079133);
            bfVar.Z(false);
            z8 = true;
        } else {
            bfVar.CD(-996187718);
            if (((g66.bg) g17.b.C(g66.bg.class, bfVar)).T() && (str = c6Var.D) != null) {
                z = G(str);
            }
            z8 = !z;
            bfVar.Z(false);
        }
        if (z8) {
            bfVar.Z(false);
            c8VarBS = null;
        } else {
            c8VarBS = f07.l.BS(bfVar);
            h9.c6 c6VarV = h9.j.V(c8VarBS.CG.H, bfVar, 0, 3);
            h9.c6 c6VarV2 = h9.j.V(((com.anthropic.claude.connector.auth.c) ((f52.bp) g17.b.C(f52.bp.class, bfVar))).B0, bfVar, 0, 3);
            if (c8VarBS.P3()) {
                k32.cd cdVar = (k32.cd) c6VarV.getValue();
                if ((cdVar != null ? cdVar.B : null) != null || ((k09.c3) c6VarV2.getValue()) != null) {
                    c8VarBS = null;
                }
            } else {
                c8VarBS = null;
            }
            bfVar.Z(false);
        }
        if (c8VarBS == null) {
            bfVar.CD(1418229901);
            bfVar.Z(false);
            gVar2 = null;
        } else {
            bfVar.CD(1418229902);
            boolean zN = bfVar.N(c8VarBS);
            boolean z10 = true;
            if ((((i & 112) ^ 48) <= 32 || !bfVar.L(gVar)) && (i & 48) != 32) {
                z10 = false;
            }
            boolean z11 = z10 | zN;
            Object objBV = bfVar.BV();
            if (z11 || objBV == h9.l.B) {
                objBV = new cv(c8VarBS, gVar, (byte) 0);
                bfVar.CQ(objBV);
            }
            gVar2 = (p69.g) objBV;
            bfVar.Z(false);
        }
        byte b = 2;
        if (d08.bx.B6(c6Var)) {
            return new i9.d(-471519615, new e04.j(c6Var, b), true);
        }
        String strV = d08.bx.V(c6Var);
        if (strV == null) {
            return null;
        }
        return new i9.d(-507450052, new l(gVar, strV, gVar2, b), true);
    }
}
