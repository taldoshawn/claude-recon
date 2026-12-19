.class public abstract Lcom/anthropic/claude/code/remote/devices/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Le4/d3;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-static {v0, v0, v1}, Le4/q;->C(FFI)Le4/d3;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/code/remote/devices/c;->B:Le4/d3;

    return-void
.end method

.method public static final B(IILh9/m;Lj6/w;Ljava/lang/String;Lp69/j;)V
    .locals 38

    move-object/from16 v8, p2

    check-cast v8, Lh9/bf;

    const v0, 0x59a4d002

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p4

    move/from16 v1, p0

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p1

    move-object/from16 v3, p3

    invoke-static {v8, v3, v1, v2, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v3, p5

    invoke-static {v8, v3, v1, v2, v0}, Lg51/d;->GD(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v7

    invoke-static {v8, v7}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_7

    and-int/lit8 v0, p1, 0x2

    if-eqz v0, :cond_0

    sget-object p3, Lj6/s;->CF:Lj6/s;

    :cond_0
    and-int/lit8 v0, p1, 0x4

    if-eqz v0, :cond_1

    const/16 p5, 0x0

    :cond_1
    const/4 v6, 0x1

    if-nez p5, :cond_2

    const/4 v6, 0x0

    :cond_2
    sget-object v3, Lj6/c;->JZ:Lj6/l;

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v13, 0x0

    if-eqz v6, :cond_3

    const v0, -0xd91f383

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p3

    invoke-static {v0, v5}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v4

    sget-object v0, Lg86/b6;->H:Lg86/b6;

    iget v1, v0, Lg86/b8;->G:F

    new-instance v2, Lo6/h;

    invoke-direct {v2, v1}, Lo6/h;-><init>(F)V

    invoke-virtual {v0, v8}, Lg86/b8;->C(Lh9/m;)F

    move-result v0

    invoke-static {v0, v2}, Lh0/ct;->N(FLo6/h;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Lo6/h;

    iget v0, v0, Lo6/h;->CF:F

    const/4 v1, 0x2

    invoke-static {v4, v0, v13, v1}, Le4/dn;->M(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_3
    const v0, -0xd8f7480

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    move-object/from16 v0, p3

    :goto_0
    sget-object v1, Le4/q;->B:Le4/k;

    const/16 v2, 0x30

    invoke-static {v1, v3, v8, v2}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v29, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BQ()J

    move-result-wide v11

    new-instance v0, Le4/cj;

    invoke-direct {v0, v5, v6}, Le4/cj;-><init>(FZ)V

    sget v1, Lh12/c;->F:F

    const/high16 v3, 0x41000000    # 8.0f

    if-nez v6, :cond_4

    move v3, v1

    :cond_4
    const/4 v2, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v1

    const/high16 v5, 0x41000000    # 8.0f

    if-eqz v6, :cond_5

    const/4 v5, 0x0

    :cond_5
    const/4 v3, 0x0

    const/4 v6, 0x7

    invoke-static/range {v1 .. v6}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    new-instance v1, Lf19/k9;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lf19/k9;-><init>(B)V

    invoke-static {v8, v13, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v13, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    move-result-object v10

    and-int/lit8 v31, v7, 0xe

    move-object/from16 v9, p4

    move-object/from16 v30, v8

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v32, 0x0

    const v33, 0x1fff8

    invoke-static/range {v9 .. v33}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    if-nez p5, :cond_6

    const v0, 0x647f013

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_6
    const v0, 0x73d0c5ae

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    shr-int/lit8 v0, v7, 0x6

    and-int/lit8 v0, v0, 0xe

    move-object/from16 v1, p5

    invoke-static {v0, v1, v8, v4}, Lh0/ct;->B1(ILp69/j;Lh9/bf;Z)V

    :goto_1
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_7
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v34, Lf16/cd6;

    move-object/from16 v35, p4

    move-object/from16 v36, p3

    move-object/from16 v37, p5

    const/16 p2, 0x1

    invoke-direct/range {v34 .. v40}, Lf16/cd6;-><init>(Ljava/lang/String;Lj6/w;Lp69/j;IIB)V

    move-object/from16 v1, v34

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_8
    return-void
.end method

.method public static final C(Lf34/sv;Ljava/lang/String;ZILp69/b;Lj6/w;Lp69/b;Lh9/m;I)V
    .locals 36

    move-object/from16 v8, p7

    check-cast v8, Lh9/bf;

    const v0, 0x570b014f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v4, p0

    move/from16 v7, p8

    invoke-static {v8, v4, v7, v7}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v6, p1

    invoke-static {v8, v6, v7, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v9, p2

    invoke-static {v8, v9, v7, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v3

    and-int/lit16 v0, v7, 0xc00

    if-nez v0, :cond_1

    invoke-static/range {p3 .. p3}, Ld2/fn;->X(I)I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_0

    const/16 v1, 0x800

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v0, p4

    invoke-static {v8, v0, v7, v3}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v5, p5

    const/4 v11, 0x0

    invoke-static {v8, v5, v7, v11, v0}, Lg51/d;->D5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v7, v11, v0}, Lg51/d;->GS(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v14

    invoke-static {v8, v14}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_b

    instance-of v3, v4, Lf34/ss;

    const/4 v4, 0x1

    const/4 v7, 0x0

    if-eqz v3, :cond_3

    const v0, 0x49b21edf

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lf34/ss;

    iget-object v1, v0, Lf34/ss;->B:Lj18/tl;

    iget-object v1, v1, Lj18/tl;->B:Lj18/tc;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eq v1, v4, :cond_2

    const v0, 0x49b504ee    # 1482909.8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_2
    const v1, -0x3fafe789

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    iget-object v0, v0, Lf34/ss;->B:Lj18/tl;

    iget-object v0, v0, Lj18/tl;->B:Lj18/tc;

    invoke-static {v0}, Lf36/vw;->CN(Lj18/tc;)I

    move-result v0

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_0
    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_3
    const v1, 0x49b66b21

    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p0

    check-cast v0, Lf34/st;

    iget-object v0, v0, Lf34/st;->B:Lj18/cj9;

    iget-object v0, v0, Lj18/cj9;->D:Ljava/lang/Integer;

    if-nez v0, :cond_4

    const v0, 0x49b66b20    # 1494372.0f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_4
    invoke-virtual {v8, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const v2, 0x7f120044

    invoke-static {v2, v0, v1, v8}, Lg35/f;->P(II[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_1
    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_2
    if-eqz p1, :cond_5

    if-eqz v7, :cond_5

    const v0, 0x49b8c66b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const v0, 0x7f1408a6

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_5
    const v0, 0x49ba8df9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    if-eqz p1, :cond_6

    move-object v7, v6

    :cond_6
    :goto_3
    if-eqz v3, :cond_7

    move-object/from16 v0, p0

    check-cast v0, Lf34/ss;

    iget-object v0, v0, Lf34/ss;->B:Lj18/tl;

    invoke-static {v0}, Lf36/vw;->CL(Lj18/tl;)Lg98/d;

    move-result-object v10

    goto :goto_4

    :cond_7
    move-object/from16 v0, p0

    check-cast v0, Lf34/st;

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v10, v0, Lg98/c;->HD:Lg98/d;

    :goto_4
    sget-object v13, Lj6/c;->JZ:Lj6/l;

    new-instance v12, Le4/m;

    new-instance v0, Lf62/bs;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lf62/bs;-><init>(B)V

    const/high16 v1, 0x41400000    # 12.0f

    invoke-direct {v12, v1, v4, v0}, Le4/m;-><init>(FZLe4/n;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v5, v0}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    shr-int/lit8 v1, v14, 0x9

    and-int/lit8 v1, v1, 0xe

    or-int/lit8 v1, v1, 0x30

    move/from16 v2, p3

    invoke-static {v2, v8, v1}, Lh12/c;->N(ILh9/m;I)Lh13/p;

    move-result-object v1

    invoke-static {v0, v1, v11}, Lh13/t;->G(Lj6/w;Lh13/p;F)Lj6/w;

    move-result-object v0

    sget v1, Lh13/q;->B:F

    invoke-static {v8}, Lh13/q;->F(Lh9/m;)F

    move-result v1

    const/4 v2, 0x2

    invoke-static {v0, v1, v11, v2}, Le4/dn;->M(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v11, v8, v11, v1}, Lh13/t;->J(Lj6/w;Le2/r;Lh9/m;II)Lj6/w;

    move-result-object v0

    new-instance v3, Ln1/r;

    invoke-direct {v3, v1}, Ln1/r;-><init>(I)V

    move v1, v9

    move-object/from16 v5, p4

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/16 v6, 0xa

    invoke-static/range {v0 .. v6}, Lk56/cr;->C1(Lj6/w;ZZLn1/r;Le2/s;Lp69/b;I)Lj6/w;

    move-result-object v0

    invoke-static {v8}, Lh12/c;->F(Lh9/m;)Le4/d3;

    move-result-object v1

    invoke-static {v0, v1}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    const/16 v1, 0x36

    invoke-static {v12, v13, v8, v1}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v0, v0, Lj93/x;->D4:J

    shr-int/lit8 v3, v14, 0x6

    invoke-static {v9, v0, v1, v8}, Lh13/j;->J(ZJLh9/m;)J

    move-result-wide v14

    sget-object v13, Lg98/l;->CH:Lg98/l;

    move-object/from16 v16, v8

    const/4 v12, 0x0

    const/16 v17, 0xc30

    const/16 v18, 0x4

    invoke-static/range {v10 .. v18}, Lg98/j;->D(Lg98/d;Ljava/lang/String;Lj6/w;Lg98/l;JLh9/m;II)V

    new-instance v0, Le4/cj;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v4, 0x1

    invoke-direct {v0, v1, v4}, Le4/cj;-><init>(FZ)V

    sget-object v1, Le4/q;->D:Le4/j;

    sget-object v2, Lj6/c;->K1:Lj6/k;

    invoke-static {v1, v2, v8, v11}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-static/range {p0 .. p0}, Lcom/anthropic/claude/code/remote/devices/c;->W(Lf34/sv;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v8}, Lh13/j;->K(ZLh9/m;)Ln4/bs;

    move-result-object v30

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->DR()J

    move-result-wide v0

    invoke-static {v9, v0, v1, v8}, Lh13/j;->J(ZJLh9/m;)J

    move-result-wide v12

    move-object/from16 v31, v8

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x2

    const/16 v26, 0x0

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x6180

    const v34, 0x1affa

    invoke-static/range {v10 .. v34}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    if-eqz v7, :cond_8

    const v0, -0x44c4603b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v30, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v0, v0, Lj93/x;->D4:J

    invoke-static {v9, v0, v1, v8}, Lh13/j;->J(ZJLh9/m;)J

    move-result-wide v12

    move-object v10, v7

    invoke-static/range {v10 .. v34}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    goto :goto_5

    :cond_8
    const v0, -0x44c18647

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->Z(Z)V

    :goto_5
    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    if-eqz p6, :cond_9

    const v0, -0x4e55e379

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v9, v0, Lg98/c;->JF:Lg98/d;

    invoke-static/range {p0 .. p0}, Lcom/anthropic/claude/code/remote/devices/c;->W(Lf34/sv;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x7f140495

    invoke-static {v1, v0, v8}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v10

    sget-object v14, Lg86/b6;->H:Lg86/b6;

    new-instance v15, Lg86/bf;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v0, v0, Lj93/x;->D4:J

    new-instance v2, Lk3/b1;

    invoke-direct {v2, v0, v1}, Lk3/b1;-><init>(J)V

    const/4 v0, 0x2

    invoke-direct {v15, v2, v11, v0}, Lg86/bf;-><init>(Lk3/b1;Lk3/b1;I)V

    const v26, 0xe000

    and-int v26, v3, v26

    move-object/from16 v23, p6

    move-object/from16 v24, v8

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/high16 v25, 0x30000

    const/16 v27, 0x3f9c

    invoke-static/range {v9 .. v27}, Lg86/cb;->B(Lg98/d;Ljava/lang/String;Lj6/w;ZZLg86/b8;Lg86/bt;Lp69/j;Lj6/w;Lj6/w;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lp69/b;Lh9/m;III)V

    invoke-virtual/range {v31 .. v32}, Lh9/bf;->Z(Z)V

    goto :goto_6

    :cond_9
    const v0, -0x4e5023f1

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual/range {v31 .. v32}, Lh9/bf;->Z(Z)V

    :goto_6
    sget-object v3, Lj6/s;->CF:Lj6/s;

    const/16 v5, 0x30

    if-eqz p2, :cond_a

    const v0, -0x4e4bced8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v2, v0, Lg98/c;->C9:Lg98/d;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v0, v0, Lj93/x;->X:J

    invoke-static {v0, v1, v8}, Lh13/q;->M(JLh9/m;)J

    move-result-wide v6

    invoke-static {v11, v8, v5, v4}, Lh13/q;->L(FLh9/m;II)J

    move-result-wide v0

    invoke-static {v3, v0, v1}, Le4/dn;->X(Lj6/w;J)Lj6/w;

    move-result-object v4

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v9, 0x30

    const/16 v10, 0x8

    invoke-static/range {v2 .. v10}, Lg98/j;->D(Lg98/d;Ljava/lang/String;Lj6/w;Lg98/l;JLh9/m;II)V

    invoke-virtual/range {v31 .. v32}, Lh9/bf;->Z(Z)V

    goto :goto_7

    :cond_a
    const v0, -0x4e47ab08

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v11, v8, v5, v4}, Lh13/q;->L(FLh9/m;II)J

    move-result-wide v0

    invoke-static {v3, v0, v1}, Le4/dn;->X(Lj6/w;J)Lj6/w;

    move-result-object v0

    invoke-static {v0, v8}, Le4/q;->F(Lj6/w;Lh9/m;)V

    invoke-virtual/range {v31 .. v32}, Lh9/bf;->Z(Z)V

    :goto_7
    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_8

    :cond_b
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_8
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_c

    new-instance v35, Le33/b0;

    move/from16 p7, p8

    invoke-direct/range {v35 .. v43}, Le33/b0;-><init>(Lf34/sv;Ljava/lang/String;ZILp69/b;Lj6/w;Lp69/b;I)V

    move-object/from16 v1, v35

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_c
    return-void
.end method

.method public static final D(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Lp69/g;Lp69/b;Lh14/fw;Lj6/w;ZLp69/g;Lh9/m;I)V
    .locals 25

    move-object/from16 v8, p10

    check-cast v8, Lh9/bf;

    const v0, -0x19494994

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v2, p0

    move/from16 v3, p11

    invoke-static {v8, v2, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v14, p1

    invoke-static {v8, v14, v3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p2

    invoke-static {v8, v12, v3, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p3

    invoke-static {v8, v15, v3, v0}, Lg51/d;->HF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v8, v1, v3, v0}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p7

    const/16 v1, 0x80

    invoke-static {v8, v4, v3, v1, v0}, Lg51/d;->F4(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move/from16 v4, p8

    invoke-static {v8, v4, v3, v1, v0}, Lg51/d;->FN(Ljava/lang/Object;ZIII)I

    move-result v0

    move-object/from16 v4, p9

    invoke-static {v8, v4, v3, v1, v0}, Lg51/d;->H3(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->J4(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_18

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v21

    sget-object v7, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v21

    if-ne v0, v7, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v21

    move-object/from16 v0, v21

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v21, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v7, :cond_1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v5, Lh9/c6;

    invoke-interface/range {v21 .. v21}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    and-int/lit8 v10, v3, 0xe

    const/4 v0, 0x4

    if-eq v10, v0, :cond_2

    and-int/lit8 v0, v3, 0x8

    const/4 v11, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v11, 0x1

    :cond_3
    and-int/lit16 v9, v3, 0x1c00

    const/16 v0, 0x800

    if-eq v9, v0, :cond_4

    and-int/lit16 v0, v3, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    or-int/2addr v1, v11

    const/16 v0, 0x100

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    const/4 v4, 0x0

    if-nez v0, :cond_6

    if-ne v11, v7, :cond_9

    :cond_6
    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v2, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    new-instance v1, Lf34/ss;

    invoke-direct {v1, v0}, Lf34/ss;-><init>(Lj18/tl;)V

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_7
    if-eqz p3, :cond_8

    new-instance v0, Lf20/b;

    invoke-direct {v0, v15, v4}, Lf20/b;-><init>(Ljava/util/Map;B)V

    invoke-static {v6, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v6

    :cond_8
    invoke-interface/range {v21 .. v21}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {v6, v12, v0}, Lf20/bl;->BX(Ljava/util/List;Ljava/lang/String;Z)Lf20/d;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v11, Lf20/d;

    invoke-interface {v5}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    and-int/lit8 v12, v3, 0x70

    const/16 v0, 0x20

    if-eq v12, v0, :cond_a

    and-int/lit8 v0, v3, 0x40

    const/4 v13, 0x0

    if-eqz v0, :cond_b

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    :cond_a
    const/4 v13, 0x1

    :cond_b
    const/16 v0, 0x800

    if-eq v9, v0, :cond_c

    and-int/lit16 v0, v3, 0x1000

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    :cond_c
    const/4 v1, 0x1

    :cond_d
    or-int/2addr v1, v13

    const/16 v13, 0x100

    invoke-static {v3, v13}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    if-nez v0, :cond_e

    if-ne v6, v7, :cond_11

    :cond_e
    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v14, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/cj9;

    new-instance v1, Lf34/st;

    invoke-direct {v1, v0}, Lf34/st;-><init>(Lj18/cj9;)V

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_f
    if-eqz p3, :cond_10

    new-instance v0, Lf20/b;

    invoke-direct {v0, v15, v4}, Lf20/b;-><init>(Ljava/util/Map;B)V

    invoke-static {v6, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v6

    :cond_10
    invoke-interface {v5}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v6, v1, v0}, Lf20/bl;->BX(Ljava/util/List;Ljava/lang/String;Z)Lf20/d;

    move-result-object v6

    invoke-virtual {v8, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_11
    check-cast v6, Lf20/d;

    const v0, 0x7f140494

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v20

    move-object/from16 v1, p6

    iget v0, v1, Lh14/fw;->D:F

    iget v1, v1, Lh14/fw;->C:F

    const/4 v7, 0x5

    invoke-static {v4, v0, v4, v1, v7}, Le4/q;->D(FFFFI)Le4/d3;

    move-result-object v23

    sget-object p7, Lj6/s;->CF:Lj6/s;

    move-object/from16 v0, p7

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0}, Lf2/d;->D(Lj6/w;)Lj6/w;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v4, v8, v1}, Lh01/bm;->B9(Lj6/w;ZLh9/m;I)Lj6/w;

    move-result-object v0

    const/4 v1, 0x4

    if-eq v10, v1, :cond_12

    and-int/lit8 v1, v3, 0x8

    const/4 v7, 0x0

    if-eqz v1, :cond_13

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_13

    :cond_12
    const/4 v7, 0x1

    :cond_13
    move-object/from16 v1, v20

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v7

    const/high16 v2, 0x20000

    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    move-result v7

    or-int/2addr v1, v7

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v7, v1

    invoke-static {v3, v13}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v7, v1

    const/16 v1, 0x800

    if-eq v9, v1, :cond_14

    and-int/lit16 v1, v3, 0x1000

    const/4 v9, 0x0

    if-eqz v1, :cond_15

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_15

    :cond_14
    const/4 v9, 0x1

    :cond_15
    or-int/2addr v7, v9

    const v1, 0x20004000

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v7, v1

    const/16 v1, 0x20

    const/4 v9, 0x1

    if-eq v12, v1, :cond_17

    and-int/lit8 v1, v3, 0x40

    if-eqz v1, :cond_16

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    :cond_16
    const/4 v9, 0x0

    :cond_17
    or-int/2addr v7, v9

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v7

    const/high16 v2, 0x4000000

    invoke-static {v3, v2}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v1, v3

    new-instance v9, Lf19/gl;

    move-object/from16 v10, p0

    move-object/from16 v12, p2

    move-object v13, v15

    move-object/from16 v14, p4

    move-object/from16 v15, p9

    move-object/from16 v16, p5

    move-object/from16 v17, p1

    move-object/from16 v18, v6

    move/from16 v19, p8

    move-object/from16 v22, v5

    invoke-direct/range {v9 .. v22}, Lf19/gl;-><init>(Ljava/util/List;Lf20/d;Ljava/lang/String;Ljava/util/Map;Lp69/g;Lp69/g;Lp69/b;Ljava/util/List;Lf20/d;ZLjava/lang/String;Lh9/c6;Lh9/c6;)V

    invoke-static {v8, v1, v9}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    move-object/from16 v2, v23

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x7a

    invoke-static/range {v0 .. v10}, Lh14/dv;->F(Lj6/w;Le6/b8;Le4/cz;Le4/p;Lj6/d;IILp69/g;Lh9/m;II)V

    goto :goto_2

    :cond_18
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_19

    new-instance v24, Ld98/x1;

    move/from16 p10, p11

    invoke-direct/range {v24 .. v35}, Ld98/x1;-><init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Lp69/g;Lp69/b;Lh14/fw;Lj6/w;ZLp69/g;I)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_19
    return-void
.end method

.method public static final F(Lp69/b;Le4/cz;Lj6/w;Lh9/m;I)V
    .locals 25

    move-object/from16 v5, p3

    check-cast v5, Lh9/bf;

    const v0, 0x5e32e0c7

    invoke-virtual {v5, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v5, v0, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p1

    invoke-static {v5, v4, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/4 v3, 0x4

    invoke-static {v5, v2, v1, v3, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v5, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p2, Lj6/s;->CF:Lj6/s;

    const v0, 0x7f140494

    invoke-static {v0, v5}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v0, p2

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v4}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    const/4 v1, 0x0

    const/high16 v2, 0x41000000    # 8.0f

    const/4 v4, 0x1

    invoke-static {v0, v1, v2, v4}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v7

    sget-object v9, Lf20/bl;->K:Li9/d;

    if-nez v9, :cond_0

    new-instance v0, Lf19/h7;

    const/16 v2, 0xb

    invoke-direct {v0, v2}, Lf19/h7;-><init>(B)V

    new-instance v9, Li9/d;

    const v2, -0x34cf24f7    # -1.1590409E7f

    invoke-direct {v9, v2, v0, v1}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v9, Lf20/bl;->K:Li9/d;

    :cond_0
    shl-int/lit8 v0, v3, 0x9

    and-int/lit16 v0, v0, 0x1c00

    move-object/from16 v19, p0

    move-object/from16 v20, v5

    move/from16 v22, v0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v21, 0xc00

    const/16 v23, 0x1ff4

    invoke-static/range {v6 .. v23}, Lg86/w;->C(Ljava/lang/String;Lj6/w;ZLp69/j;Lg86/bt;Lg86/b8;Ljava/lang/String;Lp69/b;Lj6/w;ILjava/lang/String;Ljava/lang/String;Lo1/c;Lp69/b;Lh9/m;III)V

    goto :goto_0

    :cond_1
    invoke-virtual {v5}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v5}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v24, Lf19/c0;

    move/from16 p3, p4

    const/16 p4, 0xb

    invoke-direct/range {v24 .. v29}, Lf19/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v24

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final G(Lh14/fw;Lj6/w;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x41add8a0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p0, p3, p3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {p2, p1, p3, v3, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {p2, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {p2, v3}, Lg32/s;->D(Lh9/m;I)V

    .line 25
    .line 26
    .line 27
    const v0, 0x7f14049b

    .line 28
    .line 29
    .line 30
    invoke-static {v0, p2}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    const/high16 v0, 0x3f800000    # 1.0f

    .line 35
    .line 36
    invoke-static {p1, v0}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget v1, p0, Lh14/fw;->C:F

    .line 41
    .line 42
    const/high16 v2, 0x42800000    # 64.0f

    .line 43
    .line 44
    add-float/2addr v1, v2

    .line 45
    add-float v4, v1, v3

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    const/4 v5, 0x5

    .line 49
    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v1, Lj6/c;->CK:Lj6/m;

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    invoke-static {v0, v1, v2}, Le4/dn;->B8(Lj6/w;Lj6/g;I)Lj6/w;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p2, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    new-instance v2, Lf16/c07;

    .line 65
    .line 66
    const/16 v4, 0x18

    .line 67
    .line 68
    invoke-direct {v2, v6, v4}, Lf16/c07;-><init>(Ljava/lang/String;B)V

    .line 69
    .line 70
    .line 71
    invoke-static {p2, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Lp69/g;

    .line 76
    .line 77
    invoke-static {v0, v3, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sget-object v1, Lh02/s;->CN:Lh02/s;

    .line 82
    .line 83
    move-object v6, p2

    .line 84
    const-wide/16 v2, 0x0

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    const/4 v5, 0x0

    .line 88
    const/16 v7, 0x30

    .line 89
    .line 90
    const/16 v8, 0x1c

    .line 91
    .line 92
    invoke-static/range {v0 .. v8}, Lh02/m;->B(Lj6/w;Lh02/s;JZZLh9/m;II)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 97
    .line 98
    .line 99
    :goto_0
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-eqz v0, :cond_1

    .line 104
    .line 105
    new-instance v1, Lf19/hm;

    .line 106
    .line 107
    const/4 v2, 0x6

    .line 108
    invoke-direct {v1, p0, p1, p3, v2}, Lf19/hm;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 109
    .line 110
    .line 111
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 112
    .line 113
    :cond_1
    return-void
.end method

.method public static final H(Lp69/b;Lh14/fw;Lj6/w;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x3905d2f

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x4

    .line 18
    invoke-static {p3, p2, p4, v1, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget v0, p1, Lh14/fw;->C:F

    .line 29
    .line 30
    const/high16 v1, 0x41800000    # 16.0f

    .line 31
    .line 32
    add-float/2addr v0, v1

    .line 33
    const/4 v1, 0x0

    .line 34
    add-float/2addr v0, v1

    .line 35
    const/16 v2, 0x1d

    .line 36
    .line 37
    invoke-static {p1, v0, v1, v2}, Lh14/fw;->B(Lh14/fw;FFI)Lh14/fw;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget-object p2, Lj6/s;->CF:Lj6/s;

    .line 42
    .line 43
    const/high16 v0, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {p2, v0}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget v2, v1, Lh14/fw;->C:F

    .line 50
    .line 51
    new-instance v3, Lf19/fs;

    .line 52
    .line 53
    const/16 v4, 0xc

    .line 54
    .line 55
    invoke-direct {v3, p0, v1, v4}, Lf19/fs;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 56
    .line 57
    .line 58
    const v1, -0x44956684

    .line 59
    .line 60
    .line 61
    invoke-static {v1, v3, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    move-object v7, p3

    .line 66
    const/4 v1, 0x0

    .line 67
    const/4 v3, 0x0

    .line 68
    const/4 v4, 0x0

    .line 69
    const/4 v5, 0x0

    .line 70
    const/high16 v8, 0x180000

    .line 71
    .line 72
    const/16 v9, 0x3a

    .line 73
    .line 74
    invoke-static/range {v0 .. v9}, Lh14/dv;->G(Lj6/w;Ld5/dl;FZFZLi9/d;Lh9/m;II)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 79
    .line 80
    .line 81
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    new-instance v10, Lf19/c0;

    .line 88
    .line 89
    move p3, p4

    .line 90
    const/16 p4, 0xc

    .line 91
    .line 92
    invoke-direct/range {v10 .. v15}, Lf19/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 93
    .line 94
    .line 95
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 96
    .line 97
    :cond_1
    return-void
.end method

.method public static final J(ILh9/m;Lj6/w;Ljava/lang/String;Lp69/b;)V
    .locals 11

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x7ca82088

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p3, p0, p0}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, p4, p0, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-static {p1, p2, p0, v5, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {p1, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    shl-int/lit8 v0, v0, 0x3

    .line 29
    .line 30
    and-int/lit8 v1, v0, 0x70

    .line 31
    .line 32
    or-int/lit8 v1, v1, 0x6

    .line 33
    .line 34
    and-int/lit16 v0, v0, 0x380

    .line 35
    .line 36
    or-int/2addr v0, v1

    .line 37
    invoke-static {v5, p3, p4, p1, v0}, Lk61/w;->B2(ZLjava/lang/String;Lp69/b;Lh9/m;I)Lp69/b;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-static {p1}, Lk67/bc_;->P(Lh9/m;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v0, 0x0

    .line 46
    const/16 v6, 0xc

    .line 47
    .line 48
    if-nez v3, :cond_0

    .line 49
    .line 50
    sget-object v0, Lf20/bl;->J:Li9/d;

    .line 51
    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    new-instance v1, Lf19/h7;

    .line 55
    .line 56
    invoke-direct {v1, v6}, Lf19/h7;-><init>(B)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Li9/d;

    .line 60
    .line 61
    const v2, 0x157388ed

    .line 62
    .line 63
    .line 64
    invoke-direct {v0, v2, v1, v5}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lf20/bl;->J:Li9/d;

    .line 68
    .line 69
    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 70
    .line 71
    invoke-static {p2, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/high16 v2, 0x41c00000    # 24.0f

    .line 76
    .line 77
    if-eqz v3, :cond_1

    .line 78
    .line 79
    const/high16 v2, 0x41400000    # 12.0f

    .line 80
    .line 81
    :cond_1
    invoke-static {v1, v2, p1, v5}, Lcom/anthropic/claude/code/remote/devices/c;->V(Lj6/w;FLh9/m;I)Lj6/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    new-instance v1, Lf20/m;

    .line 86
    .line 87
    invoke-direct {v1, p3, v5}, Lf20/m;-><init>(Ljava/lang/String;B)V

    .line 88
    .line 89
    .line 90
    const v3, 0x22c16f9c

    .line 91
    .line 92
    .line 93
    invoke-static {v3, v1, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    new-instance v3, Le88/c;

    .line 98
    .line 99
    invoke-direct {v3, v4, v6}, Le88/c;-><init>(Lp69/b;B)V

    .line 100
    .line 101
    .line 102
    const v4, 0x193164b7

    .line 103
    .line 104
    .line 105
    invoke-static {v4, v3, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    move-object v7, p1

    .line 110
    const/4 v3, 0x0

    .line 111
    const/4 v4, 0x0

    .line 112
    const v8, 0x180030

    .line 113
    .line 114
    .line 115
    const/16 v9, 0x38

    .line 116
    .line 117
    invoke-static/range {v0 .. v9}, Lg94/p;->C(Lp69/j;Li9/d;Lj6/w;Ljava/lang/String;Lj6/w;Lj6/w;Lp69/j;Lh9/m;II)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 122
    .line 123
    .line 124
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_3

    .line 129
    .line 130
    new-instance v7, Ld54/qf;

    .line 131
    .line 132
    move-object v8, p3

    .line 133
    move-object v9, p4

    .line 134
    move-object v10, p2

    .line 135
    const/4 p1, 0x7

    .line 136
    invoke-direct/range {v7 .. v12}, Ld54/qf;-><init>(Ljava/lang/String;Lp69/b;Lj6/w;IB)V

    .line 137
    .line 138
    .line 139
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 140
    .line 141
    :cond_3
    return-void
.end method

.method public static final K(Lf34/sv;Lp69/g;Le4/cz;Lj6/w;Lh9/m;I)V
    .locals 28

    move-object/from16 v8, p4

    check-cast v8, Lh9/bf;

    const v0, -0x5fdbb46a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    move-object/from16 v5, p0

    invoke-static {v8, v5, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p2

    invoke-static {v8, v9, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    const/16 v3, 0x8

    invoke-static {v8, v2, v1, v3, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v8, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object p3, Lj6/s;->CF:Lj6/s;

    new-instance v4, Le4/m;

    new-instance v0, Lf62/bs;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lf62/bs;-><init>(B)V

    const/high16 v1, 0x41000000    # 8.0f

    const/4 v2, 0x1

    invoke-direct {v4, v1, v2, v0}, Le4/m;-><init>(FZLe4/n;)V

    move-object/from16 v6, p3

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v6, v7}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    invoke-static {v0, v9}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    const/4 v9, 0x0

    invoke-static {v0, v9, v1, v2}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/c;->K1:Lj6/k;

    const/4 v9, 0x6

    invoke-static {v4, v1, v8, v9}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-static/range {p0 .. p0}, Lcom/anthropic/claude/code/remote/devices/c;->W(Lf34/sv;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x7f1404a5

    invoke-static {v1, v0, v8}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v9

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v17, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v12, v0, Lj93/x;->D4:J

    invoke-static {v6, v7}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v11

    new-instance v14, Lo5/m;

    const/4 v0, 0x3

    invoke-direct {v14, v0}, Lo5/m;-><init>(I)V

    move-object/from16 v19, v8

    const/4 v10, 0x5

    const/4 v15, 0x0

    const/16 v16, 0x1

    const/16 v18, 0x0

    const v20, 0x1801b0

    const/16 v21, 0x120

    invoke-static/range {v9 .. v21}, Lh01/bv;->F(Ljava/lang/String;ILj6/w;JLo5/m;ZILn4/bs;Lp69/g;Lh9/m;II)V

    const v0, 0x7f1417c9

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v6, v7}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v10

    sget-object v12, Lf20/bl;->L:Li9/d;

    if-nez v12, :cond_0

    new-instance v0, Lf19/h7;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lf19/h7;-><init>(B)V

    new-instance v12, Li9/d;

    const v1, -0x550840a2

    invoke-direct {v12, v1, v0, v15}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v12, Lf20/bl;->L:Li9/d;

    :cond_0
    const/16 v0, 0x20

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v4

    and-int/lit8 v0, v3, 0xe

    const/4 v6, 0x4

    if-eq v0, v6, :cond_1

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    or-int/2addr v1, v4

    new-instance v0, Lf19/k2;

    move-object/from16 v3, p1

    invoke-direct {v0, v3, v5, v6}, Lf19/k2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/b;

    move-object/from16 v23, v8

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0xc30

    const/16 v25, 0x0

    const/16 v26, 0x1ff4

    invoke-static/range {v9 .. v26}, Lg86/w;->C(Ljava/lang/String;Lj6/w;ZLp69/j;Lg86/bt;Lg86/b8;Ljava/lang/String;Lp69/b;Lj6/w;ILjava/lang/String;Ljava/lang/String;Lo1/c;Lp69/b;Lh9/m;III)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v27, Lf19/d4;

    move/from16 p4, p5

    const/16 p5, 0x9

    invoke-direct/range {v27 .. v33}, Lf19/d4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v27

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final L(ZLh14/fw;Lj6/w;Lh9/m;I)V
    .locals 35

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, -0x144f873a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v8, v0, v1, v1}, Lg51/d;->G(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v3, p1

    invoke-static {v8, v3, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    const/4 v4, 0x4

    invoke-static {v8, v2, v1, v4, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v8, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v7, Lj6/c;->K2:Lj6/k;

    new-instance v6, Le4/m;

    new-instance v0, Lf62/bs;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lf62/bs;-><init>(B)V

    const/high16 v1, 0x40800000    # 4.0f

    const/4 v9, 0x1

    invoke-direct {v6, v1, v9, v0}, Le4/m;-><init>(FZLe4/n;)V

    sget-object p2, Lj6/s;->CF:Lj6/s;

    move-object/from16 v0, p2

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v0

    iget-object v1, v3, Lh14/fw;->B:Le4/cz;

    invoke-static {v0, v1}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    iget v2, v3, Lh14/fw;->D:F

    iget v4, v3, Lh14/fw;->C:F

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x5

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v0

    invoke-static {v0, v1, v8, v9}, Lcom/anthropic/claude/code/remote/devices/c;->V(Lj6/w;FLh9/m;I)Lj6/w;

    move-result-object v0

    const/16 v2, 0x36

    invoke-static {v6, v7, v8, v2}, Le4/b5;->B(Le4/p;Lj6/d;Lh9/m;I)Le4/b6;

    move-result-object v2

    invoke-static {v8, v0, v2}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v0, Lg98/d;->F:Lg98/c;

    iget-object v2, v0, Lg98/c;->CL:Lg98/d;

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-wide v6, v0, Lj93/x;->D4:J

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v9, 0x30

    const/16 v10, 0xc

    invoke-static/range {v2 .. v10}, Lg98/j;->D(Lg98/d;Ljava/lang/String;Lj6/w;Lg98/l;JLh9/m;II)V

    const v0, 0x7f14049e

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->N:Ln4/bs;

    move-object/from16 v29, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->DR()J

    move-result-wide v11

    move-object/from16 v0, p2

    const/high16 v2, 0x40800000    # 4.0f

    const/16 v5, 0xd

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v10

    new-instance v21, Lo5/m;

    move-object/from16 v0, v21

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lo5/m;-><init>(I)V

    move-object/from16 v30, v8

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x30

    const/16 v32, 0x0

    const v33, 0x1fbf8

    invoke-static/range {v9 .. v33}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const v0, 0x7f14049d

    if-eqz p0, :cond_0

    const v0, 0x7f1405c4

    :cond_0
    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v0

    iget-object v0, v0, Lj93/b9;->W:Lj93/b8;

    iget-object v0, v0, Lj93/b8;->B:Lj93/b7;

    iget-object v0, v0, Lj93/b7;->R:Ln4/bs;

    move-object/from16 v29, v0

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BQ()J

    move-result-wide v11

    new-instance v21, Lo5/m;

    move-object/from16 v0, v21

    invoke-direct {v0, v1}, Lo5/m;-><init>(I)V

    const/4 v10, 0x0

    const/16 v31, 0x0

    const v33, 0x1fbfa

    invoke-static/range {v9 .. v33}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_1
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v34, Lf20/k;

    move/from16 p3, p4

    const/16 p4, 0x0

    invoke-direct/range {v34 .. v39}, Lf20/k;-><init>(ZLjava/lang/Object;Lj6/w;IB)V

    move-object/from16 v1, v34

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final M(Ljava/lang/String;Ljava/util/List;ZLp69/b;Lp69/b;Li9/d;Lh14/fw;Lj6/w;Lh9/m;I)V
    .locals 12

    move-object/from16 v11, p8

    check-cast v11, Lh9/bf;

    const v0, -0x20decc8e

    invoke-virtual {v11, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p9

    invoke-static {v11, p0, v3, v3}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v11, p1, v3, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v11, p2, v3, v0}, Lg51/d;->BC(Ljava/lang/Object;ZII)I

    move-result v0

    invoke-static {v11, p3, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v11, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v11, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p6

    invoke-static {v11, v1, v3, v0}, Lg51/d;->DB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p7

    const/16 v4, 0x80

    invoke-static {v11, v2, v3, v4, v0}, Lg51/d;->F4(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    invoke-static {v11, v3}, Lg51/d;->JB(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    iget v0, v1, Lh14/fw;->D:F

    iget v1, v1, Lh14/fw;->C:F

    const/4 v2, 0x0

    const/4 v4, 0x5

    invoke-static {v2, v0, v2, v1, v4}, Le4/q;->D(FFFFI)Le4/d3;

    move-result-object p8

    sget-object p7, Lj6/s;->CF:Lj6/s;

    move-object/from16 v0, p7

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v4

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    if-eqz p2, :cond_1

    :cond_0
    const/4 v0, 0x0

    :cond_1
    invoke-static {v4, v0, v11, v2}, Lh01/bm;->B9(Lj6/w;ZLh9/m;I)Lj6/w;

    move-result-object v10

    const v0, 0x100004

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v4

    const/16 v0, 0x4000

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v4, v0

    and-int/lit8 v0, v3, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_2

    and-int/lit8 v0, v3, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v11, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    or-int/2addr v1, v4

    const/16 v0, 0x900

    invoke-static {v3, v0}, Lg51/r;->D(II)Z

    move-result v0

    or-int/2addr v0, v1

    const/high16 v1, 0x20000

    invoke-static {v3, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int v9, v0, v1

    new-instance v0, Ld77/bm;

    move-object v1, p1

    move-object/from16 v2, p6

    move-object v3, p0

    move-object/from16 v4, p4

    move v5, p2

    move-object v6, p3

    move-object/from16 v7, p5

    const/4 v8, 0x4

    invoke-direct/range {v0 .. v8}, Ld77/bm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;ZLp69/b;Lp51/d;B)V

    invoke-static {v11, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    move-object v0, v10

    move-object/from16 v2, p8

    move-object v8, v11

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x7a

    invoke-static/range {v0 .. v10}, Lh14/dv;->F(Lj6/w;Le6/b8;Le4/cz;Le4/p;Lj6/d;IILp69/g;Lh9/m;II)V

    goto :goto_0

    :cond_4
    invoke-virtual {v11}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v11}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v11, Ld44/dl;

    move/from16 p8, p9

    invoke-direct/range {v11 .. v20}, Ld44/dl;-><init>(Ljava/lang/String;Ljava/util/List;ZLp69/b;Lp69/b;Li9/d;Lh14/fw;Lj6/w;I)V

    iput-object v11, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final N(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lj18/cj9;Ljava/util/Map;ILjava/util/LinkedHashSet;ZLp69/g;Lf34/v;Lf34/b3;Lc68/b1;Lp69/b;Lp69/g;Lp69/g;Lp69/g;Lp69/b;ZLj18/tl;Li9/d;Lh9/m;III)V
    .locals 46

    move-object/from16 v8, p21

    check-cast v8, Lh9/bf;

    const v0, -0x59424227

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v4, p22

    invoke-static {v8, v0, v4, v4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v4, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p4

    invoke-static {v8, v1, v4, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p5

    invoke-static {v8, v1, v4, v0}, Lg51/d;->HM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    const/high16 v0, 0x180000

    and-int/2addr v0, v4

    if-nez v0, :cond_1

    invoke-static/range {p6 .. p6}, Ld2/fn;->X(I)I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_0

    const/high16 v1, 0x100000

    :cond_0
    or-int/2addr v3, v1

    :cond_1
    move-object/from16 v0, p7

    invoke-static {v8, v0, v4, v3}, Lg51/d;->HT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p8

    invoke-static {v8, v1, v4, v0}, Lg51/d;->FB(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v4, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v31

    move-object/from16 v0, p10

    move/from16 v3, p23

    invoke-static {v8, v0, v3, v3}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p11

    invoke-static {v8, v1, v3, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p12

    invoke-static {v8, v1, v3, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p13

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p14

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p15

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p16

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p17

    invoke-static {v8, v1, v3, v0}, Lg51/d;->GT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v1, p18

    invoke-static {v8, v1, v3, v0}, Lg51/d;->FB(Ljava/lang/Object;ZII)I

    move-result v0

    move-object/from16 v1, p19

    invoke-static {v8, v1, v3, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v44

    move-object/from16 v0, p20

    move/from16 v1, p24

    invoke-static {v8, v0, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const v2, 0x12492493

    and-int v1, v31, v2

    const v3, 0x12492492

    const/4 v10, 0x2

    if-ne v1, v3, :cond_2

    and-int v1, v44, v2

    if-ne v1, v3, :cond_2

    and-int/lit8 v0, v0, 0x3

    const/4 v1, 0x0

    if-eq v0, v10, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    and-int/lit8 v0, v31, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_33

    sget-object v6, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;

    const-class v0, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v2

    sget-object v18, Lh14/g1;->G:Lh14/h9;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-ne v11, v9, :cond_4

    sget-object v11, Lf20/s;->CG:Lf20/s;

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v11, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_5

    sget-object v15, Lf20/t;->CG:Lf20/t;

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v15, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_6

    sget-object v0, Lf20/t;->CH:Lf20/t;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v0, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v9, :cond_7

    new-instance v7, Ld98/bf4;

    const/16 v0, 0x11

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v12

    const v0, 0x7df0bd5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    const/16 v3, 0x8

    const/4 v13, 0x0

    invoke-static {v12, v4, v8, v3, v10}, Li36/bj;->F(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    invoke-static {v2, v8}, Lg04/b;->BM(Ljava/lang/String;Lh9/m;)Lh14/b4;

    move-result-object v4

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_8

    if-ne v10, v9, :cond_9

    :cond_8
    new-instance v10, Ld99/bc_;

    const/16 v0, 0xb

    invoke-direct {v10, v4, v12, v6, v0}, Ld99/bc_;-><init>(Lh14/b4;Ll08/j;Ljava/lang/Object;B)V

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v10, Lp69/b;

    const v0, -0x1a17b4e2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static {v12, v2, v10, v8, v3}, Lg04/b;->H(Ll08/j;Ljava/lang/String;Lp69/b;Lh9/m;I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v0, v17

    if-ne v0, v9, :cond_a

    invoke-static {v5, v8}, Lh0/ct;->M(ILh9/bf;)Lh9/cf;

    move-result-object v17

    :cond_a
    check-cast v17, Lh9/cf;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_b

    invoke-static {v5}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_b
    check-cast v14, Lh9/c6;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/16 v6, 0x13

    if-nez v0, :cond_c

    if-ne v3, v9, :cond_d

    :cond_c
    new-instance v3, Ld37/b8;

    invoke-direct {v3, v10, v6}, Ld37/b8;-><init>(Lp69/b;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_d
    check-cast v3, Lp69/b;

    new-instance v27, Ld99/bd;

    move-object/from16 v0, v27

    move-object/from16 v5, p17

    const/4 v1, 0x7

    invoke-direct {v0, v10, v5, v1}, Ld99/bd;-><init>(Lp69/b;Lp69/b;B)V

    sget-object v20, Lh14/gz;->CG:Lh14/gz;

    move-object/from16 v16, v12

    move-object/from16 v21, v11

    move-object/from16 v23, v15

    move-object v15, v2

    move-object/from16 v25, v4

    move-object/from16 v26, v3

    move-object/from16 v28, v8

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v29, 0xe06

    const/16 v30, 0x0

    invoke-static/range {v14 .. v30}, Lg04/b;->J(Lh9/c6;Ljava/lang/String;Ll08/j;Lh9/bm;Lh14/h9;Lp69/g;Lh14/gz;Lp69/g;ZLp69/b;Lp69/b;Lh14/b4;Lp69/b;Lp69/b;Lh9/m;II)V

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_e

    if-ne v11, v9, :cond_f

    :cond_e
    new-instance v11, Lh14/h3;

    move-object v0, v11

    move-object v1, v12

    move-object v2, v14

    move-object/from16 v3, v17

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Lh14/h3;-><init>(Ll08/j;Lh9/c6;Lh9/cf;Lh14/b4;Lp69/b;)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_f
    check-cast v11, Lh14/h3;

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lcom/anthropic/claude/code/remote/devices/b;

    invoke-direct {v1, v11}, Lcom/anthropic/claude/code/remote/devices/b;-><init>(Lh14/h3;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v1, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    move/from16 v15, v44

    and-int/lit16 v0, v15, 0x380

    move-object/from16 v5, p12

    const/16 v1, 0x100

    if-eq v0, v1, :cond_10

    and-int/lit16 v0, v15, 0x200

    const/4 v4, 0x0

    if-eqz v0, :cond_11

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    :cond_10
    const/4 v4, 0x1

    :cond_11
    and-int/lit8 v3, v31, 0xe

    move-object/from16 v2, p0

    const/4 v12, 0x4

    if-eq v3, v12, :cond_12

    and-int/lit8 v0, v31, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_13

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    :cond_12
    const/4 v1, 0x1

    :cond_13
    or-int/2addr v1, v4

    new-instance v0, Lf04/ff;

    invoke-direct {v0, v5, v2, v6}, Lf04/ff;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v8}, Lf07/bs;->F(Lp69/g;Lh9/m;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_14

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_14
    check-cast v14, Lh9/c6;

    invoke-interface {v14}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/sv;

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_15

    check-cast v0, Lf34/ss;

    goto :goto_0

    :cond_15
    const/4 v0, 0x0

    :goto_0
    const/4 v4, 0x0

    if-eqz v0, :cond_16

    iget-object v0, v0, Lf34/ss;->B:Lj18/tl;

    if-eqz v0, :cond_16

    iget-object v4, v0, Lj18/tl;->C:Ljava/lang/String;

    :cond_16
    if-eq v3, v12, :cond_17

    and-int/lit8 v0, v31, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_18

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    :cond_17
    const/4 v1, 0x1

    :cond_18
    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    move/from16 v1, v31

    const/high16 v2, 0x100000

    invoke-static {v1, v2}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v3, v0

    const/high16 v0, 0x1c00000

    and-int/2addr v0, v1

    const/high16 v1, 0x800000

    if-eq v0, v1, :cond_19

    const/high16 v0, 0x1000000

    and-int v0, v31, v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1a

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    :cond_19
    const/4 v1, 0x1

    :cond_1a
    or-int v7, v3, v1

    new-instance v0, Ld44/fb;

    move-object/from16 v1, p0

    move/from16 v2, p6

    move-object/from16 v3, p7

    move-object v5, v14

    const/4 v6, 0x5

    invoke-direct/range {v0 .. v6}, Ld44/fb;-><init>(Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-interface {v14}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/sv;

    if-eqz v0, :cond_1b

    invoke-static {v0}, Lf34/rj;->P(Lf34/sv;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1c

    :cond_1b
    move-object/from16 v1, p3

    if-nez p3, :cond_1c

    move-object/from16 v1, p2

    :cond_1c
    move v6, v2

    const/4 v5, 0x2

    if-eqz p4, :cond_1e

    move-object/from16 v0, p4

    iget-object v0, v0, Lj18/cj9;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1d

    move-object/from16 v2, p4

    :cond_1d
    if-eqz v2, :cond_1e

    new-instance v10, Lf34/st;

    invoke-direct {v10, v2}, Lf34/st;-><init>(Lj18/cj9;)V

    goto/16 :goto_2

    :cond_1e
    invoke-interface {v14}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lf34/sv;

    instance-of v0, v10, Lf34/ss;

    if-eqz v0, :cond_1f

    check-cast v10, Lf34/ss;

    goto :goto_1

    :cond_1f
    const/4 v10, 0x0

    :goto_1
    if-eq v6, v5, :cond_20

    const/4 v4, 0x0

    if-ne v6, v12, :cond_21

    :cond_20
    const/4 v4, 0x1

    :cond_21
    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_22
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_23

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/tl;

    iget-object v0, v0, Lj18/tl;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_22

    :cond_23
    check-cast v3, Lj18/tl;

    if-eqz v3, :cond_24

    new-instance v10, Lf34/ss;

    invoke-direct {v10, v3}, Lf34/ss;-><init>(Lj18/tl;)V

    goto :goto_2

    :cond_24
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_25
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_26

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/cj9;

    iget-object v0, v0, Lj18/cj9;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_25

    :cond_26
    check-cast v3, Lj18/cj9;

    if-eqz v3, :cond_27

    new-instance v10, Lf34/st;

    invoke-direct {v10, v3}, Lf34/st;-><init>(Lj18/cj9;)V

    goto :goto_2

    :cond_27
    if-eqz v10, :cond_28

    if-nez v4, :cond_28

    iget-object v0, v10, Lf34/ss;->B:Lj18/tl;

    iget-object v0, v0, Lj18/tl;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    :cond_28
    const/4 v10, 0x0

    :cond_29
    if-nez v10, :cond_2d

    const/4 v10, 0x0

    if-eqz p19, :cond_2a

    new-instance v10, Lf34/ss;

    move-object/from16 v0, p19

    invoke-direct {v10, v0}, Lf34/ss;-><init>(Lj18/tl;)V

    :cond_2a
    if-nez v10, :cond_2d

    invoke-static/range {p0 .. p0}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    const/4 v10, 0x0

    if-eqz v0, :cond_2b

    new-instance v10, Lf34/ss;

    invoke-direct {v10, v0}, Lf34/ss;-><init>(Lj18/tl;)V

    :cond_2b
    if-nez v10, :cond_2d

    invoke-static/range {p1 .. p1}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/cj9;

    const/4 v10, 0x0

    if-eqz v0, :cond_2d

    if-nez v4, :cond_2c

    const/4 v0, 0x0

    :cond_2c
    if-eqz v0, :cond_2d

    new-instance v10, Lf34/st;

    invoke-direct {v10, v0}, Lf34/st;-><init>(Lj18/cj9;)V

    :cond_2d
    :goto_2
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v9, :cond_2e

    invoke-static {v13}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2e
    check-cast v12, Lh9/c6;

    if-ne v6, v5, :cond_2f

    const/4 v6, 0x1

    if-eqz p18, :cond_30

    :cond_2f
    const/4 v6, 0x0

    :cond_30
    new-instance v0, Ld37/db;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    shr-int/lit8 v0, v44, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/lit16 v4, v0, 0xd80

    move-object v0, v11

    move-object/from16 v1, p12

    move-object v3, v8

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lf25/br;->B0(Lh14/h3;Lc68/b1;Lp69/b;Lh9/m;II)Lf25/l;

    move-result-object v3

    sget-object v0, Lj93/br;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/b;

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf19/q;

    invoke-direct {v1, v4, v11, v3, v12}, Lf19/q;-><init>(Lp69/b;Lh14/h3;Lf25/l;Lh9/c6;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v31

    check-cast v31, Lp69/j;

    const/high16 v0, 0x100000

    invoke-static {v15, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf16/db3;

    move-object/from16 v4, p16

    const/16 v2, 0xd

    invoke-direct {v1, v4, v11, v14, v2}, Lf16/db3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/j;

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lb7/h;

    const/16 v2, 0x1c

    invoke-direct {v1, v6, v10, v2}, Lb7/h;-><init>(ZLjava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v27

    check-cast v27, Lp69/g;

    new-instance v21, Lf20/q;

    move-object/from16 v22, p11

    move-object/from16 v23, v11

    move-object/from16 v24, v3

    move-object/from16 v25, p10

    move-object/from16 v26, v4

    move-object/from16 v28, v10

    move-object/from16 v29, p15

    move/from16 v30, v6

    move-object/from16 v32, p9

    move-object/from16 v33, p5

    move/from16 v34, p8

    move-object/from16 v35, p13

    move-object/from16 v36, p20

    move/from16 v37, p6

    move/from16 v38, p18

    move-object/from16 v39, p0

    move-object/from16 v40, p1

    move-object/from16 v41, p14

    move-object/from16 v42, v14

    invoke-direct/range {v21 .. v42}, Lf20/q;-><init>(Lf34/b3;Lh14/h3;Lf25/l;Lf34/v;Lp69/j;Lp69/g;Lf34/sv;Lp69/g;ZLp69/j;Lp69/g;Ljava/util/Map;ZLp69/b;Li9/d;IZLjava/util/List;Ljava/util/List;Lp69/g;Lh9/c6;)V

    move-object/from16 v28, v11

    move-object/from16 v39, v21

    move-object/from16 v40, v8

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x7fe

    invoke-static/range {v28 .. v43}, Lh14/dq;->G(Lh14/h3;Lj6/w;Lh14/f7;ZZFLp69/b;Lp92/p;Lp69/g;Lh0/jh;ZLp69/k;Lh9/m;III)V

    invoke-interface {v12}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf20/bh;

    if-nez v3, :cond_31

    const v0, -0x24cc7195

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_31
    const v0, -0x24cc7194

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    invoke-virtual {v8, v1}, Lh9/bf;->J(I)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf20/h;

    const/4 v2, 0x1

    invoke-direct {v1, v4, v3, v2}, Lf20/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Lp69/g;

    new-instance v0, Lf19/c1;

    const/16 v1, 0x15

    invoke-direct {v0, v12, v1}, Lf19/c1;-><init>(Lh9/c6;B)V

    invoke-static {v8, v13, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/b;

    move-object/from16 v0, v27

    invoke-interface {v0, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v34

    invoke-virtual {v11}, Lh14/h3;->J()Lh14/g6;

    move-result-object v0

    iget-boolean v0, v0, Lh14/g6;->G:Z

    if-nez v0, :cond_32

    sget-object v20, Lh14/gz;->CF:Lh14/gz;

    :cond_32
    and-int/lit8 v0, v44, 0xe

    const v1, 0x180c30

    or-int/2addr v0, v1

    shl-int/lit8 v1, v44, 0x15

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int v41, v0, v1

    sget-object v31, Lc70/kq;->CJ:Lc70/kq;

    move-object/from16 v30, p10

    move-object/from16 v35, v20

    move-object/from16 v39, p12

    const/16 v42, 0x180

    invoke-static/range {v30 .. v42}, Lf25/br;->F(Lf34/v;Lc70/kq;Lp69/g;Lp69/b;ZLh14/gz;ZLc75/j;Lp69/b;Lc68/b1;Lh9/m;II)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_33
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_34

    new-instance v45, Lf20/r;

    move/from16 p21, p22

    move/from16 p22, p23

    move/from16 p23, p24

    invoke-direct/range {v45 .. v69}, Lf20/r;-><init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lj18/cj9;Ljava/util/Map;ILjava/util/LinkedHashSet;ZLp69/g;Lf34/v;Lf34/b3;Lc68/b1;Lp69/b;Lp69/g;Lp69/g;Lp69/g;Lp69/b;ZLj18/tl;Li9/d;III)V

    move-object/from16 v1, v45

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_34
    return-void
.end method

.method public static final P(ILh9/m;Lj6/w;Ljava/lang/String;Lp69/b;)V
    .locals 11

    check-cast p1, Lh9/bf;

    const v0, 0x51c8dc5d

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p3, p0, p0}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, p4, p0, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v4, 0x0

    invoke-static {p1, p2, p0, v4, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x7f140496

    invoke-static {v1, v0, p1}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v7

    const/4 v0, 0x1

    const/16 v1, 0x36

    invoke-static {v0, p1, v1}, Lh12/c;->N(ILh9/m;I)Lh13/p;

    move-result-object v0

    invoke-static {p2, v0, v4}, Lh13/t;->G(Lj6/w;Lh13/p;F)Lj6/w;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v4, p1, v4, v1}, Lh13/t;->J(Lj6/w;Le2/r;Lh9/m;II)Lj6/w;

    move-result-object v0

    const v1, 0x7f140498

    invoke-static {v1, p1}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ln1/r;

    invoke-direct {v3, v4}, Ln1/r;-><init>(I)V

    move-object v5, p4

    const/4 v1, 0x0

    const/16 v6, 0x9

    invoke-static/range {v0 .. v6}, Lk56/cr;->N(Lj6/w;ZLjava/lang/String;Ln1/r;Le2/s;Lp69/b;I)Lj6/w;

    move-result-object v0

    invoke-virtual {p1, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Lf16/c07;

    const/16 v3, 0x1a

    invoke-direct {v2, v7, v3}, Lf16/c07;-><init>(Ljava/lang/String;B)V

    invoke-static {p1, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/g;

    invoke-static {v0, v4, v1}, Ln1/x;->C(Lj6/w;ZLp69/g;)Lj6/w;

    move-result-object v0

    new-instance v1, Ld51/bx;

    const/16 v2, 0x19

    invoke-direct {v1, p3, v2}, Ld51/bx;-><init>(Ljava/lang/String;B)V

    const v2, -0x17ede410

    invoke-static {v2, v1, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v1

    const/16 v2, 0x30

    invoke-static {v2, v4, p1, v1, v0}, Lh12/r;->N(IILh9/m;Li9/d;Lj6/w;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v7, Ld54/qf;

    move-object v8, p3

    move-object v9, p4

    move-object v10, p2

    const/16 p1, 0x8

    invoke-direct/range {v7 .. v12}, Ld54/qf;-><init>(Ljava/lang/String;Lp69/b;Lj6/w;IB)V

    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final Q(Lj6/w;Lp69/b;Lh9/m;I)V
    .locals 20

    move-object/from16 v14, p1

    move/from16 v0, p3

    move-object/from16 v15, p2

    check-cast v15, Lh9/bf;

    const v1, -0x5f0e0d43

    invoke-virtual {v15, v1}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v15, v14, v0, v0}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    const/4 v2, 0x2

    move-object/from16 v3, p0

    invoke-static {v15, v3, v0, v2, v1}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v1

    invoke-static {v15, v1}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v2

    if-eqz v2, :cond_1

    sget-object v2, Lm4/cm;->N:Lh9/b0;

    invoke-virtual {v15, v2}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo6/r;

    sget v3, Lh12/c;->B:F

    invoke-static {v15}, Lh12/c;->F(Lh9/m;)Le4/d3;

    move-result-object v4

    invoke-static {v4, v2}, Le4/q;->Q(Le4/cz;Lo6/r;)F

    move-result v2

    add-float/2addr v2, v3

    const/4 v3, 0x0

    add-float/2addr v2, v3

    sget-object v5, Lg86/b6;->H:Lg86/b6;

    invoke-virtual {v5, v15}, Lg86/b8;->C(Lh9/m;)F

    move-result v4

    const/4 v6, 0x6

    invoke-virtual {v5, v15, v6}, Lg86/b8;->D(Lh9/m;I)F

    move-result v6

    sub-float/2addr v4, v6

    add-float/2addr v4, v3

    const/high16 v6, 0x40000000    # 2.0f

    div-float/2addr v4, v6

    add-float/2addr v4, v3

    sub-float/2addr v2, v4

    add-float/2addr v2, v3

    new-instance v4, Lo6/h;

    invoke-direct {v4, v2}, Lo6/h;-><init>(F)V

    invoke-static {v3, v4}, Lh0/ct;->BB(FLo6/h;)Ljava/lang/Comparable;

    move-result-object v2

    check-cast v2, Lo6/h;

    iget v9, v2, Lo6/h;->CF:F

    const/4 v10, 0x0

    const/16 v11, 0xb

    sget-object v6, Lj6/s;->CF:Lj6/s;

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v6 .. v11}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v2

    move-object/from16 v19, v6

    const/4 v3, 0x0

    if-nez v14, :cond_0

    const v1, 0x5bcf482f

    invoke-virtual {v15, v1}, Lh9/bf;->CD(I)V

    invoke-virtual {v5, v15}, Lg86/b8;->C(Lh9/m;)F

    move-result v1

    invoke-static {v2, v1}, Le4/dn;->W(Lj6/w;F)Lj6/w;

    move-result-object v1

    invoke-static {v1, v15}, Le4/q;->F(Lj6/w;Lh9/m;)V

    invoke-virtual {v15, v3}, Lh9/bf;->Z(Z)V

    invoke-virtual {v15}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v1

    if-eqz v1, :cond_2

    new-instance v2, Ld37/v;

    const/16 v3, 0x1c

    invoke-direct {v2, v3, v0, v14}, Ld37/v;-><init>(BILp69/b;)V

    iput-object v2, v1, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_0
    const v4, 0x5bd1f365

    invoke-virtual {v15, v4}, Lh9/bf;->CD(I)V

    invoke-virtual {v15, v3}, Lh9/bf;->Z(Z)V

    sget-object v3, Lg98/d;->F:Lg98/c;

    iget-object v3, v3, Lg98/c;->C:Lg98/d;

    const v4, 0x7f14049c

    invoke-static {v4, v15}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    shl-int/lit8 v1, v1, 0xc

    const v6, 0xe000

    and-int v17, v1, v6

    const/16 v18, 0x3fd8

    move-object v0, v3

    const/4 v3, 0x0

    move-object v1, v4

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/high16 v16, 0x30000

    invoke-static/range {v0 .. v18}, Lg86/cb;->B(Lg98/d;Ljava/lang/String;Lj6/w;ZZLg86/b8;Lg86/bt;Lp69/j;Lj6/w;Lj6/w;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lp69/b;Lh9/m;III)V

    move-object/from16 v3, v19

    goto :goto_0

    :cond_1
    invoke-virtual {v15}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v15}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Ld54/bd4;

    const/16 v2, 0x10

    move/from16 v4, p3

    invoke-direct {v1, v14, v3, v4, v2}, Ld54/bd4;-><init>(Lp69/b;Lj6/w;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final R(Lj6/w;Lp69/b;Lh9/m;I)V
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v6, p1

    move/from16 v8, p3

    move-object/from16 v15, p2

    check-cast v15, Lh9/bf;

    const v1, 0x35646516

    invoke-virtual {v15, v1}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v15, v6, v8, v8}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    const/4 v2, 0x0

    invoke-static {v15, v0, v8, v2, v1}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v1

    invoke-static {v15, v1}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v9, Lj6/c;->JZ:Lj6/l;

    new-instance v10, Le4/m;

    new-instance v1, Lf62/bs;

    const/16 v3, 0x9

    invoke-direct {v1, v3}, Lf62/bs;-><init>(B)V

    const/high16 v3, 0x41400000    # 12.0f

    const/4 v11, 0x1

    invoke-direct {v10, v3, v11, v1}, Le4/m;-><init>(FZLe4/n;)V

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v0, v12}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    move-result-object v1

    const/16 v13, 0x36

    invoke-static {v11, v15, v13}, Lh12/c;->N(ILh9/m;I)Lh13/p;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v1, v3, v4}, Lh13/t;->G(Lj6/w;Lh13/p;F)Lj6/w;

    move-result-object v1

    sget v3, Lh13/q;->B:F

    invoke-static {v15}, Lh13/q;->F(Lh9/m;)F

    move-result v3

    const/4 v5, 0x2

    invoke-static {v1, v3, v4, v5}, Le4/dn;->M(Lj6/w;FFI)Lj6/w;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x3

    invoke-static {v1, v3, v15, v2, v4}, Lh13/t;->J(Lj6/w;Le2/r;Lh9/m;II)Lj6/w;

    move-result-object v1

    new-instance v4, Ln1/r;

    invoke-direct {v4, v2}, Ln1/r;-><init>(I)V

    const/4 v5, 0x0

    const/16 v7, 0xb

    const/4 v2, 0x0

    invoke-static/range {v1 .. v7}, Lk56/cr;->N(Lj6/w;ZLjava/lang/String;Ln1/r;Le2/s;Lp69/b;I)Lj6/w;

    move-result-object v1

    invoke-static {v15}, Lh12/c;->F(Lh9/m;)Le4/d3;

    move-result-object v2

    invoke-static {v1, v2}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v1

    invoke-static {v10, v9, v15, v13}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v2

    invoke-static {v15, v1, v2}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v1, Lg98/d;->F:Lg98/c;

    iget-object v9, v1, Lg98/c;->C:Lg98/d;

    sget-object v1, Lj93/b4;->B:Lj93/b3;

    invoke-static {v15}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v1

    iget-wide v13, v1, Lj93/x;->D4:J

    const/16 v16, 0xc30

    const/16 v17, 0x4

    const/4 v10, 0x0

    move v1, v11

    const/4 v11, 0x0

    move v2, v12

    sget-object v12, Lg98/l;->CH:Lg98/l;

    invoke-static/range {v9 .. v17}, Lg98/j;->D(Lg98/d;Ljava/lang/String;Lj6/w;Lg98/l;JLh9/m;II)V

    const v3, 0x7f14049c

    invoke-static {v3, v15}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v15}, Lj93/b4;->D(Lh9/m;)Lj93/b9;

    move-result-object v3

    iget-object v3, v3, Lj93/b9;->W:Lj93/b8;

    iget-object v3, v3, Lj93/b8;->B:Lj93/b7;

    iget-object v3, v3, Lj93/b7;->N:Ln4/bs;

    invoke-static {v15}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v4

    iget-object v4, v4, Lj93/x;->B:Lj93/s;

    invoke-interface {v4}, Lj93/s;->DR()J

    move-result-wide v11

    new-instance v10, Le4/cj;

    invoke-direct {v10, v2, v1}, Le4/cj;-><init>(FZ)V

    const/16 v32, 0x0

    const v33, 0x1fff8

    const/4 v13, 0x0

    move-object/from16 v30, v15

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v31, 0x0

    move-object/from16 v29, v3

    invoke-static/range {v9 .. v33}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    move-object/from16 v15, v30

    invoke-virtual {v15, v1}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v15}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v1

    if-eqz v1, :cond_1

    new-instance v2, Ld54/bd4;

    const/16 v3, 0xf

    invoke-direct {v2, v6, v0, v8, v3}, Ld54/bd4;-><init>(Lp69/b;Lj6/w;IB)V

    iput-object v2, v1, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final S(Lj6/w;Lp69/b;Lh9/m;II)V
    .locals 39

    move-object/from16 v8, p2

    check-cast v8, Lh9/bf;

    const v0, 0x7bf8f54c

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p4

    move/from16 v12, p3

    invoke-static {v8, v12, v1, v1}, Lg51/d;->C(Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p0

    const/4 v3, 0x4

    invoke-static {v8, v2, v1, v3, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {v8, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p0, Lj6/s;->CF:Lj6/s;

    sget-object v0, Lm4/cm;->N:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lo6/r;

    sget-object v9, Lg86/b6;->H:Lg86/b6;

    const/4 v0, 0x6

    invoke-virtual {v9, v8, v0}, Lg86/b8;->D(Lh9/m;I)F

    move-result v0

    const/high16 v1, 0x41800000    # 16.0f

    sub-float/2addr v0, v1

    const/4 v13, 0x0

    add-float/2addr v0, v13

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    add-float v4, v0, v13

    sget-object v11, Lj6/c;->JZ:Lj6/l;

    sget v0, Lh12/c;->F:F

    sget-object v10, Lg86/s;->C:Le4/d3;

    invoke-static {v10, v3}, Le4/q;->R(Le4/cz;Lo6/r;)F

    move-result v1

    sub-float/2addr v0, v1

    add-float/2addr v0, v13

    sub-float/2addr v0, v4

    add-float/2addr v0, v13

    new-instance v1, Lo6/h;

    invoke-direct {v1, v0}, Lo6/h;-><init>(F)V

    const/high16 v14, 0x40800000    # 4.0f

    invoke-static {v14, v1}, Lh0/ct;->BB(FLo6/h;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Lo6/h;

    iget v1, v0, Lo6/h;->CF:F

    sget v3, Lh12/c;->B:F

    move-object/from16 v0, p0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xa

    invoke-static/range {v0 .. v5}, Le4/q;->BB(Lj6/w;FFFFI)Lj6/w;

    move-result-object v3

    new-instance v0, Lo6/h;

    const/high16 v1, 0x42400000    # 48.0f

    invoke-direct {v0, v1}, Lo6/h;-><init>(F)V

    invoke-virtual {v9, v8}, Lg86/b8;->C(Lh9/m;)F

    move-result v1

    const/high16 v5, 0x41000000    # 8.0f

    add-float/2addr v1, v5

    add-float/2addr v1, v13

    invoke-static {v1, v0}, Lh0/ct;->N(FLo6/h;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Lo6/h;

    iget v0, v0, Lo6/h;->CF:F

    const/4 v1, 0x2

    invoke-static {v3, v0, v13, v1}, Le4/dn;->M(Lj6/w;FFI)Lj6/w;

    move-result-object v1

    move-object/from16 v5, p1

    move-object v6, v8

    const/4 v3, 0x0

    const/16 v7, 0x1b

    invoke-static/range {v1 .. v7}, Lk51/b4;->B1(Lj6/w;ZLjava/lang/String;FLp69/b;Lh9/m;I)Lj6/w;

    move-result-object v0

    invoke-static {v0, v10}, Le4/q;->B5(Lj6/w;Le4/cz;)Lj6/w;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v13, v14, v1}, Le4/q;->B8(Lj6/w;FFI)Lj6/w;

    move-result-object v0

    sget-object v1, Le4/q;->B:Le4/k;

    const/16 v4, 0x30

    invoke-static {v1, v11, v8, v4}, Le4/dc;->B(Le4/l;Lj6/f;Lh9/m;I)Le4/df;

    move-result-object v1

    invoke-static {v8, v0, v1}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    sget-object v4, Lf20/bl;->N:Li9/d;

    if-nez v4, :cond_0

    new-instance v0, Lf19/h7;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Lf19/h7;-><init>(B)V

    new-instance v4, Li9/d;

    const v1, 0x87dddd8

    invoke-direct {v4, v1, v0, v13}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v4, Lf20/bl;->N:Li9/d;

    :cond_0
    move-object v1, v9

    move-object v5, v8

    const/16 v6, 0xc06

    const/4 v7, 0x6

    invoke-static/range {v1 .. v7}, Lg86/cl;->D(Lg86/b8;Lj6/w;ZLi9/d;Lh9/m;II)V

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const v1, 0x7f120045

    invoke-static {v1, v12, v0, v8}, Lg35/f;->P(II[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v8}, Lg86/b8;->F(Lh9/m;)Ln4/bs;

    move-result-object v30

    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {v8}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->BW()J

    move-result-wide v12

    move-object/from16 v31, v8

    const/4 v11, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const v34, 0x1fffa

    invoke-static/range {v10 .. v34}, Lh0/kt;->C(Ljava/lang/String;Lj6/w;JLf4/cp;JLn8/b2;Ln8/p;JLo5/n;Lo5/m;JIZIILp69/g;Ln4/bs;Lh9/m;III)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_1
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v35, Ld71/hm;

    move/from16 v37, p3

    move/from16 v38, p4

    const/16 v36, 0x1

    invoke-direct/range {v35 .. v40}, Ld71/hm;-><init>(BIILj6/w;Lp69/b;)V

    move-object/from16 v1, v35

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final T(Le6/b1;Lf20/d;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lp69/g;Lp69/g;)V
    .locals 10

    iget-object v1, p1, Lf20/d;->B:Ljava/util/List;

    new-instance v0, Lf20/m;

    const/4 v7, 0x1

    invoke-direct {v0, p2, v7}, Lf20/m;-><init>(Ljava/lang/String;B)V

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result p2

    new-instance v8, Lf16/c51;

    const/16 v2, 0x15

    invoke-direct {v8, v0, v1, v2}, Lf16/c51;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v9, Lf19/c;

    const/16 v0, 0x12

    invoke-direct {v9, v1, v0}, Lf19/c;-><init>(Ljava/util/List;B)V

    new-instance v0, Le00/k2;

    move-object v4, p1

    move-object v3, p3

    move-object v2, p4

    move-object v6, p5

    move-object/from16 v5, p6

    invoke-direct/range {v0 .. v6}, Le00/k2;-><init>(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lf20/d;Lp69/g;Lp69/g;)V

    new-instance p1, Li9/d;

    const p3, 0x799532c4

    invoke-direct {p1, p3, v0, v7}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    invoke-interface {p0, p2, v8, v9, p1}, Le6/b1;->F(ILp69/g;Lp69/g;Lp69/l;)V

    return-void
.end method

.method public static final V(Lj6/w;FLh9/m;I)Lj6/w;
    .locals 4

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    const/high16 p1, 0x42800000    # 64.0f

    :cond_0
    sget-object v0, Lj93/b4;->B:Lj93/b3;

    invoke-static {p2}, Lj93/b4;->B(Lh9/m;)Lj93/x;

    move-result-object p2

    iget-wide v0, p2, Lj93/x;->DG:J

    sget-object v2, Lj93/b4;->B:Lj93/b3;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lj93/b3;->N:Lf3/l;

    const/4 v3, 0x0

    invoke-static {p0, v3, v0, v1, v2}, Ld5/t;->M(Lj6/w;FJLk3/c1;)Lj6/w;

    move-result-object p0

    const/high16 v0, 0x41800000    # 16.0f

    invoke-static {p0, v0, p1}, Le4/q;->B7(Lj6/w;FF)Lj6/w;

    move-result-object v0

    return-object v0
.end method

.method public static final W(Lf34/sv;)Ljava/lang/String;
    .locals 1

    if-eqz p0, :cond_1

    instance-of v0, p0, Lf34/ss;

    if-eqz v0, :cond_0

    check-cast p0, Lf34/ss;

    iget-object v0, p0, Lf34/ss;->B:Lj18/tl;

    iget-object v0, v0, Lj18/tl;->D:Ljava/lang/String;

    return-object v0

    :cond_0
    check-cast p0, Lf34/st;

    iget-object v0, p0, Lf34/st;->B:Lj18/cj9;

    iget-object v0, v0, Lj18/cj9;->C:Ljava/lang/String;

    return-object v0

    :cond_1
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method
