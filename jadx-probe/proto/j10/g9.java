package j10;

import j18.cf4;
import j18.d72;
import j18.d73;
import j18.d75;
import j18.d76;
import j18.d77;
import j18.db0;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class g9 {
    public final g62.c B;
    public final f34.g C;
    public final q1 D;
    public final mp F = new mp();
    public boolean G;
    public boolean H;
    public String J;
    public boolean K;
    public boolean L;
    public Long M;

    public g9(g62.c cVar, f34.g gVar, q1 q1Var) {
        this.B = cVar;
        this.C = gVar;
        this.D = q1Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0177  */
    /* JADX WARN: Code duplicated, block: B:102:0x017c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0183  */
    /* JADX WARN: Code duplicated, block: B:107:0x018b  */
    /* JADX WARN: Code duplicated, block: B:112:0x019a  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01de  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:141:0x0207  */
    /* JADX WARN: Code duplicated, block: B:147:0x0217  */
    /* JADX WARN: Code duplicated, block: B:150:0x0228  */
    /* JADX WARN: Code duplicated, block: B:152:0x0230  */
    /* JADX WARN: Code duplicated, block: B:160:0x0244  */
    /* JADX WARN: Code duplicated, block: B:164:0x0251  */
    /* JADX WARN: Code duplicated, block: B:166:0x0259  */
    /* JADX WARN: Code duplicated, block: B:169:0x0267  */
    /* JADX WARN: Code duplicated, block: B:171:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x027a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0282  */
    /* JADX WARN: Code duplicated, block: B:178:0x028e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0296  */
    /* JADX WARN: Code duplicated, block: B:182:0x029e  */
    /* JADX WARN: Code duplicated, block: B:184:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:191:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:193:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5 A[PHI: r3 r4
      0x00a5: PHI (r3v1 j18.cf4) = (r3v0 j18.cf4), (r3v0 j18.cf4), (r3v5 j18.cf4) binds: [B:38:0x0090, B:40:0x00a3, B:14:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r4v2 long) = (r4v1 long), (r4v1 long), (r4v6 long) binds: [B:38:0x0090, B:40:0x00a3, B:14:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd A[PHI: r3 r4
      0x00cd: PHI (r3v2 j18.cf4) = (r3v0 j18.cf4), (r3v0 j18.cf4), (r3v1 j18.cf4), (r3v1 j18.cf4), (r3v1 j18.cf4), (r3v6 j18.cf4) binds: [B:21:0x005c, B:26:0x006b, B:42:0x00a7, B:46:0x00b4, B:48:0x00cb, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r4v3 long) = (r4v1 long), (r4v1 long), (r4v2 long), (r4v2 long), (r4v2 long), (r4v7 long) binds: [B:21:0x005c, B:26:0x006b, B:42:0x00a7, B:46:0x00b4, B:48:0x00cb, B:13:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x0119  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0142  */
    /* JADX WARN: Code duplicated, block: B:89:0x0159  */
    /* JADX WARN: Code duplicated, block: B:91:0x015f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:176:0x0282, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:187:0x02ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00d7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x010b, please report this as an issue */
    public final Object B(cf4 cf4Var, g8 g8Var) {
        long jB;
        Long l;
        q1 q1Var;
        db0 db0Var;
        int i;
        mp mpVar;
        cf4.f fVar;
        String str;
        cf4.b bVar;
        boolean zH;
        d72 d72VarD;
        int iOrdinal;
        q1 q1Var2;
        d76 d76Var;
        mp mpVar2;
        cf4.f fVar2;
        String str2;
        int iHashCode;
        d72 d72VarD2;
        q1 q1Var3;
        d73 d73Var;
        mp mpVar3;
        LinkedHashMap linkedHashMap;
        boolean zF;
        String str3;
        Long l52;
        cf4.f fVar3;
        String str4;
        String str5;
        Integer num;
        cf4.b bVar2;
        String str6;
        Integer num2;
        int iIntValue;
        cf4.c cVar;
        Integer num3;
        int iIntValue2;
        cf4.b bVar3;
        cf4 cf4Var2 = cf4Var;
        p51.b2 b2Var = p51.b2.B;
        Object obj = g8Var.CJ;
        p59.b bVar4 = p59.b.CF;
        p51.j.F(obj);
        byte b = g8Var.CL;
        if (b != 0) {
            if (b == 1) {
                jB = g8Var.CG;
                cf4Var2 = g8Var.CF;
                l = cf4Var2.G;
                if (l == null) {
                    if (!((l6) this.C.CF).C0) {
                        if (this.G) {
                        }
                    }
                    if (i == 0) {
                        mpVar = this.F;
                        if (cf4Var2.C == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num4 = fVar.C;
                                        cf4.c cVar2 = fVar.D;
                                        zH = mpVar.H(num4, cVar2 != null ? cVar2.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else {
                                if (p70.q.H(str, "content_block_start")) {
                                }
                                zH = false;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    return b2Var;
                }
                if (((l6) this.C.CF).C0) {
                    l = null;
                }
                if (l == null) {
                    if (!((l6) this.C.CF).C0) {
                        if (this.G) {
                        }
                    }
                    if (i == 0) {
                        mpVar = this.F;
                        if (cf4Var2.C == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num5 = fVar.C;
                                        cf4.c cVar3 = fVar.D;
                                        zH = mpVar.H(num5, cVar3 != null ? cVar3.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else {
                                if (p70.q.H(str, "content_block_start")) {
                                }
                                zH = false;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    return b2Var;
                }
                long jLongValue = l.longValue();
                q1Var = this.D;
                db0Var = new db0(jLongValue);
                g8Var.CF = cf4Var2;
                g8Var.CG = jB;
                g8Var.CL = (byte) 2;
                if (q1Var.invoke(db0Var, g8Var) != bVar4) {
                    if (!((l6) this.C.CF).C0) {
                        if (this.G) {
                        }
                    }
                    if (i == 0) {
                        mpVar = this.F;
                        if (cf4Var2.C == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num6 = fVar.C;
                                        cf4.c cVar4 = fVar.D;
                                        zH = mpVar.H(num6, cVar4 != null ? cVar4.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else {
                                if (p70.q.H(str, "content_block_start")) {
                                }
                                zH = false;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    return b2Var;
                }
            } else {
                if (b == 2) {
                    jB = g8Var.CG;
                    cf4Var2 = g8Var.CF;
                    if (!((l6) this.C.CF).C0) {
                        i = this.G ? 1 : 0;
                    }
                    if (i == 0 && this.H) {
                        mpVar = this.F;
                        if (cf4Var2.C == null || (fVar = cf4Var2.F) == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num7 = fVar.C;
                                        cf4.c cVar5 = fVar.D;
                                        zH = mpVar.H(num7, cVar5 != null ? cVar5.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else if (p70.q.H(str, "content_block_start") || (bVar = fVar.F) == null || !(p70.q.H(bVar.B, "tool_use") || (p70.q.H(bVar.B, "text") && mpVar.H(fVar.C, bVar.C)))) {
                                zH = false;
                            } else {
                                zH = true;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    return b2Var;
                }
                if (b == 3) {
                    i = g8Var.CH;
                    jB = g8Var.CG;
                    cf4Var2 = g8Var.CF;
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null || (fVar2 = cf4Var2.F) == null || (str2 = fVar2.B) == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930 && str2.equals("content_block_start")) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta") && mpVar2.G && (d72VarD2 = mp.D(fVar2.D)) != null) {
                                    mpVar2.G = false;
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    return b2Var;
                }
                if (b != 4) {
                    return b2Var;
                }
                i = g8Var.CH;
                jB = g8Var.CG;
                cf4Var2 = g8Var.CF;
            }
            mpVar3 = this.F;
            linkedHashMap = mpVar3.D;
            zF = false;
            if (cf4Var2.C == null && (fVar3 = cf4Var2.F) != null && (str4 = fVar3.B) != null) {
                switch (str4.hashCode()) {
                    case -1286099654:
                        if (str4.equals("message_stop")) {
                            mpVar3.C = true;
                            zF = mpVar3.F();
                        }
                        break;
                    case -1214396886:
                        if (str4.equals("message_start")) {
                            zF = mpVar3.F();
                            linkedHashMap.clear();
                            cf4.d dVar = fVar3.G;
                            mpVar3.B = dVar != null ? dVar.B : null;
                            mpVar3.C = false;
                        }
                        break;
                    case 108985822:
                        if (str4.equals("content_block_restated") && (str5 = fVar3.H) != null && (num = fVar3.C) != null && (bVar2 = fVar3.F) != null) {
                            if (!p70.q.H(bVar2.B, "text") && !p70.q.H(bVar2.B, "thinking")) {
                                bVar2 = null;
                            }
                            if (bVar2 != null) {
                                if (!str5.equals(mpVar3.B)) {
                                    mpVar3.C(true);
                                }
                                mpVar3.B = str5;
                                if (p70.q.H(bVar2.B, "text")) {
                                    str6 = bVar2.C;
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    linkedHashMap.put(num, new StringBuilder(str6));
                                }
                                zF = mpVar3.F();
                            }
                        }
                        break;
                    case 1521756864:
                        if (str4.equals("content_block_delta") && mpVar3.B != null && (num2 = fVar3.C) != null) {
                            iIntValue = num2.intValue();
                            cVar = fVar3.D;
                            if (cVar != null && p70.q.H(cVar.B, "text_delta")) {
                                zF = mpVar3.B(iIntValue, cVar.C);
                            }
                        }
                        break;
                    case 1536045930:
                        if (str4.equals("content_block_start") && mpVar3.B != null && (num3 = fVar3.C) != null) {
                            iIntValue2 = num3.intValue();
                            bVar3 = fVar3.F;
                            if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                zF = mpVar3.B(iIntValue2, bVar3.C);
                            }
                        }
                        break;
                }
            }
            if (zF) {
                this.L = true;
            }
            if (this.L) {
                cf4.f fVar4 = cf4Var2.F;
                str3 = fVar4 != null ? fVar4.B : null;
                if ((str3 == null && mp.H.contains(str3)) || (l52 = this.M) == null || jB - l52.longValue() >= 50) {
                    g8Var.CF = null;
                    g8Var.CG = jB;
                    g8Var.CH = i;
                    g8Var.CL = (byte) 5;
                    if (C(g8Var) == bVar4) {
                    }
                }
            }
            return b2Var;
        }
        jB = this.B.B();
        if (((l6) this.C.CF).C0 || this.G) {
            this.K = true;
        }
        if (cf4Var2.C != null) {
            if (!((l6) this.C.CF).C0) {
                if (this.G) {
                }
            }
            if (i == 0) {
                mpVar = this.F;
                if (cf4Var2.C == null) {
                    zH = false;
                } else {
                    str = fVar.B;
                    if (p70.q.H(str, "content_block_delta")) {
                        d72VarD = mp.D(fVar.D);
                        if (d72VarD == null) {
                            zH = false;
                        } else {
                            iOrdinal = d72VarD.ordinal();
                            if (iOrdinal != 0) {
                                Integer num8 = fVar.C;
                                cf4.c cVar6 = fVar.D;
                                zH = mpVar.H(num8, cVar6 != null ? cVar6.C : null);
                            } else if (iOrdinal == 2) {
                                zH = true;
                            } else {
                                zH = false;
                            }
                        }
                    } else {
                        if (p70.q.H(str, "content_block_start")) {
                        }
                        zH = false;
                    }
                }
                if (zH) {
                    this.H = false;
                    q1Var2 = this.D;
                    d76Var = d76.CH;
                    g8Var.CF = cf4Var2;
                    g8Var.CG = jB;
                    g8Var.CH = i;
                    g8Var.CL = (byte) 3;
                    if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                    }
                }
            }
            if (i == 0) {
                mpVar2 = this.F;
                if (cf4Var2.C == null) {
                    d72VarD2 = null;
                } else {
                    iHashCode = str2.hashCode();
                    if (iHashCode != -1214396886) {
                        if (iHashCode != 1521756864) {
                            if (iHashCode == 1536045930) {
                                mpVar2.G = true;
                            }
                        } else if (!str2.equals("content_block_delta")) {
                        }
                        d72VarD2 = null;
                    } else {
                        if (str2.equals("message_start")) {
                            mpVar2.G = true;
                        }
                        d72VarD2 = null;
                    }
                }
                if (d72VarD2 != null) {
                    q1Var3 = this.D;
                    d73Var = new d73(d72VarD2);
                    g8Var.CF = cf4Var2;
                    g8Var.CG = jB;
                    g8Var.CH = i;
                    g8Var.CL = (byte) 4;
                    if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                    }
                }
                mpVar3 = this.F;
                linkedHashMap = mpVar3.D;
                zF = false;
                if (cf4Var2.C == null) {
                    switch (str4.hashCode()) {
                        case -1286099654:
                            if (str4.equals("message_stop")) {
                                mpVar3.C = true;
                                zF = mpVar3.F();
                            }
                            break;
                        case -1214396886:
                            if (str4.equals("message_start")) {
                                zF = mpVar3.F();
                                linkedHashMap.clear();
                                cf4.d dVar2 = fVar3.G;
                                mpVar3.B = dVar2 != null ? dVar2.B : null;
                                mpVar3.C = false;
                            }
                            break;
                        case 108985822:
                            if (str4.equals("content_block_restated")) {
                                if (!p70.q.H(bVar2.B, "text")) {
                                    bVar2 = null;
                                }
                                if (bVar2 != null) {
                                    if (!str5.equals(mpVar3.B)) {
                                        mpVar3.C(true);
                                    }
                                    mpVar3.B = str5;
                                    if (p70.q.H(bVar2.B, "text")) {
                                        str6 = bVar2.C;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        linkedHashMap.put(num, new StringBuilder(str6));
                                    }
                                    zF = mpVar3.F();
                                }
                            }
                            break;
                        case 1521756864:
                            if (str4.equals("content_block_delta")) {
                                iIntValue = num2.intValue();
                                cVar = fVar3.D;
                                if (cVar != null) {
                                    zF = mpVar3.B(iIntValue, cVar.C);
                                }
                            }
                            break;
                        case 1536045930:
                            if (str4.equals("content_block_start")) {
                                iIntValue2 = num3.intValue();
                                bVar3 = fVar3.F;
                                if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                    zF = mpVar3.B(iIntValue2, bVar3.C);
                                }
                            }
                            break;
                    }
                }
                if (zF) {
                    this.L = true;
                }
                if (this.L) {
                    cf4.f fVar5 = cf4Var2.F;
                    if (fVar5 != null) {
                    }
                    if (str3 == null) {
                        g8Var.CF = null;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 5;
                        if (C(g8Var) == bVar4) {
                        }
                    } else {
                        g8Var.CF = null;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 5;
                        if (C(g8Var) == bVar4) {
                        }
                    }
                }
            }
            return b2Var;
        }
        cf4.f fVar6 = cf4Var2.F;
        if (!p70.q.H(fVar6 != null ? fVar6.B : null, "message_start")) {
            if (!((l6) this.C.CF).C0) {
                if (this.G) {
                }
            }
            if (i == 0) {
                mpVar = this.F;
                if (cf4Var2.C == null) {
                    zH = false;
                } else {
                    str = fVar.B;
                    if (p70.q.H(str, "content_block_delta")) {
                        d72VarD = mp.D(fVar.D);
                        if (d72VarD == null) {
                            zH = false;
                        } else {
                            iOrdinal = d72VarD.ordinal();
                            if (iOrdinal != 0) {
                                Integer num9 = fVar.C;
                                cf4.c cVar7 = fVar.D;
                                zH = mpVar.H(num9, cVar7 != null ? cVar7.C : null);
                            } else if (iOrdinal == 2) {
                                zH = true;
                            } else {
                                zH = false;
                            }
                        }
                    } else {
                        if (p70.q.H(str, "content_block_start")) {
                        }
                        zH = false;
                    }
                }
                if (zH) {
                    this.H = false;
                    q1Var2 = this.D;
                    d76Var = d76.CH;
                    g8Var.CF = cf4Var2;
                    g8Var.CG = jB;
                    g8Var.CH = i;
                    g8Var.CL = (byte) 3;
                    if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                    }
                }
            }
            if (i == 0) {
                mpVar2 = this.F;
                if (cf4Var2.C == null) {
                    d72VarD2 = null;
                } else {
                    iHashCode = str2.hashCode();
                    if (iHashCode != -1214396886) {
                        if (iHashCode != 1521756864) {
                            if (iHashCode == 1536045930) {
                                mpVar2.G = true;
                            }
                        } else if (!str2.equals("content_block_delta")) {
                        }
                        d72VarD2 = null;
                    } else {
                        if (str2.equals("message_start")) {
                            mpVar2.G = true;
                        }
                        d72VarD2 = null;
                    }
                }
                if (d72VarD2 != null) {
                    q1Var3 = this.D;
                    d73Var = new d73(d72VarD2);
                    g8Var.CF = cf4Var2;
                    g8Var.CG = jB;
                    g8Var.CH = i;
                    g8Var.CL = (byte) 4;
                    if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                    }
                }
                mpVar3 = this.F;
                linkedHashMap = mpVar3.D;
                zF = false;
                if (cf4Var2.C == null) {
                    switch (str4.hashCode()) {
                        case -1286099654:
                            if (str4.equals("message_stop")) {
                                mpVar3.C = true;
                                zF = mpVar3.F();
                            }
                            break;
                        case -1214396886:
                            if (str4.equals("message_start")) {
                                zF = mpVar3.F();
                                linkedHashMap.clear();
                                cf4.d dVar3 = fVar3.G;
                                mpVar3.B = dVar3 != null ? dVar3.B : null;
                                mpVar3.C = false;
                            }
                            break;
                        case 108985822:
                            if (str4.equals("content_block_restated")) {
                                if (!p70.q.H(bVar2.B, "text")) {
                                    bVar2 = null;
                                }
                                if (bVar2 != null) {
                                    if (!str5.equals(mpVar3.B)) {
                                        mpVar3.C(true);
                                    }
                                    mpVar3.B = str5;
                                    if (p70.q.H(bVar2.B, "text")) {
                                        str6 = bVar2.C;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        linkedHashMap.put(num, new StringBuilder(str6));
                                    }
                                    zF = mpVar3.F();
                                }
                            }
                            break;
                        case 1521756864:
                            if (str4.equals("content_block_delta")) {
                                iIntValue = num2.intValue();
                                cVar = fVar3.D;
                                if (cVar != null) {
                                    zF = mpVar3.B(iIntValue, cVar.C);
                                }
                            }
                            break;
                        case 1536045930:
                            if (str4.equals("content_block_start")) {
                                iIntValue2 = num3.intValue();
                                bVar3 = fVar3.F;
                                if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                    zF = mpVar3.B(iIntValue2, bVar3.C);
                                }
                            }
                            break;
                    }
                }
                if (zF) {
                    this.L = true;
                }
                if (this.L) {
                    cf4.f fVar7 = cf4Var2.F;
                    if (fVar7 != null) {
                    }
                    if (str3 == null) {
                        g8Var.CF = null;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 5;
                        if (C(g8Var) == bVar4) {
                        }
                    } else {
                        g8Var.CF = null;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 5;
                        if (C(g8Var) == bVar4) {
                        }
                    }
                }
            }
            return b2Var;
        }
        this.F.F.clear();
        String str7 = cf4Var2.D;
        if (str7 == null || str7.length() <= 0) {
            str7 = null;
        }
        if (str7 != null) {
            this.K = false;
            this.H = true;
            this.J = str7;
        } else if (this.K) {
            this.H = false;
        }
        this.G = false;
        if (str7 != null) {
            q1 q1Var4 = this.D;
            d75 d75Var = new d75(str7);
            g8Var.CF = cf4Var2;
            g8Var.CG = jB;
            g8Var.CL = (byte) 1;
            if (q1Var4.invoke(d75Var, g8Var) != bVar4) {
                l = cf4Var2.G;
                if (l == null) {
                    if (!((l6) this.C.CF).C0) {
                        if (this.G) {
                        }
                    }
                    if (i == 0) {
                        mpVar = this.F;
                        if (cf4Var2.C == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num10 = fVar.C;
                                        cf4.c cVar8 = fVar.D;
                                        zH = mpVar.H(num10, cVar8 != null ? cVar8.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else {
                                if (p70.q.H(str, "content_block_start")) {
                                }
                                zH = false;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                        mpVar3 = this.F;
                        linkedHashMap = mpVar3.D;
                        zF = false;
                        if (cf4Var2.C == null) {
                            switch (str4.hashCode()) {
                                case -1286099654:
                                    if (str4.equals("message_stop")) {
                                        mpVar3.C = true;
                                        zF = mpVar3.F();
                                    }
                                    break;
                                case -1214396886:
                                    if (str4.equals("message_start")) {
                                        zF = mpVar3.F();
                                        linkedHashMap.clear();
                                        cf4.d dVar4 = fVar3.G;
                                        mpVar3.B = dVar4 != null ? dVar4.B : null;
                                        mpVar3.C = false;
                                    }
                                    break;
                                case 108985822:
                                    if (str4.equals("content_block_restated")) {
                                        if (!p70.q.H(bVar2.B, "text")) {
                                            bVar2 = null;
                                        }
                                        if (bVar2 != null) {
                                            if (!str5.equals(mpVar3.B)) {
                                                mpVar3.C(true);
                                            }
                                            mpVar3.B = str5;
                                            if (p70.q.H(bVar2.B, "text")) {
                                                str6 = bVar2.C;
                                                if (str6 == null) {
                                                    str6 = "";
                                                }
                                                linkedHashMap.put(num, new StringBuilder(str6));
                                            }
                                            zF = mpVar3.F();
                                        }
                                    }
                                    break;
                                case 1521756864:
                                    if (str4.equals("content_block_delta")) {
                                        iIntValue = num2.intValue();
                                        cVar = fVar3.D;
                                        if (cVar != null) {
                                            zF = mpVar3.B(iIntValue, cVar.C);
                                        }
                                    }
                                    break;
                                case 1536045930:
                                    if (str4.equals("content_block_start")) {
                                        iIntValue2 = num3.intValue();
                                        bVar3 = fVar3.F;
                                        if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                            zF = mpVar3.B(iIntValue2, bVar3.C);
                                        }
                                    }
                                    break;
                            }
                        }
                        if (zF) {
                            this.L = true;
                        }
                        if (this.L) {
                            cf4.f fVar8 = cf4Var2.F;
                            if (fVar8 != null) {
                            }
                            if (str3 == null) {
                                g8Var.CF = null;
                                g8Var.CG = jB;
                                g8Var.CH = i;
                                g8Var.CL = (byte) 5;
                                if (C(g8Var) == bVar4) {
                                }
                            } else {
                                g8Var.CF = null;
                                g8Var.CG = jB;
                                g8Var.CH = i;
                                g8Var.CL = (byte) 5;
                                if (C(g8Var) == bVar4) {
                                }
                            }
                        }
                    }
                    return b2Var;
                }
                if (((l6) this.C.CF).C0) {
                    l = null;
                }
                if (l == null) {
                    if (!((l6) this.C.CF).C0) {
                        if (this.G) {
                        }
                    }
                    if (i == 0) {
                        mpVar = this.F;
                        if (cf4Var2.C == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num11 = fVar.C;
                                        cf4.c cVar9 = fVar.D;
                                        zH = mpVar.H(num11, cVar9 != null ? cVar9.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else {
                                if (p70.q.H(str, "content_block_start")) {
                                }
                                zH = false;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                        mpVar3 = this.F;
                        linkedHashMap = mpVar3.D;
                        zF = false;
                        if (cf4Var2.C == null) {
                            switch (str4.hashCode()) {
                                case -1286099654:
                                    if (str4.equals("message_stop")) {
                                        mpVar3.C = true;
                                        zF = mpVar3.F();
                                    }
                                    break;
                                case -1214396886:
                                    if (str4.equals("message_start")) {
                                        zF = mpVar3.F();
                                        linkedHashMap.clear();
                                        cf4.d dVar5 = fVar3.G;
                                        mpVar3.B = dVar5 != null ? dVar5.B : null;
                                        mpVar3.C = false;
                                    }
                                    break;
                                case 108985822:
                                    if (str4.equals("content_block_restated")) {
                                        if (!p70.q.H(bVar2.B, "text")) {
                                            bVar2 = null;
                                        }
                                        if (bVar2 != null) {
                                            if (!str5.equals(mpVar3.B)) {
                                                mpVar3.C(true);
                                            }
                                            mpVar3.B = str5;
                                            if (p70.q.H(bVar2.B, "text")) {
                                                str6 = bVar2.C;
                                                if (str6 == null) {
                                                    str6 = "";
                                                }
                                                linkedHashMap.put(num, new StringBuilder(str6));
                                            }
                                            zF = mpVar3.F();
                                        }
                                    }
                                    break;
                                case 1521756864:
                                    if (str4.equals("content_block_delta")) {
                                        iIntValue = num2.intValue();
                                        cVar = fVar3.D;
                                        if (cVar != null) {
                                            zF = mpVar3.B(iIntValue, cVar.C);
                                        }
                                    }
                                    break;
                                case 1536045930:
                                    if (str4.equals("content_block_start")) {
                                        iIntValue2 = num3.intValue();
                                        bVar3 = fVar3.F;
                                        if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                            zF = mpVar3.B(iIntValue2, bVar3.C);
                                        }
                                    }
                                    break;
                            }
                        }
                        if (zF) {
                            this.L = true;
                        }
                        if (this.L) {
                            cf4.f fVar9 = cf4Var2.F;
                            if (fVar9 != null) {
                            }
                            if (str3 == null) {
                                g8Var.CF = null;
                                g8Var.CG = jB;
                                g8Var.CH = i;
                                g8Var.CL = (byte) 5;
                                if (C(g8Var) == bVar4) {
                                }
                            } else {
                                g8Var.CF = null;
                                g8Var.CG = jB;
                                g8Var.CH = i;
                                g8Var.CL = (byte) 5;
                                if (C(g8Var) == bVar4) {
                                }
                            }
                        }
                    }
                    return b2Var;
                }
                long jLongValue2 = l.longValue();
                q1Var = this.D;
                db0Var = new db0(jLongValue2);
                g8Var.CF = cf4Var2;
                g8Var.CG = jB;
                g8Var.CL = (byte) 2;
                if (q1Var.invoke(db0Var, g8Var) != bVar4) {
                    if (!((l6) this.C.CF).C0) {
                        if (this.G) {
                        }
                    }
                    if (i == 0) {
                        mpVar = this.F;
                        if (cf4Var2.C == null) {
                            zH = false;
                        } else {
                            str = fVar.B;
                            if (p70.q.H(str, "content_block_delta")) {
                                d72VarD = mp.D(fVar.D);
                                if (d72VarD == null) {
                                    zH = false;
                                } else {
                                    iOrdinal = d72VarD.ordinal();
                                    if (iOrdinal != 0) {
                                        Integer num12 = fVar.C;
                                        cf4.c cVar10 = fVar.D;
                                        zH = mpVar.H(num12, cVar10 != null ? cVar10.C : null);
                                    } else if (iOrdinal == 2) {
                                        zH = true;
                                    } else {
                                        zH = false;
                                    }
                                }
                            } else {
                                if (p70.q.H(str, "content_block_start")) {
                                }
                                zH = false;
                            }
                        }
                        if (zH) {
                            this.H = false;
                            q1Var2 = this.D;
                            d76Var = d76.CH;
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 3;
                            if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                            }
                        }
                    }
                    if (i == 0) {
                        mpVar2 = this.F;
                        if (cf4Var2.C == null) {
                            d72VarD2 = null;
                        } else {
                            iHashCode = str2.hashCode();
                            if (iHashCode != -1214396886) {
                                if (iHashCode != 1521756864) {
                                    if (iHashCode == 1536045930) {
                                        mpVar2.G = true;
                                    }
                                } else if (!str2.equals("content_block_delta")) {
                                }
                                d72VarD2 = null;
                            } else {
                                if (str2.equals("message_start")) {
                                    mpVar2.G = true;
                                }
                                d72VarD2 = null;
                            }
                        }
                        if (d72VarD2 != null) {
                            q1Var3 = this.D;
                            d73Var = new d73(d72VarD2);
                            g8Var.CF = cf4Var2;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 4;
                            if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                            }
                        }
                        mpVar3 = this.F;
                        linkedHashMap = mpVar3.D;
                        zF = false;
                        if (cf4Var2.C == null) {
                            switch (str4.hashCode()) {
                                case -1286099654:
                                    if (str4.equals("message_stop")) {
                                        mpVar3.C = true;
                                        zF = mpVar3.F();
                                    }
                                    break;
                                case -1214396886:
                                    if (str4.equals("message_start")) {
                                        zF = mpVar3.F();
                                        linkedHashMap.clear();
                                        cf4.d dVar6 = fVar3.G;
                                        mpVar3.B = dVar6 != null ? dVar6.B : null;
                                        mpVar3.C = false;
                                    }
                                    break;
                                case 108985822:
                                    if (str4.equals("content_block_restated")) {
                                        if (!p70.q.H(bVar2.B, "text")) {
                                            bVar2 = null;
                                        }
                                        if (bVar2 != null) {
                                            if (!str5.equals(mpVar3.B)) {
                                                mpVar3.C(true);
                                            }
                                            mpVar3.B = str5;
                                            if (p70.q.H(bVar2.B, "text")) {
                                                str6 = bVar2.C;
                                                if (str6 == null) {
                                                    str6 = "";
                                                }
                                                linkedHashMap.put(num, new StringBuilder(str6));
                                            }
                                            zF = mpVar3.F();
                                        }
                                    }
                                    break;
                                case 1521756864:
                                    if (str4.equals("content_block_delta")) {
                                        iIntValue = num2.intValue();
                                        cVar = fVar3.D;
                                        if (cVar != null) {
                                            zF = mpVar3.B(iIntValue, cVar.C);
                                        }
                                    }
                                    break;
                                case 1536045930:
                                    if (str4.equals("content_block_start")) {
                                        iIntValue2 = num3.intValue();
                                        bVar3 = fVar3.F;
                                        if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                            zF = mpVar3.B(iIntValue2, bVar3.C);
                                        }
                                    }
                                    break;
                            }
                        }
                        if (zF) {
                            this.L = true;
                        }
                        if (this.L) {
                            cf4.f fVar10 = cf4Var2.F;
                            if (fVar10 != null) {
                            }
                            if (str3 == null) {
                                g8Var.CF = null;
                                g8Var.CG = jB;
                                g8Var.CH = i;
                                g8Var.CL = (byte) 5;
                                if (C(g8Var) == bVar4) {
                                }
                            } else {
                                g8Var.CF = null;
                                g8Var.CG = jB;
                                g8Var.CH = i;
                                g8Var.CL = (byte) 5;
                                if (C(g8Var) == bVar4) {
                                }
                            }
                        }
                    }
                    return b2Var;
                }
            }
        } else {
            l = cf4Var2.G;
            if (l == null) {
                if (!((l6) this.C.CF).C0) {
                    if (this.G) {
                    }
                }
                if (i == 0) {
                    mpVar = this.F;
                    if (cf4Var2.C == null) {
                        zH = false;
                    } else {
                        str = fVar.B;
                        if (p70.q.H(str, "content_block_delta")) {
                            d72VarD = mp.D(fVar.D);
                            if (d72VarD == null) {
                                zH = false;
                            } else {
                                iOrdinal = d72VarD.ordinal();
                                if (iOrdinal != 0) {
                                    Integer num13 = fVar.C;
                                    cf4.c cVar11 = fVar.D;
                                    zH = mpVar.H(num13, cVar11 != null ? cVar11.C : null);
                                } else if (iOrdinal == 2) {
                                    zH = true;
                                } else {
                                    zH = false;
                                }
                            }
                        } else {
                            if (p70.q.H(str, "content_block_start")) {
                            }
                            zH = false;
                        }
                    }
                    if (zH) {
                        this.H = false;
                        q1Var2 = this.D;
                        d76Var = d76.CH;
                        g8Var.CF = cf4Var2;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 3;
                        if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                        }
                    }
                }
                if (i == 0) {
                    mpVar2 = this.F;
                    if (cf4Var2.C == null) {
                        d72VarD2 = null;
                    } else {
                        iHashCode = str2.hashCode();
                        if (iHashCode != -1214396886) {
                            if (iHashCode != 1521756864) {
                                if (iHashCode == 1536045930) {
                                    mpVar2.G = true;
                                }
                            } else if (!str2.equals("content_block_delta")) {
                            }
                            d72VarD2 = null;
                        } else {
                            if (str2.equals("message_start")) {
                                mpVar2.G = true;
                            }
                            d72VarD2 = null;
                        }
                    }
                    if (d72VarD2 != null) {
                        q1Var3 = this.D;
                        d73Var = new d73(d72VarD2);
                        g8Var.CF = cf4Var2;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 4;
                        if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                        }
                    }
                    mpVar3 = this.F;
                    linkedHashMap = mpVar3.D;
                    zF = false;
                    if (cf4Var2.C == null) {
                        switch (str4.hashCode()) {
                            case -1286099654:
                                if (str4.equals("message_stop")) {
                                    mpVar3.C = true;
                                    zF = mpVar3.F();
                                }
                                break;
                            case -1214396886:
                                if (str4.equals("message_start")) {
                                    zF = mpVar3.F();
                                    linkedHashMap.clear();
                                    cf4.d dVar7 = fVar3.G;
                                    mpVar3.B = dVar7 != null ? dVar7.B : null;
                                    mpVar3.C = false;
                                }
                                break;
                            case 108985822:
                                if (str4.equals("content_block_restated")) {
                                    if (!p70.q.H(bVar2.B, "text")) {
                                        bVar2 = null;
                                    }
                                    if (bVar2 != null) {
                                        if (!str5.equals(mpVar3.B)) {
                                            mpVar3.C(true);
                                        }
                                        mpVar3.B = str5;
                                        if (p70.q.H(bVar2.B, "text")) {
                                            str6 = bVar2.C;
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            linkedHashMap.put(num, new StringBuilder(str6));
                                        }
                                        zF = mpVar3.F();
                                    }
                                }
                                break;
                            case 1521756864:
                                if (str4.equals("content_block_delta")) {
                                    iIntValue = num2.intValue();
                                    cVar = fVar3.D;
                                    if (cVar != null) {
                                        zF = mpVar3.B(iIntValue, cVar.C);
                                    }
                                }
                                break;
                            case 1536045930:
                                if (str4.equals("content_block_start")) {
                                    iIntValue2 = num3.intValue();
                                    bVar3 = fVar3.F;
                                    if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                        zF = mpVar3.B(iIntValue2, bVar3.C);
                                    }
                                }
                                break;
                        }
                    }
                    if (zF) {
                        this.L = true;
                    }
                    if (this.L) {
                        cf4.f fVar11 = cf4Var2.F;
                        if (fVar11 != null) {
                        }
                        if (str3 == null) {
                            g8Var.CF = null;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 5;
                            if (C(g8Var) == bVar4) {
                            }
                        } else {
                            g8Var.CF = null;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 5;
                            if (C(g8Var) == bVar4) {
                            }
                        }
                    }
                }
                return b2Var;
            }
            if (((l6) this.C.CF).C0) {
                l = null;
            }
            if (l == null) {
                if (!((l6) this.C.CF).C0) {
                    if (this.G) {
                    }
                }
                if (i == 0) {
                    mpVar = this.F;
                    if (cf4Var2.C == null) {
                        zH = false;
                    } else {
                        str = fVar.B;
                        if (p70.q.H(str, "content_block_delta")) {
                            d72VarD = mp.D(fVar.D);
                            if (d72VarD == null) {
                                zH = false;
                            } else {
                                iOrdinal = d72VarD.ordinal();
                                if (iOrdinal != 0) {
                                    Integer num14 = fVar.C;
                                    cf4.c cVar12 = fVar.D;
                                    zH = mpVar.H(num14, cVar12 != null ? cVar12.C : null);
                                } else if (iOrdinal == 2) {
                                    zH = true;
                                } else {
                                    zH = false;
                                }
                            }
                        } else {
                            if (p70.q.H(str, "content_block_start")) {
                            }
                            zH = false;
                        }
                    }
                    if (zH) {
                        this.H = false;
                        q1Var2 = this.D;
                        d76Var = d76.CH;
                        g8Var.CF = cf4Var2;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 3;
                        if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                        }
                    }
                }
                if (i == 0) {
                    mpVar2 = this.F;
                    if (cf4Var2.C == null) {
                        d72VarD2 = null;
                    } else {
                        iHashCode = str2.hashCode();
                        if (iHashCode != -1214396886) {
                            if (iHashCode != 1521756864) {
                                if (iHashCode == 1536045930) {
                                    mpVar2.G = true;
                                }
                            } else if (!str2.equals("content_block_delta")) {
                            }
                            d72VarD2 = null;
                        } else {
                            if (str2.equals("message_start")) {
                                mpVar2.G = true;
                            }
                            d72VarD2 = null;
                        }
                    }
                    if (d72VarD2 != null) {
                        q1Var3 = this.D;
                        d73Var = new d73(d72VarD2);
                        g8Var.CF = cf4Var2;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 4;
                        if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                        }
                    }
                    mpVar3 = this.F;
                    linkedHashMap = mpVar3.D;
                    zF = false;
                    if (cf4Var2.C == null) {
                        switch (str4.hashCode()) {
                            case -1286099654:
                                if (str4.equals("message_stop")) {
                                    mpVar3.C = true;
                                    zF = mpVar3.F();
                                }
                                break;
                            case -1214396886:
                                if (str4.equals("message_start")) {
                                    zF = mpVar3.F();
                                    linkedHashMap.clear();
                                    cf4.d dVar8 = fVar3.G;
                                    mpVar3.B = dVar8 != null ? dVar8.B : null;
                                    mpVar3.C = false;
                                }
                                break;
                            case 108985822:
                                if (str4.equals("content_block_restated")) {
                                    if (!p70.q.H(bVar2.B, "text")) {
                                        bVar2 = null;
                                    }
                                    if (bVar2 != null) {
                                        if (!str5.equals(mpVar3.B)) {
                                            mpVar3.C(true);
                                        }
                                        mpVar3.B = str5;
                                        if (p70.q.H(bVar2.B, "text")) {
                                            str6 = bVar2.C;
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            linkedHashMap.put(num, new StringBuilder(str6));
                                        }
                                        zF = mpVar3.F();
                                    }
                                }
                                break;
                            case 1521756864:
                                if (str4.equals("content_block_delta")) {
                                    iIntValue = num2.intValue();
                                    cVar = fVar3.D;
                                    if (cVar != null) {
                                        zF = mpVar3.B(iIntValue, cVar.C);
                                    }
                                }
                                break;
                            case 1536045930:
                                if (str4.equals("content_block_start")) {
                                    iIntValue2 = num3.intValue();
                                    bVar3 = fVar3.F;
                                    if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                        zF = mpVar3.B(iIntValue2, bVar3.C);
                                    }
                                }
                                break;
                        }
                    }
                    if (zF) {
                        this.L = true;
                    }
                    if (this.L) {
                        cf4.f fVar12 = cf4Var2.F;
                        if (fVar12 != null) {
                        }
                        if (str3 == null) {
                            g8Var.CF = null;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 5;
                            if (C(g8Var) == bVar4) {
                            }
                        } else {
                            g8Var.CF = null;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 5;
                            if (C(g8Var) == bVar4) {
                            }
                        }
                    }
                }
                return b2Var;
            }
            long jLongValue3 = l.longValue();
            q1Var = this.D;
            db0Var = new db0(jLongValue3);
            g8Var.CF = cf4Var2;
            g8Var.CG = jB;
            g8Var.CL = (byte) 2;
            if (q1Var.invoke(db0Var, g8Var) != bVar4) {
                if (!((l6) this.C.CF).C0) {
                    if (this.G) {
                    }
                }
                if (i == 0) {
                    mpVar = this.F;
                    if (cf4Var2.C == null) {
                        zH = false;
                    } else {
                        str = fVar.B;
                        if (p70.q.H(str, "content_block_delta")) {
                            d72VarD = mp.D(fVar.D);
                            if (d72VarD == null) {
                                zH = false;
                            } else {
                                iOrdinal = d72VarD.ordinal();
                                if (iOrdinal != 0) {
                                    Integer num15 = fVar.C;
                                    cf4.c cVar13 = fVar.D;
                                    zH = mpVar.H(num15, cVar13 != null ? cVar13.C : null);
                                } else if (iOrdinal == 2) {
                                    zH = true;
                                } else {
                                    zH = false;
                                }
                            }
                        } else {
                            if (p70.q.H(str, "content_block_start")) {
                            }
                            zH = false;
                        }
                    }
                    if (zH) {
                        this.H = false;
                        q1Var2 = this.D;
                        d76Var = d76.CH;
                        g8Var.CF = cf4Var2;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 3;
                        if (q1Var2.invoke(d76Var, g8Var) != bVar4) {
                        }
                    }
                }
                if (i == 0) {
                    mpVar2 = this.F;
                    if (cf4Var2.C == null) {
                        d72VarD2 = null;
                    } else {
                        iHashCode = str2.hashCode();
                        if (iHashCode != -1214396886) {
                            if (iHashCode != 1521756864) {
                                if (iHashCode == 1536045930) {
                                    mpVar2.G = true;
                                }
                            } else if (!str2.equals("content_block_delta")) {
                            }
                            d72VarD2 = null;
                        } else {
                            if (str2.equals("message_start")) {
                                mpVar2.G = true;
                            }
                            d72VarD2 = null;
                        }
                    }
                    if (d72VarD2 != null) {
                        q1Var3 = this.D;
                        d73Var = new d73(d72VarD2);
                        g8Var.CF = cf4Var2;
                        g8Var.CG = jB;
                        g8Var.CH = i;
                        g8Var.CL = (byte) 4;
                        if (q1Var3.invoke(d73Var, g8Var) != bVar4) {
                        }
                    }
                    mpVar3 = this.F;
                    linkedHashMap = mpVar3.D;
                    zF = false;
                    if (cf4Var2.C == null) {
                        switch (str4.hashCode()) {
                            case -1286099654:
                                if (str4.equals("message_stop")) {
                                    mpVar3.C = true;
                                    zF = mpVar3.F();
                                }
                                break;
                            case -1214396886:
                                if (str4.equals("message_start")) {
                                    zF = mpVar3.F();
                                    linkedHashMap.clear();
                                    cf4.d dVar9 = fVar3.G;
                                    mpVar3.B = dVar9 != null ? dVar9.B : null;
                                    mpVar3.C = false;
                                }
                                break;
                            case 108985822:
                                if (str4.equals("content_block_restated")) {
                                    if (!p70.q.H(bVar2.B, "text")) {
                                        bVar2 = null;
                                    }
                                    if (bVar2 != null) {
                                        if (!str5.equals(mpVar3.B)) {
                                            mpVar3.C(true);
                                        }
                                        mpVar3.B = str5;
                                        if (p70.q.H(bVar2.B, "text")) {
                                            str6 = bVar2.C;
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            linkedHashMap.put(num, new StringBuilder(str6));
                                        }
                                        zF = mpVar3.F();
                                    }
                                }
                                break;
                            case 1521756864:
                                if (str4.equals("content_block_delta")) {
                                    iIntValue = num2.intValue();
                                    cVar = fVar3.D;
                                    if (cVar != null) {
                                        zF = mpVar3.B(iIntValue, cVar.C);
                                    }
                                }
                                break;
                            case 1536045930:
                                if (str4.equals("content_block_start")) {
                                    iIntValue2 = num3.intValue();
                                    bVar3 = fVar3.F;
                                    if (p70.q.H(bVar3 != null ? bVar3.B : null, "text")) {
                                        zF = mpVar3.B(iIntValue2, bVar3.C);
                                    }
                                }
                                break;
                        }
                    }
                    if (zF) {
                        this.L = true;
                    }
                    if (this.L) {
                        cf4.f fVar13 = cf4Var2.F;
                        if (fVar13 != null) {
                        }
                        if (str3 == null) {
                            g8Var.CF = null;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 5;
                            if (C(g8Var) == bVar4) {
                            }
                        } else {
                            g8Var.CF = null;
                            g8Var.CG = jB;
                            g8Var.CH = i;
                            g8Var.CL = (byte) 5;
                            if (C(g8Var) == bVar4) {
                            }
                        }
                    }
                }
                return b2Var;
            }
        }
        return bVar4;
    }

    public final Object C(p58.f fVar) {
        this.L = false;
        this.M = new Long(this.B.B());
        Object objInvoke = this.D.invoke(new d77(this.F.K()), fVar);
        return objInvoke == p59.b.CF ? objInvoke : p51.b2.B;
    }

    public final Object D(i87.j jVar) {
        Object obj = jVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (!jVar.CH && this.F.C(true)) {
            jVar.CH = true;
            if (C(jVar) == bVar) {
                return bVar;
            }
        }
        ((l6) this.C.CF).C0 = false;
        ((l6) this.C.CF).C1 = false;
        this.G = false;
        this.H = false;
        this.J = null;
        this.K = false;
        return p51.b2.B;
    }
}
