package j10;

/* JADX INFO: loaded from: classes2.dex */
public interface jv {
    static Object C(jv jvVar, String str, String str2, int i, long j, fq fqVar, boolean z, p58.f fVar, int i24) {
        if ((i24 & 64) != 0) {
            z = false;
        }
        mk mkVar = (mk) jvVar;
        return mkVar.L(str, str2, "desc", i, j, fqVar, z, false, new mj(mkVar, fVar, (byte) 1));
    }

    static Object D(jv jvVar, String str, String str2, String str3, int i, fq fqVar, p58.f fVar) {
        mk mkVar = (mk) jvVar;
        return mkVar.B.G(mk.H(str, str2, str3, i, false, fqVar, false), new d((Object) mkVar, (Object) fqVar, (byte) 5), fVar);
    }
}
