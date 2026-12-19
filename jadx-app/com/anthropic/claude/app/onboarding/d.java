package com.anthropic.claude.app.onboarding;

import c72.bk;
import c78.g9;
import p70.b2;
import p90.bd;
import p92.p;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends g51.g implements p69.j {
    public b2 CJ;
    public p CK;
    public bk CL;
    public bd CM;
    public g9 CN;
    public d27.g CP;
    public d27.g JX;
    public d27.g JZ;
    public f K0;
    public int K1;
    public int K2;
    public byte K3;
    public final /* synthetic */ f K4;
    public final /* synthetic */ OnboardingPage K5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, OnboardingPage onboardingPage) {
        super(2, null);
        this.K4 = fVar;
        this.K5 = onboardingPage;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e3 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:103:0x020f A[PHI: r4 r10 r11 r12 r13 r14 r15 r51
      0x020f: PHI (r4v3 c78.g9) = (r4v2 c78.g9), (r4v4 c78.g9) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r10v8 p90.bd) = (r10v5 p90.bd), (r10v9 p90.bd) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r11v8 c72.bk) = (r11v5 c72.bk), (r11v9 c72.bk) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r12v8 ??) = (r12v47 ??), (r12v48 ??) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r13v6 p70.b2) = (r13v3 p70.b2), (r13v7 p70.b2) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r14v8 ??) = (r14v37 ??), (r14v38 ??) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r15v4 int) = (r15v2 int), (r15v5 int) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]
      0x020f: PHI (r51v1 d27.g) = (r51v0 d27.g), (r51v3 d27.g) binds: [B:99:0x01e1, B:102:0x020b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x0213 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:107:0x021c A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:114:0x024c A[Catch: all -> 0x014c, PHI: r4 r6 r10 r11 r12 r13 r14 r15 r51
      0x024c: PHI (r4v6 c78.g9) = (r4v3 c78.g9), (r4v3 c78.g9), (r4v7 c78.g9) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r6v5 d27.g) = (r6v2 d27.g), (r6v3 d27.g), (r6v7 d27.g) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r10v11 p90.bd) = (r10v8 p90.bd), (r10v8 p90.bd), (r10v12 p90.bd) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r11v11 c72.bk) = (r11v8 c72.bk), (r11v8 c72.bk), (r11v12 c72.bk) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r12v11 ??) = (r12v42 ??), (r12v43 ??), (r12v44 ??) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r13v9 p70.b2) = (r13v6 p70.b2), (r13v6 p70.b2), (r13v10 p70.b2) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r14v11 ??) = (r14v32 ??), (r14v33 ??), (r14v34 ??) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r15v7 int) = (r15v4 int), (r15v4 int), (r15v8 int) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r51v4 d27.g) = (r51v1 d27.g), (r51v1 d27.g), (r51v5 d27.g) binds: [B:104:0x0211, B:106:0x021a, B:110:0x0246] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0251 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0257  */
    /* JADX WARN: Code duplicated, block: B:120:0x025a A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02a1 A[PHI: r4 r6 r7 r10 r11 r12 r13 r14 r15 r51
      0x02a1: PHI (r4v9 c78.g9) = (r4v6 c78.g9), (r4v6 c78.g9), (r4v12 c78.g9) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r6v8 d27.g) = (r6v5 d27.g), (r6v5 d27.g), (r6v11 d27.g) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r7v4 d27.g) = (r7v1 d27.g), (r7v3 d27.g), (r7v6 d27.g) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r10v14 p90.bd) = (r10v11 p90.bd), (r10v11 p90.bd), (r10v15 p90.bd) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r11v14 c72.bk) = (r11v11 c72.bk), (r11v11 c72.bk), (r11v15 c72.bk) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r12v14 ??) = (r12v37 ??), (r12v38 ??), (r12v39 ??) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r13v12 p70.b2) = (r13v9 p70.b2), (r13v9 p70.b2), (r13v13 p70.b2) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r14v14 ??) = (r14v27 ??), (r14v28 ??), (r14v29 ??) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r15v10 int) = (r15v7 int), (r15v7 int), (r15v11 int) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]
      0x02a1: PHI (r51v7 d27.g) = (r51v4 d27.g), (r51v4 d27.g), (r51v8 d27.g) binds: [B:115:0x024f, B:126:0x0270, B:129:0x029e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x02a4 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02a9 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x02b4 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02bb A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02c3 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02cb A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0315 A[Catch: all -> 0x0301, TryCatch #1 {all -> 0x0301, blocks: (B:193:0x03f3, B:206:0x0409, B:208:0x040d, B:209:0x0415, B:153:0x02e7, B:160:0x030a, B:162:0x0315, B:163:0x0317, B:166:0x035b, B:169:0x0361, B:171:0x0369, B:172:0x036e), top: B:232:0x02e7 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x035f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x0398 A[DONT_INVERT, PHI: r4 r7 r10 r11 r12 r13 r14 r15
      0x0398: PHI (r4v14 ??) = (r4v11 ??), (r4v20 ??) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r7v7 d27.g) = (r7v4 d27.g), (r7v8 d27.g) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r10v17 p90.bd) = (r10v14 p90.bd), (r10v18 p90.bd) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r11v17 c72.bk) = (r11v14 c72.bk), (r11v18 c72.bk) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r12v17 ??) = (r12v33 ??), (r12v34 ??) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r13v15 p70.b2) = (r13v12 p70.b2), (r13v16 p70.b2) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r14v17 ??) = (r14v23 ??), (r14v24 ??) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x0398: PHI (r15v13 int) = (r15v10 int), (r15v14 int) binds: [B:174:0x0396, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x03f8 A[Catch: all -> 0x0439, TRY_ENTER, TryCatch #16 {all -> 0x0439, blocks: (B:196:0x03f8, B:198:0x03fd, B:165:0x0357), top: B:261:0x0357 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x03fd A[Catch: all -> 0x0439, TRY_LEAVE, TryCatch #16 {all -> 0x0439, blocks: (B:196:0x03f8, B:198:0x03fd, B:165:0x0357), top: B:261:0x0357 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0402  */
    /* JADX WARN: Code duplicated, block: B:204:0x0406 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0408  */
    /* JADX WARN: Code duplicated, block: B:208:0x040d A[Catch: all -> 0x0301, TryCatch #1 {all -> 0x0301, blocks: (B:193:0x03f3, B:206:0x0409, B:208:0x040d, B:209:0x0415, B:153:0x02e7, B:160:0x030a, B:162:0x0315, B:163:0x0317, B:166:0x035b, B:169:0x0361, B:171:0x0369, B:172:0x036e), top: B:232:0x02e7 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0427  */
    /* JADX WARN: Code duplicated, block: B:215:0x0433 A[Catch: all -> 0x014c, TRY_ENTER, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:223:0x043f A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0455  */
    /* JADX WARN: Code duplicated, block: B:234:0x039a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x02d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x03c7 A[EXC_TOP_SPLITTER, PHI: r3 r4 r7 r10 r11 r12 r13 r14 r15
      0x03c7: PHI (r3v41 java.lang.Object) = (r3v40 java.lang.Object), (r3v0 java.lang.Object) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r4v16 ??) = (r4v18 ??), (r4v19 ??) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r7v9 d27.g) = (r7v7 d27.g), (r7v10 d27.g) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r10v19 p90.bd) = (r10v17 p90.bd), (r10v20 p90.bd) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r11v19 c72.bk) = (r11v17 c72.bk), (r11v20 c72.bk) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r12v19 ??) = (r12v31 ??), (r12v32 ??) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r13v17 p70.b2) = (r13v15 p70.b2), (r13v18 p70.b2) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r14v19 ??) = (r14v21 ??), (r14v22 ??) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x03c7: PHI (r15v15 int) = (r15v13 int), (r15v16 int) binds: [B:184:0x03c5, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x03a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011c A[Catch: all -> 0x0127, TryCatch #6 {all -> 0x0127, blocks: (B:49:0x0114, B:52:0x011c, B:55:0x012a, B:47:0x0101), top: B:242:0x0101 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x014f A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0155 A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:82:0x019e A[Catch: all -> 0x014c, PHI: r10 r11 r12 r13 r14
      0x019e: PHI (r10v5 p90.bd) = (r10v3 p90.bd), (r10v6 p90.bd) binds: [B:70:0x015b, B:74:0x017b] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r11v5 c72.bk) = (r11v3 c72.bk), (r11v6 c72.bk) binds: [B:70:0x015b, B:74:0x017b] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r12v5 ??) = (r12v3 ??), (r12v6 ??) binds: [B:70:0x015b, B:74:0x017b] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r13v3 p70.b2) = (r13v1 p70.b2), (r13v4 p70.b2) binds: [B:70:0x015b, B:74:0x017b] A[DONT_GENERATE, DONT_INLINE]
      0x019e: PHI (r14v5 ??) = (r14v3 ??), (r14v6 ??) binds: [B:70:0x015b, B:74:0x017b] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:86:0x01af A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc A[Catch: all -> 0x014c, TryCatch #11 {all -> 0x014c, blocks: (B:215:0x0433, B:216:0x0438, B:129:0x029e, B:132:0x02a4, B:134:0x02a9, B:140:0x02b4, B:142:0x02bb, B:146:0x02cb, B:147:0x02d0, B:144:0x02c3, B:223:0x043f, B:224:0x0444, B:114:0x024c, B:116:0x0251, B:120:0x025a, B:122:0x0262, B:124:0x0266, B:127:0x0272, B:102:0x020b, B:105:0x0213, B:107:0x021c, B:73:0x0177, B:76:0x017f, B:77:0x0189, B:82:0x019e, B:86:0x01af, B:89:0x01bb, B:92:0x01c3, B:94:0x01cc, B:95:0x01ce, B:100:0x01e3, B:60:0x013f, B:62:0x0147, B:71:0x015d, B:65:0x014f, B:67:0x0155), top: B:252:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0209, code lost:
    
        if (r3 != r2) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0243, code lost:
    
        if (r3 != r2) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x029c, code lost:
    
        if (r3 != r2) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03ed, code lost:
    
        if (r3.F(r52) == r2) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0175, code lost:
    
        if (r3 != r2) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v1, types: [p92.k, p92.p] */
    /* JADX WARN: Type inference failed for: r12v11, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v17, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v18, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v19, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v5, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v50 */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v6, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v7, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v8, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11, types: [int] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17, types: [int] */
    /* JADX WARN: Type inference failed for: r14v19, types: [int] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.anthropic.claude.app.onboarding.f] */
    /* JADX WARN: Type inference failed for: r4v16, types: [com.anthropic.claude.app.onboarding.f] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.anthropic.claude.app.onboarding.f, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
