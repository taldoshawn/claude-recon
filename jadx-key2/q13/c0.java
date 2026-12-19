package q13;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import m90.kb;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends t {
    public final p70.h C;
    public final d D;

    public c0(p77.c cVar, q09.d dVar) {
        super(dVar);
        this.C = (p70.h) cVar;
        this.D = new d(dVar.getDescriptor());
    }

    @Override // q13.b
    public final int D(Object obj) {
        return ((ArrayList) obj).size();
    }

    @Override // q13.b
    public final Iterator F(Object obj) {
        return new p52.d((Object[]) obj, (byte) 1);
    }

    @Override // q13.b
    public final int G(Object obj) {
        return ((Object[]) obj).length;
    }

    @Override // q13.b
    public final Object K(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        Object objNewInstance = Array.newInstance((Class<?>) kb.T(this.C), arrayList.size());
        objNewInstance.getClass();
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        array.getClass();
        return array;
    }

    @Override // q13.t
    public final void L(int i, Object obj, Object obj2) {
        ((ArrayList) obj).add(i, obj2);
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return this.D;
    }
}
