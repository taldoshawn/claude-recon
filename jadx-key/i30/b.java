package i30;

import g18.g;
import g37.l;
import g65.c;
import g65.j;
import i22.bk;
import i22.n;
import i25.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p52.b2;
import p52.b3;
import p52.b7;
import p52.bh;
import p52.v;
import p70.q;
import p76.m;
import p79.b5;
import p79.s;
import p79.x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final List B = v.T(v.T("organizations", null, "melange", "read"), v.T("organizations", null, "melange", "sensitive_cleanup"), v.T("organizations", null, "melange", "write_status", null), v.T("organizations", null, "memory", "reset"), v.T("organizations", null, "reflections", "settings"), v.T("organizations", null, "chat_conversations", null, "composer_notices"), v.T("organizations", null, "chat_conversations", null, "composer_notices", "action"), v.T("organizations", null, "chat_conversations", null, "chat_messages", null, "flags"), v.T("organizations", null, "cowork", "messages", null, "safety_flags"), v.T("organizations", null, "cowork", "safety_flags", "batch"), v.T("organizations", null, "election_card_refresh"), v.T("organizations", null, "experiences", "track"), v.T("organizations", null, "experiences", "claude_android", "deeplink", null), v.T("experience-framework", "election-card", null), v.T("claude-ai", "wb", null), v.T("organizations", null, "admin_requests", "cvp_access", "me"), v.T("organizations", null, "admin_requests"), v.T("accounts", "me", "consents"), v.T("accounts", "me", "consents", "check"), v.T("accounts", "me", "consents", "revoke"), v.T("account", "email_consent"), v.T("v1", "code", null, "sha256:e6eaea18e885e1078829b56df34896be5ab51439e8f0ba00cb1624b2c572c10e"), v.T("v1", "code", null, "sha256:ef32b6ae461b4d79a394c6c4d230a930d27a3714e65c300b4df3b344155f3214", null, "decision"), v.T("v1", "code", null, "sha256:d5f6d542a1922158d330812ff13c8f537dbc98647e25ad8d306ab9ace61cfb14"), v.T("v1", "code", null, "sha256:d5f6d542a1922158d330812ff13c8f537dbc98647e25ad8d306ab9ace61cfb14", null), v.T("v1", "code", "sha256:69d4c51ddf7b653a7a141f64f511aba3e6ce1836417dd63df9293c3ba8c617f7"), v.T("v1", "code", "sessions", null, "composer_notices", null, "dismiss"), v.T("v1", "code", "sessions", null, "browser-form-requests", null), v.T("v1", "code", "sessions", null, "browser-form-requests", null, "fill-saved"), v.T("v1", "code", "sessions", null, "browser-form-requests", null, "answer"), v.T("v1", "code", "sessions", null, "login-requests", null), v.T("v1", "code", "sessions", null, "login-requests", null, "go-ahead"), v.T("v1", "code", "sessions", null, "login-requests", null, "end"), v.T("v1", "code", "sessions", null, "login-requests", null, "password-form"), v.T("v1", "code", "sessions", null, "login-requests", null, "open-failed"), v.T("v1", "code", "sessions", null, "browser-form-requests", null, "key"), v.T("v1", "code", "tenant_vault", "sha256:4b0e0c271a0731329bb1d5ecb9737b377ab4eb912f086d6164f40f96cad3758c"), v.T("v1", "code", "tenant_vault", "items"), v.T("v1", "code", "tenant_vault", "save_keys"), v.T("v1", "code", "tenant_vault", "items", null), v.T("v1", "code", "tenant_vault", "sha256:a28ad0fa3ce70c9ea8988a8cbf21cd9b9a00223c335b7e79e982d360a21101ec"), v.T("v1", "code", "tenant_vault", "sha256:e72060e7191a7d428a4eb732d116f443b0b69f66a4a9d09b0ac3beb01851359c"), v.T("v1", "code", "tenant_vault", "sha256:aa15d26bcb6b4b5358fcb884f3c16b43d19e28ca1a678e0b64a6cc737e716257"), v.T("v1", "code", "tenant_vault", "items", null, "approval"), v.T("v1", "code", "channels", null, "private_notices"), v.T("v1", "code", "channels", null, "private_notices", null, "actions", null, "press"), v.T("claudeai-rpc", "sha256:0042c8746d54d0fd2652356282ca934411ea73a0e03312a9ea940c569666c0ca", null), v.T("claudeai-rpc", "sha256:9aae5467126ad8591048c0dc77cff47de203621b528a02bc898acfe5cf8307c3", null), v.T("claudeai-rpc", "sha256:26a1d2db37a731a43fcc8f5c3ef4cff01af1e6986fc2fb73d387befb30f799de", null), v.T("claudeai-rpc", "sha256:8d0ccfd2147153740e5b7e3552098b39611130f4389e0fc810041148093db653", null), v.T("claudeai-rpc", "sha256:001a298d1a88e74b92d4103984888d0882e723874c8547e30bc040856e1826b7", null), v.T("claudeai-rpc", "sha256:3fa1e6de54236c9a2b1a86377f381a8cc4187e8817e3c969fb284445b2cdd75e", "readaccountcomposernotice"), v.T("claudeai-rpc", "sha256:3fa1e6de54236c9a2b1a86377f381a8cc4187e8817e3c969fb284445b2cdd75e", "reportaccountcomposernotice"), v.T("claudeai-rpc", "sha256:3fa1e6de54236c9a2b1a86377f381a8cc4187e8817e3c969fb284445b2cdd75e", "answersessionsurvey"));
    public static final List C = v.T("v1", "privacy-consents");
    public static final p79.v D = new p79.v("[?#;]|%(?:25)*(?:3[BbFf]|23)");

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:2: B:43:0x00cd->B:80:?, LOOP_END, SYNTHETIC] */
    public static final boolean B(List list) {
        List<List> list2;
        Iterable iterableQ;
        Iterator it;
        String str;
        String str2;
        boolean zEquals;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String lowerCase = x.FG((String) it2.next()).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 0) {
                if (iHashCode != 46) {
                    if (iHashCode == 1472 && lowerCase.equals("..")) {
                        b7.BL(arrayList);
                    } else {
                        arrayList.add(lowerCase);
                    }
                } else if (!lowerCase.equals(".")) {
                    arrayList.add(lowerCase);
                }
            } else if (!lowerCase.equals("")) {
                arrayList.add(lowerCase);
            }
        }
        boolean zH = q.H(b2.C3(arrayList), "api");
        List listBT = arrayList;
        if (zH) {
            listBT = b2.BT(arrayList, 1);
        }
        if (listBT.size() < 2) {
            list2 = B;
            if (list2 != null) {
            }
            for (List list3 : list2) {
                if (list3.size() == listBT.size()) {
                    iterableQ = v.Q(list3);
                    if (iterableQ instanceof Collection) {
                        it = iterableQ.iterator();
                        while (((m) it).CH) {
                            int iNextInt = ((bh) it).nextInt();
                            str = (String) list3.get(iNextInt);
                            str2 = (String) listBT.get(iNextInt);
                            zEquals = true;
                            if (str != null) {
                                if (b5.C5(str, "sha256:", false)) {
                                    zEquals = str.equals("sha256:".concat(g.B(str2)));
                                } else {
                                    zEquals = str.equals(str2);
                                }
                            }
                            if (!zEquals) {
                            }
                        }
                    } else {
                        it = iterableQ.iterator();
                        while (((m) it).CH) {
                            int iNextInt2 = ((bh) it).nextInt();
                            str = (String) list3.get(iNextInt2);
                            str2 = (String) listBT.get(iNextInt2);
                            zEquals = true;
                            if (str != null) {
                                if (b5.C5(str, "sha256:", false)) {
                                    zEquals = str.equals("sha256:".concat(g.B(str2)));
                                } else {
                                    zEquals = str.equals(str2);
                                }
                            }
                            if (!zEquals) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        Object obj = listBT.get(0);
        List list4 = C;
        if (!q.H(obj, list4.get(0))) {
            list2 = B;
            if (list2 != null) {
            }
            while (r5.hasNext()) {
                if (list3.size() == listBT.size()) {
                    iterableQ = v.Q(list3);
                    if (iterableQ instanceof Collection) {
                        it = iterableQ.iterator();
                        while (((m) it).CH) {
                            int iNextInt3 = ((bh) it).nextInt();
                            str = (String) list3.get(iNextInt3);
                            str2 = (String) listBT.get(iNextInt3);
                            zEquals = true;
                            if (str != null) {
                                if (b5.C5(str, "sha256:", false)) {
                                    zEquals = str.equals("sha256:".concat(g.B(str2)));
                                } else {
                                    zEquals = str.equals(str2);
                                }
                            }
                            if (!zEquals) {
                            }
                        }
                    } else {
                        it = iterableQ.iterator();
                        while (((m) it).CH) {
                            int iNextInt4 = ((bh) it).nextInt();
                            str = (String) list3.get(iNextInt4);
                            str2 = (String) listBT.get(iNextInt4);
                            zEquals = true;
                            if (str != null) {
                                if (b5.C5(str, "sha256:", false)) {
                                    zEquals = str.equals("sha256:".concat(g.B(str2)));
                                } else {
                                    zEquals = str.equals(str2);
                                }
                            }
                            if (!zEquals) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        String str3 = (String) listBT.get(1);
        if (!x.F2(str3, ':', str3).equals(list4.get(1))) {
            list2 = B;
            if (list2 != null || !list2.isEmpty()) {
                while (r5.hasNext()) {
                    if (list3.size() == listBT.size()) {
                        iterableQ = v.Q(list3);
                        if ((iterableQ instanceof Collection) || !((Collection) iterableQ).isEmpty()) {
                            it = iterableQ.iterator();
                            while (((m) it).CH) {
                                int iNextInt5 = ((bh) it).nextInt();
                                str = (String) list3.get(iNextInt5);
                                str2 = (String) listBT.get(iNextInt5);
                                zEquals = true;
                                if (str != null) {
                                    if (b5.C5(str, "sha256:", false)) {
                                        zEquals = str.equals("sha256:".concat(g.B(str2)));
                                    } else {
                                        zEquals = str.equals(str2);
                                    }
                                }
                                if (!zEquals) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean C(n nVar) {
        return nVar.N || G(d.B(nVar.C));
    }

    public static final boolean D(bk bkVar) {
        c cVar = bkVar.C;
        if (C(bkVar.J)) {
            return true;
        }
        List list = l.B;
        return l.C(x.DH(cVar.JZ, ".")) && G(cVar.B38());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c A[LOOP:1: B:10:0x0029->B:12:0x002c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083 A[LOOP:3: B:19:0x006c->B:23:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0097 A[EDGE_INSN: B:43:0x0097->B:25:0x0097 BREAK  A[LOOP:3: B:19:0x006c->B:23:0x0083], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0085 A[SYNTHETIC] */
    public static final boolean F(ArrayList arrayList) {
        ArrayList arrayList2;
        int size;
        int i;
        List<List> listBS;
        Iterator it;
        int i24;
        List listD0;
        int i39;
        String str;
        s sVarC;
        if (arrayList.isEmpty()) {
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b7.BB(arrayList2, x.DQ((String) obj, new char[]{'/'}, 0, 6));
            }
            listBS = b2.BS(v.T(arrayList, arrayList2));
            if (!listBS.isEmpty()) {
                for (List list : listBS) {
                    it = list.iterator();
                    i24 = 0;
                    while (true) {
                        listD0 = list;
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        i39 = i24 + 1;
                        str = (String) it.next();
                        sVarC = D.C(str, 0);
                        if (sVarC == null) {
                            listD0 = b2.D0(b2.DJ(list, i24), str.substring(0, sVarC.D().CF));
                            break;
                        }
                        i24 = i39;
                    }
                    if (!B(list)) {
                    }
                }
            }
            return false;
        }
        int size2 = arrayList.size();
        int i100 = 0;
        while (i100 < size2) {
            Object obj2 = arrayList.get(i100);
            i100++;
            if (((String) obj2).length() > 8192) {
            }
        }
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            b7.BB(arrayList2, x.DQ((String) obj3, new char[]{'/'}, 0, 6));
        }
        listBS = b2.BS(v.T(arrayList, arrayList2));
        if (!listBS.isEmpty()) {
            while (r4.hasNext()) {
                it = list.iterator();
                i24 = 0;
                while (true) {
                    listD0 = list;
                    if (it.hasNext()) {
                        break;
                    }
                    i39 = i24 + 1;
                    str = (String) it.next();
                    sVarC = D.C(str, 0);
                    if (sVarC == null) {
                        listD0 = b2.D0(b2.DJ(list, i24), str.substring(0, sVarC.D().CF));
                        break;
                    }
                    i24 = i39;
                }
                if (!B(list) || (listD0 != list && B(listD0))) {
                }
            }
        }
        return false;
        return true;
    }

    public static final boolean G(String str) {
        List listDQ = x.DQ(str, new char[]{'/'}, 0, 6);
        ArrayList arrayList = new ArrayList(b3.B5(listDQ, 10));
        Iterator it = listDQ.iterator();
        while (it.hasNext()) {
            arrayList.add(j.N((String) it.next(), false));
        }
        return F(arrayList);
    }
}
