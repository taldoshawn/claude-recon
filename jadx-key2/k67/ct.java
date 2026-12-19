package k67;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ct implements m4.dl {
    public final m4.dl B;

    public ct(m4.dl dlVar) {
        ct ctVar = dlVar instanceof ct ? (ct) dlVar : null;
        this.B = ctVar != null ? ctVar.B : dlVar;
    }

    @Override // m4.dl
    public final void B(k2.f fVar, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4) {
        LinkedHashMap linkedHashMap = cv.B;
        m4.dl dlVar = this.B;
        linkedHashMap.put(dlVar, this);
        dlVar.B(fVar, bVar, bVar2, bVar3, bVar4);
    }

    @Override // m4.dl
    public final void C(k2.f fVar, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5) {
        LinkedHashMap linkedHashMap = cv.B;
        m4.dl dlVar = this.B;
        linkedHashMap.put(dlVar, this);
        dlVar.C(fVar, bVar, bVar2, bVar3, bVar4, bVar5);
    }

    @Override // m4.dl
    public final void FK() {
        LinkedHashMap linkedHashMap = cv.B;
        m4.dl dlVar = this.B;
        if (linkedHashMap.get(dlVar) != this) {
            return;
        }
        if (dlVar.J() == 2) {
            linkedHashMap.remove(dlVar);
        } else {
            linkedHashMap.remove(dlVar);
            dlVar.FK();
        }
    }

    @Override // m4.dl
    public final int J() {
        LinkedHashMap linkedHashMap = cv.B;
        m4.dl dlVar = this.B;
        if (linkedHashMap.get(dlVar) == this) {
            if (dlVar.J() != 2) {
                return dlVar.J();
            }
            linkedHashMap.remove(dlVar);
        }
        return 2;
    }
}
