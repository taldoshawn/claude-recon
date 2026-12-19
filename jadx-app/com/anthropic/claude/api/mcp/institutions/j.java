package com.anthropic.claude.api.mcp.institutions;

import d09.hw;
import g51.p;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements q09.d {
    public static final j B = new j();
    public static final q13.g C = new q13.g(p.B(hw.class), (byte) 0);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        List<hw> list = (List) C.deserialize(fVar);
        if (list.size() <= 100) {
            int iD = 0;
            for (hw hwVar : list) {
                iD = z7.d.D(hwVar.B.length(), iD, hwVar.C);
            }
            if (iD <= 5000) {
                return list;
            }
        }
        throw new TooMuchToLayOut();
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return (q13.f) C.D;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        C.serialize(gVar, (List) obj);
    }
}
