package com.anthropic.claude.mainactivity;

import android.animation.ValueAnimator;
import android.app.Application;
import android.app.HandoffActivityData;
import android.app.HandoffActivityDataRequestInfo;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import b70.w;
import c70.bx;
import c70.df;
import c70.n2;
import c70.rg;
import com.anthropic.claude.app.main.MainAppScreens;
import com.anthropic.claude.app.main.loggedin.BootstrapScreen;
import com.anthropic.claude.core.di.DiException;
import com.anthropic.claude.mainactivity.MainActivity;
import com.anthropic.claude.ui.composeactivity.b;
import d37.dd;
import d37.j8;
import d37.kk;
import d38.g9;
import d38.h5;
import d44.bc_;
import d44.g3;
import d44.gj;
import d44.gk;
import d44.gl;
import d44.gm;
import d44.gn;
import d44.gq;
import d44.gr;
import d44.gs;
import d44.gt;
import d44.hb;
import d44.hc;
import d44.hd;
import d44.hf;
import d45.bh;
import d45.bm;
import d45.q;
import d54.bn5;
import d54.bt2;
import d54.kl;
import d54.m5;
import d54.ss;
import d54.v4;
import d54.w7;
import d57.b6;
import d71.hs;
import d98.dt9;
import d98.zs;
import e37.c6;
import e4.f7;
import e50.bs;
import e54.cm;
import e89.sm;
import f04.dp;
import f4.d7;
import g16.p;
import g39.b7;
import g53.m;
import g56.b9;
import g59.z;
import g66.b4;
import g74.b3;
import g74.bb;
import g74.d;
import g74.n;
import g81.r;
import g81.s;
import g81.x;
import h24.cj;
import h34.ff;
import h75.k5;
import h80.dm;
import h80.dn;
import h81.b1;
import h9.bf;
import h9.ct;
import h91.cw;
import h93.br;
import h94.bp;
import h94.c0;
import h94.c1;
import h94.c2;
import h94.c3;
import h94.c8;
import h94.c9;
import h94.cb;
import h94.cd;
import h94.cf;
import h94.cg;
import h94.cl;
import h94.cn;
import h94.cr;
import h94.cs;
import h94.cv;
import h94.d4;
import h94.d8;
import h94.d9;
import h94.db;
import i02.dl;
import i05.bz;
import i36.bj;
import i36.dc;
import j18.bf5;
import j63.ch;
import j63.ck;
import j93.bv;
import j93.bw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import k26.bk;
import k26.g;
import k32.c;
import k32.dg;
import k51.gp;
import k51.l8;
import k56.n4;
import k67.gh;
import org.chromium.net.R;
import p51.h;
import p51.j;
import p51.l;
import p52.b2;
import p52.t;
import p52.v;
import p58.f;
import p69.k;
import p70.b8;
import p79.b5;
import p90.b0;
import p90.bd;
import z9.c7;

/* JADX INFO: loaded from: classes2.dex */
public final class MainActivity extends b implements p, b6 {
    public static final /* synthetic */ int LM = 0;
    public final c7 K5;
    public final h K6;
    public final p51.p KC;
    public final p51.p KD;
    public j72.p KF;
    public final h KL;
    public final h KM;
    public final h KN;
    public final h KP;
    public final h KV;
    public final h KW;
    public boolean L0;
    public final p51.p L1;
    public Boolean L2;
    public p69.b L3;
    public boolean L4;
    public k5 L5;
    public final bs L6;
    public final c0 L8;
    public final c1 L9;
    public final w LB;
    public boolean LC;
    public q LD;
    public b1 LF;
    public bp LG;
    public p51.p LH;
    public final p51.p LJ;
    public int LK;
    public int LL;
    public final h K7 = j.C(1, new cf(this, 11));
    public final h K8 = j.C(1, new cf(this, 12));
    public final h K9 = j.C(1, new cf(this, 13));
    public final h KB = j.C(1, new cf(this, 14));
    public final h KG = j.C(1, new cf(this, 15));
    public final h KH = j.C(1, new cf(this, 16));
    public final h KJ = j.C(1, new cf(this, 17));
    public final h KK = j.C(1, new cf(this, 18));
    public final h KQ = j.C(1, new cf(this, 4));
    public final h KR = j.C(1, new cf(this, 5));
    public final h KS = j.C(1, new cf(this, 6));
    public final h KT = j.C(1, new cf(this, 7));
    public final l8 KX = new l8();
    public final dt9 KZ = new dt9();
    public final b3 L7 = new b3();

    /* JADX WARN: Type inference failed for: r0v50, types: [h94.c0] */
    public MainActivity() {
        final byte b = 2;
        final byte b44 = 0;
        final byte b56 = 1;
        this.K5 = new c7(b8.B(cn.class), new cg(this, b44), new br(b), new cg(this, b56));
        byte b78 = 10;
        this.K6 = j.C(1, new cf(this, b78));
        byte b88 = 8;
        this.KC = j.D(new c2(this, b88));
        byte b100 = 9;
        this.KD = j.D(new c2(this, b100));
        this.KL = j.C(1, new cf(this, b44));
        this.KM = j.C(1, new cf(this, b56));
        this.KN = j.C(1, new cf(this, b));
        byte b101 = 3;
        this.KP = j.C(1, new cf(this, b101));
        this.KV = j.C(1, new cf(this, b88));
        this.KW = j.C(1, new cf(this, b100));
        this.L1 = j.D(new c2(this, b78));
        this.L6 = new bs(new f7(this, (byte) 20), new k(this) { // from class: h94.c0
            public final /* synthetic */ MainActivity CG;

            {
                this.CG = this;
            }

            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean z;
                boolean zBooleanValue;
                boolean z8;
                boolean z10;
                gh ghVar;
                byte b102 = b;
                Object objW = p52.b9.CF;
                h9.bs bsVar = h9.l.B;
                MainActivity mainActivity = this.CG;
                byte b103 = 4;
                switch (b102) {
                    case 0:
                        k26.g gVar = (k26.g) obj;
                        int iIntValue = ((Integer) obj3).intValue();
                        int i = MainActivity.LM;
                        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                        bfVar.CD(-779428613);
                        int i24 = (iIntValue & 14) ^ 6;
                        boolean z11 = true;
                        if ((i24 <= 4 || !bfVar.L(gVar)) && (iIntValue & 6) != 4) {
                            z11 = false;
                        }
                        Object objBV = bfVar.BV();
                        if (z11 || objBV == bsVar) {
                            objBV = Boolean.valueOf(MainActivity.BM(gVar).contains(new g74.b1(mainActivity.B6())));
                            bfVar.CQ(objBV);
                        }
                        if (((Boolean) objBV).booleanValue()) {
                            bfVar.CD(-1706585242);
                        } else {
                            bfVar.CD(-1706584628);
                            boolean zN = bfVar.N(mainActivity);
                            boolean z12 = true;
                            if ((i24 <= 4 || !bfVar.L(gVar)) && (iIntValue & 6) != 4) {
                                z12 = false;
                            }
                            objW = d50.bz.W((p69.g) g51.r.C(bfVar, z12 | zN, new h83.cv(mainActivity, gVar, (byte) 22)), bfVar);
                        }
                        bfVar.Z(false);
                        bfVar.Z(false);
                        return objW;
                    case 1:
                        p69.j jVar = (p69.j) obj;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        int i39 = MainActivity.LM;
                        h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                        bfVar2.CD(-159679063);
                        boolean zN2 = bfVar2.N(mainActivity);
                        Object objBV2 = bfVar2.BV();
                        if (zN2 || objBV2 == bsVar) {
                            objBV2 = new c1(mainActivity, b103);
                            bfVar2.CQ(objBV2);
                        }
                        p69.g gVar2 = (p69.g) objBV2;
                        bfVar2.CD(-1503033756);
                        i32.b bVar = (i32.b) g17.b.C(i32.b.class, bfVar2);
                        if (d50.bz.B4(bVar, bfVar2, 0)) {
                            bfVar2.CD(-1306416017);
                            z = !((Boolean) jVar.invoke(bfVar2, Integer.valueOf(iIntValue2 & 14))).booleanValue();
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-1844223732);
                            bfVar2.Z(false);
                            z = true;
                        }
                        if (z) {
                            bfVar2.CD(-1844223267);
                            bfVar2.Z(false);
                            zBooleanValue = true;
                        } else {
                            bfVar2.CD(-1844175175);
                            Object objBV3 = bfVar2.BV();
                            if (objBV3 == bsVar) {
                                AtomicReference atomicReference = k56.n.B;
                                objBV3 = Boolean.valueOf(k56.n.F());
                                bfVar2.CQ(objBV3);
                            }
                            zBooleanValue = ((Boolean) objBV3).booleanValue();
                            bfVar2.Z(false);
                        }
                        if (zBooleanValue) {
                            bfVar2.CD(-1844221996);
                            bfVar2.Z(false);
                            z8 = true;
                        } else {
                            bfVar2.CD(-1306414192);
                            Object objBV4 = bfVar2.BV();
                            if (objBV4 == bsVar) {
                                g21.k kVar = bVar.B;
                                d47.b3.C.getClass();
                                objBV4 = Boolean.valueOf(g21.p.C(kVar, d47.b3.BD()));
                                bfVar2.CQ(objBV4);
                            }
                            z8 = !((Boolean) objBV4).booleanValue();
                            bfVar2.Z(false);
                        }
                        if (z8) {
                            bfVar2.CD(-1844220508);
                            z10 = true;
                        } else {
                            bfVar2.CD(-1306412674);
                            z10 = !d50.bz.X(bfVar2);
                        }
                        bfVar2.Z(false);
                        if (z10) {
                            bfVar2.Z(false);
                            ghVar = null;
                        } else {
                            g66.bg bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar2);
                            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141e28, bfVar2);
                            d50.b5 b5Var = (d50.b5) g17.b.C(d50.b5.class, bfVar2);
                            p69.b bVarBP = kl.BP(bfVar2);
                            boolean zL = bfVar2.L(bgVar) | bfVar2.L(strS) | bfVar2.L(bVarBP);
                            Object objBV5 = bfVar2.BV();
                            if (zL || objBV5 == bsVar) {
                                objBV5 = new gh(strS, new d2.bt(gVar2, b5Var, bVarBP, bgVar, (byte) 6));
                                bfVar2.CQ(objBV5);
                            }
                            ghVar = (gh) objBV5;
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                        return ghVar;
                    default:
                        k26.c cVar = (k26.c) obj;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        int i100 = MainActivity.LM;
                        h9.bf bfVar3 = (h9.bf) ((h9.m) obj2);
                        bfVar3.CD(-813241834);
                        Object objBV6 = bfVar3.BV();
                        if (objBV6 == bsVar) {
                            AtomicReference atomicReference2 = k56.n.B;
                            objBV6 = Boolean.valueOf(k56.n.F());
                            bfVar3.CQ(objBV6);
                        }
                        if (((Boolean) objBV6).booleanValue()) {
                            bfVar3.CD(158652833);
                        } else {
                            bfVar3.CD(158653479);
                            boolean zN3 = bfVar3.N(mainActivity);
                            boolean z13 = true;
                            if ((((iIntValue3 & 14) ^ 6) <= 4 || !bfVar3.L(cVar)) && (iIntValue3 & 6) != 4) {
                                z13 = false;
                            }
                            objW = d50.bz.W((p69.g) g51.r.C(bfVar3, z13 | zN3, new h83.cv(mainActivity, cVar, (byte) 23)), bfVar3);
                        }
                        bfVar3.Z(false);
                        bfVar3.Z(false);
                        return objW;
                }
            }
        }, new k(this) { // from class: h94.c0
            public final /* synthetic */ MainActivity CG;

            {
                this.CG = this;
            }

            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean z;
                boolean zBooleanValue;
                boolean z8;
                boolean z10;
                gh ghVar;
                byte b102 = b44;
                Object objW = p52.b9.CF;
                h9.bs bsVar = h9.l.B;
                MainActivity mainActivity = this.CG;
                byte b103 = 4;
                switch (b102) {
                    case 0:
                        k26.g gVar = (k26.g) obj;
                        int iIntValue = ((Integer) obj3).intValue();
                        int i = MainActivity.LM;
                        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                        bfVar.CD(-779428613);
                        int i24 = (iIntValue & 14) ^ 6;
                        boolean z11 = true;
                        if ((i24 <= 4 || !bfVar.L(gVar)) && (iIntValue & 6) != 4) {
                            z11 = false;
                        }
                        Object objBV = bfVar.BV();
                        if (z11 || objBV == bsVar) {
                            objBV = Boolean.valueOf(MainActivity.BM(gVar).contains(new g74.b1(mainActivity.B6())));
                            bfVar.CQ(objBV);
                        }
                        if (((Boolean) objBV).booleanValue()) {
                            bfVar.CD(-1706585242);
                        } else {
                            bfVar.CD(-1706584628);
                            boolean zN = bfVar.N(mainActivity);
                            boolean z12 = true;
                            if ((i24 <= 4 || !bfVar.L(gVar)) && (iIntValue & 6) != 4) {
                                z12 = false;
                            }
                            objW = d50.bz.W((p69.g) g51.r.C(bfVar, z12 | zN, new h83.cv(mainActivity, gVar, (byte) 22)), bfVar);
                        }
                        bfVar.Z(false);
                        bfVar.Z(false);
                        return objW;
                    case 1:
                        p69.j jVar = (p69.j) obj;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        int i39 = MainActivity.LM;
                        h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                        bfVar2.CD(-159679063);
                        boolean zN2 = bfVar2.N(mainActivity);
                        Object objBV2 = bfVar2.BV();
                        if (zN2 || objBV2 == bsVar) {
                            objBV2 = new c1(mainActivity, b103);
                            bfVar2.CQ(objBV2);
                        }
                        p69.g gVar2 = (p69.g) objBV2;
                        bfVar2.CD(-1503033756);
                        i32.b bVar = (i32.b) g17.b.C(i32.b.class, bfVar2);
                        if (d50.bz.B4(bVar, bfVar2, 0)) {
                            bfVar2.CD(-1306416017);
                            z = !((Boolean) jVar.invoke(bfVar2, Integer.valueOf(iIntValue2 & 14))).booleanValue();
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-1844223732);
                            bfVar2.Z(false);
                            z = true;
                        }
                        if (z) {
                            bfVar2.CD(-1844223267);
                            bfVar2.Z(false);
                            zBooleanValue = true;
                        } else {
                            bfVar2.CD(-1844175175);
                            Object objBV3 = bfVar2.BV();
                            if (objBV3 == bsVar) {
                                AtomicReference atomicReference = k56.n.B;
                                objBV3 = Boolean.valueOf(k56.n.F());
                                bfVar2.CQ(objBV3);
                            }
                            zBooleanValue = ((Boolean) objBV3).booleanValue();
                            bfVar2.Z(false);
                        }
                        if (zBooleanValue) {
                            bfVar2.CD(-1844221996);
                            bfVar2.Z(false);
                            z8 = true;
                        } else {
                            bfVar2.CD(-1306414192);
                            Object objBV4 = bfVar2.BV();
                            if (objBV4 == bsVar) {
                                g21.k kVar = bVar.B;
                                d47.b3.C.getClass();
                                objBV4 = Boolean.valueOf(g21.p.C(kVar, d47.b3.BD()));
                                bfVar2.CQ(objBV4);
                            }
                            z8 = !((Boolean) objBV4).booleanValue();
                            bfVar2.Z(false);
                        }
                        if (z8) {
                            bfVar2.CD(-1844220508);
                            z10 = true;
                        } else {
                            bfVar2.CD(-1306412674);
                            z10 = !d50.bz.X(bfVar2);
                        }
                        bfVar2.Z(false);
                        if (z10) {
                            bfVar2.Z(false);
                            ghVar = null;
                        } else {
                            g66.bg bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar2);
                            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141e28, bfVar2);
                            d50.b5 b5Var = (d50.b5) g17.b.C(d50.b5.class, bfVar2);
                            p69.b bVarBP = kl.BP(bfVar2);
                            boolean zL = bfVar2.L(bgVar) | bfVar2.L(strS) | bfVar2.L(bVarBP);
                            Object objBV5 = bfVar2.BV();
                            if (zL || objBV5 == bsVar) {
                                objBV5 = new gh(strS, new d2.bt(gVar2, b5Var, bVarBP, bgVar, (byte) 6));
                                bfVar2.CQ(objBV5);
                            }
                            ghVar = (gh) objBV5;
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                        return ghVar;
                    default:
                        k26.c cVar = (k26.c) obj;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        int i100 = MainActivity.LM;
                        h9.bf bfVar3 = (h9.bf) ((h9.m) obj2);
                        bfVar3.CD(-813241834);
                        Object objBV6 = bfVar3.BV();
                        if (objBV6 == bsVar) {
                            AtomicReference atomicReference2 = k56.n.B;
                            objBV6 = Boolean.valueOf(k56.n.F());
                            bfVar3.CQ(objBV6);
                        }
                        if (((Boolean) objBV6).booleanValue()) {
                            bfVar3.CD(158652833);
                        } else {
                            bfVar3.CD(158653479);
                            boolean zN3 = bfVar3.N(mainActivity);
                            boolean z13 = true;
                            if ((((iIntValue3 & 14) ^ 6) <= 4 || !bfVar3.L(cVar)) && (iIntValue3 & 6) != 4) {
                                z13 = false;
                            }
                            objW = d50.bz.W((p69.g) g51.r.C(bfVar3, z13 | zN3, new h83.cv(mainActivity, cVar, (byte) 23)), bfVar3);
                        }
                        bfVar3.Z(false);
                        bfVar3.Z(false);
                        return objW;
                }
            }
        });
        this.L8 = new k(this) { // from class: h94.c0
            public final /* synthetic */ MainActivity CG;

            {
                this.CG = this;
            }

            @Override // p69.k
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean z;
                boolean zBooleanValue;
                boolean z8;
                boolean z10;
                gh ghVar;
                byte b102 = b56;
                Object objW = p52.b9.CF;
                h9.bs bsVar = h9.l.B;
                MainActivity mainActivity = this.CG;
                byte b103 = 4;
                switch (b102) {
                    case 0:
                        k26.g gVar = (k26.g) obj;
                        int iIntValue = ((Integer) obj3).intValue();
                        int i = MainActivity.LM;
                        h9.bf bfVar = (h9.bf) ((h9.m) obj2);
                        bfVar.CD(-779428613);
                        int i24 = (iIntValue & 14) ^ 6;
                        boolean z11 = true;
                        if ((i24 <= 4 || !bfVar.L(gVar)) && (iIntValue & 6) != 4) {
                            z11 = false;
                        }
                        Object objBV = bfVar.BV();
                        if (z11 || objBV == bsVar) {
                            objBV = Boolean.valueOf(MainActivity.BM(gVar).contains(new g74.b1(mainActivity.B6())));
                            bfVar.CQ(objBV);
                        }
                        if (((Boolean) objBV).booleanValue()) {
                            bfVar.CD(-1706585242);
                        } else {
                            bfVar.CD(-1706584628);
                            boolean zN = bfVar.N(mainActivity);
                            boolean z12 = true;
                            if ((i24 <= 4 || !bfVar.L(gVar)) && (iIntValue & 6) != 4) {
                                z12 = false;
                            }
                            objW = d50.bz.W((p69.g) g51.r.C(bfVar, z12 | zN, new h83.cv(mainActivity, gVar, (byte) 22)), bfVar);
                        }
                        bfVar.Z(false);
                        bfVar.Z(false);
                        return objW;
                    case 1:
                        p69.j jVar = (p69.j) obj;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        int i39 = MainActivity.LM;
                        h9.bf bfVar2 = (h9.bf) ((h9.m) obj2);
                        bfVar2.CD(-159679063);
                        boolean zN2 = bfVar2.N(mainActivity);
                        Object objBV2 = bfVar2.BV();
                        if (zN2 || objBV2 == bsVar) {
                            objBV2 = new c1(mainActivity, b103);
                            bfVar2.CQ(objBV2);
                        }
                        p69.g gVar2 = (p69.g) objBV2;
                        bfVar2.CD(-1503033756);
                        i32.b bVar = (i32.b) g17.b.C(i32.b.class, bfVar2);
                        if (d50.bz.B4(bVar, bfVar2, 0)) {
                            bfVar2.CD(-1306416017);
                            z = !((Boolean) jVar.invoke(bfVar2, Integer.valueOf(iIntValue2 & 14))).booleanValue();
                            bfVar2.Z(false);
                        } else {
                            bfVar2.CD(-1844223732);
                            bfVar2.Z(false);
                            z = true;
                        }
                        if (z) {
                            bfVar2.CD(-1844223267);
                            bfVar2.Z(false);
                            zBooleanValue = true;
                        } else {
                            bfVar2.CD(-1844175175);
                            Object objBV3 = bfVar2.BV();
                            if (objBV3 == bsVar) {
                                AtomicReference atomicReference = k56.n.B;
                                objBV3 = Boolean.valueOf(k56.n.F());
                                bfVar2.CQ(objBV3);
                            }
                            zBooleanValue = ((Boolean) objBV3).booleanValue();
                            bfVar2.Z(false);
                        }
                        if (zBooleanValue) {
                            bfVar2.CD(-1844221996);
                            bfVar2.Z(false);
                            z8 = true;
                        } else {
                            bfVar2.CD(-1306414192);
                            Object objBV4 = bfVar2.BV();
                            if (objBV4 == bsVar) {
                                g21.k kVar = bVar.B;
                                d47.b3.C.getClass();
                                objBV4 = Boolean.valueOf(g21.p.C(kVar, d47.b3.BD()));
                                bfVar2.CQ(objBV4);
                            }
                            z8 = !((Boolean) objBV4).booleanValue();
                            bfVar2.Z(false);
                        }
                        if (z8) {
                            bfVar2.CD(-1844220508);
                            z10 = true;
                        } else {
                            bfVar2.CD(-1306412674);
                            z10 = !d50.bz.X(bfVar2);
                        }
                        bfVar2.Z(false);
                        if (z10) {
                            bfVar2.Z(false);
                            ghVar = null;
                        } else {
                            g66.bg bgVar = (g66.bg) g17.b.C(g66.bg.class, bfVar2);
                            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f141e28, bfVar2);
                            d50.b5 b5Var = (d50.b5) g17.b.C(d50.b5.class, bfVar2);
                            p69.b bVarBP = kl.BP(bfVar2);
                            boolean zL = bfVar2.L(bgVar) | bfVar2.L(strS) | bfVar2.L(bVarBP);
                            Object objBV5 = bfVar2.BV();
                            if (zL || objBV5 == bsVar) {
                                objBV5 = new gh(strS, new d2.bt(gVar2, b5Var, bVarBP, bgVar, (byte) 6));
                                bfVar2.CQ(objBV5);
                            }
                            ghVar = (gh) objBV5;
                            bfVar2.Z(false);
                        }
                        bfVar2.Z(false);
                        return ghVar;
                    default:
                        k26.c cVar = (k26.c) obj;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        int i100 = MainActivity.LM;
                        h9.bf bfVar3 = (h9.bf) ((h9.m) obj2);
                        bfVar3.CD(-813241834);
                        Object objBV6 = bfVar3.BV();
                        if (objBV6 == bsVar) {
                            AtomicReference atomicReference2 = k56.n.B;
                            objBV6 = Boolean.valueOf(k56.n.F());
                            bfVar3.CQ(objBV6);
                        }
                        if (((Boolean) objBV6).booleanValue()) {
                            bfVar3.CD(158652833);
                        } else {
                            bfVar3.CD(158653479);
                            boolean zN3 = bfVar3.N(mainActivity);
                            boolean z13 = true;
                            if ((((iIntValue3 & 14) ^ 6) <= 4 || !bfVar3.L(cVar)) && (iIntValue3 & 6) != 4) {
                                z13 = false;
                            }
                            objW = d50.bz.W((p69.g) g51.r.C(bfVar3, z13 | zN3, new h83.cv(mainActivity, cVar, (byte) 23)), bfVar3);
                        }
                        bfVar3.Z(false);
                        bfVar3.Z(false);
                        return objW;
                }
            }
        };
        this.L9 = new c1(this, b44);
        this.LB = new w(new c1(this, b56));
        this.LJ = j.D(new br(this, b101));
    }

    public static String BJ() {
        c cVar;
        String str = null;
        b9 b9Var = (b9) ss.H(b9.class, null);
        b4 b4VarB = ((g67.w) ss.H(g67.w.class, null)).B();
        if (b4VarB != null && (cVar = (c) b4VarB.C) != null) {
            str = cVar.B;
        }
        return i3.b.W(b9Var, str);
    }

    public static List BM(g gVar) {
        String strB2 = k26.h.B2(gVar);
        List list = null;
        if (strB2 != null) {
            b7 b7Var = (b7) ss.H(b7.class, null);
            synchronized (b7Var.C) {
                list = (List) b7Var.G.get(new k32.c7(strB2));
                if (list == null) {
                    list = p52.b9.CF;
                }
            }
        }
        return list == null ? p52.b9.CF : list;
    }

    public final c68.b1 B0() {
        return (c68.b1) this.K8.getValue();
    }

    public final n B1() {
        return (n) this.KL.getValue();
    }

    public final g45.k B2() {
        return (g45.k) this.KB.getValue();
    }

    public final i58.q B3() {
        return (i58.q) this.LJ.getValue();
    }

    public final cr B4() {
        return (cr) this.K7.getValue();
    }

    public final m B5() {
        return (m) this.KJ.getValue();
    }

    public final int B6() {
        return ((g74.b1) this.L1.getValue()).B;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d3 A[LOOP:1: B:84:0x01cd->B:86:0x01d3, LOOP_END] */
    public final void B7(Intent intent, p69.b bVar) {
        Object qVar;
        d4 d4Var;
        String[] strArrP;
        p69.b bVar2;
        Iterator it;
        boolean zB;
        Object next;
        Object next2;
        s sVar = (s) this.KT.getValue();
        long jB = sVar.B.B();
        g28.g gVar = sVar.C;
        Iterable iterableValues = gVar.values();
        iterableValues.getClass();
        Iterator it2 = iterableValues.iterator();
        while (it2.hasNext()) {
            if (((g81.p) it2.next()).C() < jB - 60000) {
                it2.remove();
            }
        }
        if (intent == null || !h94.b.D(intent)) {
            qVar = new g81.q(intent);
        } else if (g28.c.V(intent)) {
            Intent intentPutExtra = new Intent().setComponent(new ComponentName(this, (Class<?>) MainActivity.class)).putExtra("com.anthropic.claude.intent.extra.FORWARDED_BY_DEEP_LINK", true);
            intentPutExtra.getClass();
            qVar = new g81.q(intentPutExtra.setFlags(intent.getFlags()));
        } else {
            String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID");
            if (strQ == null) {
                qVar = new g81.q(intent);
            } else {
                g81.p pVar = (g81.p) gVar.remove(strQ);
                if (pVar != null) {
                    Intent intentB = pVar.B();
                    intentB.setComponent(new ComponentName(this, (Class<?>) MainActivity.class));
                    intentB.setFlags(intent.getFlags());
                    qVar = new g81.q(intentB);
                } else {
                    String strQ2 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_KIND");
                    Iterator it3 = g81.w.CN.iterator();
                    do {
                        next = null;
                        if (!it3.hasNext()) {
                            break;
                        } else {
                            next = it3.next();
                        }
                    } while (!((g81.w) next).getId().equals(strQ2));
                    g81.w wVar = (g81.w) next;
                    String strQ3 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_SCHEME");
                    Iterator it4 = rg.CL.iterator();
                    do {
                        next2 = null;
                        if (!it4.hasNext()) {
                            break;
                        } else {
                            next2 = it4.next();
                        }
                    } while (!p70.q.H(((rg) next2).name(), strQ3));
                    rg rgVar = (rg) next2;
                    if (rgVar == null) {
                        rgVar = rg.OTHER;
                    }
                    String strQ4 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_PATH_WORD");
                    String strB = null;
                    if (strQ4 != null) {
                        List list = d9.B;
                        strB = db.B(strQ4);
                    }
                    Intent intentPutExtra2 = new Intent().setComponent(new ComponentName(this, (Class<?>) MainActivity.class)).putExtra("com.anthropic.claude.intent.extra.FORWARDED_BY_DEEP_LINK", true);
                    intentPutExtra2.getClass();
                    qVar = new r(intentPutExtra2, new gj(13, rgVar, strB), wVar);
                }
            }
        }
        boolean z = qVar instanceof g81.q;
        h hVar = this.K9;
        if (!z) {
            r rVar = (r) qVar;
            g81.w wVarD = rVar.D();
            if (wVarD != null) {
                j78.cf.CK((k64.n) this.KW.getValue(), wVarD.B(), null, k64.k.CG, null, false, 26);
                ((x) ((g81.n) this.KV.getValue())).B(wVarD, rVar.B().B39());
            }
            ((g3) ((bc_) hVar.getValue())).B(rVar.C(), rVar.B(), new g74.b1(B6()));
            return;
        }
        Intent intent2 = ((g81.q) qVar).B;
        if (intent2 == null || g28.c.V(intent2)) {
            d4Var = d4.CF;
        } else {
            if (h94.b.D(intent2)) {
                zB = cv.B(intent2);
            } else {
                zB = false;
                if (h94.b.K(intent2) != null) {
                    zB = true;
                }
            }
            if (zB) {
                d4Var = (d4) bVar.invoke();
            } else {
                d4Var = d4.CF;
            }
        }
        gt gtVarC = ((cl) this.K6.getValue()).C(intent2, this, new g74.b1(B6()), d4Var);
        if (intent2 != null && !g28.c.V(intent2)) {
            if ((gtVarC instanceof gs) || (gtVarC instanceof gk) || (gtVarC instanceof gr)) {
                l8 l8Var = this.KX;
                bVar2 = l8Var.B;
                if (bVar2 != null) {
                    bVar2.invoke();
                }
                it = b2.DT(l8Var.C).iterator();
                while (it.hasNext()) {
                    ((gp) it.next()).G(null);
                }
            } else {
                if (gtVarC != null && !gtVarC.equals(gl.CH) && !(gtVarC instanceof gj) && !gtVarC.equals(gm.CH) && !gtVarC.equals(gn.CH) && !gtVarC.equals(d44.gp.CH) && !gtVarC.equals(gq.CH)) {
                    o80.k.X();
                    return;
                }
                if (h94.b.M(intent2)) {
                    l8 l8Var2 = this.KX;
                    bVar2 = l8Var2.B;
                    if (bVar2 != null) {
                        bVar2.invoke();
                    }
                    it = b2.DT(l8Var2.C).iterator();
                    while (it.hasNext()) {
                        ((gp) it.next()).G(null);
                    }
                }
            }
        }
        ((g3) ((bc_) hVar.getValue())).B(intent2, gtVarC, new g74.b1(B6()));
        if (intent2 != null) {
            if (g28.c.V(intent2)) {
                intent2 = null;
            }
            if (intent2 != null) {
                g28.h.C.remove(Long.valueOf(g28.c.J(intent2, "com.anthropic.claude.intent.extra.PROCESS_STAMP", 0L)));
                if (!h94.b.D(intent2) || (strArrP = g28.c.P(intent2, "com.anthropic.claude.intent.extra.PERMISSIONS_NEEDED")) == null) {
                    return;
                }
                p90.b9.BF(z9.c0.G(this), null, 0, new g12.x(this, b2.DZ(t.C0(strArrP)), (byte) 12), 3);
            }
        }
    }

    public final boolean B8(int i) {
        z zVar = z.CG;
        boolean zB = false;
        try {
            d dVarB = ((bb) this.KM.getValue()).B(v.B1(new g74.b1(B6())));
            if (dVarB != null) {
                zB = dVarB.B();
            }
        } catch (NullPointerException e) {
            if (j77.w.B9(e)) {
                zB = true;
            } else {
                g59.b1 b1Var = g59.b1.B;
                g59.b1.L(e, "A New window start couldn't be handed to another window, so a second one opened", zVar, 8);
            }
        } catch (RuntimeException e14) {
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.L(e14, "A New window start couldn't be handed to another window, so a second one opened", zVar, 8);
        }
        if (zB) {
            c68.m.H(B0(), new bx(f89.p.C2(this), i, (byte) 20));
        }
        return zB;
    }

    public final boolean B9(NullPointerException nullPointerException) {
        View viewPeekDecorView;
        StackTraceElement stackTraceElement;
        boolean zB9 = j77.w.B9(nullPointerException);
        if (!zB9) {
            if (Build.VERSION.SDK_INT < 36 || !isInMultiWindowMode() || nullPointerException.getCause() != null || nullPointerException.getMessage() != null) {
                return false;
            }
            StackTraceElement[] stackTrace = nullPointerException.getStackTrace();
            stackTrace.getClass();
            int length = stackTrace.length;
            int i = 0;
            while (true) {
                stackTraceElement = null;
                if (i >= length) {
                    break;
                }
                stackTraceElement = stackTrace[i];
                if (!p70.q.H(stackTraceElement.getClassName(), "android.os.Parcel")) {
                    break;
                }
                i++;
            }
            if (!p70.q.H(stackTraceElement != null ? stackTraceElement.getClassName() : null, "android.app.IActivityTaskManager$Stub$Proxy") || !p70.q.H(stackTraceElement.getMethodName(), "startActivity")) {
                return false;
            }
        }
        Window window = getWindow();
        if (window != null && (viewPeekDecorView = window.peekDecorView()) != null) {
            viewPeekDecorView.cancelPendingInputEvents();
        }
        List listS = v.S(zB9 ? "activity_start_npe_ignored" : "activity_start_npe_ignored_without_system_stack_trace");
        String str = zB9 ? "Ignored a NullPointerException from Android's ActivityMetricsLogger as the app starts another screen" : "Ignored a NullPointerException without the system's stack trace as the app starts another screen in a multi-window mode";
        Map mapSingletonMap = Collections.singletonMap("multi_window", Boolean.valueOf(isInMultiWindowMode()));
        mapSingletonMap.getClass();
        dp.C8(listS, z.CG, str, nullPointerException, false, mapSingletonMap, null, 168);
        return true;
    }

    public final void BB(Intent intent, boolean z) {
        Object lVar;
        if (!g04.b.B5(intent) || g28.c.V(intent)) {
            return;
        }
        g21.t tVar = (g21.t) ss.H(g21.t.class, null);
        j63.cf.C.getClass();
        if (g21.p.N(tVar, j63.cf.N())) {
            dl dlVarB = ((j69.b) ((j69.k) this.KS.getValue())).B(this, z);
            if (Build.VERSION.SDK_INT >= 35) {
                try {
                    lVar = Boolean.valueOf(dlVarB.BZ());
                } catch (Throwable th) {
                    lVar = new l(th);
                }
                Object obj = Boolean.FALSE;
                if (lVar instanceof l) {
                    lVar = obj;
                }
                if (((Boolean) lVar).booleanValue()) {
                    return;
                }
            }
            boolean zD = g28.c.D(intent, "com.anthropic.claude.intent.extra.FORWARDED_BY_DEEP_LINK", false);
            j69.k kVar = (j69.k) this.KS.getValue();
            boolean z8 = !zD;
            ComponentName component = intent.getComponent();
            boolean zH = p70.q.H(component != null ? component.getClassName() : null, "com.anthropic.claude.mainactivity.AppOnlyCheckedShare");
            j63.cf.C.getClass();
            boolean zN = g21.p.N(tVar, j63.cf.L());
            g16.m mVar = g16.q.C;
            if (mVar == null) {
                throw new DiException("No global Di: call startDi { } first", null);
            }
            if (mVar.J().J(j69.l.class, null) == null) {
                i93.m.B6(intent, this, dlVarB, kVar, "mainactivity_share_refused", z8, zH, zN);
            } else {
                o80.k.T();
            }
        }
    }

    public final boolean BC() {
        return (isInMultiWindowMode() || getResources().getConfiguration().screenHeightDp < 480 || ((AccessibilityManager) getSystemService(AccessibilityManager.class)).isTouchExplorationEnabled()) ? false : true;
    }

    public final void BD() {
        this.LB.P(new g59.m("this window showed a screen before its session loaded"));
        ((cn) this.K5.getValue()).C.setValue(Boolean.TRUE);
        j07.k kVar = j07.k.M;
        if (kVar.G == null) {
            kVar.G = Long.valueOf(SystemClock.uptimeMillis());
            kVar.K = kVar.C();
        }
        ((bn5) ss.H(bn5.class, null)).start();
        Bitmap.createBitmap(64, 64, Bitmap.Config.ALPHA_8).prepareToDraw();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122 A[LOOP:1: B:60:0x0120->B:61:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:68:0x0153  */
    public final String BF() {
        i36.j jVar;
        dc dcVar;
        bh bhVar;
        d48.b7 b7Var;
        bm bmVar;
        String str;
        BootstrapScreen.NeedsBootstrap needsBootstrap;
        boolean z;
        List listC0;
        ArrayList arrayList;
        int size;
        int i;
        String str2;
        b0 b0Var;
        q qVar = this.LD;
        if (qVar != null) {
            b1 b1Var = this.LF;
            if (b1Var != null) {
                b1Var.invoke();
                Boolean boolB = ((w7) p.J().J().G(w7.class, null)).B();
                if (boolB != null) {
                    if (boolB.booleanValue()) {
                        this.LF = null;
                    } else {
                        Configuration configuration = getResources().getConfiguration();
                        if (configuration.keyboard == 2 && configuration.hardKeyboardHidden == 1) {
                            this.LF = null;
                        } else if (((b9) ss.H(b9.class, null)).N() == g56.k.SYSTEM || Build.VERSION.SDK_INT < 29) {
                            jVar = (i36.j) ss.H(i36.j.class, null);
                            dcVar = (dc) ss.H(dc.class, null);
                            bhVar = qVar.B;
                            if (bhVar != null) {
                                if (((Boolean) qVar.D.invoke()).booleanValue()) {
                                    bhVar = null;
                                }
                                if (bhVar != null) {
                                    b7Var = bhVar.KD;
                                    bmVar = bhVar.LF;
                                    if (bmVar == null) {
                                        str = null;
                                    } else {
                                        if (bmVar.C == b7Var.F.N() || bhVar.KC.D()) {
                                            bmVar = null;
                                        }
                                        if (bmVar != null) {
                                            String str3 = bmVar.B;
                                            j4.b1 b1Var2 = b7Var.D;
                                            dg dgVar = new dg(str3);
                                            p51.b2 b2Var = p51.b2.B;
                                            b1Var2.put(dgVar, b2Var);
                                            b7Var.H = false;
                                            b0Var = bhVar.LD;
                                            if (b0Var != null || !b0Var.C5(b2Var)) {
                                                bh.PD(bhVar, false, 7);
                                            }
                                            str = bmVar.B;
                                        } else {
                                            str = null;
                                        }
                                    }
                                    if (str != null) {
                                        qVar.B();
                                        c67.p pVar = c67.p.CP;
                                        BootstrapScreen.Bootstrapped bootstrapped = new BootstrapScreen.Bootstrapped(str, pVar);
                                        qVar.F = bootstrapped;
                                        needsBootstrap = new BootstrapScreen.NeedsBootstrap(str, pVar);
                                        z = qVar.C;
                                        if (!z) {
                                            bj.Q(dcVar, needsBootstrap);
                                        }
                                        if (z) {
                                            needsBootstrap = null;
                                        }
                                        listC0 = t.C0(new i36.c[]{needsBootstrap != null ? bj.T(needsBootstrap) : null, bj.T(bootstrapped)});
                                        jVar.CP = listC0;
                                        arrayList = (ArrayList) listC0;
                                        size = arrayList.size();
                                        i = 0;
                                        while (i < size) {
                                            Object obj = arrayList.get(i);
                                            i++;
                                            jVar.H(qVar, (i36.c) obj);
                                        }
                                        if (!p70.q.H(jVar.CN.CF.getValue(), b2.CF(listC0))) {
                                            jVar.CP = p52.b9.CF;
                                        }
                                        h47.d.C3(bootstrapped.C);
                                        this.LF = null;
                                        g59.b1 b1Var3 = g59.b1.B;
                                        if (qVar.C) {
                                            str2 = "on_create_reopened";
                                        } else {
                                            str2 = "on_create_opened";
                                        }
                                        g59.b1.B(str2, "session_load_start");
                                        i36.cg cgVar = (i36.cg) p.J().J().G(i36.cg.class, null);
                                        cgVar.B.getValue();
                                        cgVar.C.getValue();
                                        cgVar.D.getValue();
                                        cgVar.F.getValue();
                                        cgVar.G.getValue();
                                        BD();
                                    }
                                }
                            }
                        } else {
                            ArrayList arrayListBF = j93.bh.BF();
                            bv bvVar = bv.B;
                            if (arrayListBF.isEmpty()) {
                                jVar = (i36.j) ss.H(i36.j.class, null);
                                dcVar = (dc) ss.H(dc.class, null);
                                bhVar = qVar.B;
                                if (bhVar != null) {
                                    if (((Boolean) qVar.D.invoke()).booleanValue()) {
                                        bhVar = null;
                                    }
                                    if (bhVar != null) {
                                        b7Var = bhVar.KD;
                                        bmVar = bhVar.LF;
                                        if (bmVar == null) {
                                            str = null;
                                        } else {
                                            if (bmVar.C == b7Var.F.N()) {
                                                bmVar = null;
                                            } else {
                                                bmVar = null;
                                            }
                                            if (bmVar != null) {
                                                String str4 = bmVar.B;
                                                j4.b1 b1Var4 = b7Var.D;
                                                dg dgVar2 = new dg(str4);
                                                p51.b2 b2Var2 = p51.b2.B;
                                                b1Var4.put(dgVar2, b2Var2);
                                                b7Var.H = false;
                                                b0Var = bhVar.LD;
                                                if (b0Var != null) {
                                                    bh.PD(bhVar, false, 7);
                                                } else {
                                                    bh.PD(bhVar, false, 7);
                                                }
                                                str = bmVar.B;
                                            } else {
                                                str = null;
                                            }
                                        }
                                        if (str != null) {
                                            qVar.B();
                                            c67.p pVar2 = c67.p.CP;
                                            BootstrapScreen.Bootstrapped bootstrapped2 = new BootstrapScreen.Bootstrapped(str, pVar2);
                                            qVar.F = bootstrapped2;
                                            needsBootstrap = new BootstrapScreen.NeedsBootstrap(str, pVar2);
                                            z = qVar.C;
                                            if (!z) {
                                                bj.Q(dcVar, needsBootstrap);
                                            }
                                            if (z) {
                                                needsBootstrap = null;
                                            }
                                            listC0 = t.C0(new i36.c[]{needsBootstrap != null ? bj.T(needsBootstrap) : null, bj.T(bootstrapped2)});
                                            jVar.CP = listC0;
                                            arrayList = (ArrayList) listC0;
                                            size = arrayList.size();
                                            i = 0;
                                            while (i < size) {
                                                Object obj2 = arrayList.get(i);
                                                i++;
                                                jVar.H(qVar, (i36.c) obj2);
                                            }
                                            if (!p70.q.H(jVar.CN.CF.getValue(), b2.CF(listC0))) {
                                                jVar.CP = p52.b9.CF;
                                            }
                                            h47.d.C3(bootstrapped2.C);
                                            this.LF = null;
                                            g59.b1 b1Var5 = g59.b1.B;
                                            if (qVar.C) {
                                                str2 = "on_create_reopened";
                                            } else {
                                                str2 = "on_create_opened";
                                            }
                                            g59.b1.B(str2, "session_load_start");
                                            i36.cg cgVar2 = (i36.cg) p.J().J().G(i36.cg.class, null);
                                            cgVar2.B.getValue();
                                            cgVar2.C.getValue();
                                            cgVar2.D.getValue();
                                            cgVar2.F.getValue();
                                            cgVar2.G.getValue();
                                            BD();
                                        }
                                    }
                                }
                            } else {
                                int size2 = arrayListBF.size();
                                int i24 = 0;
                                while (true) {
                                    if (i24 < size2) {
                                        Object obj3 = arrayListBF.get(i24);
                                        i24++;
                                        bd bdVar = (bd) bv.D.get((bw) obj3);
                                        Map mapH = null;
                                        if (bdVar != null) {
                                            mapH = bv.H(bdVar);
                                        }
                                        if (mapH != null) {
                                        }
                                    } else {
                                        jVar = (i36.j) ss.H(i36.j.class, null);
                                        dcVar = (dc) ss.H(dc.class, null);
                                        bhVar = qVar.B;
                                        if (bhVar != null) {
                                            if (((Boolean) qVar.D.invoke()).booleanValue()) {
                                                bhVar = null;
                                            }
                                            if (bhVar != null) {
                                                b7Var = bhVar.KD;
                                                bmVar = bhVar.LF;
                                                if (bmVar == null) {
                                                    str = null;
                                                } else {
                                                    if (bmVar.C == b7Var.F.N()) {
                                                        bmVar = null;
                                                    } else {
                                                        bmVar = null;
                                                    }
                                                    if (bmVar != null) {
                                                        String str5 = bmVar.B;
                                                        j4.b1 b1Var6 = b7Var.D;
                                                        dg dgVar3 = new dg(str5);
                                                        p51.b2 b2Var3 = p51.b2.B;
                                                        b1Var6.put(dgVar3, b2Var3);
                                                        b7Var.H = false;
                                                        b0Var = bhVar.LD;
                                                        if (b0Var != null) {
                                                            bh.PD(bhVar, false, 7);
                                                        } else {
                                                            bh.PD(bhVar, false, 7);
                                                        }
                                                        str = bmVar.B;
                                                    } else {
                                                        str = null;
                                                    }
                                                }
                                                if (str != null) {
                                                    qVar.B();
                                                    c67.p pVar3 = c67.p.CP;
                                                    BootstrapScreen.Bootstrapped bootstrapped3 = new BootstrapScreen.Bootstrapped(str, pVar3);
                                                    qVar.F = bootstrapped3;
                                                    needsBootstrap = new BootstrapScreen.NeedsBootstrap(str, pVar3);
                                                    z = qVar.C;
                                                    if (!z) {
                                                        bj.Q(dcVar, needsBootstrap);
                                                    }
                                                    if (z) {
                                                        needsBootstrap = null;
                                                    }
                                                    listC0 = t.C0(new i36.c[]{needsBootstrap != null ? bj.T(needsBootstrap) : null, bj.T(bootstrapped3)});
                                                    jVar.CP = listC0;
                                                    arrayList = (ArrayList) listC0;
                                                    size = arrayList.size();
                                                    i = 0;
                                                    while (i < size) {
                                                        Object obj4 = arrayList.get(i);
                                                        i++;
                                                        jVar.H(qVar, (i36.c) obj4);
                                                    }
                                                    if (!p70.q.H(jVar.CN.CF.getValue(), b2.CF(listC0))) {
                                                        jVar.CP = p52.b9.CF;
                                                    }
                                                    h47.d.C3(bootstrapped3.C);
                                                    this.LF = null;
                                                    g59.b1 b1Var7 = g59.b1.B;
                                                    if (qVar.C) {
                                                        str2 = "on_create_reopened";
                                                    } else {
                                                        str2 = "on_create_opened";
                                                    }
                                                    g59.b1.B(str2, "session_load_start");
                                                    i36.cg cgVar3 = (i36.cg) p.J().J().G(i36.cg.class, null);
                                                    cgVar3.B.getValue();
                                                    cgVar3.C.getValue();
                                                    cgVar3.D.getValue();
                                                    cgVar3.F.getValue();
                                                    cgVar3.G.getValue();
                                                    BD();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            BootstrapScreen.Bootstrapped bootstrapped4 = qVar.F;
            if (bootstrapped4 != null) {
                return bootstrapped4.B;
            }
        }
        return null;
    }

    public final void BG(boolean z) {
        p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new cb(this, z, (f) null), 2);
    }

    public final void BH(g gVar, String str, String str2) {
        Object next;
        c68.m.H(B0(), new n2(5, (byte) 24));
        Iterator it = BM(gVar).iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((g74.b1) next).B == B6());
        g74.b1 b1Var = (g74.b1) next;
        if (b1Var != null) {
            X(b1Var.B);
            return;
        }
        Intent intentPutExtra = new Intent().putExtra("com.anthropic.claude.intent.extra.SOURCE", "NewWindow");
        intentPutExtra.getClass();
        int iB5 = zs.B5(gVar);
        if (iB5 == -1) {
            o80.k.X();
            return;
        }
        if (iB5 == 0) {
            intentPutExtra.putExtra("com.anthropic.claude.intent.extra.CHAT_ID", ((k26.c) gVar).B);
            intentPutExtra.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", str);
            intentPutExtra.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", str2);
        } else if (iB5 == 1) {
            k26.f fVar = (k26.f) gVar;
            String str3 = fVar.C;
            Intent intentPutExtra2 = intentPutExtra.putExtra("com.anthropic.claude.intent.extra.COWORK_SESSION", fVar.B == bk.CF);
            intentPutExtra2.getClass();
            intentPutExtra2.putExtra("com.anthropic.claude.intent.extra.SESSION_ID", str3);
            intentPutExtra2.putExtra("com.anthropic.claude.intent.extra.ACCOUNT_ID", str);
            intentPutExtra2.putExtra("com.anthropic.claude.intent.extra.ORGANIZATION_ID", str2);
        }
        j77.w.BS(this, f89.p.C1(this, intentPutExtra));
    }

    public final void BK(Intent intent, int i, Bundle bundle) {
        try {
            super.startActivityForResult(intent, i, bundle);
        } catch (NullPointerException e) {
            if (i < 0 || !B9(e)) {
                throw e;
            }
        }
    }

    public final void BL() {
        try {
            if (((bb) this.KM.getValue()).B(v.B1(new g74.b1(B6()))) != null) {
                c68.m.H(B0(), new n2(f89.p.C2(this), (byte) 24));
            }
        } catch (RuntimeException e) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.L(e, "Couldn't list the app's windows to count a New window start", z.CG, 8);
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void P(boolean z) {
        B1().H(B6(), z);
        if (z) {
            ((i51.m) this.KK.getValue()).H(this);
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void S() {
        b6.z.C(this, null, new b6.br(k3.k.B7(0L), k3.k.B7(0L), new b6.bp((byte) 0), 0), 1);
    }

    public final void W(h9.m mVar, final int i) {
        ct ctVarB5;
        p69.j jVar;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1408871858);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(this) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            Set<g74.b1> setN = B1().N();
            n nVarB1 = B1();
            final byte b = 0;
            int i39 = 0;
            if (!(setN instanceof Collection) || !setN.isEmpty()) {
                for (g74.b1 b1Var : setN) {
                    int i100 = b1Var.B;
                    if (((Map) nVarB1.Q.getValue()).containsKey(b1Var) && (i39 = i39 + 1) < 0) {
                        v.B2();
                        throw null;
                    }
                }
            }
            if (i39 < 2) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j(this) { // from class: h94.c7
                        public final /* synthetic */ MainActivity CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i101 = i;
                            MainActivity mainActivity = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            int i102 = MainActivity.LM;
                            switch (b44) {
                                case 0:
                                    mainActivity.W(mVar2, h9.j.C2(i101 | 1));
                                    break;
                                default:
                                    mainActivity.W(mVar2, h9.j.C2(i101 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                boolean zN = bfVar.N(this);
                Object objBV = bfVar.BV();
                if (zN || objBV == h9.l.B) {
                    objBV = new c8(this);
                    bfVar.CQ(objBV);
                }
                h9.j.L(bfVar, p51.b2.B, (p69.j) objBV);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j(this) { // from class: h94.c7
                public final /* synthetic */ MainActivity CG;

                {
                    this.CG = this;
                }

                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i101 = i;
                    MainActivity mainActivity = this.CG;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    int i102 = MainActivity.LM;
                    switch (b410) {
                        case 0:
                            mainActivity.W(mVar2, h9.j.C2(i101 | 1));
                            break;
                        default:
                            mainActivity.W(mVar2, h9.j.C2(i101 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public final void X(int i) {
        p90.b9.BF(z9.c0.G(this), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new c9(this, i, (byte) 0), 2);
    }

    public final boolean Z() {
        return getResources().getConfiguration().screenWidthDp < 600 && BC();
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g29.n nVar = (g29.n) this.KG.getValue();
        nVar.C = nVar.B.G();
        cj cjVar = (cj) this.KH.getValue();
        cjVar.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int flags = motionEvent.getFlags();
            long eventTime = motionEvent.getEventTime();
            int[] iArr = {motionEvent.getDeviceId(), motionEvent.getSource(), motionEvent.getToolType(0), (int) (motionEvent.getPressure() * 1000.0f), (int) (motionEvent.getSize() * 1000.0f)};
            if (!cjVar.B(flags)) {
                iArr = null;
            }
            cjVar.J = iArr;
            cjVar.K = eventTime;
        } else if (actionMasked == 1) {
            long eventTime2 = motionEvent.getEventTime();
            int[] iArr2 = cjVar.J;
            if (iArr2 != null) {
                int i = (int) (eventTime2 - cjVar.K);
                int length = iArr2.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr2, length + 1);
                iArrCopyOf[length] = i;
                cjVar.J = null;
                synchronized (cjVar.H) {
                    try {
                        p52.s sVar = cjVar.H;
                        if (sVar.CH == 32) {
                            sVar.removeFirst();
                        }
                        cjVar.H.addLast(iArrCopyOf);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        p69.b bVar = this.L3;
        if (bVar != null) {
            bVar.invoke();
        }
        this.L3 = null;
        ((j89.j) this.KD.getValue()).C(motionEvent);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        ((j89.j) this.KD.getValue()).B();
        return zDispatchTouchEvent;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        this.LK = i;
        this.LL = getResources().getConfiguration().uiMode & 48;
        super.onApplyThemeResource(theme, i, z);
        theme.applyStyle(R.style._0_resource_name_obfuscated_res_0x7f1502ea, true);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        bp bpVar;
        super.onAttachedToWindow();
        if (this.LD != null) {
            g45.k kVarB2 = B2();
            Window window = getWindow();
            window.getClass();
            g45.n nVar = kVarB2.T;
            if (nVar != null) {
                if (nVar.B != window) {
                    nVar = null;
                }
                if (nVar != null) {
                    nVar.G = true;
                    nVar.B();
                }
            }
            String strBF = BF();
            this.LF = null;
            if (Build.VERSION.SDK_INT < 30 || (bpVar = this.LG) == null) {
                return;
            }
            bpVar.Z(strBF);
        }
    }

    @Override // b6.s, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p69.b bVar = this.L3;
        if (bVar != null) {
            bVar.invoke();
        }
        this.L3 = null;
        if ((configuration.uiMode & 48) == this.LL) {
            return;
        }
        Resources.Theme theme = getTheme();
        theme.getClass();
        onApplyThemeResource(theme, this.LK, false);
        TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
        getWindow().setBackgroundDrawable(typedArrayObtainStyledAttributes.getDrawable(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        bp bpVar;
        if (Build.VERSION.SDK_INT >= 30 && (bpVar = this.LG) != null) {
            bpVar.B();
        }
        super.onDestroy();
    }

    public final HandoffActivityData onHandoffActivityDataRequested(HandoffActivityDataRequestInfo handoffActivityDataRequestInfo) {
        k32.bp bpVar = (k32.bp) b2.CF((List) this.KZ.B.getValue());
        String str = bpVar != null ? bpVar.B : null;
        if (str != null) {
            return h94.b4.B(this, str, h94.bs.C((g37.j) ss.H(g37.j.class, null), str));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    @Override // b6.s, android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean z;
        boolean z8;
        super.onNewIntent(intent);
        if (h94.b.J(intent)) {
            k5 k5Var = this.L5;
            if (k5Var != null) {
                k5Var.invoke("link");
            }
            this.LF = null;
        }
        this.LB.P(new g59.m("another start reached this window"));
        if (!f89.p.BK(intent) || !((cs) B4()).C()) {
            if (f89.p.BK(intent)) {
                int i = 2;
                if (!((cs) B4()).B()) {
                    i = 3;
                    if (((b9) ss.H(b9.class, null)).R() != null) {
                        i = 4;
                    }
                }
                c68.m.H(B0(), new bx(f89.p.C2(this), i, (byte) 20));
            }
            BB(intent, true);
            B7(intent, new h94.p(this, (byte) 13));
            return;
        }
        int iC2 = f89.p.C2(this);
        c68.m.H(B0(), new n2(iC2, (byte) 24));
        if (Build.VERSION.SDK_INT >= 35 && iC2 == 2) {
            Uri referrer = getReferrer();
            if (p70.q.H(referrer != null ? referrer.getHost() : null, "android")) {
                z = (intent.getFlags() & 262144) != 0;
            }
        }
        if (iC2 != 4 && !isInMultiWindowMode()) {
            z8 = g14.j.D(this);
        }
        boolean z10 = true;
        if (!z && !z8) {
            z10 = false;
        }
        j77.w.BS(this, f89.p.C3(this, z10));
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        p51.p pVar;
        h94.b9 b9Var;
        super.onPostResume();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || getWindow().getDecorView().getParent() != null) {
            return;
        }
        bp bpVar = this.LG;
        if ((bpVar == null || !bpVar.B1(new h94.p(this, (byte) 14), new c2(this, (byte) 5))) && i >= 34 && (pVar = this.LH) != null && (b9Var = (h94.b9) pVar.getValue()) != null) {
            b9Var.C();
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onResume() {
        super.onResume();
        cj cjVar = (cj) this.KH.getValue();
        cw cwVar = new cw((byte) 21);
        cjVar.getClass();
        cjVar.P = new WeakReference(this);
        cjVar.Q = cwVar;
        cjVar.M = false;
        cjVar.D();
        SharedPreferences sharedPreferences = ((w7) p.J().J().G(w7.class, null)).B;
        if (sharedPreferences.contains("shell_crash_check_left_a_chat_at_ms")) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.getClass();
            editorEdit.remove("shell_crash_check_left_a_chat_at_ms").remove("shell_crash_check_reopens_the_chat");
            editorEdit.apply();
        }
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        j63.bb bbVar = (j63.bb) this.KQ.getValue();
        String strBJ = BJ();
        j63.b2 b2VarC = ch.C(bbVar, (j63.cj) this.KR.getValue());
        Bundle bundle2 = new Bundle();
        bundle2.putInt("count", ((ArrayList) b2VarC.D()).size());
        ArrayList arrayList = (ArrayList) b2VarC.D();
        int size = arrayList.size();
        int i = 0;
        int i24 = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            int i39 = i24 + 1;
            if (i24 < 0) {
                v.B3();
                throw null;
            }
            j63.b4 b4Var = (j63.b4) obj;
            long jB38 = b4Var.B38();
            j63.x xVarB39 = b4Var.B39();
            String strB40 = b4Var.B40();
            Bundle bundle3 = new Bundle();
            int iR = bf5.R(xVarB39);
            if (iR == -1) {
                o80.k.X();
                return;
            }
            if (iR == 0) {
                bundle3.putString("kind", "TEXT");
                j63.bc_ bc_Var = (j63.bc_) xVarB39;
                bundle3.putString("text", bc_Var.getText());
                df dfVarB38 = bc_Var.B38();
                bundle3.putString("source", dfVarB38 != null ? dfVarB38.name() : null);
                bundle3.putBoolean("with_files", bc_Var.B39());
            } else if (iR != 1) {
                bundle3.putString("kind", "FILE_BY_NAME");
                j63.m mVar = (j63.m) xVarB39;
                bundle3.putString("address", mVar.B38());
                bundle3.putString("name", mVar.getName());
                bundle3.putString("mime_type", mVar.D9());
            } else {
                bundle3.putString("kind", "ATTACHMENT");
                j63.n nVar = (j63.n) xVarB39;
                bundle3.putString("address", nVar.B40());
                bundle3.putString("intent_mime_type", nVar.B38());
                bundle3.putString("mime_type", nVar.B42());
                bundle3.putBoolean("sender_granted", nVar.B41());
                bundle3.putBoolean("waits_for_send", nVar.Q6());
            }
            bundle3.putLong("key", jB38);
            if (strB40 != null) {
                bundle3.putString("behind", new dg(strB40).B);
            }
            bundle2.putBundle(String.valueOf(i24), bundle3);
            i24 = i39;
        }
        Bundle bundle4 = new Bundle();
        bundle4.putLong("mark", b2VarC.C());
        if (strBJ == null) {
            strBJ = null;
        }
        bundle4.putString("account", strBJ);
        int iDataSize = 0;
        if (!((ArrayList) b2VarC.D()).isEmpty()) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.getClass();
            try {
                parcelObtain.writeBundle(bundle2);
                iDataSize = parcelObtain.dataSize();
                parcelObtain.recycle();
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        if (iDataSize <= 65536) {
            bundle4.putBundle("shares", bundle2);
        } else {
            g31.d dVar = g31.d.CG;
            c48.m mVar2 = g31.l.B;
            if (mVar2 != null && mVar2.H(dVar)) {
                mVar2.J(dVar, "Claude", e8.l.P(iDataSize, "Not saving the shares waiting for the Send to sheet: ", " bytes is over the 65536-byte limit"));
            }
            List listD = b2VarC.D();
            ArrayList arrayList2 = new ArrayList(p52.b3.B5(listD, 10));
            ArrayList arrayList3 = (ArrayList) listD;
            int size2 = arrayList3.size();
            int i100 = 0;
            while (i100 < size2) {
                Object obj2 = arrayList3.get(i100);
                i100++;
                arrayList2.add(Long.valueOf(((j63.b4) obj2).B38()));
            }
            bundle4.putLongArray("keys", b2.DV(b2.BS(arrayList2)));
        }
        bundle.putBundle("com.anthropic.claude.sharing.inbound.CHOOSER_SHARES", bundle4);
        g53.q qVarB8 = B5().B8(new g74.b1(B6()));
        if (qVarB8 != null) {
            bundle.putString("shown_session", qVarB8.CH);
        }
        bundle.putBoolean("android_holds_an_offer", this.L0);
        super.onSaveInstanceState(bundle);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity
    public final void onStart() {
        Object lVar;
        super.onStart();
        if (Build.VERSION.SDK_INT < 30 || Math.random() >= 0.01d || !new h39.b0((g21.t) ss.H(g21.t.class, null), (g62.c) ss.H(g62.c.class, null)).Q()) {
            return;
        }
        try {
            Window window = getWindow();
            window.getClass();
            j72.p pVar = new j72.p(window, B2(), (i36.j) p.J().J().G(i36.j.class, null), B5(), B0(), (b9) p.J().J().G(b9.class, null), (g56.b0) p.J().J().G(g56.b0.class, null), B1());
            pVar.start();
            lVar = pVar;
        } catch (Throwable th) {
            lVar = new l(th);
        }
        boolean z = lVar instanceof l;
        Object obj = lVar;
        if (z) {
            obj = null;
        }
        this.KF = (j72.p) obj;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:139:0x034e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    @Override // android.app.Activity
    public final void onStop() {
        c66.b bVar;
        boolean zBooleanValue;
        boolean z;
        p51.p pVar;
        h94.b9 b9Var;
        Boolean boolC;
        boolean z8;
        String strB;
        bp bpVar;
        c66.b bVar2;
        boolean zBooleanValue2;
        c66.b bVar3;
        boolean zBooleanValue3;
        c66.b bVar4;
        int iIntValue;
        c66.b bVar5;
        boolean z10;
        c66.b bVar6;
        boolean zBooleanValue4;
        int i = Build.VERSION.SDK_INT;
        f fVar = null;
        if (i >= 37 && this.L0) {
            k32.bp bpVar2 = (k32.bp) b2.CF((List) this.KZ.B.getValue());
            if ((bpVar2 != null ? bpVar2.B : null) == null && !isChangingConfigurations()) {
                this.L0 = false;
                h94.b4.C(this, false);
            }
        }
        p51.p pVar2 = this.KD;
        if (pVar2.C()) {
            ((j89.j) pVar2.getValue()).G();
        }
        j72.p pVar3 = this.KF;
        if (pVar3 != null) {
            pVar3.C();
        }
        this.KF = null;
        super.onStop();
        byte b = 1;
        this.L4 = true;
        p69.b bVar7 = this.L3;
        if (bVar7 != null) {
            bVar7.invoke();
        }
        this.L3 = null;
        this.LB.P(isChangingConfigurations() ? new g59.m("the window was recreated before its session loaded") : new g59.m("the window left the screen before its session loaded"));
        ch.C((j63.bb) this.KQ.getValue(), (j63.cj) this.KR.getValue());
        g16.b2 b2VarB2 = B5().B2();
        if (b2VarB2 != null && (bVar6 = (c66.b) b2VarB2.J(c66.b.class, null)) != null) {
            g21.k kVar = bVar6.B;
            Boolean boolValueOf = null;
            if (kVar.C()) {
                d37.q.C.getClass();
                boolValueOf = Boolean.valueOf(g21.p.N(kVar, d37.q.BS()));
            }
            if (boolValueOf != null && (zBooleanValue4 = boolValueOf.booleanValue()) != B3().B.getBoolean("session_load_in_on_create_next_launch", false)) {
                BG(zBooleanValue4);
            }
        }
        g16.b2 b2VarB3 = B5().B2();
        byte b44 = 2;
        if (b2VarB3 != null && (bVar5 = (c66.b) b2VarB3.J(c66.b.class, null)) != null) {
            g21.k kVar2 = bVar5.B;
            if (kVar2.J()) {
                d37.q.C.getClass();
                z10 = g21.p.N(kVar2, d37.q.W());
            }
            if (z10 != B3().B.getBoolean("cronet_starts_after_first_screen_next_launch", false)) {
                p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new c8(this, z10, b), 2);
            }
        }
        g16.b2 b2VarB4 = B5().B2();
        if (b2VarB4 != null && (bVar4 = (c66.b) b2VarB4.J(c66.b.class, null)) != null) {
            g21.k kVar3 = bVar4.B;
            Integer numValueOf = null;
            if (kVar3.C()) {
                d37.q.C.getClass();
                Integer num = (Integer) g21.p.Q(kVar3, d37.q.Z(), q13.bc_.B, z.CH);
                numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
            }
            if (numValueOf != null && (iIntValue = numValueOf.intValue()) != B3().B.getInt("io_gate_places_next_launch", 0)) {
                p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new c9(this, iIntValue, b), 2);
            }
        }
        g16.b2 b2VarB5 = B5().B2();
        if (b2VarB5 != null && (bVar3 = (c66.b) b2VarB5.J(c66.b.class, null)) != null) {
            g21.k kVar4 = bVar3.B;
            Boolean boolValueOf2 = null;
            if (kVar4.C()) {
                d37.q.C.getClass();
                boolValueOf2 = Boolean.valueOf(g21.p.N(kVar4, d37.q.BZ()));
            }
            if (boolValueOf2 != null && (zBooleanValue3 = boolValueOf2.booleanValue()) != B3().B.getBoolean("telemetry_awaits_first_screen_next_launch", false)) {
                p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new c8(this, zBooleanValue3, (byte) 4), 2);
            }
        }
        g16.b2 b2VarB6 = B5().B2();
        if (b2VarB6 != null && (bVar2 = (c66.b) b2VarB6.J(c66.b.class, null)) != null) {
            g21.k kVar5 = bVar2.B;
            Boolean boolValueOf3 = null;
            if (kVar5.C()) {
                d37.q.C.getClass();
                boolValueOf3 = Boolean.valueOf(g21.p.N(kVar5, d37.q.BF()));
            }
            if (boolValueOf3 != null && (zBooleanValue2 = boolValueOf3.booleanValue()) != B3().B.getBoolean("late_first_screen_reads_code_next_launch", false)) {
                p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new c8(this, zBooleanValue2, b44), 2);
            }
        }
        Boolean bool = this.L2;
        Boolean bool2 = Boolean.TRUE;
        if (p70.q.H(bool, bool2) && !p70.q.H(B3().B.getString("listed_own_task_on_build", null), Build.FINGERPRINT)) {
            p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new hs((Object) this, fVar, (byte) 10), 2);
        }
        if (i >= 30 && (bpVar = this.LG) != null) {
            bpVar.B0();
        }
        g16.b2 b2VarB7 = B5().B2();
        c66.b bVar8 = b2VarB7 != null ? (c66.b) b2VarB7.J(c66.b.class, null) : null;
        if (!(bVar8 != null ? p70.q.H(bVar8.D(), bool2) : false)) {
            p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new g77.c((Object) this, (byte) 29), 2);
        }
        if (bVar8 != null && (boolC = bVar8.C()) != null) {
            boolean zBooleanValue5 = boolC.booleanValue();
            if (zBooleanValue5 && (strB = bVar8.B()) != null) {
                z8 = b5.BW(strB, ":base", false);
            }
            if (zBooleanValue5 != B3().B.getBoolean("launch_picture_next_launch", false) || z8 != B3().B.getBoolean("launch_picture_as_base_next_launch", false)) {
                p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new j8(zBooleanValue5, this, z8, (f) null), 2);
            }
        }
        if (i >= 34 && (pVar = this.LH) != null) {
            if (!pVar.C()) {
                pVar = null;
            }
            if (pVar != null && (b9Var = (h94.b9) pVar.getValue()) != null) {
                b9Var.B();
            }
        }
        g16.b2 b2VarB8 = B5().B2();
        if (b2VarB8 == null || (bVar = (c66.b) b2VarB8.J(c66.b.class, null)) == null) {
            return;
        }
        g21.k kVar6 = bVar.B;
        Boolean boolValueOf4 = null;
        if (kVar6.C()) {
            d37.q.C.getClass();
            if (g21.p.N(kVar6, d37.q.B1())) {
                z = bVar.B() != null;
            }
            boolValueOf4 = Boolean.valueOf(z);
        }
        if (boolValueOf4 == null || (zBooleanValue = boolValueOf4.booleanValue()) == B3().B.getBoolean("launch_logo_next_launch", false)) {
            return;
        }
        p90.b9.BF((g12.b) ss.H(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new c8(this, zBooleanValue, (byte) 3), 2);
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        bp bpVar;
        super.onUserInteraction();
        g29.n nVar = (g29.n) this.KG.getValue();
        nVar.C = nVar.B.G();
        if (Build.VERSION.SDK_INT < 30 || (bpVar = this.LG) == null) {
            return;
        }
        bpVar.C();
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        h80.dp dpVar = (h80.dp) this.KN.getValue();
        int iB6 = B6();
        LinkedHashMap linkedHashMap = dpVar.K;
        if (z) {
            linkedHashMap.remove(new g74.b1(iB6));
        } else {
            Set setKeySet = dpVar.D.keySet();
            n nVar = dpVar.B;
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                g74.b1 b1Var = (g74.b1) obj;
                int i = b1Var.B;
                if (((Map) nVar.Q.getValue()).containsKey(b1Var)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i24 = 0;
            while (i24 < size) {
                Object obj2 = arrayList.get(i24);
                i24++;
                g74.b1 b1Var2 = (g74.b1) obj2;
                linkedHashMap.put(b1Var2, dpVar.F(b1Var2.B).D((dm) linkedHashMap.get(b1Var2)));
            }
        }
        if (!z || Build.VERSION.SDK_INT >= 33) {
            return;
        }
        n4.P.G(this);
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        int i24;
        LinkedHashSet<i05.c7> linkedHashSet;
        if (Build.VERSION.SDK_INT < 36 && !getLifecycle().C().B(z9.w.CK) && ((linkedHashSet = i05.c7.S) == null || !linkedHashSet.isEmpty())) {
            for (i05.c7 c7Var : linkedHashSet) {
                if (c7Var.C() && !c7Var.H && c7Var.L != null) {
                    return;
                }
            }
        }
        if ((p70.q.H(intent.getAction(), "android.intent.action.CHOOSER") || (intent.getFlags() & 268959744) == 0) && 33 <= (i24 = Build.VERSION.SDK_INT) && i24 < 36 && !bz.B(this)) {
            intent = new Intent(intent).addFlags(262144);
        }
        intent.getClass();
        BK(intent, i, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0357  */
    /* JADX WARN: Code duplicated, block: B:182:0x0458  */
    /* JADX WARN: Code duplicated, block: B:195:0x0493  */
    /* JADX WARN: Code duplicated, block: B:217:0x0566  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:227:0x0598  */
    /* JADX WARN: Code duplicated, block: B:235:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:242:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:247:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:258:0x0655  */
    /* JADX WARN: Code duplicated, block: B:263:0x065f  */
    /* JADX WARN: Code duplicated, block: B:292:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:338:0x0784  */
    /* JADX WARN: Code duplicated, block: B:409:0x097c  */
    /* JADX WARN: Code duplicated, block: B:432:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:478:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        j63.b7 b6Var;
        boolean z;
        Object next;
        j63.x xVarC;
        Object next2;
        String string;
        String string2;
        String string3;
        String string4;
        boolean z8;
        g74.k kVarB;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        c66.k kVar;
        boolean z15;
        Object lVar;
        Display defaultDisplay;
        boolean z16;
        MainActivity mainActivity;
        z9.x lifecycle;
        boolean z17;
        p51.p pVar;
        boolean zIsEmpty;
        q qVarB;
        MainAppScreens.LoggedIn loggedInR;
        boolean zBooleanValue;
        c63.d dVar;
        String str;
        boolean zB8;
        bp bpVar;
        Intent intent = getIntent();
        intent.getClass();
        g28.c.C(intent);
        int i = Build.VERSION.SDK_INT;
        byte b = 11;
        if (i >= 30) {
            h94.br brVar = h94.br.K;
            if (brVar != null) {
                h94.br.K = null;
                cm cmVar = brVar.F;
                if (cmVar != null) {
                    if (brVar.J.G() && bundle == null && getIntent().hasCategory("android.intent.category.LAUNCHER") && !h94.b.J(getIntent())) {
                        Intent intent2 = getIntent();
                        intent2.getClass();
                        if (f89.p.BK(intent2) || !Z() || !isTaskRoot()) {
                            cmVar = null;
                        }
                    } else {
                        cmVar = null;
                    }
                    bpVar = cmVar != null ? (bp) cmVar.invoke(this) : null;
                }
                Executor mainExecutor = getMainExecutor();
                h94.bx bxVar = brVar.J;
                h94.bx.J(bxVar, this, new d37.db((byte) 26), 4);
                mainExecutor.execute(new b6.p(bxVar, b));
            }
            this.LG = bpVar;
            v4 v4Var = d57.c.C;
            if (v4Var != null) {
                d57.c.C = null;
                v4Var.invoke();
            }
            d57.g gVar = d57.c.D;
            if (gVar != null) {
                d57.c.D = null;
                gVar.invoke();
            }
            d57.c.F = null;
        }
        g28.c.Z(this);
        f fVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if (g16.q.C == null) {
            Application application = getApplication();
            application.getClass();
            h94.b.L(application);
            super.onCreate(null);
            if (!isFinishing()) {
                finishAndRemoveTask();
            }
            Process.killProcess(Process.myPid());
            return;
        }
        byte b44 = 3;
        if (bundle == null) {
            Intent intent3 = getIntent();
            intent3.getClass();
            if (f89.p.BK(intent3)) {
                Intent intent4 = getIntent();
                intent4.getClass();
                if (g28.c.V(intent4)) {
                    zB8 = false;
                } else if (((cs) B4()).B()) {
                    if (((cs) B4()).C()) {
                        BL();
                        zB8 = false;
                    } else {
                        zB8 = B8(2);
                    }
                } else if (((b9) ss.H(b9.class, null)).R() == null) {
                    zB8 = B8(3);
                } else {
                    this.LB.CG = 2;
                    zB8 = false;
                }
            } else {
                zB8 = false;
            }
            if (zB8) {
                super.onCreate(null);
                finishAndRemoveTask();
                return;
            }
        }
        if (i >= 31) {
            this.L2 = ((g74.x) this.KP.getValue()).B(B6());
        }
        if (p70.q.H(this.L2, Boolean.FALSE)) {
            boolean zH = p70.q.H(B3().B.getString("listed_own_task_on_build", null), Build.FINGERPRINT);
            g59.b1 b1Var = g59.b1.B;
            g59.b1.P(z.CF, "MainActivity: Android doesn't list this window's task among Claude's tasks", new g59.b2[]{new g59.b2("closes_window", Boolean.valueOf(zH)), new g59.b2("task_root", Boolean.valueOf(isTaskRoot())), new g59.b2("launcher_category", Boolean.valueOf(getIntent().hasCategory("android.intent.category.LAUNCHER")))}, v.S("main_window_outside_claudes_tasks"), null, 48);
            if (zH) {
                super.onCreate(null);
                Intent intentAddFlags = f07.bv.R(this).addFlags(16777216);
                intentAddFlags.getClass();
                j77.w.BS(this, intentAddFlags);
                finish();
                return;
            }
        }
        if (h94.b.J(getIntent())) {
            ((m5) ss.H(m5.class, null)).CF.B7();
        }
        if (i >= 33) {
            p90.b9.BF(z9.c0.G(this), ((d54.bz) ss.H(d54.bz.class, null)).B, 0, new c69.g(this, fVar, b), 2);
        }
        j93.cw cwVar = j93.cw.B;
        byte b56 = 1;
        if (j93.cw.B()) {
            getTheme().applyStyle(R.style.Theme_Claude_Splash_Refreshed, true);
        }
        c6 jVar = Build.VERSION.SDK_INT >= 31 ? new q4.j(this) : new c6(this);
        jVar.W();
        super.onCreate(bundle);
        ((d54.b5) ss.H(d54.b5.class, null)).B.B7();
        boolean z18 = bundle != null;
        if (j07.t.C == -1) {
            j07.t.C = SystemClock.uptimeMillis();
            j07.t.D = z18;
        }
        if (i < 31 && getIntent().hasCategory("android.intent.category.LAUNCHER")) {
            p51.p pVar2 = s.D;
            Intent intent5 = getIntent();
            intent5.getClass();
            if (!g28.c.R(intent5, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID")) {
                Intent intent6 = getIntent();
                intent6.getClass();
                if (!g28.c.R(intent6, "com.anthropic.claude.intent.extra.START_CHAT_MODE")) {
                    Intent intent7 = getIntent();
                    intent7.getClass();
                    if (!h94.b.H(intent7)) {
                        c00.h.F(getOnBackPressedDispatcher(), null, new c1(this, b44), 3);
                    }
                }
            }
        }
        int i24 = ((j63.bb) this.KQ.getValue()).W;
        String strBJ = BJ();
        final byte b78 = 1;
        if (strBJ != null && (((h80.b1) ((g33.m) ss.H(g33.m.class, null))).D(strBJ).C || ((b9) ss.H(b9.class, null)).H(strBJ) != null)) {
            j63.bb bbVar = (j63.bb) this.KQ.getValue();
            ck ckVar = new ck((j63.cj) this.KR.getValue(), b56);
            synchronized (bbVar.D) {
                ckVar.invoke(Long.valueOf(bbVar.B8()));
            }
        } else {
            j63.bb bbVar2 = (j63.bb) this.KQ.getValue();
            Bundle bundleR = R(bundle);
            j63.cj cjVar = (j63.cj) this.KR.getValue();
            if (bundleR != null && (bundle2 = bundleR.getBundle("com.anthropic.claude.sharing.inbound.CHOOSER_SHARES")) != null) {
                String string5 = bundle2.getString("account");
                if (strBJ == null) {
                    strBJ = null;
                }
                if (p70.q.H(string5, strBJ)) {
                    Bundle bundle3 = bundle2.getBundle("shares");
                    if (bundle3 != null) {
                        p76.n nVarX = p76.v.X(0, bundle3.getInt("count"));
                        ArrayList arrayList = new ArrayList();
                        Iterator it = nVarX.iterator();
                        while (((p76.m) it).CH) {
                            Bundle bundle4 = bundle3.getBundle(String.valueOf(((p52.bh) it).nextInt()));
                            j63.b4 b4Var = null;
                            if (bundle4 != null) {
                                Iterator it2 = j63.bw.CG.iterator();
                                do {
                                    next = null;
                                    if (!it2.hasNext()) {
                                        break;
                                    } else {
                                        next = it2.next();
                                    }
                                } while (!p70.q.H(((j63.bw) next).name(), bundle4.getString("kind")));
                                j63.bw bwVar = (j63.bw) next;
                                if (bwVar != null) {
                                    int iOrdinal = bwVar.ordinal();
                                    if (iOrdinal == 0) {
                                        String string6 = bundle4.getString("text");
                                        if (string6 != null) {
                                            String string7 = bundle4.getString("source");
                                            df dfVar = null;
                                            if (string7 != null) {
                                                Iterator it3 = df.K4.iterator();
                                                do {
                                                    next2 = null;
                                                    if (!it3.hasNext()) {
                                                        break;
                                                    } else {
                                                        next2 = it3.next();
                                                    }
                                                } while (!p70.q.H(((df) next2).name(), string7));
                                                dfVar = (df) next2;
                                            }
                                            xVarC = j63.j.C(string6, dfVar, bundle4.getBoolean("with_files"));
                                        } else {
                                            xVarC = null;
                                        }
                                    } else if (iOrdinal != 1) {
                                        String string8 = bundle4.getString("address");
                                        if (string8 == null || (string3 = bundle4.getString("name")) == null || (string4 = bundle4.getString("mime_type")) == null) {
                                            xVarC = null;
                                        } else {
                                            xVarC = new j63.m(string8, string3, string4);
                                        }
                                    } else {
                                        List list = j63.n.K5;
                                        String string9 = bundle4.getString("address");
                                        if (string9 == null || (string = bundle4.getString("intent_mime_type")) == null || (string2 = bundle4.getString("mime_type")) == null) {
                                            xVarC = null;
                                        } else {
                                            xVarC = j63.j.B(string9, string, string2, bundle4.getBoolean("sender_granted"), bundle4.getBoolean("waits_for_send"));
                                        }
                                    }
                                } else {
                                    xVarC = null;
                                }
                                if (xVarC != null) {
                                    long j = bundle4.getLong("key");
                                    String string10 = bundle4.getString("behind");
                                    if (string10 == null) {
                                        string10 = null;
                                    }
                                    b4Var = new j63.b4(j, xVarC, string10);
                                }
                            }
                            if (b4Var != null) {
                                arrayList.add(b4Var);
                            }
                        }
                        b6Var = new j63.b5(arrayList);
                    } else {
                        long[] longArray = bundle2.getLongArray("keys");
                        if (longArray != null) {
                            b6Var = new j63.b6(t.D6(longArray));
                        }
                    }
                    long j30 = bundle2.getLong("mark", 0L);
                    j57.b0 b0Var = new j57.b0((Object) cjVar.B, (byte) 12, (byte) (objArr == true ? 1 : 0));
                    if (b6Var instanceof j63.b5) {
                        List listB = ((j63.b5) b6Var).B();
                        ArrayList arrayList2 = new ArrayList(p52.b3.B5(listB, 10));
                        ArrayList arrayList3 = (ArrayList) listB;
                        int size = arrayList3.size();
                        int i39 = 0;
                        while (i39 < size) {
                            Object obj = arrayList3.get(i39);
                            i39++;
                            arrayList2.add(((j63.b4) obj).B39());
                        }
                        z = bbVar2.B6(arrayList2);
                    }
                    synchronized (bbVar2.D) {
                        bbVar2.BH(b6Var, j30, b0Var, i24, z);
                    }
                }
            }
        }
        final int iB6 = B6();
        if (p70.q.H(B1().M(), v.B1(new g74.b1(iB6)))) {
            z8 = B1().N().contains(new g74.b1(iB6));
        }
        final n nVarB1 = B1();
        z9.x lifecycle2 = getLifecycle();
        int i100 = Build.VERSION.SDK_INT;
        final boolean z19 = i100 < 29;
        final c2 c2Var = new c2(this, b78);
        final c2 c2Var2 = new c2(this, (byte) 2);
        final cw cwVar2 = new cw((byte) 20);
        final c2 c2Var3 = new c2(this, (byte) 3);
        g74.k kVarT = nVarB1.T(iB6);
        int i101 = kVarT.CG;
        if (i101 > 0) {
            kVarB = g74.k.B(kVarT, 0, i101 - 1, 1);
        } else {
            kVarB = g74.k.B(kVarT, kVarT.CF + 1, 0, 2);
        }
        nVarB1.B(iB6, kVarB);
        lifecycle2.B(new z9.b2() { // from class: g74.h
            @Override // z9.b2
            public final void B9(z9.b4 b4Var2, z9.v vVar) {
                n nVar = nVarB1;
                ArrayList arrayList4 = nVar.R;
                int i102 = m.B[vVar.ordinal()];
                int i103 = iB6;
                c2 c2Var4 = c2Var3;
                c2 c2Var5 = c2Var;
                boolean z20 = z19;
                switch (i102) {
                    case 1:
                        if (!nVar.Z(i103)) {
                            nVar.C(i103, 1);
                        } else {
                            nVar.N.put(new b1(i103), Integer.valueOf(nVar.W(i103) + 1));
                        }
                        break;
                    case 2:
                        if (!((Boolean) c2Var4.invoke()).booleanValue()) {
                            nVar.C(i103, -1);
                        } else {
                            LinkedHashMap linkedHashMap = nVar.F;
                            b1 b1Var2 = new b1(i103);
                            Integer num = (Integer) linkedHashMap.get(new b1(i103));
                            linkedHashMap.put(b1Var2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                        }
                        break;
                    case 3:
                        boolean zBooleanValue2 = ((Boolean) c2Var4.invoke()).booleanValue();
                        c2 c2Var6 = c2Var2;
                        if (zBooleanValue2 && !((Boolean) c2Var6.invoke()).booleanValue()) {
                            k kVarT2 = nVar.T(i103);
                            nVar.B(i103, k.B(kVarT2, 0, kVarT2.CG + 1, 1));
                            cwVar2.invoke(new bt2(nVar, i103, (byte) 1));
                        } else {
                            nVar.D(i103, !((Boolean) c2Var6.invoke()).booleanValue(), false);
                            nVar.J(i103);
                        }
                        break;
                    case 4:
                        nVar.F(i103, 1);
                        arrayList4.add(c2Var5);
                        if (z20) {
                            nVar.H(i103, true);
                        }
                        break;
                    case 5:
                        nVar.F(i103, -1);
                        arrayList4.remove(c2Var5);
                        if (z20) {
                            nVar.H(i103, false);
                        }
                        break;
                    case 6:
                    case 7:
                        break;
                    default:
                        o80.k.X();
                        break;
                }
            }
        });
        ((h80.dp) this.KN.getValue()).G.put(new g74.b1(iB6), new dn(this, new c2(this, (byte) 4)));
        getLifecycle().B(new z9.b2() { // from class: h94.c4
            @Override // z9.b2
            public final void B9(z9.b4 b4Var2, z9.v vVar) {
                int i102 = MainActivity.LM;
                if (vVar == z9.v.ON_DESTROY) {
                    MainActivity mainActivity2 = this.CF;
                    LinkedHashMap linkedHashMap = ((h80.dp) mainActivity2.KN.getValue()).G;
                    int i103 = iB6;
                    dn dnVar = (dn) linkedHashMap.get(new g74.b1(i103));
                    if ((dnVar != null ? dnVar.B : null) == mainActivity2) {
                        linkedHashMap.remove(new g74.b1(i103));
                    }
                }
            }
        });
        Intent intent8 = getIntent();
        intent8.getClass();
        if (g28.c.V(intent8)) {
            z10 = true;
        } else {
            z10 = false;
            if (getIntent().hasCategory("android.intent.category.LAUNCHER")) {
                p51.p pVar3 = s.D;
                Intent intent9 = getIntent();
                intent9.getClass();
                if (!g28.c.R(intent9, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID")) {
                    Intent intent10 = getIntent();
                    intent10.getClass();
                    if (!cv.B(intent10)) {
                        Intent intent11 = getIntent();
                        intent11.getClass();
                        if (!h94.b.H(intent11)) {
                            Intent intent12 = getIntent();
                            intent12.getClass();
                            if (!f89.p.BK(intent12)) {
                                Intent intent13 = getIntent();
                                intent13.getClass();
                                if (!h94.b.M(intent13)) {
                                    z10 = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (bundle != null || !z10) {
            SharedPreferences sharedPreferences = ((w7) ss.H(w7.class, null)).B;
            if (sharedPreferences.contains("shell_crash_check_left_a_chat_at_ms")) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.getClass();
                editorEdit.remove("shell_crash_check_left_a_chat_at_ms").remove("shell_crash_check_reopens_the_chat");
                editorEdit.apply();
            }
        }
        if (bundle == null && z8) {
            z11 = z10;
        }
        this.LC = z11;
        ((w7) ss.H(w7.class, null)).C();
        ((i51.m) this.KK.getValue()).C(this, i51.s.CH);
        boolean z20 = ((b9) p.J().J().G(b9.class, null)).R() != null;
        if (R(bundle) == null) {
            z12 = z20 ? false : true;
        }
        h75.bm.F.CF = z12;
        if (31 > i100 || i100 >= 34) {
            z13 = i100 == 35;
        }
        if (ValueAnimator.areAnimatorsEnabled()) {
            z14 = b5.BX(Build.MANUFACTURER, "samsung") ? false : true;
        }
        p70.b7 b7Var = new p70.b7();
        c66.k kVar2 = null;
        if (i100 >= 31) {
            final Executor executorK = p90.b9.K(((g12.j) ss.H(g12.j.class, null)).C().FJ(1, null));
            i58.q qVarB3 = B3();
            final Object[] objArr5 = objArr4 == true ? 1 : 0;
            c63.d dVar2 = new c63.d(qVarB3, false, new p69.g() { // from class: h94.c5
                @Override // p69.g
                public final Object invoke(Object obj2) {
                    byte b88 = objArr5;
                    p51.b2 b2Var = p51.b2.B;
                    Executor executor = executorK;
                    p69.b bVar = (p69.b) obj2;
                    switch (b88) {
                        case 0:
                            int i102 = MainActivity.LM;
                            executor.execute(new f9.d(bVar, (byte) 4));
                            break;
                        default:
                            int i103 = MainActivity.LM;
                            executor.execute(new g36.b(bVar, (byte) 1));
                            break;
                    }
                    return b2Var;
                }
            });
            c63.d dVar3 = new c63.d(B3(), true, new p69.g() { // from class: h94.c5
                @Override // p69.g
                public final Object invoke(Object obj2) {
                    byte b88 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    Executor executor = executorK;
                    p69.b bVar = (p69.b) obj2;
                    switch (b88) {
                        case 0:
                            int i102 = MainActivity.LM;
                            executor.execute(new f9.d(bVar, (byte) 4));
                            break;
                        default:
                            int i103 = MainActivity.LM;
                            executor.execute(new g36.b(bVar, (byte) 1));
                            break;
                    }
                    return b2Var;
                }
            });
            Boolean bool = h94.b.B;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = qVarB3.B.getInt("signed_in_splash_handoff_asked_by_version", 0) == 26121151;
                h94.b.B = Boolean.valueOf(zBooleanValue);
            }
            if (z13) {
                dVar = null;
            } else if (z12) {
                dVar = dVar2;
            } else if (!z20 || !z14) {
                dVar = null;
            } else if (bundle == null) {
                dVar = dVar2;
            } else if (R(bundle) != null) {
                dVar = dVar3;
                if (getLastNonConfigurationInstance() != null) {
                    dVar = null;
                }
            } else {
                dVar = null;
            }
            if (dVar != null && ((z12 || dVar.B6()) && ((i58.q) dVar.CF).B.getInt("signed_in_splash_handoff_asked_by_version", 0) != 26121151)) {
                kVar2 = new c66.k(dVar);
            }
            if (z20 && dVar != null && dVar.B6()) {
                if (kVar2 == null) {
                    str = "stopped";
                } else {
                    str = bundle == null ? "fresh" : "restored";
                }
                g59.b1.B(str, "splash_handoff");
                i36.z.B.L("splash_handoff", str);
            }
            if (z20 && kVar2 != null) {
                this.L5 = new k5((Object) this, (Object) b7Var, (Object) kVar2, (byte) 2);
            }
            getLifecycle().B(new cd(kVar2, this, b7Var, z13, zBooleanValue, dVar2, dVar3));
        }
        if (kVar2 != null) {
            kVar = kVar2;
            if (!z20) {
                kVar = null;
            }
        } else {
            kVar = null;
        }
        if (i100 >= 34 && B3().B.getBoolean("launch_logo_next_launch", false) && z20 && z14 && bundle == null && z10) {
            Intent intent14 = getIntent();
            intent14.getClass();
            if (!g28.c.V(intent14) && !this.LC) {
                Uri referrer = getReferrer();
                if (!p70.q.H(referrer != null ? referrer.getHost() : null, getPackageName()) && !B3().B.getBoolean("signed_in_stacked_splash_next_launch", false) && BC()) {
                    this.LH = j.D(new c2(this, objArr3 == true ? 1 : 0));
                }
            }
        }
        k44.b0 b0Var2 = null;
        if (kVar != null && bundle != null) {
            b0Var2 = new k44.b0();
            b0Var2.D = new k37.f((byte) 9);
        }
        k37.g gVar2 = null;
        if (kVar != null && bundle == null && !h94.b.J(getIntent())) {
            gVar2 = new k37.g();
        }
        d8 d8Var = null;
        if (gVar2 != null) {
            k37.g gVar3 = gVar2;
            if (!getIntent().hasCategory("android.intent.category.LAUNCHER")) {
                gVar3 = null;
            }
            if (gVar3 != null) {
                d8Var = new d8(this);
                d8Var.setBackgroundResource(R.drawable.splash_cover);
            }
        }
        b7Var.CF = d8Var;
        c6 c6Var = jVar;
        c6Var.BP(new d7(this, kVar, (byte) 2));
        if (z12) {
            z15 = true;
            if (kVar2 == null && i100 >= 31) {
                z15 = false;
            }
        } else {
            z15 = false;
        }
        if (z15) {
            h75.bm.B.CF = true;
        }
        if (kVar != null || z15) {
            c6Var.BQ(new c3(b7Var, this, b0Var2, gVar2, kVar2));
        }
        hf hfVar = (hf) ss.H(hf.class, null);
        c1 c1Var = new c1(this, (byte) 2);
        hc hcVar = hfVar.B;
        d54.cv cvVar = hfVar.G;
        hd hdVar = new hd(hfVar, c1Var, objArr2 == true ? 1 : 0);
        if (!hcVar.L) {
            hcVar.L = true;
            hcVar.F.G(new hb(hcVar, cvVar, hcVar.J, hdVar, null));
        }
        boolean z21 = false;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        if (bundle == null && this.LB.CG != 2) {
            Intent intent15 = getIntent();
            intent15.getClass();
            BB(intent15, false);
            B7(getIntent(), new h94.p((Object) this, z21, (byte) 12));
        }
        if (this.LB.CG == 2) {
            g59.b1 b1Var2 = g59.b1.B;
            g59.b1.C("MainActivity: a New window start is waiting for this window's session to load, to decide whether to hand it to another window", new g59.b2[0], "Log");
            p90.b9.BF(z9.c0.G(this), null, 0, new cb(this, (f) (objArr7 == true ? 1 : 0), (byte) (objArr6 == true ? 1 : 0)), 3);
        }
        k30.b.B9(this, (k62.b) ss.H(k62.b.class, null), new i9.d(633087677, new g19.d(new i05.c7(this, (g14.f) ss.H(g14.f.class, null), new d44.b((Object) this, iB6, (byte) 8)), new i9.d(1541905692, new dd(iB6, this, b0Var2, gVar2, l01.b.J(this, this.CG)), true), (byte) 11), true));
        if (this.LB.CG != 2 && ((h5) ss.H(h5.class, null)) == h5.CG) {
            BG(false);
            Bundle bundleR2 = R(bundle);
            c66.j jVar2 = new c66.j();
            g16.b2 b2VarJ = p.J().J();
            boolean z22 = bundleR2 != null;
            d38.bb bbVar3 = new d38.bb(this, bundle, z10, kVar, bundleR2);
            m mVar = (m) b2VarJ.G(m.class, null);
            synchronized (mVar.V) {
                zIsEmpty = mVar.P.isEmpty();
            }
            if (zIsEmpty) {
                if (!p70.q.H(i36.z.B.S(), Boolean.FALSE) || (loggedInR = com.anthropic.claude.app.main.r.R(b2VarJ)) == null) {
                    qVarB = null;
                } else {
                    String str2 = loggedInR.B;
                    String str3 = loggedInR.C;
                    if (str3 != null) {
                        h80.b1 b1Var3 = (h80.b1) b2VarJ.G(h80.b1.class, null);
                        if (b1Var3.D(str2).C || ((b9) b2VarJ.G(b9.class, null)).H(str2) != null) {
                            qVarB = null;
                        } else {
                            j4.l lVarB = j4.k.B();
                            p69.g gVarG = lVarB != null ? lVarB.G() : null;
                            j4.l lVarC = j4.k.C(lVarB);
                            try {
                                b4 b4VarB = ((g67.w) b2VarJ.G(g67.w.class, null)).B();
                                j4.k.F(lVarB, lVarC, gVarG);
                                if ((b4VarB == null || !b1Var3.D(((c) b4VarB.C).B).C) && ((g9) b2VarJ.G(g9.class, null)).F(str2) == null && ((Boolean) bbVar3.invoke(new g53.q(str2, str3))).booleanValue()) {
                                    g16.b4 b4VarK = mVar.K(new g53.n(str2));
                                    j4.l lVarB2 = j4.k.B();
                                    p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
                                    j4.l lVarC2 = j4.k.C(lVarB2);
                                    try {
                                        g69.j jVar3 = (g69.j) b4VarK.G(g69.j.class, null);
                                        b4 b4VarC = jVar3.C();
                                        b4 b4VarB2 = jVar3.B();
                                        j4.k.F(lVarB2, lVarC2, gVarG2);
                                        if (b4VarC == null && (!z22 || b4VarB2 == null || p70.q.H(((dg) b4VarB2.C).B, str3))) {
                                            qVarB = ((d45.r) b4VarK.G(d45.r.class, null)).B(str3, jVar2, z22, false);
                                        } else {
                                            qVarB = null;
                                        }
                                    } catch (Throwable th) {
                                        j4.k.F(lVarB2, lVarC2, gVarG2);
                                        throw th;
                                    }
                                } else {
                                    qVarB = null;
                                }
                            } catch (Throwable th2) {
                                j4.k.F(lVarB, lVarC, gVarG);
                                throw th2;
                            }
                        }
                    } else {
                        qVarB = null;
                    }
                }
            } else {
                qVarB = null;
            }
            if (qVarB != null) {
                if (bundle != null || !h94.b.J(getIntent())) {
                    this.LF = new b1(jVar2, (byte) 2);
                }
                getLifecycle().B(new b83.b(qVarB, this));
                g59.b1 b1Var4 = g59.b1.B;
                g59.b1.C("MainActivity: began to load the session in onCreate", new g59.b2[0], "Log");
                g59.b1.B("on_create", "session_load_start");
            } else {
                qVarB = null;
            }
            this.LD = qVarB;
        }
        if (this.LG == null && (pVar = this.LH) != null) {
        }
        if (((b9) ss.H(b9.class, null)).N() != g56.k.SYSTEM) {
            AssetManager assets = getApplicationContext().getAssets();
            assets.getClass();
            if (bundle == null) {
                z17 = h94.b.J(getIntent());
            }
            j93.bh.BD(assets, z17, !z20);
        }
        d8 d8Var2 = (d8) b7Var.CF;
        if (d8Var2 != null) {
            addContentView(d8Var2, new ViewGroup.LayoutParams(-1, -1));
        }
        g45.k kVarB2 = B2();
        Window window = getWindow();
        window.getClass();
        g45.n nVar = kVarB2.T;
        if (nVar != null) {
            nVar.B.getDecorView().post(new d48.dc((Object) nVar, (byte) 4));
        }
        kVarB2.T = null;
        g45.g gVar4 = kVarB2.V;
        if (gVar4 != null && (mainActivity = kVarB2.W) != null && (lifecycle = mainActivity.getLifecycle()) != null) {
            lifecycle.F(gVar4);
        }
        kVarB2.J();
        p52.b9 b9Var = p52.b9.CF;
        kVarB2.J = b9Var;
        kVarB2.K = b9Var;
        kVarB2.L = null;
        kVarB2.M.clear();
        kVarB2.B2.setValue(Boolean.TRUE);
        kVarB2.Q = new WeakReference(window);
        kVarB2.R = false;
        kVarB2.S.set(b9Var);
        p51.p pVar4 = g45.l.B;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                lVar = window.getContext().getDisplay();
            } catch (Throwable th3) {
                lVar = new l(th3);
            }
            if (lVar instanceof l) {
                lVar = null;
            }
            defaultDisplay = (Display) lVar;
        } else {
            defaultDisplay = window.getWindowManager().getDefaultDisplay();
        }
        int iD = 0;
        int i102 = 1;
        if (defaultDisplay != null) {
            Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
            supportedModes.getClass();
            Float fValueOf = null;
            if (supportedModes.length != 0) {
                float refreshRate = supportedModes[0].getRefreshRate();
                int length = supportedModes.length - 1;
                int i103 = 1;
                if (1 <= length) {
                    while (true) {
                        refreshRate = Math.max(refreshRate, supportedModes[i103].getRefreshRate());
                        if (i103 == length) {
                            break;
                        } else {
                            i103++;
                        }
                    }
                }
                fValueOf = Float.valueOf(refreshRate);
            }
            if (fValueOf != null) {
                iD = p72.c.D(fValueOf.floatValue());
            }
        }
        kVarB2.B1 = iD;
        long j60 = 0;
        if (Build.VERSION.SDK_INT >= 31 && iD > 0) {
            j60 = 1000000000 / ((long) iD);
        }
        kVarB2.N = j60;
        g45.g gVar5 = new g45.g(defaultDisplay, (DisplayManager) window.getContext().getSystemService(DisplayManager.class), kVarB2, window, new g45.f(kVarB2));
        kVarB2.V = gVar5;
        kVarB2.W = this;
        getLifecycle().B(gVar5);
        g45.k kVarB3 = B2();
        kVarB3.J = b2.D0(kVarB3.J, new g45.b3(100000000L, new sm((byte) 16)));
        g45.k kVarB4 = B2();
        kVarB4.K = b2.D0(kVarB4.K, new h94.b8((g59.p) ss.H(g59.p.class, null)));
        h94.b.F(B2(), (g21.t) ss.H(g21.t.class, null), (c68.b1) ss.H(c68.b1.class, null), (g59.p) ss.H(g59.p.class, null), (i36.j) ss.H(i36.j.class, null));
        B2().L = new c09.b6(new h75.bs((g21.t) ss.H(g21.t.class, null)), (c68.b1) ss.H(c68.b1.class, null), (g59.p) ss.H(g59.p.class, null), new kk(B1(), (byte) 5), (g12.b) ss.H(g12.b.class, null), (g12.j) ss.H(g12.j.class, null));
        Object[] objArr8 = 0;
        new i36.c2(new h25.q(1, B2(), null, "", "5e589e30f685", 0, (byte) 14), new h25.q(i102, B2(), null, "", "f77b15ba2cdb", 0, (byte) 15), (i36.j) ss.H(i36.j.class, null), z9.c0.G(this), new ff(B2()));
        getLifecycle().B(new j07.v(this));
        if (bundle != null) {
            z16 = bundle.getBoolean("android_holds_an_offer");
        }
        this.L0 = z16;
        if (i100 >= 37) {
            p90.b9.BF(z9.c0.G(this), null, 0, new cb(this, (f) (objArr8 == true ? 1 : 0), (byte) 2), 3);
        }
        j07.k kVar3 = j07.k.M;
        if (kVar3.F == null) {
            kVar3.F = Long.valueOf(SystemClock.uptimeMillis());
            kVar3.J = kVar3.C();
        }
        b1 b1Var5 = this.LF;
        if (b1Var5 != null) {
            b1Var5.invoke();
        }
    }
}
