package defpackage;

/* renamed from: oY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6352oY1 {
    public static final C3356ca2 a = new PD1(FL1.g0);

    public static final InterfaceC5352kY1 a(int i, TO to) {
        C6102nY1 c6102nY1 = (C6102nY1) to.l(a);
        switch (AbstractC8195vw.C(i)) {
            case 0:
                return c6102nY1.e;
            case 1:
                return b(c6102nY1.e);
            case 2:
                return c6102nY1.a;
            case 3:
                return b(c6102nY1.a);
            case 4:
                return AbstractC6304oM1.a;
            case 5:
                return c6102nY1.d;
            case 6:
                C6054nM1 c6054nM1 = c6102nY1.d;
                float f = (float) 0.0d;
                return C6054nM1.a(c6054nM1, new MZ(f), null, new MZ(f), 6);
            case 7:
                return b(c6102nY1.d);
            case 8:
                return c6102nY1.c;
            case 9:
                return PO2.a;
            case 10:
                return c6102nY1.b;
            default:
                throw new RuntimeException();
        }
    }

    public static final C6054nM1 b(C6054nM1 c6054nM1) {
        float f = (float) 0.0d;
        return C6054nM1.a(c6054nM1, null, new MZ(f), new MZ(f), 3);
    }
}
