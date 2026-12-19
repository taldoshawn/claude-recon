package i22;

import e89.sm;
import io.sentry.hl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.SerializationException;
import m90.jk;

/* JADX INFO: loaded from: classes2.dex */
public final class bz {
    public final q14.c B;
    public final List C;
    public final g73.b D;
    public final p51.p F;

    public bz(String str, q14.c cVar, List list, g73.b bVar) {
        this.B = cVar;
        this.C = list;
        this.D = bVar;
        this.F = p51.j.D(new d54.d(str, (byte) 2));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    public final bk B(n nVar) {
        boolean z;
        b9 bdVar;
        bh bhVar = nVar.B;
        String[] strArr = nVar.J;
        p51.p pVar = this.F;
        q qVar = (q) pVar.getValue();
        qVar.getClass();
        try {
            g65.c cVarB40 = qVar.B.B40(nVar.D());
            byte b = 0;
            if (!b9.H(nVar.C) && !cVarB40.B39().equals(((q) pVar.getValue()).B.B39())) {
                sm.J(nVar, " is written as a path but resolves to another origin than the base URL's, so it is not sent");
                return null;
            }
            boolean zEquals = cVarB40.B39().equals(((q) pVar.getValue()).B.B39());
            int length = strArr.length / 2;
            List list = this.C;
            ArrayList arrayList = new ArrayList((length + list.size() + 1) * 2);
            int length2 = strArr.length / 2;
            for (int i = 0; i < length2; i++) {
                int i24 = i * 2;
                arrayList.add(strArr[i24]);
                arrayList.add(b9.G(strArr[i24], strArr[i24 + 1], nVar));
            }
            if (zEquals && !list.isEmpty()) {
                g19.d dVar = new g19.d(nVar, arrayList, (byte) 12);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((b8) it.next()).B(nVar, dVar);
                }
            }
            bx bxVar = nVar.K;
            boolean z8 = nVar.S;
            if (bxVar != null) {
                if (bxVar instanceof bw) {
                    bw bwVar = (bw) bxVar;
                    Object obj = bwVar.B;
                    q09.j jVar = bwVar.C;
                    try {
                        q41.l lVar = new q41.l();
                        q14.c cVar = this.B;
                        if (z8) {
                            q41.bh bhVar2 = new q41.bh(new q41.b2(lVar));
                            try {
                                jk.BP(cVar, jVar, obj, bhVar2);
                                try {
                                    bhVar2.close();
                                    th = null;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    bhVar2.close();
                                } catch (Throwable th3) {
                                    l58.b.C(th, th3);
                                }
                            }
                            if (th != null) {
                                throw th;
                            }
                        } else {
                            jk.BP(cVar, jVar, obj, lVar);
                        }
                        q41.p pVarDM = lVar.DM(lVar.CG);
                        if (z8) {
                            arrayList.add("Content-Encoding");
                            arrayList.add("gzip");
                        }
                        bdVar = new bb("application/json", pVarDM);
                    } catch (Exception e) {
                        throw new SerializationException("Body of " + nVar + " failed to encode (" + i3.b.B4(e) + ")");
                    }
                } else if (bxVar instanceof bt) {
                    bt btVar = (bt) bxVar;
                    String str = btVar.B;
                    b9.D(nVar, str, "the body");
                    String str2 = z8 ? "gzip" : btVar.D;
                    if (str2 != null) {
                        String strG = b9.G("Content-Encoding", str2, nVar);
                        arrayList.add("Content-Encoding");
                        arrayList.add(strG);
                    }
                    q41.p pVarDM2 = btVar.C;
                    if (z8) {
                        q41.l lVar2 = new q41.l();
                        q41.bh bhVar3 = new q41.bh(new q41.b2(lVar2));
                        try {
                            bhVar3.CJ(pVarDM2);
                            try {
                                bhVar3.close();
                                th = null;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            try {
                                bhVar3.close();
                            } catch (Throwable th6) {
                                l58.b.C(th, th6);
                            }
                        }
                        if (th != null) {
                            throw th;
                        }
                        pVarDM2 = lVar2.DM(lVar2.CG);
                    }
                    bdVar = new bb(str, pVarDM2);
                } else {
                    bv bvVar = (bv) bxVar;
                    for (cc ccVar : bvVar.B()) {
                        String strC = ccVar.B().C();
                        if (strC != null) {
                            b9.D(nVar, strC, "part ".concat(ccVar.C()));
                        }
                    }
                    g73.b bVar = this.D;
                    if (bVar == null) {
                        hl.M(nVar, "No UuidGenerator was given (the uuids parameter), so a multipart body cannot be sent (", ")");
                        return null;
                    }
                    bs bsVar = new bs(bvVar.B(), bVar.B().D());
                    String strC2 = bsVar.C();
                    Long lB = bsVar.B();
                    List listB = bvVar.B();
                    if (listB.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator it2 = listB.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z = false;
                            break;
                        }
                        z = true;
                    } while (!((cc) it2.next()).B().D());
                    bdVar = new bd(strC2, lB, z, new i04.b(bsVar, (byte) 9));
                }
            } else if (bhVar == bh.CG || bhVar == bh.CH) {
                bdVar = bc_.C;
            } else {
                bdVar = null;
                if (bhVar == bh.CJ) {
                    bdVar = bc_.C;
                }
            }
            return new bk(bhVar, cVarB40, (String[]) arrayList.toArray(new String[0]), bdVar, nVar.V, nVar.T, nVar, new bj(b));
        } catch (IllegalArgumentException e14) {
            throw new IllegalArgumentException(nVar + " resolves to a URL that is refused: " + e14.getMessage());
        }
    }

    public /* synthetic */ bz(q14.c cVar, String str) {
        this(str, cVar, p52.b9.CF, null);
    }
}
