package j10;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements k0, f70.bx, m01.b, m09.l, m22.b, m62.d, m89.b, b02.c {
    public static k1 CG;
    public final /* synthetic */ byte CF;

    public /* synthetic */ k1(byte b) {
        this.CF = b;
    }

    public static void R(b87.d dVar, Object obj) {
        c17.z zVar = (c17.z) obj;
        String str = zVar.B;
        dVar.C2(1, str);
        dVar.B6(2, f81.b9.CB(zVar.C));
        dVar.C2(3, zVar.D);
        dVar.C2(4, zVar.F);
        c08.h hVar = c08.h.C;
        dVar.B7(5, q33.k.BT(zVar.G));
        dVar.B7(6, q33.k.BT(zVar.H));
        dVar.B6(7, zVar.J);
        dVar.B6(8, zVar.K);
        dVar.B6(9, zVar.L);
        dVar.B6(10, zVar.N);
        int iX = d2.fn.X(zVar.P);
        int i = 0;
        if (iX != 0) {
            i = 1;
            if (iX != 1) {
                o80.k.X();
                return;
            }
        }
        dVar.B6(11, i);
        dVar.B6(12, zVar.Q);
        dVar.B6(13, zVar.R);
        dVar.B6(14, zVar.S);
        dVar.B6(15, zVar.T);
        dVar.B6(16, zVar.V ? 1L : 0L);
        int iX2 = d2.fn.X(zVar.W);
        int i24 = 0;
        if (iX2 != 0) {
            i24 = 1;
            if (iX2 != 1) {
                o80.k.X();
                return;
            }
        }
        dVar.B6(17, i24);
        dVar.B6(18, zVar.X);
        dVar.B6(19, zVar.Z);
        dVar.B6(20, zVar.B0);
        dVar.B6(21, zVar.B1);
        dVar.B6(22, zVar.B2);
        String str2 = zVar.B3;
        if (str2 == null) {
            dVar.BB(23);
        } else {
            dVar.C2(23, str2);
        }
        Boolean bool = zVar.B4;
        Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
        if (numValueOf == null) {
            dVar.BB(24);
        } else {
            dVar.B6(24, numValueOf.intValue());
        }
        c08.d dVar2 = zVar.M;
        dVar.B6(25, f81.b9.BR(dVar2.B));
        dVar.B7(26, f81.b9.B2(dVar2.C));
        dVar.B6(27, dVar2.D ? 1L : 0L);
        dVar.B6(28, dVar2.F ? 1L : 0L);
        dVar.B6(29, dVar2.G ? 1L : 0L);
        dVar.B6(30, dVar2.H ? 1L : 0L);
        dVar.B6(31, dVar2.J);
        dVar.B6(32, dVar2.K);
        dVar.B7(33, f81.b9.C7(dVar2.L));
        dVar.C2(34, str);
    }

    @Override // m62.d
    public void B() {
    }

    @Override // m22.b
    public void C(String str, String str2, Map map) {
    }

    @Override // m22.b
    public void D() {
    }

    @Override // m62.d
    public m62.c F() {
        return new m63.b();
    }

    @Override // m22.b
    public void G(Map map) {
    }

    @Override // m09.l
    public void H(m09.c cVar, k26.b0 b0Var, boolean z) {
    }

    @Override // m89.b
    public boolean J(m89.c cVar) {
        return false;
    }

    @Override // m22.b
    public void K(String str) {
    }

    @Override // m09.l
    public m09.b L() {
        return null;
    }

    @Override // m22.b
    public l91.k M() {
        return new l91.k(null, 31);
    }

    @Override // m09.l
    public p69.g N(l91.b bVar) {
        return new l28.j((byte) 14);
    }

    @Override // f70.bx
    public void P(Throwable th) {
        String strB4 = i3.b.B4(th);
        f04.dp.C8(p52.v.T("hub_unmappable_block", strB4), g59.z.CG, "hub block could not be mapped and is left off the conversation: ".concat(strB4), th, false, null, null, 232);
    }

    @Override // m09.l
    public void Q() {
    }

    public String toString() {
        switch (this.CF) {
            case 14:
                int iHashCode = hashCode();
                m90.l2.J(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return d98.fq.B5("CreationExtras.Key@", string, "<", p70.b8.B(b81.k.class).D(), ">");
            default:
                return super.toString();
        }
    }
}
