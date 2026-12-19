package q13;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bz {
    public static final Map B;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(p70.b8.B(String.class), c5.B);
        linkedHashMap.put(p70.b8.B(Character.TYPE), s.B);
        linkedHashMap.put(p70.b8.B(char[].class), r.D);
        linkedHashMap.put(p70.b8.B(Double.TYPE), x.B);
        linkedHashMap.put(p70.b8.B(double[].class), w.D);
        linkedHashMap.put(p70.b8.B(Float.TYPE), b4.B);
        linkedHashMap.put(p70.b8.B(float[].class), b3.D);
        linkedHashMap.put(p70.b8.B(Long.TYPE), bk.B);
        linkedHashMap.put(p70.b8.B(long[].class), bj.D);
        linkedHashMap.put(p70.b8.B(p51.w.class), ch.B);
        linkedHashMap.put(p70.b8.B(Integer.TYPE), bc_.B);
        linkedHashMap.put(p70.b8.B(int[].class), bb.D);
        linkedHashMap.put(p70.b8.B(p51.t.class), cd.B);
        linkedHashMap.put(p70.b8.B(Short.TYPE), c4.B);
        linkedHashMap.put(p70.b8.B(short[].class), c3.D);
        linkedHashMap.put(p70.b8.B(p51.b0.class), cl.B);
        linkedHashMap.put(p70.b8.B(Byte.TYPE), n.B);
        linkedHashMap.put(p70.b8.B(byte[].class), m.D);
        linkedHashMap.put(p70.b8.B(p51.r.class), c9.B);
        linkedHashMap.put(p70.b8.B(Boolean.TYPE), k.B);
        linkedHashMap.put(p70.b8.B(boolean[].class), j.D);
        linkedHashMap.put(p70.b8.B(p51.b2.class), cm.C);
        linkedHashMap.put(p70.b8.B(Void.class), bn.B);
        try {
            p70.h hVarB = p70.b8.B(p80.j.class);
            p80.h hVar = p80.j.CG;
            linkedHashMap.put(hVarB, z.B);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            p70.h hVarB2 = p70.b8.B(p80.n.class);
            p80.n nVar = p80.n.CH;
            linkedHashMap.put(hVarB2, b8.B);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            linkedHashMap.put(p70.b8.B(p82.c.class), cn.B);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            linkedHashMap.put(p70.b8.B(p51.x.class), cg.D);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            linkedHashMap.put(p70.b8.B(p51.v.class), cc.D);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            linkedHashMap.put(p70.b8.B(p51.b1.class), ck.D);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            linkedHashMap.put(p70.b8.B(p51.s.class), c8.D);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        B = p52.bl.B5(linkedHashMap);
    }

    public static final void B(String str) {
        for (q09.d dVar : B.values()) {
            if (str.equals(dVar.getDescriptor().DG())) {
                StringBuilder sbW = z7.d.W("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbW.append(p70.b8.B(dVar.getClass()).D());
                sbW.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                p99.d.B3(p79.z.BG(sbW.toString()));
                return;
            }
        }
    }
}
