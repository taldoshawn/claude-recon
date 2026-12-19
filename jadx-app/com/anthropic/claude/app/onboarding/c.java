package com.anthropic.claude.app.onboarding;

import c72.bf;
import p92.p;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends g51.g implements p69.j {
    public p CJ;
    public bf CK;
    public d51.d CL;
    public String CM;
    public d27.g CN;
    public d27.g CP;
    public int JX;
    public byte JZ;
    public final /* synthetic */ f K0;
    public final /* synthetic */ OnboardingPage K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, OnboardingPage onboardingPage) {
        super(2, null);
        this.K0 = fVar;
        this.K1 = onboardingPage;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0198 A[Catch: all -> 0x0023, PHI: r3 r4 r5 r6
      0x0198: PHI (r3v19 ??) = (r3v14 ??), (r3v20 ??) binds: [B:97:0x0154, B:101:0x0173] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r4v13 c72.bf) = (r4v9 c72.bf), (r4v14 c72.bf) binds: [B:97:0x0154, B:101:0x0173] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r5v6 ??) = (r5v4 ??), (r5v7 ??) binds: [B:97:0x0154, B:101:0x0173] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r6v4 d51.d) = (r6v1 d51.d), (r6v8 d51.d) binds: [B:97:0x0154, B:101:0x0173] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:111:0x019c A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b9 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01df A[Catch: all -> 0x0023, PHI: r3 r4 r5 r6 r7
      0x01df: PHI (r3v24 ??) = (r3v62 ??), (r3v63 ??) binds: [B:118:0x01b7, B:121:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r4v17 c72.bf) = (r4v13 c72.bf), (r4v19 c72.bf) binds: [B:118:0x01b7, B:121:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r5v9 ??) = (r5v34 ??), (r5v35 ??) binds: [B:118:0x01b7, B:121:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r6v10 java.lang.String) = (r6v7 java.lang.String), (r6v11 java.lang.String) binds: [B:118:0x01b7, B:121:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01df: PHI (r7v3 d27.g) = (r7v1 d27.g), (r7v5 d27.g) binds: [B:118:0x01b7, B:121:0x01dc] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01e4 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0202  */
    /* JADX WARN: Code duplicated, block: B:131:0x020b A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0214  */
    /* JADX WARN: Code duplicated, block: B:135:0x0217 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x023e A[Catch: all -> 0x0023, PHI: r3 r4 r5 r6 r7 r8
      0x023e: PHI (r3v29 ??) = (r3v57 ??), (r3v58 ??), (r3v59 ??) binds: [B:132:0x0212, B:134:0x0215, B:137:0x023b] A[DONT_GENERATE, DONT_INLINE]
      0x023e: PHI (r4v21 c72.bf) = (r4v17 c72.bf), (r4v17 c72.bf), (r4v23 c72.bf) binds: [B:132:0x0212, B:134:0x0215, B:137:0x023b] A[DONT_GENERATE, DONT_INLINE]
      0x023e: PHI (r5v12 ??) = (r5v29 ??), (r5v30 ??), (r5v31 ??) binds: [B:132:0x0212, B:134:0x0215, B:137:0x023b] A[DONT_GENERATE, DONT_INLINE]
      0x023e: PHI (r6v13 java.lang.String) = (r6v10 java.lang.String), (r6v10 java.lang.String), (r6v14 java.lang.String) binds: [B:132:0x0212, B:134:0x0215, B:137:0x023b] A[DONT_GENERATE, DONT_INLINE]
      0x023e: PHI (r7v6 d27.g) = (r7v3 d27.g), (r7v3 d27.g), (r7v7 d27.g) binds: [B:132:0x0212, B:134:0x0215, B:137:0x023b] A[DONT_GENERATE, DONT_INLINE]
      0x023e: PHI (r8v7 d27.g) = (r8v4 d27.g), (r8v5 d27.g), (r8v9 d27.g) binds: [B:132:0x0212, B:134:0x0215, B:137:0x023b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0243 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:143:0x025f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x0261  */
    /* JADX WARN: Code duplicated, block: B:147:0x026a A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0290 A[Catch: all -> 0x0023, PHI: r3 r4 r5 r6 r7 r8 r15
      0x0290: PHI (r3v34 ??) = (r3v53 ??), (r3v54 ??) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r4v26 c72.bf) = (r4v21 c72.bf), (r4v37 c72.bf) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r5v15 ??) = (r5v25 ??), (r5v26 ??) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r6v16 java.lang.String) = (r6v13 java.lang.String), (r6v17 java.lang.String) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r7v9 d27.g) = (r7v6 d27.g), (r7v13 d27.g) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r8v10 d27.g) = (r8v7 d27.g), (r8v12 d27.g) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0290: PHI (r15v15 java.lang.Object) = (r15v13 java.lang.Object), (r15v0 java.lang.Object) binds: [B:148:0x028e, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0296 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:158:0x02be A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02e6 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:162:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f1 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02f9 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0307 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0335 A[DONT_INVERT, PHI: r3 r5 r6 r13
      0x0335: PHI (r3v38 ??) = (r3v51 ??), (r3v52 ??) binds: [B:173:0x0333, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0335: PHI (r5v17 ??) = (r5v23 ??), (r5v24 ??) binds: [B:173:0x0333, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0335: PHI (r6v18 java.lang.String) = (r6v16 java.lang.String), (r6v19 java.lang.String) binds: [B:173:0x0333, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0335: PHI (r13v4 ??) = (r13v3 ??), (r13v0 ??) binds: [B:173:0x0333, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0337 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0358 A[Catch: all -> 0x0023, PHI: r3 r5 r13 r15
      0x0358: PHI (r3v40 ??) = (r3v49 ??), (r3v50 ??) binds: [B:177:0x0356, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0358: PHI (r5v19 ??) = (r5v21 ??), (r5v22 ??) binds: [B:177:0x0356, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0358: PHI (r13v5 ??) = (r13v11 ??), (r13v7 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:177:0x0356, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0358: PHI (r15v18 java.lang.Object) = (r15v17 java.lang.Object), (r15v0 java.lang.Object) binds: [B:177:0x0356, B:10:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:180:0x035c A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0385 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0387  */
    /* JADX WARN: Code duplicated, block: B:200:0x03c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3 A[PHI: r11
      0x00c3: PHI (r11v4 ??) = (r11v23 ??), (r11v24 ??) binds: [B:50:0x00a1, B:55:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c A[Catch: all -> 0x0023, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0132  */
    /* JADX WARN: Code duplicated, block: B:89:0x013b A[Catch: all -> 0x0023, TRY_ENTER, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0143 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0148 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x014e A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0153  */
    /* JADX WARN: Code duplicated, block: B:98:0x0156 A[Catch: all -> 0x0023, TryCatch #2 {all -> 0x0023, blocks: (B:10:0x001e, B:178:0x0358, B:180:0x035c, B:175:0x0337, B:176:0x033c, B:149:0x0290, B:151:0x0296, B:158:0x02be, B:160:0x02e6, B:167:0x02ff, B:169:0x0307, B:171:0x030f, B:172:0x0314, B:164:0x02f1, B:166:0x02f9, B:137:0x023b, B:138:0x023e, B:140:0x0243, B:147:0x026a, B:121:0x01dc, B:122:0x01df, B:124:0x01e4, B:131:0x020b, B:135:0x0217, B:100:0x016f, B:102:0x0175, B:109:0x0198, B:111:0x019c, B:114:0x01a3, B:119:0x01b9, B:38:0x0080, B:75:0x0111, B:82:0x011c, B:89:0x013b, B:91:0x0143, B:98:0x0156, B:92:0x0148, B:94:0x014e), top: B:208:0x000d }] */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01da, code lost:
    
        if (r15 != r12) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0239, code lost:
    
        if (r15 != r12) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0376, code lost:
    
        if (r4.F(r14) == r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b5, code lost:
    
        if (r15 != r12) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010e, code lost:
    
        if (r15 != r12) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x016d, code lost:
    
        if (r15 != r12) goto L100;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:162:0x02ee, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v72, types: [h68.b] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.anthropic.claude.app.onboarding.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [p92.k, p92.p] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r11v8, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r11v9, types: [p92.b2, p92.p] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [c72.bf, d27.g, d51.d, java.lang.Object, java.lang.String, p80.j] */
    /* JADX WARN: Type inference failed for: r13v5, types: [c72.bf, d27.g, d51.d, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v20, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v24, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v29, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v3, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v34, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v37, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v38, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v39, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v40, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v42, types: [p92.p] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17, types: [int] */
    /* JADX WARN: Type inference failed for: r5v19, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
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
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.app.onboarding.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
