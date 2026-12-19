package b23;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.container.ObuParser$NotYetImplementedException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import b05.c6;
import b05.cd;
import b05.d2;
import b05.fn;
import b05.fs;
import b08.bn;
import b08.bx;
import b14.ch;
import b14.cl;
import b19.c5;
import b59.bl;
import e89.sm;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import l88.cr;
import o51.c0;
import o51.dk;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends b18.v {
    public static final int[] P1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean P2;
    public static boolean P3;
    public final Context MG;
    public final boolean MH;
    public final j81.bf MJ;
    public final byte MK;
    public final boolean ML;
    public final b4 MM;
    public final b3 MN;
    public final j MP;
    public final bl MQ;
    public final long MR;
    public final b5 MS;
    public final PriorityQueue MT;
    public b09.n MV;
    public boolean MW;
    public boolean MX;
    public boolean MZ;
    public boolean N0;
    public bh N1;
    public boolean N2;
    public int N3;
    public List N4;
    public Surface N5;
    public r N6;
    public b08.bf N7;
    public boolean N8;
    public int N9;
    public int NB;
    public long NC;
    public int ND;
    public int NF;
    public int NG;
    public cl NH;
    public long NJ;
    public boolean NK;
    public long NL;
    public int NM;
    public long NN;
    public fs NP;
    public fs NQ;
    public int NR;
    public boolean NS;
    public int NT;
    public n NV;
    public b2 NW;
    public long NX;
    public boolean NZ;
    public int P0;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(m mVar) {
        Context context = mVar.B;
        super(context.getApplicationContext(), 2, mVar.D);
        Context applicationContext = context.getApplicationContext();
        this.MG = applicationContext;
        this.MK = mVar.J;
        this.N1 = null;
        this.MJ = new j81.bf(mVar.G, mVar.H);
        this.MH = this.N1 == null;
        this.MM = new b4(applicationContext, this, mVar.F);
        this.MN = new b3((byte) 0);
        this.MP = new j(new d2((Object) this, (byte) 8));
        HashSet hashSet = c6.B;
        this.ML = "NVIDIA".equals(Build.MANUFACTURER);
        this.N7 = b08.bf.D;
        this.N9 = 1;
        this.NB = 0;
        this.NP = fs.F;
        this.NT = 0;
        this.NQ = null;
        this.NR = -1000;
        this.NX = -9223372036854775807L;
        this.MQ = new bl((byte) 8);
        this.MT = new PriorityQueue();
        this.MR = -15000L;
        this.MS = new b5();
        this.NH = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0157  */
    /* JADX WARN: Code duplicated, block: B:107:0x0162  */
    /* JADX WARN: Code duplicated, block: B:110:0x016d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0178  */
    /* JADX WARN: Code duplicated, block: B:116:0x0183  */
    /* JADX WARN: Code duplicated, block: B:119:0x018f  */
    /* JADX WARN: Code duplicated, block: B:122:0x019b  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:146:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:149:0x0207  */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:155:0x021f  */
    /* JADX WARN: Code duplicated, block: B:158:0x022b  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:161:0x0237  */
    /* JADX WARN: Code duplicated, block: B:164:0x0243  */
    /* JADX WARN: Code duplicated, block: B:167:0x024f  */
    /* JADX WARN: Code duplicated, block: B:170:0x025b  */
    /* JADX WARN: Code duplicated, block: B:173:0x0267  */
    /* JADX WARN: Code duplicated, block: B:176:0x0273  */
    /* JADX WARN: Code duplicated, block: B:179:0x027f  */
    /* JADX WARN: Code duplicated, block: B:182:0x028b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0297  */
    /* JADX WARN: Code duplicated, block: B:188:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:191:0x02af  */
    /* JADX WARN: Code duplicated, block: B:194:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:203:0x02df  */
    /* JADX WARN: Code duplicated, block: B:206:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:212:0x0303  */
    /* JADX WARN: Code duplicated, block: B:215:0x030f  */
    /* JADX WARN: Code duplicated, block: B:218:0x031b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0327  */
    /* JADX WARN: Code duplicated, block: B:224:0x0333  */
    /* JADX WARN: Code duplicated, block: B:227:0x033f  */
    /* JADX WARN: Code duplicated, block: B:230:0x034b  */
    /* JADX WARN: Code duplicated, block: B:233:0x0357  */
    /* JADX WARN: Code duplicated, block: B:236:0x0363  */
    /* JADX WARN: Code duplicated, block: B:239:0x036f  */
    /* JADX WARN: Code duplicated, block: B:242:0x037b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0387  */
    /* JADX WARN: Code duplicated, block: B:248:0x0393  */
    /* JADX WARN: Code duplicated, block: B:251:0x039f  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:257:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:263:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:266:0x03db  */
    /* JADX WARN: Code duplicated, block: B:269:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:272:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:275:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:278:0x040b  */
    /* JADX WARN: Code duplicated, block: B:281:0x0417  */
    /* JADX WARN: Code duplicated, block: B:284:0x0423  */
    /* JADX WARN: Code duplicated, block: B:287:0x042f  */
    /* JADX WARN: Code duplicated, block: B:290:0x043b  */
    /* JADX WARN: Code duplicated, block: B:293:0x0447  */
    /* JADX WARN: Code duplicated, block: B:296:0x0453  */
    /* JADX WARN: Code duplicated, block: B:299:0x045f  */
    /* JADX WARN: Code duplicated, block: B:302:0x046b  */
    /* JADX WARN: Code duplicated, block: B:305:0x0477  */
    /* JADX WARN: Code duplicated, block: B:308:0x0483  */
    /* JADX WARN: Code duplicated, block: B:311:0x048f  */
    /* JADX WARN: Code duplicated, block: B:314:0x049b  */
    /* JADX WARN: Code duplicated, block: B:317:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:320:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:323:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:326:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:329:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:332:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:335:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:338:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:341:0x0507  */
    /* JADX WARN: Code duplicated, block: B:344:0x0513  */
    /* JADX WARN: Code duplicated, block: B:347:0x051f  */
    /* JADX WARN: Code duplicated, block: B:350:0x052b  */
    /* JADX WARN: Code duplicated, block: B:353:0x0537  */
    /* JADX WARN: Code duplicated, block: B:356:0x0543  */
    /* JADX WARN: Code duplicated, block: B:359:0x054f  */
    /* JADX WARN: Code duplicated, block: B:362:0x055b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0567  */
    /* JADX WARN: Code duplicated, block: B:368:0x0573  */
    /* JADX WARN: Code duplicated, block: B:371:0x057f  */
    /* JADX WARN: Code duplicated, block: B:374:0x058b  */
    /* JADX WARN: Code duplicated, block: B:377:0x0597  */
    /* JADX WARN: Code duplicated, block: B:380:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:383:0x05af  */
    /* JADX WARN: Code duplicated, block: B:386:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:389:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:392:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:395:0x05df  */
    /* JADX WARN: Code duplicated, block: B:398:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:401:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:404:0x0603  */
    /* JADX WARN: Code duplicated, block: B:407:0x060f  */
    /* JADX WARN: Code duplicated, block: B:410:0x061b  */
    /* JADX WARN: Code duplicated, block: B:413:0x0627  */
    /* JADX WARN: Code duplicated, block: B:416:0x0633  */
    /* JADX WARN: Code duplicated, block: B:419:0x063f  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:422:0x064b  */
    /* JADX WARN: Code duplicated, block: B:425:0x0657  */
    /* JADX WARN: Code duplicated, block: B:428:0x0663  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:431:0x066f  */
    /* JADX WARN: Code duplicated, block: B:434:0x067b  */
    /* JADX WARN: Code duplicated, block: B:437:0x0687  */
    /* JADX WARN: Code duplicated, block: B:440:0x0693  */
    /* JADX WARN: Code duplicated, block: B:443:0x069f  */
    /* JADX WARN: Code duplicated, block: B:446:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:449:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:452:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:455:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:458:0x06db  */
    /* JADX WARN: Code duplicated, block: B:461:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:464:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:467:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b A[Catch: all -> 0x0796, TRY_LEAVE, TryCatch #0 {all -> 0x0796, blocks: (B:8:0x000d, B:10:0x0011, B:12:0x0019, B:505:0x0790, B:44:0x0081, B:46:0x008b, B:79:0x00fb, B:508:0x0798), top: B:513:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:470:0x070b  */
    /* JADX WARN: Code duplicated, block: B:473:0x0717  */
    /* JADX WARN: Code duplicated, block: B:476:0x0723  */
    /* JADX WARN: Code duplicated, block: B:479:0x072f  */
    /* JADX WARN: Code duplicated, block: B:482:0x073a  */
    /* JADX WARN: Code duplicated, block: B:485:0x0745  */
    /* JADX WARN: Code duplicated, block: B:488:0x0750  */
    /* JADX WARN: Code duplicated, block: B:491:0x075b  */
    /* JADX WARN: Code duplicated, block: B:494:0x0766  */
    /* JADX WARN: Code duplicated, block: B:497:0x0771  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:500:0x077c  */
    /* JADX WARN: Code duplicated, block: B:503:0x0788  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb A[Catch: all -> 0x0796, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0796, blocks: (B:8:0x000d, B:10:0x0011, B:12:0x0019, B:505:0x0790, B:44:0x0081, B:46:0x008b, B:79:0x00fb, B:508:0x0798), top: B:513:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0107  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x012b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Code duplicated, block: B:98:0x0141  */
    public static boolean D4(String str) {
        String str2;
        byte b;
        boolean z;
        String str3;
        byte b44;
        byte b56;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (p.class) {
            try {
                if (!P2) {
                    HashSet hashSet = c6.B;
                    int i = Build.VERSION.SDK_INT;
                    if (i <= 28) {
                        String str4 = Build.DEVICE;
                        str4.getClass();
                        switch (str4.hashCode()) {
                            case -1339091551:
                                b56 = 0;
                                if (!str4.equals("dangal")) {
                                    b56 = -1;
                                }
                                break;
                            case -1220081023:
                                b56 = 1;
                                if (!str4.equals("dangalFHD")) {
                                    b56 = -1;
                                }
                                break;
                            case -1220066608:
                                b56 = 2;
                                if (!str4.equals("dangalUHD")) {
                                    b56 = -1;
                                }
                                break;
                            case -1012436106:
                                b56 = 3;
                                if (!str4.equals("oneday")) {
                                    b56 = -1;
                                }
                                break;
                            case -760312546:
                                b56 = 4;
                                if (!str4.equals("aquaman")) {
                                    b56 = -1;
                                }
                                break;
                            case -64886864:
                                b56 = 5;
                                if (!str4.equals("magnolia")) {
                                    b56 = -1;
                                }
                                break;
                            case 3415681:
                                b56 = 6;
                                if (!str4.equals("once")) {
                                    b56 = -1;
                                }
                                break;
                            case 825323514:
                                b56 = 7;
                                if (!str4.equals("machuca")) {
                                    b56 = -1;
                                }
                                break;
                            default:
                                b56 = -1;
                                break;
                        }
                        switch (b56) {
                            default:
                                if (i <= 27 || !"HWEML".equals(Build.DEVICE)) {
                                    str2 = Build.MODEL;
                                    str2.getClass();
                                    switch (str2.hashCode()) {
                                        case -349662828:
                                            b = 0;
                                            if (!str2.equals("AFTJMST12")) {
                                                b = -1;
                                            }
                                            break;
                                        case -321033677:
                                            b = 1;
                                            if (!str2.equals("AFTKMST12")) {
                                                b = -1;
                                            }
                                            break;
                                        case 2006354:
                                            b = 2;
                                            if (!str2.equals("AFTA")) {
                                                b = -1;
                                            }
                                            break;
                                        case 2006367:
                                            b = 3;
                                            if (!str2.equals("AFTN")) {
                                                b = -1;
                                            }
                                            break;
                                        case 2006371:
                                            b = 4;
                                            if (!str2.equals("AFTR")) {
                                                b = -1;
                                            }
                                            break;
                                        case 1785421873:
                                            b = 5;
                                            if (!str2.equals("AFTEU011")) {
                                                b = -1;
                                            }
                                            break;
                                        case 1785421876:
                                            b = 6;
                                            if (!str2.equals("AFTEU014")) {
                                                b = -1;
                                            }
                                            break;
                                        case 1798172390:
                                            b = 7;
                                            if (!str2.equals("AFTSO001")) {
                                                b = -1;
                                            }
                                            break;
                                        case 2119412532:
                                            b = 8;
                                            if (!str2.equals("AFTEUFF014")) {
                                                b = -1;
                                            }
                                            break;
                                        default:
                                            b = -1;
                                            break;
                                    }
                                    switch (b) {
                                        default:
                                            z = false;
                                            if (i <= 26) {
                                                str3 = Build.DEVICE;
                                                str3.getClass();
                                                switch (str3.hashCode()) {
                                                    case -2144781245:
                                                        b44 = 0;
                                                        if (!str3.equals("GIONEE_SWW1609")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -2144781185:
                                                        b44 = 1;
                                                        if (!str3.equals("GIONEE_SWW1627")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -2144781160:
                                                        b44 = 2;
                                                        if (!str3.equals("GIONEE_SWW1631")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -2097309513:
                                                        b44 = 3;
                                                        if (!str3.equals("K50a40")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -2022874474:
                                                        b44 = 4;
                                                        if (!str3.equals("CP8676_I02")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1978993182:
                                                        b44 = 5;
                                                        if (!str3.equals("NX541J")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1978990237:
                                                        b44 = 6;
                                                        if (!str3.equals("NX573J")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1936688988:
                                                        b44 = 7;
                                                        if (!str3.equals("PGN528")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1936688066:
                                                        b44 = 8;
                                                        if (!str3.equals("PGN610")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1936688065:
                                                        b44 = 9;
                                                        if (!str3.equals("PGN611")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1931988508:
                                                        b44 = 10;
                                                        if (!str3.equals("AquaPowerM")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1885099851:
                                                        b44 = 11;
                                                        if (!str3.equals("RAIJIN")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1696512866:
                                                        b44 = 12;
                                                        if (!str3.equals("XT1663")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1680025915:
                                                        b44 = 13;
                                                        if (!str3.equals("ComioS1")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1615810839:
                                                        b44 = 14;
                                                        if (!str3.equals("Phantom6")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1600724499:
                                                        b44 = 15;
                                                        if (!str3.equals("pacificrim")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1554255044:
                                                        b44 = 16;
                                                        if (!str3.equals("vernee_M5")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1481772737:
                                                        b44 = 17;
                                                        if (!str3.equals("panell_dl")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1481772730:
                                                        b44 = 18;
                                                        if (!str3.equals("panell_ds")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1481772729:
                                                        b44 = 19;
                                                        if (!str3.equals("panell_dt")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1320080169:
                                                        b44 = 20;
                                                        if (!str3.equals("GiONEE_GBL7319")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1217592143:
                                                        b44 = 21;
                                                        if (!str3.equals("BRAVIA_ATV2")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1180384755:
                                                        b44 = 22;
                                                        if (!str3.equals("iris60")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1139198265:
                                                        b44 = 23;
                                                        if (!str3.equals("Slate_Pro")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -1052835013:
                                                        b44 = 24;
                                                        if (!str3.equals("namath")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -993250464:
                                                        b44 = 25;
                                                        if (!str3.equals("A10-70F")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -993250458:
                                                        b44 = 26;
                                                        if (!str3.equals("A10-70L")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -965403638:
                                                        b44 = 27;
                                                        if (!str3.equals("s905x018")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -958336948:
                                                        b44 = 28;
                                                        if (!str3.equals("ELUGA_Ray_X")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -879245230:
                                                        b44 = 29;
                                                        if (!str3.equals("tcl_eu")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -842500323:
                                                        b44 = 30;
                                                        if (!str3.equals("nicklaus_f")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -821392978:
                                                        b44 = 31;
                                                        if (!str3.equals("A7000-a")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -797483286:
                                                        b44 = 32;
                                                        if (!str3.equals("SVP-DTV15")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -794946968:
                                                        b44 = 33;
                                                        if (!str3.equals("watson")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -788334647:
                                                        b44 = 34;
                                                        if (!str3.equals("whyred")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -782144577:
                                                        b44 = 35;
                                                        if (!str3.equals("OnePlus5T")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -575125681:
                                                        b44 = 36;
                                                        if (!str3.equals("GiONEE_CBL7513")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -521118391:
                                                        b44 = 37;
                                                        if (!str3.equals("GIONEE_GBL7360")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -430914369:
                                                        b44 = 38;
                                                        if (!str3.equals("Pixi4-7_3G")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -290434366:
                                                        b44 = 39;
                                                        if (!str3.equals("taido_row")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -282781963:
                                                        b44 = 40;
                                                        if (!str3.equals("BLACK-1X")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -277133239:
                                                        b44 = 41;
                                                        if (!str3.equals("Z12_PRO")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -173639913:
                                                        b44 = 42;
                                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case -56598463:
                                                        b44 = 43;
                                                        if (!str3.equals("woods_fn")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2126:
                                                        b44 = 44;
                                                        if (!str3.equals("C1")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2564:
                                                        b44 = 45;
                                                        if (!str3.equals("Q5")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2715:
                                                        b44 = 46;
                                                        if (!str3.equals("V1")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2719:
                                                        b44 = 47;
                                                        if (!str3.equals("V5")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 3091:
                                                        b44 = 48;
                                                        if (!str3.equals("b5")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 3483:
                                                        b44 = 49;
                                                        if (!str3.equals("mh")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 73405:
                                                        b44 = 50;
                                                        if (!str3.equals("JGZ")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 75537:
                                                        b44 = 51;
                                                        if (!str3.equals("M04")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 75739:
                                                        b44 = 52;
                                                        if (!str3.equals("M5c")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 76779:
                                                        b44 = 53;
                                                        if (!str3.equals("MX6")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 78669:
                                                        b44 = 54;
                                                        if (!str3.equals("P85")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 79305:
                                                        b44 = 55;
                                                        if (!str3.equals("PLE")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 80618:
                                                        b44 = 56;
                                                        if (!str3.equals("QX1")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 88274:
                                                        b44 = 57;
                                                        if (!str3.equals("Z80")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 98846:
                                                        b44 = 58;
                                                        if (!str3.equals("cv1")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 98848:
                                                        b44 = 59;
                                                        if (!str3.equals("cv3")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 99329:
                                                        b44 = 60;
                                                        if (!str3.equals("deb")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 101481:
                                                        b44 = 61;
                                                        if (!str3.equals("flo")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1513190:
                                                        b44 = 62;
                                                        if (!str3.equals("1601")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1514184:
                                                        b44 = 63;
                                                        if (!str3.equals("1713")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1514185:
                                                        b44 = 64;
                                                        if (!str3.equals("1714")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2133089:
                                                        b44 = 65;
                                                        if (!str3.equals("F01H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2133091:
                                                        b44 = 66;
                                                        if (!str3.equals("F01J")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2133120:
                                                        b44 = 67;
                                                        if (!str3.equals("F02H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2133151:
                                                        b44 = 68;
                                                        if (!str3.equals("F03H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2133182:
                                                        b44 = 69;
                                                        if (!str3.equals("F04H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2133184:
                                                        b44 = 70;
                                                        if (!str3.equals("F04J")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2436959:
                                                        b44 = 71;
                                                        if (!str3.equals("P681")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2463773:
                                                        b44 = 72;
                                                        if (!str3.equals("Q350")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2464648:
                                                        b44 = 73;
                                                        if (!str3.equals("Q427")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2689555:
                                                        b44 = 74;
                                                        if (!str3.equals("XE2X")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 3154429:
                                                        b44 = 75;
                                                        if (!str3.equals("fugu")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 3284551:
                                                        b44 = 76;
                                                        if (!str3.equals("kate")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 3351335:
                                                        b44 = 77;
                                                        if (!str3.equals("mido")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 3386211:
                                                        b44 = 78;
                                                        if (!str3.equals("p212")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 41325051:
                                                        b44 = 79;
                                                        if (!str3.equals("MEIZU_M5")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 51349633:
                                                        b44 = 80;
                                                        if (!str3.equals("601LV")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 51350594:
                                                        b44 = 81;
                                                        if (!str3.equals("602LV")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 55178625:
                                                        b44 = 82;
                                                        if (!str3.equals("Aura_Note_2")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 61542055:
                                                        b44 = 83;
                                                        if (!str3.equals("A1601")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 65355429:
                                                        b44 = 84;
                                                        if (!str3.equals("E5643")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66214468:
                                                        b44 = 85;
                                                        if (!str3.equals("F3111")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66214470:
                                                        b44 = 86;
                                                        if (!str3.equals("F3113")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66214473:
                                                        b44 = 87;
                                                        if (!str3.equals("F3116")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66215429:
                                                        b44 = 88;
                                                        if (!str3.equals("F3211")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66215431:
                                                        b44 = 89;
                                                        if (!str3.equals("F3213")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66215433:
                                                        b44 = 90;
                                                        if (!str3.equals("F3215")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 66216390:
                                                        b44 = 91;
                                                        if (!str3.equals("F3311")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 76402249:
                                                        b44 = 92;
                                                        if (!str3.equals("PRO7S")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 76404105:
                                                        b44 = 93;
                                                        if (!str3.equals("Q4260")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 76404911:
                                                        b44 = 94;
                                                        if (!str3.equals("Q4310")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 80963634:
                                                        b44 = 95;
                                                        if (!str3.equals("V23GB")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 82882791:
                                                        b44 = 96;
                                                        if (!str3.equals("X3_HK")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 98715550:
                                                        b44 = 97;
                                                        if (!str3.equals("i9031")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 101370885:
                                                        b44 = 98;
                                                        if (!str3.equals("l5460")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 102844228:
                                                        b44 = 99;
                                                        if (!str3.equals("le_x6")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 165221241:
                                                        b44 = 100;
                                                        if (!str3.equals("A2016a40")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 182191441:
                                                        b44 = 101;
                                                        if (!str3.equals("CPY83_I00")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 245388979:
                                                        b44 = 102;
                                                        if (!str3.equals("marino_f")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 287431619:
                                                        b44 = 103;
                                                        if (!str3.equals("griffin")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 307593612:
                                                        b44 = 104;
                                                        if (!str3.equals("A7010a48")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 308517133:
                                                        b44 = 105;
                                                        if (!str3.equals("A7020a48")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 316215098:
                                                        b44 = 106;
                                                        if (!str3.equals("TB3-730F")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 316215116:
                                                        b44 = 107;
                                                        if (!str3.equals("TB3-730X")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 316246811:
                                                        b44 = 108;
                                                        if (!str3.equals("TB3-850F")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 316246818:
                                                        b44 = 109;
                                                        if (!str3.equals("TB3-850M")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 407160593:
                                                        b44 = 110;
                                                        if (!str3.equals("Pixi5-10_4G")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 507412548:
                                                        b44 = 111;
                                                        if (!str3.equals("QM16XE_U")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 793982701:
                                                        b44 = 112;
                                                        if (!str3.equals("GIONEE_WBL5708")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 794038622:
                                                        b44 = 113;
                                                        if (!str3.equals("GIONEE_WBL7365")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 794040393:
                                                        b44 = 114;
                                                        if (!str3.equals("GIONEE_WBL7519")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 835649806:
                                                        b44 = 115;
                                                        if (!str3.equals("manning")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 917340916:
                                                        b44 = 116;
                                                        if (!str3.equals("A7000plus")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 958008161:
                                                        b44 = 117;
                                                        if (!str3.equals("j2xlteins")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1060579533:
                                                        b44 = 118;
                                                        if (!str3.equals("panell_d")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1150207623:
                                                        b44 = 119;
                                                        if (!str3.equals("LS-5017")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1176899427:
                                                        b44 = 120;
                                                        if (!str3.equals("itel_S41")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1280332038:
                                                        b44 = 121;
                                                        if (!str3.equals("hwALE-H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1306947716:
                                                        b44 = 122;
                                                        if (!str3.equals("EverStar_S")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1349174697:
                                                        b44 = 123;
                                                        if (!str3.equals("htc_e56ml_dtul")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1522194893:
                                                        b44 = 124;
                                                        if (!str3.equals("woods_f")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1691543273:
                                                        b44 = 125;
                                                        if (!str3.equals("CPH1609")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1691544261:
                                                        b44 = 126;
                                                        if (!str3.equals("CPH1715")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1709443163:
                                                        b44 = 127;
                                                        if (!str3.equals("iball8735_9806")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1865889110:
                                                        b44 = 128;
                                                        if (!str3.equals("santoni")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1906253259:
                                                        b44 = 129;
                                                        if (!str3.equals("PB2-670M")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 1977196784:
                                                        b44 = 130;
                                                        if (!str3.equals("Infinix-X572")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2006372676:
                                                        b44 = 131;
                                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2019281702:
                                                        b44 = 132;
                                                        if (!str3.equals("DM-01K")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2029784656:
                                                        b44 = 133;
                                                        if (!str3.equals("HWBLN-H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2030379515:
                                                        b44 = 134;
                                                        if (!str3.equals("HWCAM-H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2033393791:
                                                        b44 = 135;
                                                        if (!str3.equals("ASUS_X00AD_2")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2047190025:
                                                        b44 = 136;
                                                        if (!str3.equals("ELUGA_Note")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2047252157:
                                                        b44 = 137;
                                                        if (!str3.equals("ELUGA_Prim")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2048319463:
                                                        b44 = 138;
                                                        if (!str3.equals("HWVNS-H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    case 2048855701:
                                                        b44 = 139;
                                                        if (!str3.equals("HWWAS-H")) {
                                                            b44 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b44 = -1;
                                                        break;
                                                }
                                                switch (b44) {
                                                    default:
                                                        if (str2.equals("JSN-L21")) {
                                                        }
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                    case 8:
                                                    case 9:
                                                    case 10:
                                                    case 11:
                                                    case 12:
                                                    case 13:
                                                    case 14:
                                                    case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                                                    case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                                                    case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                                                    case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                                                    case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                                                    case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                                                    case 21:
                                                    case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                                                    case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                                                    case 24:
                                                    case 25:
                                                    case 26:
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                    case 30:
                                                    case 31:
                                                    case 32:
                                                    case 33:
                                                    case 34:
                                                    case 35:
                                                    case 36:
                                                    case 37:
                                                    case 38:
                                                    case 39:
                                                    case 40:
                                                    case 41:
                                                    case 42:
                                                    case 43:
                                                    case 44:
                                                    case 45:
                                                    case 46:
                                                    case 47:
                                                    case 48:
                                                    case 49:
                                                    case 50:
                                                    case 51:
                                                    case 52:
                                                    case 53:
                                                    case 54:
                                                    case 55:
                                                    case 56:
                                                    case 57:
                                                    case 58:
                                                    case 59:
                                                    case 60:
                                                    case 61:
                                                    case 62:
                                                    case 63:
                                                    case 64:
                                                    case 65:
                                                    case 66:
                                                    case 67:
                                                    case 68:
                                                    case 69:
                                                    case 70:
                                                    case 71:
                                                    case 72:
                                                    case 73:
                                                    case 74:
                                                    case 75:
                                                    case 76:
                                                    case 77:
                                                    case 78:
                                                    case 79:
                                                    case 80:
                                                    case 81:
                                                    case 82:
                                                    case 83:
                                                    case 84:
                                                    case 85:
                                                    case 86:
                                                    case 87:
                                                    case 88:
                                                    case 89:
                                                    case 90:
                                                    case 91:
                                                    case 92:
                                                    case 93:
                                                    case 94:
                                                    case 95:
                                                    case 96:
                                                    case 97:
                                                    case 98:
                                                    case 99:
                                                    case 100:
                                                    case 101:
                                                    case 102:
                                                    case 103:
                                                    case 104:
                                                    case 105:
                                                    case 106:
                                                    case 107:
                                                    case 108:
                                                    case 109:
                                                    case 110:
                                                    case 111:
                                                    case 112:
                                                    case 113:
                                                    case 114:
                                                    case 115:
                                                    case 116:
                                                    case 117:
                                                    case 118:
                                                    case 119:
                                                    case 120:
                                                    case 121:
                                                    case 122:
                                                    case 123:
                                                    case 124:
                                                    case 125:
                                                    case 126:
                                                    case 127:
                                                    case 128:
                                                    case 129:
                                                    case 130:
                                                    case 131:
                                                    case 132:
                                                    case 133:
                                                    case 134:
                                                    case 135:
                                                    case 136:
                                                    case 137:
                                                    case 138:
                                                    case 139:
                                                        z = true;
                                                        break;
                                                }
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                            z = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                z = true;
                                break;
                        }
                    } else if (i <= 27) {
                        str2 = Build.MODEL;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -349662828:
                                b = 0;
                                if (!str2.equals("AFTJMST12")) {
                                    b = -1;
                                }
                                break;
                            case -321033677:
                                b = 1;
                                if (!str2.equals("AFTKMST12")) {
                                    b = -1;
                                }
                                break;
                            case 2006354:
                                b = 2;
                                if (!str2.equals("AFTA")) {
                                    b = -1;
                                }
                                break;
                            case 2006367:
                                b = 3;
                                if (!str2.equals("AFTN")) {
                                    b = -1;
                                }
                                break;
                            case 2006371:
                                b = 4;
                                if (!str2.equals("AFTR")) {
                                    b = -1;
                                }
                                break;
                            case 1785421873:
                                b = 5;
                                if (!str2.equals("AFTEU011")) {
                                    b = -1;
                                }
                                break;
                            case 1785421876:
                                b = 6;
                                if (!str2.equals("AFTEU014")) {
                                    b = -1;
                                }
                                break;
                            case 1798172390:
                                b = 7;
                                if (!str2.equals("AFTSO001")) {
                                    b = -1;
                                }
                                break;
                            case 2119412532:
                                b = 8;
                                if (!str2.equals("AFTEUFF014")) {
                                    b = -1;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        switch (b) {
                            default:
                                z = false;
                                if (i <= 26) {
                                    str3 = Build.DEVICE;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -2144781245:
                                            b44 = 0;
                                            if (!str3.equals("GIONEE_SWW1609")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2144781185:
                                            b44 = 1;
                                            if (!str3.equals("GIONEE_SWW1627")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2144781160:
                                            b44 = 2;
                                            if (!str3.equals("GIONEE_SWW1631")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2097309513:
                                            b44 = 3;
                                            if (!str3.equals("K50a40")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2022874474:
                                            b44 = 4;
                                            if (!str3.equals("CP8676_I02")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1978993182:
                                            b44 = 5;
                                            if (!str3.equals("NX541J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1978990237:
                                            b44 = 6;
                                            if (!str3.equals("NX573J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1936688988:
                                            b44 = 7;
                                            if (!str3.equals("PGN528")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1936688066:
                                            b44 = 8;
                                            if (!str3.equals("PGN610")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1936688065:
                                            b44 = 9;
                                            if (!str3.equals("PGN611")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1931988508:
                                            b44 = 10;
                                            if (!str3.equals("AquaPowerM")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1885099851:
                                            b44 = 11;
                                            if (!str3.equals("RAIJIN")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1696512866:
                                            b44 = 12;
                                            if (!str3.equals("XT1663")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1680025915:
                                            b44 = 13;
                                            if (!str3.equals("ComioS1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1615810839:
                                            b44 = 14;
                                            if (!str3.equals("Phantom6")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1600724499:
                                            b44 = 15;
                                            if (!str3.equals("pacificrim")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1554255044:
                                            b44 = 16;
                                            if (!str3.equals("vernee_M5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1481772737:
                                            b44 = 17;
                                            if (!str3.equals("panell_dl")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1481772730:
                                            b44 = 18;
                                            if (!str3.equals("panell_ds")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1481772729:
                                            b44 = 19;
                                            if (!str3.equals("panell_dt")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1320080169:
                                            b44 = 20;
                                            if (!str3.equals("GiONEE_GBL7319")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1217592143:
                                            b44 = 21;
                                            if (!str3.equals("BRAVIA_ATV2")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1180384755:
                                            b44 = 22;
                                            if (!str3.equals("iris60")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1139198265:
                                            b44 = 23;
                                            if (!str3.equals("Slate_Pro")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1052835013:
                                            b44 = 24;
                                            if (!str3.equals("namath")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -993250464:
                                            b44 = 25;
                                            if (!str3.equals("A10-70F")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -993250458:
                                            b44 = 26;
                                            if (!str3.equals("A10-70L")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -965403638:
                                            b44 = 27;
                                            if (!str3.equals("s905x018")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -958336948:
                                            b44 = 28;
                                            if (!str3.equals("ELUGA_Ray_X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -879245230:
                                            b44 = 29;
                                            if (!str3.equals("tcl_eu")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -842500323:
                                            b44 = 30;
                                            if (!str3.equals("nicklaus_f")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -821392978:
                                            b44 = 31;
                                            if (!str3.equals("A7000-a")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -797483286:
                                            b44 = 32;
                                            if (!str3.equals("SVP-DTV15")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -794946968:
                                            b44 = 33;
                                            if (!str3.equals("watson")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -788334647:
                                            b44 = 34;
                                            if (!str3.equals("whyred")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -782144577:
                                            b44 = 35;
                                            if (!str3.equals("OnePlus5T")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -575125681:
                                            b44 = 36;
                                            if (!str3.equals("GiONEE_CBL7513")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -521118391:
                                            b44 = 37;
                                            if (!str3.equals("GIONEE_GBL7360")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -430914369:
                                            b44 = 38;
                                            if (!str3.equals("Pixi4-7_3G")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -290434366:
                                            b44 = 39;
                                            if (!str3.equals("taido_row")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -282781963:
                                            b44 = 40;
                                            if (!str3.equals("BLACK-1X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -277133239:
                                            b44 = 41;
                                            if (!str3.equals("Z12_PRO")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -173639913:
                                            b44 = 42;
                                            if (!str3.equals("ELUGA_A3_Pro")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -56598463:
                                            b44 = 43;
                                            if (!str3.equals("woods_fn")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2126:
                                            b44 = 44;
                                            if (!str3.equals("C1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2564:
                                            b44 = 45;
                                            if (!str3.equals("Q5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2715:
                                            b44 = 46;
                                            if (!str3.equals("V1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2719:
                                            b44 = 47;
                                            if (!str3.equals("V5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3091:
                                            b44 = 48;
                                            if (!str3.equals("b5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3483:
                                            b44 = 49;
                                            if (!str3.equals("mh")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 73405:
                                            b44 = 50;
                                            if (!str3.equals("JGZ")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 75537:
                                            b44 = 51;
                                            if (!str3.equals("M04")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 75739:
                                            b44 = 52;
                                            if (!str3.equals("M5c")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76779:
                                            b44 = 53;
                                            if (!str3.equals("MX6")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 78669:
                                            b44 = 54;
                                            if (!str3.equals("P85")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 79305:
                                            b44 = 55;
                                            if (!str3.equals("PLE")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 80618:
                                            b44 = 56;
                                            if (!str3.equals("QX1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 88274:
                                            b44 = 57;
                                            if (!str3.equals("Z80")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 98846:
                                            b44 = 58;
                                            if (!str3.equals("cv1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 98848:
                                            b44 = 59;
                                            if (!str3.equals("cv3")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 99329:
                                            b44 = 60;
                                            if (!str3.equals("deb")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 101481:
                                            b44 = 61;
                                            if (!str3.equals("flo")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1513190:
                                            b44 = 62;
                                            if (!str3.equals("1601")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1514184:
                                            b44 = 63;
                                            if (!str3.equals("1713")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1514185:
                                            b44 = 64;
                                            if (!str3.equals("1714")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133089:
                                            b44 = 65;
                                            if (!str3.equals("F01H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133091:
                                            b44 = 66;
                                            if (!str3.equals("F01J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133120:
                                            b44 = 67;
                                            if (!str3.equals("F02H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133151:
                                            b44 = 68;
                                            if (!str3.equals("F03H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133182:
                                            b44 = 69;
                                            if (!str3.equals("F04H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133184:
                                            b44 = 70;
                                            if (!str3.equals("F04J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2436959:
                                            b44 = 71;
                                            if (!str3.equals("P681")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2463773:
                                            b44 = 72;
                                            if (!str3.equals("Q350")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2464648:
                                            b44 = 73;
                                            if (!str3.equals("Q427")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2689555:
                                            b44 = 74;
                                            if (!str3.equals("XE2X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3154429:
                                            b44 = 75;
                                            if (!str3.equals("fugu")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3284551:
                                            b44 = 76;
                                            if (!str3.equals("kate")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3351335:
                                            b44 = 77;
                                            if (!str3.equals("mido")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3386211:
                                            b44 = 78;
                                            if (!str3.equals("p212")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 41325051:
                                            b44 = 79;
                                            if (!str3.equals("MEIZU_M5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 51349633:
                                            b44 = 80;
                                            if (!str3.equals("601LV")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 51350594:
                                            b44 = 81;
                                            if (!str3.equals("602LV")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 55178625:
                                            b44 = 82;
                                            if (!str3.equals("Aura_Note_2")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 61542055:
                                            b44 = 83;
                                            if (!str3.equals("A1601")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 65355429:
                                            b44 = 84;
                                            if (!str3.equals("E5643")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66214468:
                                            b44 = 85;
                                            if (!str3.equals("F3111")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66214470:
                                            b44 = 86;
                                            if (!str3.equals("F3113")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66214473:
                                            b44 = 87;
                                            if (!str3.equals("F3116")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66215429:
                                            b44 = 88;
                                            if (!str3.equals("F3211")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66215431:
                                            b44 = 89;
                                            if (!str3.equals("F3213")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66215433:
                                            b44 = 90;
                                            if (!str3.equals("F3215")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66216390:
                                            b44 = 91;
                                            if (!str3.equals("F3311")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76402249:
                                            b44 = 92;
                                            if (!str3.equals("PRO7S")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76404105:
                                            b44 = 93;
                                            if (!str3.equals("Q4260")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76404911:
                                            b44 = 94;
                                            if (!str3.equals("Q4310")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 80963634:
                                            b44 = 95;
                                            if (!str3.equals("V23GB")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 82882791:
                                            b44 = 96;
                                            if (!str3.equals("X3_HK")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 98715550:
                                            b44 = 97;
                                            if (!str3.equals("i9031")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 101370885:
                                            b44 = 98;
                                            if (!str3.equals("l5460")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 102844228:
                                            b44 = 99;
                                            if (!str3.equals("le_x6")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 165221241:
                                            b44 = 100;
                                            if (!str3.equals("A2016a40")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 182191441:
                                            b44 = 101;
                                            if (!str3.equals("CPY83_I00")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 245388979:
                                            b44 = 102;
                                            if (!str3.equals("marino_f")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 287431619:
                                            b44 = 103;
                                            if (!str3.equals("griffin")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 307593612:
                                            b44 = 104;
                                            if (!str3.equals("A7010a48")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 308517133:
                                            b44 = 105;
                                            if (!str3.equals("A7020a48")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316215098:
                                            b44 = 106;
                                            if (!str3.equals("TB3-730F")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316215116:
                                            b44 = 107;
                                            if (!str3.equals("TB3-730X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316246811:
                                            b44 = 108;
                                            if (!str3.equals("TB3-850F")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316246818:
                                            b44 = 109;
                                            if (!str3.equals("TB3-850M")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 407160593:
                                            b44 = 110;
                                            if (!str3.equals("Pixi5-10_4G")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 507412548:
                                            b44 = 111;
                                            if (!str3.equals("QM16XE_U")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 793982701:
                                            b44 = 112;
                                            if (!str3.equals("GIONEE_WBL5708")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 794038622:
                                            b44 = 113;
                                            if (!str3.equals("GIONEE_WBL7365")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 794040393:
                                            b44 = 114;
                                            if (!str3.equals("GIONEE_WBL7519")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 835649806:
                                            b44 = 115;
                                            if (!str3.equals("manning")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 917340916:
                                            b44 = 116;
                                            if (!str3.equals("A7000plus")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 958008161:
                                            b44 = 117;
                                            if (!str3.equals("j2xlteins")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1060579533:
                                            b44 = 118;
                                            if (!str3.equals("panell_d")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1150207623:
                                            b44 = 119;
                                            if (!str3.equals("LS-5017")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1176899427:
                                            b44 = 120;
                                            if (!str3.equals("itel_S41")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1280332038:
                                            b44 = 121;
                                            if (!str3.equals("hwALE-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1306947716:
                                            b44 = 122;
                                            if (!str3.equals("EverStar_S")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1349174697:
                                            b44 = 123;
                                            if (!str3.equals("htc_e56ml_dtul")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1522194893:
                                            b44 = 124;
                                            if (!str3.equals("woods_f")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1691543273:
                                            b44 = 125;
                                            if (!str3.equals("CPH1609")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1691544261:
                                            b44 = 126;
                                            if (!str3.equals("CPH1715")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1709443163:
                                            b44 = 127;
                                            if (!str3.equals("iball8735_9806")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1865889110:
                                            b44 = 128;
                                            if (!str3.equals("santoni")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1906253259:
                                            b44 = 129;
                                            if (!str3.equals("PB2-670M")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1977196784:
                                            b44 = 130;
                                            if (!str3.equals("Infinix-X572")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2006372676:
                                            b44 = 131;
                                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2019281702:
                                            b44 = 132;
                                            if (!str3.equals("DM-01K")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2029784656:
                                            b44 = 133;
                                            if (!str3.equals("HWBLN-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2030379515:
                                            b44 = 134;
                                            if (!str3.equals("HWCAM-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2033393791:
                                            b44 = 135;
                                            if (!str3.equals("ASUS_X00AD_2")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2047190025:
                                            b44 = 136;
                                            if (!str3.equals("ELUGA_Note")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2047252157:
                                            b44 = 137;
                                            if (!str3.equals("ELUGA_Prim")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2048319463:
                                            b44 = 138;
                                            if (!str3.equals("HWVNS-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2048855701:
                                            b44 = 139;
                                            if (!str3.equals("HWWAS-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        default:
                                            b44 = -1;
                                            break;
                                    }
                                    switch (b44) {
                                        default:
                                            if (str2.equals("JSN-L21")) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                                        case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                                        case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                                        case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                                        case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                                        case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                                        case 21:
                                        case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                                        case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                            z = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                z = true;
                                break;
                        }
                    } else {
                        str2 = Build.MODEL;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -349662828:
                                b = 0;
                                if (!str2.equals("AFTJMST12")) {
                                    b = -1;
                                }
                                break;
                            case -321033677:
                                b = 1;
                                if (!str2.equals("AFTKMST12")) {
                                    b = -1;
                                }
                                break;
                            case 2006354:
                                b = 2;
                                if (!str2.equals("AFTA")) {
                                    b = -1;
                                }
                                break;
                            case 2006367:
                                b = 3;
                                if (!str2.equals("AFTN")) {
                                    b = -1;
                                }
                                break;
                            case 2006371:
                                b = 4;
                                if (!str2.equals("AFTR")) {
                                    b = -1;
                                }
                                break;
                            case 1785421873:
                                b = 5;
                                if (!str2.equals("AFTEU011")) {
                                    b = -1;
                                }
                                break;
                            case 1785421876:
                                b = 6;
                                if (!str2.equals("AFTEU014")) {
                                    b = -1;
                                }
                                break;
                            case 1798172390:
                                b = 7;
                                if (!str2.equals("AFTSO001")) {
                                    b = -1;
                                }
                                break;
                            case 2119412532:
                                b = 8;
                                if (!str2.equals("AFTEUFF014")) {
                                    b = -1;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        switch (b) {
                            default:
                                z = false;
                                if (i <= 26) {
                                    str3 = Build.DEVICE;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -2144781245:
                                            b44 = 0;
                                            if (!str3.equals("GIONEE_SWW1609")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2144781185:
                                            b44 = 1;
                                            if (!str3.equals("GIONEE_SWW1627")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2144781160:
                                            b44 = 2;
                                            if (!str3.equals("GIONEE_SWW1631")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2097309513:
                                            b44 = 3;
                                            if (!str3.equals("K50a40")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -2022874474:
                                            b44 = 4;
                                            if (!str3.equals("CP8676_I02")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1978993182:
                                            b44 = 5;
                                            if (!str3.equals("NX541J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1978990237:
                                            b44 = 6;
                                            if (!str3.equals("NX573J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1936688988:
                                            b44 = 7;
                                            if (!str3.equals("PGN528")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1936688066:
                                            b44 = 8;
                                            if (!str3.equals("PGN610")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1936688065:
                                            b44 = 9;
                                            if (!str3.equals("PGN611")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1931988508:
                                            b44 = 10;
                                            if (!str3.equals("AquaPowerM")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1885099851:
                                            b44 = 11;
                                            if (!str3.equals("RAIJIN")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1696512866:
                                            b44 = 12;
                                            if (!str3.equals("XT1663")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1680025915:
                                            b44 = 13;
                                            if (!str3.equals("ComioS1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1615810839:
                                            b44 = 14;
                                            if (!str3.equals("Phantom6")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1600724499:
                                            b44 = 15;
                                            if (!str3.equals("pacificrim")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1554255044:
                                            b44 = 16;
                                            if (!str3.equals("vernee_M5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1481772737:
                                            b44 = 17;
                                            if (!str3.equals("panell_dl")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1481772730:
                                            b44 = 18;
                                            if (!str3.equals("panell_ds")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1481772729:
                                            b44 = 19;
                                            if (!str3.equals("panell_dt")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1320080169:
                                            b44 = 20;
                                            if (!str3.equals("GiONEE_GBL7319")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1217592143:
                                            b44 = 21;
                                            if (!str3.equals("BRAVIA_ATV2")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1180384755:
                                            b44 = 22;
                                            if (!str3.equals("iris60")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1139198265:
                                            b44 = 23;
                                            if (!str3.equals("Slate_Pro")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -1052835013:
                                            b44 = 24;
                                            if (!str3.equals("namath")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -993250464:
                                            b44 = 25;
                                            if (!str3.equals("A10-70F")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -993250458:
                                            b44 = 26;
                                            if (!str3.equals("A10-70L")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -965403638:
                                            b44 = 27;
                                            if (!str3.equals("s905x018")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -958336948:
                                            b44 = 28;
                                            if (!str3.equals("ELUGA_Ray_X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -879245230:
                                            b44 = 29;
                                            if (!str3.equals("tcl_eu")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -842500323:
                                            b44 = 30;
                                            if (!str3.equals("nicklaus_f")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -821392978:
                                            b44 = 31;
                                            if (!str3.equals("A7000-a")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -797483286:
                                            b44 = 32;
                                            if (!str3.equals("SVP-DTV15")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -794946968:
                                            b44 = 33;
                                            if (!str3.equals("watson")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -788334647:
                                            b44 = 34;
                                            if (!str3.equals("whyred")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -782144577:
                                            b44 = 35;
                                            if (!str3.equals("OnePlus5T")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -575125681:
                                            b44 = 36;
                                            if (!str3.equals("GiONEE_CBL7513")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -521118391:
                                            b44 = 37;
                                            if (!str3.equals("GIONEE_GBL7360")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -430914369:
                                            b44 = 38;
                                            if (!str3.equals("Pixi4-7_3G")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -290434366:
                                            b44 = 39;
                                            if (!str3.equals("taido_row")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -282781963:
                                            b44 = 40;
                                            if (!str3.equals("BLACK-1X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -277133239:
                                            b44 = 41;
                                            if (!str3.equals("Z12_PRO")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -173639913:
                                            b44 = 42;
                                            if (!str3.equals("ELUGA_A3_Pro")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case -56598463:
                                            b44 = 43;
                                            if (!str3.equals("woods_fn")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2126:
                                            b44 = 44;
                                            if (!str3.equals("C1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2564:
                                            b44 = 45;
                                            if (!str3.equals("Q5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2715:
                                            b44 = 46;
                                            if (!str3.equals("V1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2719:
                                            b44 = 47;
                                            if (!str3.equals("V5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3091:
                                            b44 = 48;
                                            if (!str3.equals("b5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3483:
                                            b44 = 49;
                                            if (!str3.equals("mh")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 73405:
                                            b44 = 50;
                                            if (!str3.equals("JGZ")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 75537:
                                            b44 = 51;
                                            if (!str3.equals("M04")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 75739:
                                            b44 = 52;
                                            if (!str3.equals("M5c")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76779:
                                            b44 = 53;
                                            if (!str3.equals("MX6")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 78669:
                                            b44 = 54;
                                            if (!str3.equals("P85")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 79305:
                                            b44 = 55;
                                            if (!str3.equals("PLE")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 80618:
                                            b44 = 56;
                                            if (!str3.equals("QX1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 88274:
                                            b44 = 57;
                                            if (!str3.equals("Z80")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 98846:
                                            b44 = 58;
                                            if (!str3.equals("cv1")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 98848:
                                            b44 = 59;
                                            if (!str3.equals("cv3")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 99329:
                                            b44 = 60;
                                            if (!str3.equals("deb")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 101481:
                                            b44 = 61;
                                            if (!str3.equals("flo")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1513190:
                                            b44 = 62;
                                            if (!str3.equals("1601")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1514184:
                                            b44 = 63;
                                            if (!str3.equals("1713")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1514185:
                                            b44 = 64;
                                            if (!str3.equals("1714")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133089:
                                            b44 = 65;
                                            if (!str3.equals("F01H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133091:
                                            b44 = 66;
                                            if (!str3.equals("F01J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133120:
                                            b44 = 67;
                                            if (!str3.equals("F02H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133151:
                                            b44 = 68;
                                            if (!str3.equals("F03H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133182:
                                            b44 = 69;
                                            if (!str3.equals("F04H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2133184:
                                            b44 = 70;
                                            if (!str3.equals("F04J")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2436959:
                                            b44 = 71;
                                            if (!str3.equals("P681")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2463773:
                                            b44 = 72;
                                            if (!str3.equals("Q350")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2464648:
                                            b44 = 73;
                                            if (!str3.equals("Q427")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2689555:
                                            b44 = 74;
                                            if (!str3.equals("XE2X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3154429:
                                            b44 = 75;
                                            if (!str3.equals("fugu")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3284551:
                                            b44 = 76;
                                            if (!str3.equals("kate")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3351335:
                                            b44 = 77;
                                            if (!str3.equals("mido")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 3386211:
                                            b44 = 78;
                                            if (!str3.equals("p212")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 41325051:
                                            b44 = 79;
                                            if (!str3.equals("MEIZU_M5")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 51349633:
                                            b44 = 80;
                                            if (!str3.equals("601LV")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 51350594:
                                            b44 = 81;
                                            if (!str3.equals("602LV")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 55178625:
                                            b44 = 82;
                                            if (!str3.equals("Aura_Note_2")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 61542055:
                                            b44 = 83;
                                            if (!str3.equals("A1601")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 65355429:
                                            b44 = 84;
                                            if (!str3.equals("E5643")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66214468:
                                            b44 = 85;
                                            if (!str3.equals("F3111")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66214470:
                                            b44 = 86;
                                            if (!str3.equals("F3113")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66214473:
                                            b44 = 87;
                                            if (!str3.equals("F3116")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66215429:
                                            b44 = 88;
                                            if (!str3.equals("F3211")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66215431:
                                            b44 = 89;
                                            if (!str3.equals("F3213")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66215433:
                                            b44 = 90;
                                            if (!str3.equals("F3215")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 66216390:
                                            b44 = 91;
                                            if (!str3.equals("F3311")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76402249:
                                            b44 = 92;
                                            if (!str3.equals("PRO7S")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76404105:
                                            b44 = 93;
                                            if (!str3.equals("Q4260")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 76404911:
                                            b44 = 94;
                                            if (!str3.equals("Q4310")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 80963634:
                                            b44 = 95;
                                            if (!str3.equals("V23GB")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 82882791:
                                            b44 = 96;
                                            if (!str3.equals("X3_HK")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 98715550:
                                            b44 = 97;
                                            if (!str3.equals("i9031")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 101370885:
                                            b44 = 98;
                                            if (!str3.equals("l5460")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 102844228:
                                            b44 = 99;
                                            if (!str3.equals("le_x6")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 165221241:
                                            b44 = 100;
                                            if (!str3.equals("A2016a40")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 182191441:
                                            b44 = 101;
                                            if (!str3.equals("CPY83_I00")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 245388979:
                                            b44 = 102;
                                            if (!str3.equals("marino_f")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 287431619:
                                            b44 = 103;
                                            if (!str3.equals("griffin")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 307593612:
                                            b44 = 104;
                                            if (!str3.equals("A7010a48")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 308517133:
                                            b44 = 105;
                                            if (!str3.equals("A7020a48")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316215098:
                                            b44 = 106;
                                            if (!str3.equals("TB3-730F")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316215116:
                                            b44 = 107;
                                            if (!str3.equals("TB3-730X")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316246811:
                                            b44 = 108;
                                            if (!str3.equals("TB3-850F")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 316246818:
                                            b44 = 109;
                                            if (!str3.equals("TB3-850M")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 407160593:
                                            b44 = 110;
                                            if (!str3.equals("Pixi5-10_4G")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 507412548:
                                            b44 = 111;
                                            if (!str3.equals("QM16XE_U")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 793982701:
                                            b44 = 112;
                                            if (!str3.equals("GIONEE_WBL5708")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 794038622:
                                            b44 = 113;
                                            if (!str3.equals("GIONEE_WBL7365")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 794040393:
                                            b44 = 114;
                                            if (!str3.equals("GIONEE_WBL7519")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 835649806:
                                            b44 = 115;
                                            if (!str3.equals("manning")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 917340916:
                                            b44 = 116;
                                            if (!str3.equals("A7000plus")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 958008161:
                                            b44 = 117;
                                            if (!str3.equals("j2xlteins")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1060579533:
                                            b44 = 118;
                                            if (!str3.equals("panell_d")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1150207623:
                                            b44 = 119;
                                            if (!str3.equals("LS-5017")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1176899427:
                                            b44 = 120;
                                            if (!str3.equals("itel_S41")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1280332038:
                                            b44 = 121;
                                            if (!str3.equals("hwALE-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1306947716:
                                            b44 = 122;
                                            if (!str3.equals("EverStar_S")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1349174697:
                                            b44 = 123;
                                            if (!str3.equals("htc_e56ml_dtul")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1522194893:
                                            b44 = 124;
                                            if (!str3.equals("woods_f")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1691543273:
                                            b44 = 125;
                                            if (!str3.equals("CPH1609")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1691544261:
                                            b44 = 126;
                                            if (!str3.equals("CPH1715")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1709443163:
                                            b44 = 127;
                                            if (!str3.equals("iball8735_9806")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1865889110:
                                            b44 = 128;
                                            if (!str3.equals("santoni")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1906253259:
                                            b44 = 129;
                                            if (!str3.equals("PB2-670M")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 1977196784:
                                            b44 = 130;
                                            if (!str3.equals("Infinix-X572")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2006372676:
                                            b44 = 131;
                                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2019281702:
                                            b44 = 132;
                                            if (!str3.equals("DM-01K")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2029784656:
                                            b44 = 133;
                                            if (!str3.equals("HWBLN-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2030379515:
                                            b44 = 134;
                                            if (!str3.equals("HWCAM-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2033393791:
                                            b44 = 135;
                                            if (!str3.equals("ASUS_X00AD_2")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2047190025:
                                            b44 = 136;
                                            if (!str3.equals("ELUGA_Note")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2047252157:
                                            b44 = 137;
                                            if (!str3.equals("ELUGA_Prim")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2048319463:
                                            b44 = 138;
                                            if (!str3.equals("HWVNS-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        case 2048855701:
                                            b44 = 139;
                                            if (!str3.equals("HWWAS-H")) {
                                                b44 = -1;
                                            }
                                            break;
                                        default:
                                            b44 = -1;
                                            break;
                                    }
                                    switch (b44) {
                                        default:
                                            if (str2.equals("JSN-L21")) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                                        case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                                        case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                                        case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                                        case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                                        case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                                        case 21:
                                        case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                                        case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                            z = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                z = true;
                                break;
                        }
                    }
                    P3 = z;
                    P2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return P3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public static int D5(b18.r rVar, b05.bb bbVar) {
        byte b;
        int i = bbVar.B2;
        int i24 = bbVar.B3;
        if (i != -1 && i24 != -1) {
            String str = bbVar.T;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairD = b08.k.D(bbVar);
                str = "video/hevc";
                if (pairD != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    }
                }
            }
            switch (str.hashCode()) {
                case -1664118616:
                    b = 0;
                    if (!str.equals("video/3gpp")) {
                        b = -1;
                    }
                    break;
                case -1662735862:
                    b = 1;
                    if (!str.equals("video/av01")) {
                        b = -1;
                    }
                    break;
                case -1662541442:
                    b = 2;
                    if (!str.equals("video/hevc")) {
                        b = -1;
                    }
                    break;
                case 1187890754:
                    b = 3;
                    if (!str.equals("video/mp4v-es")) {
                        b = -1;
                    }
                    break;
                case 1331836730:
                    b = 4;
                    if (!str.equals("video/avc")) {
                        b = -1;
                    }
                    break;
                case 1599127256:
                    b = 5;
                    if (!str.equals("video/x-vnd.on2.vp8")) {
                        b = -1;
                    }
                    break;
                case 1599127257:
                    b = 6;
                    if (!str.equals("video/x-vnd.on2.vp9")) {
                        b = -1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i * i24) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i * i24) * 3) / 4);
                case 4:
                    HashSet hashSet = c6.B;
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !rVar.H)))) {
                        return ((bx.G(i, 16) * bx.G(i24, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i * i24) * 3) / 8;
            }
        }
        return -1;
    }

    public static List D6(Context context, b05.bb bbVar, boolean z, boolean z8) {
        List listG;
        String str = bbVar.T;
        if (str == null) {
            o51.bl blVar = c0.CG;
            return dk.CK;
        }
        if ("video/dolby-vision".equals(str) && !b.B(context)) {
            String strD = b18.b1.D(bbVar);
            if (strD == null) {
                o51.bl blVar2 = c0.CG;
                listG = dk.CK;
            } else {
                listG = b18.b1.G(strD, z, z8);
            }
            if (!listG.isEmpty()) {
                return listG;
            }
        }
        return b18.b1.J(bbVar, z, z8);
    }

    public static int D7(b18.r rVar, b05.bb bbVar) {
        int i = bbVar.V;
        List list = bbVar.X;
        if (i == -1) {
            return D5(rVar, bbVar);
        }
        int size = list.size();
        int length = 0;
        for (int i24 = 0; i24 < size; i24 -= -1) {
            length += ((byte[]) list.get(i24)).length;
        }
        return length + bbVar.V;
    }

    @Override // b14.b
    public final void B0() {
        this.ND = 0;
        this.CM.getClass();
        this.NC = SystemClock.elapsedRealtime();
        this.NL = 0L;
        this.NM = 0;
        bh bhVar = this.N1;
        if (bhVar != null) {
            bhVar.T();
        } else {
            this.MM.F();
        }
    }

    @Override // b14.b
    public final void B1() {
        DC();
        int i = this.NM;
        if (i != 0) {
            long j = this.NL;
            j81.bf bfVar = this.MJ;
            Handler handler = (Handler) bfVar.CG;
            if (handler != null) {
                handler.post(new bc_(bfVar, j, i));
            }
            this.NL = 0L;
            this.NM = 0;
        }
        bh bhVar = this.N1;
        if (bhVar != null) {
            bhVar.R();
        } else {
            b4 b4Var = this.MM;
            b4Var.F = false;
            b4Var.K = -9223372036854775807L;
            b9 b9Var = b4Var.C;
            b9Var.F = false;
            b6 b6Var = b9Var.D;
            if (b6Var != null) {
                b6Var.C();
            }
            b9Var.B();
        }
        b5 b5Var = this.MS;
        if (b5Var != null) {
            b5Var.C();
        }
    }

    @Override // b18.v, b14.b
    public final void B2(b05.bb[] bbVarArr, long j, long j30, b19.b5 b5Var) {
        super.B2(bbVarArr, j, j30, b5Var);
        b5 b5Var2 = this.MS;
        if (b5Var2 != null) {
            b5Var2.C();
        }
    }

    @Override // b18.v, b14.b
    public final void B5(long j, long j30) throws ExoPlaybackException {
        bh bhVar = this.N1;
        if (bhVar != null) {
            try {
                bhVar.B1(j, j30);
            } catch (VideoSink$VideoSinkException e) {
                throw G(e, e.CF, false, 7001);
            }
        }
        super.B5(j, j30);
    }

    @Override // b18.v, b14.b
    public final void B8(float f, float f22) {
        super.B8(f, f22);
        bh bhVar = this.N1;
        if (bhVar != null) {
            bhVar.W(f);
        } else {
            this.MM.J(f);
        }
        b5 b5Var = this.MS;
        if (b5Var != null) {
            b5Var.D(f);
        }
    }

    @Override // b14.b
    public final boolean BC(long j) {
        if (this.LT == -9223372036854775807L || j < this.NJ) {
            return false;
        }
        long j30 = this.M4;
        return j30 == -9223372036854775807L || j > j30;
    }

    @Override // b18.v
    public final b14.f BH(b18.r rVar, b05.bb bbVar, b05.bb bbVar2, boolean z) {
        int i;
        b14.f fVarC = rVar.C(bbVar, bbVar2);
        float f = bbVar.B7;
        float f22 = bbVar2.B7;
        int i24 = fVarC.G;
        b09.n nVar = this.MV;
        nVar.getClass();
        if (bbVar2.B2 > nVar.B || bbVar2.B3 > nVar.C) {
            i24 |= 256;
        }
        if (D7(rVar, bbVar2) > nVar.D) {
            i24 |= 64;
        }
        if (this.NB != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f22 != -1.0f && (!rVar.H || !z))) {
            float fMax = Math.max(f22, f) / Math.min(f22, f);
            if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                i24 |= 65536;
            }
        }
        return new b14.f(rVar.B, bbVar, bbVar2, i24 == 0 ? fVarC.F : 0, i24);
    }

    @Override // b18.v
    public final MediaCodecDecoderException BJ(Throwable th, b18.r rVar) {
        Surface surface = this.N5;
        MediaCodecVideoDecoderException mediaCodecVideoDecoderException = new MediaCodecVideoDecoderException(th, rVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return mediaCodecVideoDecoderException;
    }

    @Override // b18.v
    public final int BR(b12.c cVar) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.NH != null || this.NS) && cVar.H < this.K0 && !DB(cVar)) ? 32 : 0;
        }
        return 0;
    }

    @Override // b18.v
    public final float BS(float f, b05.bb bbVar, b05.bb[] bbVarArr) {
        b18.r rVar;
        float fB = -1.0f;
        for (b05.bb bbVar2 : bbVarArr) {
            float f22 = bbVar2.B7;
            if (f22 != -1.0f) {
                fB = Math.max(fB, f22);
            }
        }
        if (fB == -1.0f && this.KV != null) {
            j jVar = this.MP;
            if (jVar.B() != -9223372036854775807L) {
                fB = 1.0E9f / jVar.B();
            }
        }
        float f59 = fB == -1.0f ? -1.0f : f * fB;
        if (this.NH == null || (rVar = this.L3) == null) {
            return f59;
        }
        int i = bbVar.B2;
        int i24 = bbVar.B3;
        float f83 = -3.4028235E38f;
        if (rVar.L) {
            f83 = rVar.P;
            if (f83 == -3.4028235E38f || rVar.M != i || rVar.N != i24) {
                f83 = 1024.0f;
                float f100 = 1024.0f;
                if (!rVar.J(i, i24, 1024.0d)) {
                    f83 = 0.0f;
                    while (true) {
                        float f101 = f100 - f83;
                        if (Math.abs(f101) <= 5.0f) {
                            break;
                        }
                        float f102 = (f101 / 2.0f) + f83;
                        if (rVar.J(i, i24, f102)) {
                            f83 = f102;
                        } else {
                            f100 = f102;
                        }
                    }
                }
                rVar.P = f83;
                rVar.M = i;
                rVar.N = i24;
            }
        }
        return f59 != -1.0f ? Math.max(f59, f83) : f83;
    }

    @Override // b18.v
    public final ArrayList BT(b05.bb bbVar, boolean z) {
        boolean z8 = this.NS;
        Context context = this.MG;
        List listD6 = D6(context, bbVar, z, z8);
        HashMap map = b18.b1.B;
        ArrayList arrayList = new ArrayList(listD6);
        Collections.sort(arrayList, new b18.x(new b18.w(context, bbVar, (byte) 1), (byte) 0));
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    @Override // b18.v
    public final cr BX(b18.r rVar, b05.bb bbVar, MediaCrypto mediaCrypto, float f) {
        b09.n nVar;
        Point point;
        boolean z;
        Pair pairD;
        int iD5;
        String str = rVar.D;
        b05.bb[] bbVarArr = this.JX;
        bbVarArr.getClass();
        int i = bbVar.B2;
        float f22 = bbVar.B7;
        b05.w wVar = bbVar.BF;
        int i24 = bbVar.B3;
        int iD7 = D7(rVar, bbVar);
        if (bbVarArr.length == 1) {
            if (iD7 != -1 && (iD5 = D5(rVar, bbVar)) != -1) {
                iD7 = Math.min((int) (iD7 * 1.5f), iD5);
            }
            nVar = new b09.n(i, i24, iD7);
        } else {
            int length = bbVarArr.length;
            int iMax = i24;
            int iMax2 = i;
            boolean z8 = false;
            int i39 = 0;
            while (true) {
                int i100 = i39;
                if (i100 >= length) {
                    break;
                }
                b05.bb bbVar2 = bbVarArr[i100];
                if (wVar != null && bbVar2.BF == null) {
                    b05.b9 b9VarB = bbVar2.B();
                    b9VarB.BD = wVar;
                    bbVar2 = new b05.bb(b9VarB);
                }
                b14.f fVarC = rVar.C(bbVar, bbVar2);
                int i101 = bbVar2.B3;
                if (fVarC.F != 0) {
                    int i102 = bbVar2.B2;
                    if (i102 != -1) {
                        z = i101 == -1;
                    }
                    z8 |= z;
                    iMax2 = Math.max(iMax2, i102);
                    iMax = Math.max(iMax, i101);
                    iD7 = Math.max(iD7, D7(rVar, bbVar2));
                }
                i39++;
            }
            if (z8) {
                b08.g.P("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax2 + "x" + iMax);
                boolean z10 = i24 > i;
                int i103 = i24;
                if (!z10) {
                    i103 = i;
                }
                int i104 = i24;
                if (z10) {
                    i104 = i;
                }
                float f59 = i104 / i103;
                int i105 = 0;
                while (true) {
                    point = null;
                    if (i105 >= 9) {
                        break;
                    }
                    int i106 = P1[i105];
                    int i107 = (int) (i106 * f59);
                    if (i106 > i103 && i107 > i104) {
                        int i108 = i107;
                        if (!z10) {
                            i108 = i106;
                        }
                        if (!z10) {
                            i106 = i107;
                        }
                        MediaCodecInfo.VideoCapabilities videoCapabilities = rVar.F.getVideoCapabilities();
                        if (videoCapabilities != null) {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            point = new Point(bx.G(i108, widthAlignment) * widthAlignment, bx.G(i106, heightAlignment) * heightAlignment);
                        }
                        if (point != null && rVar.J(point.x, point.y, f22)) {
                            break;
                        }
                        i105++;
                    } else {
                        break;
                    }
                }
                if (point != null) {
                    iMax2 = Math.max(iMax2, point.x);
                    iMax = Math.max(iMax, point.y);
                    b05.b9 b9VarB2 = bbVar.B();
                    b9VarB2.B1 = iMax2;
                    b9VarB2.B2 = iMax;
                    iD7 = Math.max(iD7, D5(rVar, new b05.bb(b9VarB2)));
                    b08.g.P("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax2 + "x" + iMax);
                }
            }
            nVar = new b09.n(iMax2, iMax, iD7);
        }
        this.MV = nVar;
        int i109 = this.NS ? this.NT : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i);
        mediaFormat.setInteger("height", i24);
        b08.b.B5(mediaFormat, bbVar.X);
        if (f22 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f22);
        }
        b08.b.B4(mediaFormat, "rotation-degrees", bbVar.B8);
        b08.b.B3(mediaFormat, wVar);
        if ("video/dolby-vision".equals(bbVar.T) && (pairD = b08.k.D(bbVar)) != null) {
            b08.b.B4(mediaFormat, "profile", ((Integer) pairD.first).intValue());
        }
        mediaFormat.setInteger("max-width", nVar.B);
        mediaFormat.setInteger("max-height", nVar.C);
        b08.b.B4(mediaFormat, "max-input-size", nVar.D);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (this.ML) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i109 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i109);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.NR));
        }
        BF(mediaFormat);
        Surface surfaceD8 = D8(rVar);
        if (this.N1 != null && !bx.BB(this.MG)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new cr((Object) rVar, (Object) mediaFormat, (Object) bbVar, (Object) surfaceD8, (Object) mediaCrypto, (Object) null, (byte) 2);
    }

    @Override // b18.v
    public final void BZ(b12.c cVar) {
        ByteBuffer byteBuffer = cVar.J;
        if (byteBuffer == null || byteBuffer.remaining() < 7) {
            return;
        }
        byte b = byteBuffer.get();
        short s = byteBuffer.getShort();
        short s7 = byteBuffer.getShort();
        byte b44 = byteBuffer.get();
        byte b56 = byteBuffer.get();
        byteBuffer.position(0);
        if (b == -75 && s == 60 && s7 == 1 && b44 == 4 && (b56 == 0 || b56 == 1)) {
            if (this.MZ) {
                byte[] bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
                byteBuffer.position(0);
                b18.p pVar = this.KV;
                pVar.getClass();
                Bundle bundle = new Bundle();
                bundle.putByteArray("hdr10-plus-info", bArr);
                pVar.D(bundle);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 37) {
            byte[] bArr2 = b08.k.B;
            int iRemaining = byteBuffer.remaining();
            byte[] bArr3 = b08.k.F;
            if (iRemaining >= bArr3.length) {
                int iPosition = byteBuffer.position();
                for (int i = 0; i < bArr3.length; i++) {
                    if (byteBuffer.get(iPosition + i) != bArr3[i]) {
                        return;
                    }
                }
                byteBuffer.position(5);
                int iRemaining2 = byteBuffer.remaining();
                byte[] bArr4 = new byte[iRemaining2];
                byteBuffer.get(bArr4);
                byteBuffer.position(0);
                boolean z = iRemaining2 > 0;
                this.N0 = z;
                if (z) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    b18.p pVar2 = this.KV;
                    pVar2.getClass();
                    pVar2.D(bundle2);
                }
            }
        }
    }

    @Override // b18.v, b14.b, b14.cc
    public final void C(int i, Object obj) {
        if (i == 1) {
            DG(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            b2 b2Var = (b2) obj;
            this.NW = b2Var;
            bh bhVar = this.N1;
            if (bhVar != null) {
                bhVar.J(b2Var);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.NT != iIntValue) {
                this.NT = iIntValue;
                if (this.NS) {
                    CL();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.N9 = iIntValue2;
            b18.p pVar = this.KV;
            if (pVar != null) {
                pVar.S(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.NB = iIntValue3;
            bh bhVar2 = this.N1;
            if (bhVar2 != null) {
                bhVar2.X(iIntValue3);
                return;
            }
            b9 b9Var = this.MM.C;
            if (b9Var.L != iIntValue3) {
                b9Var.L = iIntValue3;
                b9Var.D(true);
                return;
            }
            return;
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(fn.B)) {
                bh bhVar3 = this.N1;
                if (bhVar3 == null || !bhVar3.C()) {
                    return;
                }
                this.N1.F();
                return;
            }
            this.N4 = list;
            bh bhVar4 = this.N1;
            if (bhVar4 != null) {
                bhVar4.M(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            b08.bf bfVar = (b08.bf) obj;
            if (bfVar.B == 0 || bfVar.C == 0) {
                return;
            }
            this.N7 = bfVar;
            bh bhVar5 = this.N1;
            if (bhVar5 != null) {
                Surface surface = this.N5;
                surface.getClass();
                bhVar5.V(surface, bfVar);
                return;
            }
            return;
        }
        switch (i) {
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                obj.getClass();
                this.NR = ((Integer) obj).intValue();
                b18.p pVar2 = this.KV;
                if (pVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.NR));
                    pVar2.D(bundle);
                    break;
                }
                break;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                Surface surface2 = this.N5;
                DG(null);
                obj.getClass();
                ((p) obj).C(1, surface2);
                break;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                boolean z = this.NH != null;
                cl clVar = (cl) obj;
                this.NH = clVar;
                if (z != (clVar != null)) {
                    D1(this.KW);
                }
                break;
            default:
                super.C(i, obj);
                break;
        }
    }

    @Override // b18.v
    public final boolean C4(b05.bb bbVar) throws ExoPlaybackException {
        bh bhVar = this.N1;
        if (bhVar == null || bhVar.C()) {
            return true;
        }
        try {
            return this.N1.Q(bbVar);
        } catch (VideoSink$VideoSinkException e) {
            throw G(e, bbVar, false, 7000);
        }
    }

    @Override // b18.v
    public final void C5(Exception exc) {
        b08.g.G("MediaCodecVideoRenderer", "Video codec error", exc);
        j81.bf bfVar = this.MJ;
        Handler handler = (Handler) bfVar.CG;
        if (handler != null) {
            handler.post(new bc_(bfVar, (Object) exc, (byte) 4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // b18.v
    public final void C6(long j, long j30, String str) {
        boolean z;
        boolean z8;
        j81.bf bfVar = this.MJ;
        Handler handler = (Handler) bfVar.CG;
        if (handler != null) {
            handler.post(new bc_(bfVar, str, j, j30));
        }
        this.MW = D4(str);
        b18.r rVar = this.L3;
        rVar.getClass();
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(rVar.C)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = rVar.F.profileLevels;
            if (codecProfileLevelArr == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                z = true;
                if (codecProfileLevelArr[i].profile == 16384) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            z = false;
            break;
        }
        this.MZ = z;
        if (Build.VERSION.SDK_INT < 37) {
            b18.r rVar2 = this.L3;
            rVar2.getClass();
            z8 = rVar2.C.equals("video/av01");
        }
        this.MX = z8;
        DD();
    }

    @Override // b18.v
    public final void C7(b14.c cVar) {
        j81.bf bfVar = this.MJ;
        Handler handler = (Handler) bfVar.CG;
        if (handler != null) {
            handler.post(new b19.bb(bfVar, cVar, (byte) 6));
        }
    }

    @Override // b18.v
    public final void C8(String str) {
        j81.bf bfVar = this.MJ;
        Handler handler = (Handler) bfVar.CG;
        if (handler != null) {
            handler.post(new bc_(bfVar, (Object) str, (byte) 1));
        }
    }

    @Override // b18.v
    public final b14.f C9(bl blVar) {
        b14.f fVarC9 = super.C9(blVar);
        this.N0 = false;
        b05.bb bbVar = (b05.bb) blVar.CG;
        bbVar.getClass();
        j81.bf bfVar = this.MJ;
        Handler handler = (Handler) bfVar.CG;
        if (handler != null) {
            handler.post(new bc_(bfVar, bbVar, fVarC9));
        }
        b5 b5Var = this.MS;
        if (b5Var != null) {
            b5Var.C();
        }
        return fVarC9;
    }

    @Override // b18.v
    public final void CB(b05.bb bbVar, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        b18.p pVar = this.KV;
        if (pVar != null) {
            pVar.S(this.N9);
        }
        if (this.NS) {
            integer = bbVar.B2;
            integer2 = bbVar.B3;
        } else {
            mediaFormat.getClass();
            boolean z = false;
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                z = true;
            }
            integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f = bbVar.BB;
        int i = bbVar.B8;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i24 = integer;
            integer = integer2;
            integer2 = i24;
        }
        this.NP = new fs(integer, f, integer2);
        bh bhVar = this.N1;
        if (bhVar == null || !this.NZ) {
            float f22 = bbVar.B7;
            j jVar = this.MP;
            jVar.H = f22;
            jVar.B.D();
            jVar.C.D();
            jVar.D = false;
            jVar.F = -9223372036854775807L;
            jVar.G = 0;
            jVar.D();
        } else {
            if (integer <= 0 || integer2 <= 0) {
                return;
            }
            b05.b9 b9VarB = bbVar.B();
            b9VarB.B1 = integer;
            b9VarB.B2 = integer2;
            b9VarB.B9 = f;
            b05.bb bbVar2 = new b05.bb(b9VarB);
            int i39 = this.N3;
            List list = this.N4;
            if (list == null) {
                o51.bl blVar = c0.CG;
                list = dk.CK;
            }
            bhVar.L(i39, this.M3.C, bbVar2, list);
            this.N3 = 2;
        }
        this.NZ = false;
    }

    @Override // b18.v
    public final void CD(long j) {
        super.CD(j);
        if (this.NS) {
            return;
        }
        this.NG--;
    }

    @Override // b18.v
    public final void CF() {
        bh bhVar = this.N1;
        if (bhVar != null) {
            bhVar.D();
            long j = this.NX;
            if (j == -9223372036854775807L) {
                j = this.M3.C;
                this.NX = j;
            }
            this.N1.K(-j);
        } else {
            this.MM.G(2);
        }
        this.NZ = true;
        DD();
    }

    @Override // b18.v
    public final void CG(b12.c cVar) {
        ByteBuffer byteBuffer;
        int i;
        ByteBuffer byteBuffer2;
        b05.w wVar;
        b18.r rVar = this.L3;
        rVar.getClass();
        String str = rVar.C;
        if (str.equals("video/av01") && (byteBuffer2 = cVar.F) != null) {
            b05.bb bbVar = this.KW;
            boolean z = false;
            if (bbVar != null && (wVar = bbVar.BF) != null && wVar.G > 8) {
                z = true;
            }
            if (this.N0 && !byteBuffer2.isReadOnly()) {
                b.D(byteBuffer2, false);
            } else if (z && this.MX && !byteBuffer2.isReadOnly()) {
                b.D(byteBuffer2, true);
            }
            bl blVar = this.MQ;
            if (blVar != null && cVar.H(1)) {
                int iPosition = byteBuffer2.position();
                int iLimit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(iLimit, iPosition + 500));
                ByteBuffer byteBuffer3 = (ByteBuffer) blVar.CF;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(iPosition);
                byteBuffer2.limit(iLimit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = cVar.F) != null && this.N0 && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = cVar.F;
            int iPosition2 = byteBuffer4.position();
            int iLimit2 = byteBuffer4.limit();
            if (iLimit2 - iPosition2 >= 4) {
                while (iPosition2 < iLimit2) {
                    int iC = b.C(byteBuffer4, iPosition2, iLimit2);
                    if (iC == iLimit2 || (iPosition2 = iC + 3) >= iLimit2 || ((i = (byteBuffer4.get(iPosition2) & 126) >> 1) >= 0 && i <= 31)) {
                        break;
                    }
                    if (i == 39) {
                        int i24 = iC + 5;
                        iPosition2 = b.C(byteBuffer4, i24, iLimit2);
                        int i39 = 0;
                        while (true) {
                            int i100 = 0;
                            if (i24 >= iPosition2) {
                                break;
                            }
                            while (i24 < iPosition2) {
                                int i101 = byteBuffer4.get(i24) & 255;
                                if (i101 != 3 || i39 < 2) {
                                    i39 = i101 == 0 ? i39 + 1 : 0;
                                    int i102 = i24 + 1;
                                    i100 += i101;
                                    if (i101 != 255) {
                                        if (i100 == 4) {
                                            byteBuffer4.put(i24, (byte) -2);
                                        }
                                        i24 = i102;
                                        break;
                                    }
                                    i24 = i102;
                                } else {
                                    i24++;
                                    i39 = 0;
                                }
                            }
                            int i103 = 0;
                            if (i24 >= iPosition2) {
                                break;
                            }
                            while (i24 < iPosition2) {
                                int i104 = byteBuffer4.get(i24) & 255;
                                if (i104 != 3 || i39 < 2) {
                                    i39 = i104 == 0 ? i39 + 1 : 0;
                                    i24++;
                                    i103 += i104;
                                    if (i104 != 255) {
                                        break;
                                    }
                                } else {
                                    i24++;
                                    i39 = 0;
                                }
                            }
                            int i105 = 0;
                            while (i105 < i103 && i24 < iPosition2) {
                                int i106 = i24 + 1;
                                int i107 = byteBuffer4.get(i24) & 255;
                                if (i107 != 3 || i39 < 2) {
                                    i39 = i107 == 0 ? i39 + 1 : 0;
                                    i105++;
                                    i24 = i106;
                                } else {
                                    i105--;
                                }
                                i105++;
                                i24 = i106;
                            }
                        }
                    }
                }
            }
        }
        this.P0 = 0;
        int iBR = BR(cVar);
        if ((Build.VERSION.SDK_INT < 34 || (iBR & 32) == 0) && !this.NS) {
            this.NG++;
        }
    }

    @Override // b18.v
    public final boolean CJ(long j, long j30, b18.p pVar, ByteBuffer byteBuffer, int i, int i24, int i39, long j60, boolean z, boolean z8, b05.bb bbVar) {
        j jVar;
        pVar.getClass();
        long j68 = j60 - this.M3.D;
        boolean z10 = this.MM.K != -9223372036854775807L;
        int i100 = 0;
        int i101 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.MT;
            Long l = (Long) priorityQueue.peek();
            jVar = this.MP;
            if (l == null || l.longValue() >= j60) {
                break;
            }
            priorityQueue.poll();
            jVar.C(l.longValue() * 1000);
            if (l.longValue() < this.K0 || z10) {
                i101++;
            } else {
                i100++;
            }
        }
        DL(i100, 0);
        this.M2.F += i101;
        jVar.C(j60 * 1000);
        bh bhVar = this.N1;
        if (bhVar != null) {
            if (!z || z8) {
                return bhVar.B3(j60, new l(this, pVar, i, j68));
            }
            DK(pVar, i);
            return true;
        }
        int iB = this.MM.B(j60, j, j30, this.M3.C, z, z8, jVar.B(), jVar.K, this.MN);
        b3 b3Var = this.MN;
        b5 b5Var = this.MS;
        if (b5Var != null && iB != 5 && iB != 4) {
            b5Var.B(j60, b3Var.B);
        }
        if (iB == 0) {
            this.CM.getClass();
            long jNanoTime = System.nanoTime();
            b2 b2Var = this.NW;
            if (b2Var != null) {
                b2Var.B(j68, jNanoTime, bbVar, this.KX);
            }
            DF(pVar, i, jNanoTime);
            DM(b3Var.B);
            return true;
        }
        if (iB == 1) {
            long j90 = b3Var.C;
            long j100 = b3Var.B;
            if (j90 == this.NN) {
                DK(pVar, i);
            } else {
                b2 b2Var2 = this.NW;
                if (b2Var2 != null) {
                    b2Var2.B(j68, j90, bbVar, this.KX);
                }
                DF(pVar, i, j90);
            }
            DM(j100);
            this.NN = j90;
            return true;
        }
        if (iB == 2) {
            Trace.beginSection("dropVideoBuffer");
            pVar.X(i);
            Trace.endSection();
            DL(0, 1);
            DM(b3Var.B);
            return true;
        }
        if (iB == 3) {
            DK(pVar, i);
            DM(b3Var.B);
            return true;
        }
        if (iB != 4 && iB != 5) {
            p99.d.Q(String.valueOf(iB));
        }
        return false;
    }

    @Override // b18.v
    public final void CM() {
        bh bhVar = this.N1;
        if (bhVar != null) {
            bhVar.D();
        } else {
            long j = this.M3.K;
        }
    }

    @Override // b18.v
    public final void CP() {
        super.CP();
        this.MT.clear();
        this.NG = 0;
        this.P0 = 0;
        this.NK = false;
        bl blVar = this.MQ;
        if (blVar != null) {
            blVar.CG = null;
            ByteBuffer byteBuffer = (ByteBuffer) blVar.CF;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    @Override // b18.v
    public final boolean CT(b12.c cVar) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z8;
        int iLimit;
        b09.b0 b0Var;
        androidx.media3.container.b bVar;
        if (DB(cVar)) {
            return false;
        }
        long j = cVar.H;
        boolean z10 = j < this.K0;
        b5 b5Var = this.MS;
        boolean z11 = false;
        if (b5Var != null) {
            long j30 = b5Var.B;
            long j60 = -9223372036854775807L;
            if (j30 != -9223372036854775807L) {
                j60 = (long) (((j - j30) * b5Var.D) + b5Var.C);
            }
            if (j60 != -9223372036854775807L && j60 < this.MR) {
                z11 = true;
            }
        }
        if ((!z10 && !z11) || cVar.H(268435456)) {
            return false;
        }
        if (!cVar.H(67108864)) {
            bl blVar = this.MQ;
            z = false;
            if (blVar != null) {
                ByteBuffer byteBuffer2 = (ByteBuffer) blVar.CF;
                b18.r rVar = this.L3;
                rVar.getClass();
                if (rVar.C.equals("video/av01") && (byteBuffer = cVar.F) != null) {
                    if (!z10) {
                        z8 = this.P0 <= 0;
                    }
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer.flip();
                    if (byteBuffer2.hasRemaining()) {
                        blVar.BQ(b09.x.W(byteBuffer2));
                        byteBuffer2.position(byteBuffer2.limit());
                    }
                    ArrayList arrayListW = b09.x.W(byteBufferAsReadOnlyBuffer);
                    blVar.BQ(arrayListW);
                    int size = arrayListW.size() - 1;
                    int i = 0;
                    while (size >= 0) {
                        b09.z zVar = (b09.z) arrayListW.get(size);
                        int i24 = zVar.B;
                        if (i24 != 2 && i24 != 15) {
                            if ((i24 == 3 && !z8) || ((i24 != 6 && i24 != 3) || (b0Var = (b09.b0) blVar.CG) == null)) {
                                break;
                            }
                            try {
                                bVar = new androidx.media3.container.b(b0Var, zVar);
                            } catch (ObuParser$NotYetImplementedException unused) {
                                bVar = null;
                            }
                            if (bVar == null || bVar.B) {
                                break;
                            }
                        }
                        if (((b09.z) arrayListW.get(size)).B == 6 || ((b09.z) arrayListW.get(size)).B == 3) {
                            i++;
                        }
                        size--;
                    }
                    if (i > 1 || size + 1 >= 8) {
                        iLimit = byteBufferAsReadOnlyBuffer.limit();
                    } else {
                        iLimit = size >= 0 ? ((b09.z) arrayListW.get(size)).C.limit() : byteBufferAsReadOnlyBuffer.position();
                    }
                    if (iLimit == 0) {
                        cVar.C();
                    } else if (iLimit != byteBufferAsReadOnlyBuffer.limit()) {
                        b09.n nVar = this.MV;
                        nVar.getClass();
                        if (nVar.D + iLimit < byteBufferAsReadOnlyBuffer.capacity() && !cVar.H(1073741824)) {
                            ByteBuffer byteBuffer3 = cVar.F;
                            byteBuffer3.getClass();
                            byteBuffer3.position(iLimit);
                        }
                    }
                }
            }
            if (z) {
                if (!z10) {
                    this.P0++;
                }
                this.MT.add(Long.valueOf(cVar.H));
            }
            return z;
        }
        cVar.C();
        z = true;
        if (z) {
            if (!z10) {
                this.P0++;
            }
            this.MT.add(Long.valueOf(cVar.H));
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    @Override // b18.v
    public final boolean CV() {
        boolean z;
        if (!this.LQ) {
            return false;
        }
        b05.bb bbVar = this.KW;
        long j = this.K6;
        if (j != -9223372036854775807L) {
            z = (1 + j) + this.M8 > Long.MAX_VALUE - (j + this.M3.D);
        }
        if (this.NH == null || this.NK || this.NS) {
            return true;
        }
        return (bbVar != null && bbVar.W > 0) || z || this.M3.K != -9223372036854775807L;
    }

    @Override // b18.v
    public final boolean CW(b18.r rVar) {
        return D9(rVar);
    }

    @Override // b18.v
    public final boolean CX() {
        b18.r rVar = this.L3;
        if (this.N1 != null && rVar != null) {
            String str = rVar.B;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.CX();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00c4  */
    @Override // b18.v
    public final int D0(b05.bb bbVar) {
        b18.r rVar;
        int i;
        byte b = 0;
        if (!cd.L(bbVar.T)) {
            return b14.b.F(0, 0, 0, 0);
        }
        boolean z = bbVar.Z != null;
        Context context = this.MG;
        List listD6 = D6(context, bbVar, z, false);
        if (z && listD6.isEmpty()) {
            listD6 = D6(context, bbVar, false, false);
        }
        byte b44 = 1;
        if (listD6.isEmpty()) {
            return b14.b.F(1, 0, 0, 0);
        }
        int i24 = bbVar.BT;
        if (i24 != 0 && i24 != 2) {
            return b14.b.F(2, 0, 0, 0);
        }
        b18.r rVar2 = (b18.r) listD6.get(0);
        boolean zG = rVar2.G(context, bbVar);
        int i39 = 1;
        boolean z8 = true;
        if (!zG) {
            while (true) {
                if (i39 >= listD6.size()) {
                    rVar = rVar2;
                    break;
                }
                rVar = (b18.r) listD6.get(i39);
                if (rVar.G(context, bbVar)) {
                    zG = true;
                    z8 = false;
                    break;
                }
                i39++;
            }
        } else {
            rVar = rVar2;
            break;
        }
        int i100 = zG ? 4 : 3;
        int i101 = rVar.H(bbVar) ? 16 : 8;
        int i102 = rVar.J ? 64 : 0;
        int i103 = z8 ? 128 : 0;
        if ("video/dolby-vision".equals(bbVar.T) && !b.B(context)) {
            i103 = 256;
        }
        if (zG) {
            List listD7 = D6(context, bbVar, z, true);
            if (!listD7.isEmpty()) {
                HashMap map = b18.b1.B;
                ArrayList arrayList = new ArrayList(listD7);
                Collections.sort(arrayList, new b18.x(new b18.w(context, bbVar, b44), b));
                b18.r rVar3 = (b18.r) arrayList.get(0);
                if (rVar3.G(context, bbVar)) {
                    i = rVar3.H(bbVar) ? 32 : 0;
                }
            }
        }
        return i | i100 | i101 | i102 | i103;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Surface D8(b18.r rVar) {
        boolean z;
        q qVar;
        int i;
        boolean z8;
        RuntimeException runtimeException;
        Error error;
        bh bhVar = this.N1;
        if (bhVar != null) {
            return bhVar.G();
        }
        Surface surface = this.N5;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && rVar.K) {
            return null;
        }
        l58.m.B2(DJ(rVar));
        r rVar2 = this.N6;
        if (rVar2 != null && rVar2.CF != rVar.H && rVar2 != null) {
            rVar2.release();
            this.N6 = null;
            rVar2 = null;
        }
        if (rVar2 != null) {
            return rVar2;
        }
        boolean z10 = rVar.H;
        if (z10) {
            z = false;
            if (r.B()) {
            }
            l58.m.B2(z);
            qVar = new q("ExoPlayer:PlaceholderSurface");
            i = z10 ? r.CJ : 0;
            qVar.start();
            Handler handler = new Handler(qVar.getLooper(), qVar);
            qVar.CG = handler;
            qVar.CF = new b08.r(handler);
            synchronized (qVar) {
                qVar.CG.obtainMessage(1, i, 0).sendToTarget();
                z8 = false;
                while (qVar.CK == null && qVar.CJ == null && qVar.CH == null) {
                    try {
                        qVar.wait();
                    } catch (InterruptedException unused) {
                        z8 = true;
                    }
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
            runtimeException = qVar.CJ;
            if (runtimeException == null) {
                throw runtimeException;
            }
            error = qVar.CH;
            if (error == null) {
                throw error;
            }
            r rVar3 = qVar.CK;
            rVar3.getClass();
            this.N6 = rVar3;
            return rVar3;
        }
        int i24 = r.CJ;
        z = true;
        l58.m.B2(z);
        qVar = new q("ExoPlayer:PlaceholderSurface");
        if (z10) {
        }
        qVar.start();
        Handler handler2 = new Handler(qVar.getLooper(), qVar);
        qVar.CG = handler2;
        qVar.CF = new b08.r(handler2);
        synchronized (qVar) {
            qVar.CG.obtainMessage(1, i, 0).sendToTarget();
            z8 = false;
            while (qVar.CK == null) {
                qVar.wait();
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
            runtimeException = qVar.CJ;
            if (runtimeException == null) {
                throw runtimeException;
            }
            error = qVar.CH;
            if (error == null) {
                throw error;
            }
            r rVar4 = qVar.CK;
            rVar4.getClass();
            this.N6 = rVar4;
            return rVar4;
        }
    }

    public final boolean D9(b18.r rVar) {
        if (this.N1 != null) {
            return true;
        }
        Surface surface = this.N5;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && rVar.K) || DJ(rVar);
        }
        return true;
    }

    public final boolean DB(b12.c cVar) {
        if (M() || cVar.H(536870912)) {
            return true;
        }
        long j = this.K6;
        return j == -9223372036854775807L || j - (cVar.H - this.M3.D) <= 100000;
    }

    public final void DC() {
        if (this.ND > 0) {
            this.CM.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.NC;
            int i = this.ND;
            j81.bf bfVar = this.MJ;
            Handler handler = (Handler) bfVar.CG;
            if (handler != null) {
                handler.post(new bc_(bfVar, i, j));
            }
            this.ND = 0;
            this.NC = jElapsedRealtime;
        }
    }

    public final void DD() {
        b18.p pVar;
        if (!this.NS || (pVar = this.KV) == null) {
            return;
        }
        this.NV = new n(this, pVar);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            pVar.D(bundle);
        }
    }

    public final void DF(b18.p pVar, int i, long j) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        pVar.B0(i, j);
        Trace.endSection();
        this.M2.G++;
        this.NF = 0;
        if (this.N1 == null) {
            fs fsVar = this.NP;
            boolean zEquals = fsVar.equals(fs.F);
            j81.bf bfVar = this.MJ;
            if (!zEquals && !fsVar.equals(this.NQ)) {
                this.NQ = fsVar;
                bfVar.C0(fsVar);
            }
            b4 b4Var = this.MM;
            boolean z = b4Var.G != 3;
            b4Var.G = 3;
            b4Var.N.getClass();
            b4Var.J = bx.BJ(SystemClock.elapsedRealtime());
            if (!z || (surface = this.N5) == null) {
                return;
            }
            Handler handler = (Handler) bfVar.CG;
            if (handler != null) {
                handler.post(new b13.p(bfVar, surface, SystemClock.elapsedRealtime(), (byte) 2));
            }
            this.N8 = true;
        }
    }

    public final void DG(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.N5;
        j81.bf bfVar = this.MJ;
        if (surface2 == surface) {
            if (surface != null) {
                fs fsVar = this.NQ;
                if (fsVar != null) {
                    bfVar.C0(fsVar);
                }
                Surface surface3 = this.N5;
                if (surface3 == null || !this.N8 || (handler = (Handler) bfVar.CG) == null) {
                    return;
                }
                handler.post(new b13.p(bfVar, surface3, SystemClock.elapsedRealtime(), (byte) 2));
                return;
            }
            return;
        }
        this.N5 = surface;
        bh bhVar = this.N1;
        b4 b4Var = this.MM;
        if (bhVar == null) {
            b4Var.H(surface);
        }
        this.N8 = false;
        byte b = this.CN;
        b18.p pVar = this.KV;
        boolean z = false;
        if (pVar != null) {
            if (this.N1 == null) {
                b18.r rVar = this.L3;
                rVar.getClass();
                if (!D9(rVar) || this.MW) {
                    CL();
                    C2();
                } else {
                    Surface surfaceD8 = D8(rVar);
                    if (surfaceD8 != null) {
                        pVar.V(surfaceD8);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            sm.H();
                            return;
                        }
                        pVar.K();
                    }
                    z = true;
                }
            } else {
                z = true;
            }
        }
        if (surface != null) {
            fs fsVar2 = this.NQ;
            if (fsVar2 != null) {
                bfVar.C0(fsVar2);
            }
        } else {
            this.NQ = null;
            bh bhVar2 = this.N1;
            if (bhVar2 != null) {
                bhVar2.Z();
            }
        }
        if (b == 2) {
            bh bhVar3 = this.N1;
            if (bhVar3 != null) {
                bhVar3.B2(z);
            } else {
                b4Var.D(z);
            }
        }
        DD();
    }

    public final boolean DH(long j, long j30, boolean z, boolean z8) {
        if (this.N1 != null && this.MH) {
            j30 -= -this.NX;
        }
        if (j >= -500000 || z) {
            return false;
        }
        c5 c5Var = this.CP;
        c5Var.getClass();
        int iFD = c5Var.FD(j30 - this.JZ);
        if (iFD == 0) {
            return false;
        }
        this.NJ = j30;
        boolean z10 = this.MM.K != -9223372036854775807L;
        PriorityQueue priorityQueue = this.MT;
        Iterator it = priorityQueue.iterator();
        int i = 0;
        int i24 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() < this.K0 || z10) {
                i24++;
            } else {
                i++;
            }
        }
        priorityQueue.clear();
        b14.d dVar = this.M2;
        if (z8) {
            int i39 = dVar.F + iFD;
            dVar.H += this.NG;
            dVar.F = i39 + i + i24;
        } else {
            dVar.M++;
            DL(i + iFD, this.NG);
            this.M2.F += i24;
        }
        if (BP()) {
            C2();
        }
        bh bhVar = this.N1;
        if (bhVar == null) {
            return true;
        }
        bhVar.B0(false);
        return true;
    }

    public final boolean DJ(b18.r rVar) {
        if (this.NS || D4(rVar.B)) {
            return false;
        }
        return !rVar.H || r.B();
    }

    public final void DK(b18.p pVar, int i) {
        Trace.beginSection("skipVideoBuffer");
        pVar.X(i);
        Trace.endSection();
        this.M2.H++;
    }

    public final void DL(int i, int i24) {
        b14.d dVar = this.M2;
        dVar.K += i;
        int i39 = i + i24;
        dVar.J += i39;
        this.ND += i39;
        int i100 = this.NF + i39;
        this.NF = i100;
        dVar.L = Math.max(i100, dVar.L);
        byte b = this.MK;
        if (b <= 0 || this.ND < b) {
            return;
        }
        DC();
    }

    public final void DM(long j) {
        b14.d dVar = this.M2;
        dVar.N += j;
        dVar.P++;
        this.NL += j;
        this.NM++;
    }

    @Override // b14.b
    public final void H() {
        bh bhVar = this.N1;
        if (bhVar == null) {
            b4 b4Var = this.MM;
            if (b4Var.G == 0) {
                b4Var.G = 1;
                return;
            }
            return;
        }
        int i = this.N3;
        if (i == 0 || i == 1) {
            this.N3 = 0;
        } else {
            bhVar.P();
        }
    }

    @Override // b14.b
    public final String L() {
        return "MediaCodecVideoRenderer";
    }

    @Override // b14.b
    public final boolean N() {
        if (!this.LX) {
            return false;
        }
        bh bhVar = this.N1;
        return bhVar == null || bhVar.H();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    @Override // b14.b
    public final boolean Q() {
        boolean zIsReady;
        boolean z = false;
        if (this.KL != null) {
            if (M()) {
                zIsReady = this.K2;
            } else {
                c5 c5Var = this.CP;
                c5Var.getClass();
                zIsReady = c5Var.isReady();
            }
            if (zIsReady || this.LD >= 0) {
                z = true;
            } else if (this.LB != -9223372036854775807L) {
                this.CM.getClass();
                if (SystemClock.elapsedRealtime() < this.LB) {
                    z = true;
                }
            }
        }
        bh bhVar = this.N1;
        if (bhVar != null) {
            return bhVar.N(z);
        }
        if (z && (this.KV == null || this.NS)) {
            return true;
        }
        return this.MM.C(z);
    }

    @Override // b18.v, b14.b
    public final void T() {
        b14.d dVar;
        j81.bf bfVar = this.MJ;
        this.NQ = null;
        DD();
        this.N8 = false;
        this.NV = null;
        this.NK = CV();
        byte b = 5;
        try {
            super.T();
            dVar = this.M2;
            bfVar.getClass();
            synchronized (dVar) {
            }
        } finally {
            dVar = this.M2;
            bfVar.getClass();
            synchronized (dVar) {
                Handler handler = (Handler) bfVar.CG;
                if (handler != null) {
                    handler.post(new b19.bb(bfVar, dVar, b));
                }
                bfVar.C0(fs.F);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // b14.b
    public final void V(boolean z, boolean z8) {
        boolean z10;
        bh xVar;
        this.M2 = new b14.d();
        ch chVar = this.CJ;
        chVar.getClass();
        boolean z11 = chVar.C;
        if (z11) {
            z10 = this.NT != 0;
        }
        l58.m.B2(z10);
        if (this.NS != z11) {
            this.NS = z11;
            CL();
        }
        b14.d dVar = this.M2;
        j81.bf bfVar = this.MJ;
        Handler handler = (Handler) bfVar.CG;
        if (handler != null) {
            handler.post(new bc_(bfVar, (Object) dVar, (byte) 5));
        }
        boolean z12 = this.N2;
        b4 b4Var = this.MM;
        if (!z12) {
            if (this.N4 != null && this.N1 == null) {
                t tVar = new t(this.MG, b4Var);
                tVar.B = true;
                long j = this.MR;
                tVar.C = j != -9223372036854775807L ? -j : -9223372036854775807L;
                bn bnVar = this.CM;
                bnVar.getClass();
                tVar.J = bnVar;
                l58.m.B2(!tVar.D);
                if (((b13.c6) tVar.H) == null) {
                    tVar.H = new b13.c6();
                }
                b1 b1Var = new b1(tVar);
                tVar.D = true;
                if (1 >= b1Var.B5) {
                    b1Var.B5 = 1;
                }
                SparseArray sparseArray = b1Var.D;
                if (bx.L(sparseArray, 0)) {
                    xVar = (bh) sparseArray.get(0);
                } else {
                    xVar = new x(b1Var, b1Var.B);
                    b1Var.K.add(xVar);
                    sparseArray.put(0, xVar);
                }
                this.N1 = xVar;
            }
            this.N2 = true;
        }
        bh bhVar = this.N1;
        if (bhVar == null) {
            bn bnVar2 = this.CM;
            bnVar2.getClass();
            b4Var.N = bnVar2;
            b4Var.G(!z8 ? 1 : 0);
            return;
        }
        bhVar.S(new k(this));
        b2 b2Var = this.NW;
        if (b2Var != null) {
            this.N1.J(b2Var);
        }
        if (this.N5 != null && !this.N7.equals(b08.bf.D)) {
            this.N1.V(this.N5, this.N7);
        }
        this.N1.X(this.NB);
        this.N1.W(this.KS);
        List list = this.N4;
        if (list != null) {
            this.N1.M(list);
        }
        this.N3 = !z8 ? 1 : 0;
        this.M6 = true;
    }

    @Override // b18.v, b14.b
    public final void W(long j, boolean z, boolean z8) {
        bh bhVar = this.N1;
        if (bhVar != null && !z) {
            bhVar.B0(true);
        }
        if (z8) {
            this.NJ = j;
        }
        super.W(j, z, z8);
        bh bhVar2 = this.N1;
        b4 b4Var = this.MM;
        if (bhVar2 == null) {
            b4Var.C.C();
            b4Var.H = -9223372036854775807L;
            b4Var.G = Math.min(b4Var.G, 1);
            b4Var.K = -9223372036854775807L;
            b4Var.Q = false;
        }
        b5 b5Var = this.MS;
        if (b5Var != null) {
            b5Var.C();
        }
        if (z) {
            bh bhVar3 = this.N1;
            if (bhVar3 != null) {
                bhVar3.B2(false);
            } else {
                b4Var.D(false);
            }
        }
        DD();
        this.NF = 0;
    }

    @Override // b14.b
    public final void X() {
        bh bhVar = this.N1;
        if (bhVar == null || !this.MH) {
            return;
        }
        bhVar.B();
    }

    @Override // b14.b
    public final void Z() {
        try {
            try {
                this.LH = false;
                CN();
                CL();
                b17.k kVar = this.KP;
                if (kVar != null) {
                    kVar.BT(null);
                }
                this.KP = null;
                this.N2 = false;
                this.NX = -9223372036854775807L;
                this.N0 = false;
                r rVar = this.N6;
                if (rVar != null) {
                    rVar.release();
                    this.N6 = null;
                }
            } catch (Throwable th) {
                b17.k kVar2 = this.KP;
                if (kVar2 != null) {
                    kVar2.BT(null);
                }
                this.KP = null;
                throw th;
            }
        } catch (Throwable th2) {
            this.N2 = false;
            this.NX = -9223372036854775807L;
            this.N0 = false;
            r rVar2 = this.N6;
            if (rVar2 != null) {
                rVar2.release();
                this.N6 = null;
            }
            throw th2;
        }
    }
}
