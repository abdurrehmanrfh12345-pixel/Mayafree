package defpackage;

/* loaded from: classes.dex */
public abstract class IP {
    public static final C6622pd1 a;

    static {
        C4298gL1 c4298gL1 = C6048nL.c;
        int i = c4298gL1.c;
        FP fp = new FP(c4298gL1, c4298gL1, 1);
        C2011Ti1 c2011Ti1 = C6048nL.t;
        int i2 = c2011Ti1.c << 6;
        int i3 = c4298gL1.c;
        int i4 = i2 | i3;
        FP fp2 = new FP(c4298gL1, c2011Ti1, 0);
        int i5 = (i3 << 6) | c2011Ti1.c;
        FP fp3 = new FP(c2011Ti1, c4298gL1, 0);
        C6622pd1 c6622pd1 = AbstractC8204vy0.a;
        C6622pd1 c6622pd12 = new C6622pd1();
        c6622pd12.i(i | (i << 6), fp);
        c6622pd12.i(i4, fp2);
        c6622pd12.i(i5, fp3);
        a = c6622pd12;
    }
}
