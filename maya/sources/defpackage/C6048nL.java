package defpackage;

/* renamed from: nL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6048nL {
    public static final float[] a;
    public static final float[] b;
    public static final C4298gL1 c;
    public static final C4298gL1 d;
    public static final C4298gL1 e;
    public static final C4298gL1 f;
    public static final C4298gL1 g;
    public static final C4298gL1 h;
    public static final C4298gL1 i;
    public static final C4298gL1 j;
    public static final C4298gL1 k;
    public static final C4298gL1 l;
    public static final C4298gL1 m;
    public static final C4298gL1 n;
    public static final C4298gL1 o;
    public static final C4298gL1 p;
    public static final C4516hD0 q;
    public static final C4516hD0 r;
    public static final C4298gL1 s;
    public static final C2011Ti1 t;
    public static final AbstractC5047jL[] u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v16, types: [jL, Ti1] */
    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        C0165Bo2 c0165Bo2 = new C0165Bo2(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C0165Bo2 c0165Bo22 = new C0165Bo2(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C5519lD2 c5519lD2 = UJ2.d;
        C4298gL1 c4298gL1 = new C4298gL1("sRGB IEC61966-2.1", fArr, c5519lD2, c0165Bo2, 0);
        c = c4298gL1;
        C4298gL1 c4298gL12 = new C4298gL1("sRGB IEC61966-2.1 (Linear)", fArr, c5519lD2, 1.0d, 0.0f, 1.0f, 1);
        d = c4298gL12;
        C4298gL1 c4298gL13 = new C4298gL1("scRGB-nl IEC 61966-2-2:2003", fArr, c5519lD2, null, new C3229c5(4), new C3229c5(5), -0.799f, 2.399f, c0165Bo2, 2);
        e = c4298gL13;
        C4298gL1 c4298gL14 = new C4298gL1("scRGB IEC 61966-2-2:2003", fArr, c5519lD2, 1.0d, -0.5f, 7.499f, 3);
        f = c4298gL14;
        C4298gL1 c4298gL15 = new C4298gL1("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c5519lD2, new C0165Bo2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        g = c4298gL15;
        C4298gL1 c4298gL16 = new C4298gL1("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c5519lD2, new C0165Bo2(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        h = c4298gL16;
        C4298gL1 c4298gL17 = new C4298gL1("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C5519lD2(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        i = c4298gL17;
        C4298gL1 c4298gL18 = new C4298gL1("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c5519lD2, c0165Bo2, 7);
        j = c4298gL18;
        C4298gL1 c4298gL19 = new C4298gL1("NTSC (1953)", fArr2, UJ2.a, new C0165Bo2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        k = c4298gL19;
        C4298gL1 c4298gL110 = new C4298gL1("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c5519lD2, new C0165Bo2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        l = c4298gL110;
        C4298gL1 c4298gL111 = new C4298gL1("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c5519lD2, 2.2d, 0.0f, 1.0f, 10);
        m = c4298gL111;
        C4298gL1 c4298gL112 = new C4298gL1("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, UJ2.b, new C0165Bo2(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        n = c4298gL112;
        C5519lD2 c5519lD22 = UJ2.c;
        C4298gL1 c4298gL113 = new C4298gL1("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c5519lD22, 1.0d, -65504.0f, 65504.0f, 12);
        o = c4298gL113;
        C4298gL1 c4298gL114 = new C4298gL1("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c5519lD22, 1.0d, -65504.0f, 65504.0f, 13);
        p = c4298gL114;
        C4516hD0 c4516hD0 = new C4516hD0(14, 1, AbstractC4045fL.b, "Generic XYZ");
        q = c4516hD0;
        long j2 = AbstractC4045fL.c;
        C4516hD0 c4516hD02 = new C4516hD0(15, 0, j2, "Generic L*a*b*");
        r = c4516hD02;
        C4298gL1 c4298gL115 = new C4298gL1("None", fArr, c5519lD2, c0165Bo22, 16);
        s = c4298gL115;
        ?? abstractC5047jL = new AbstractC5047jL(j2, 17, "Oklab");
        t = abstractC5047jL;
        u = new AbstractC5047jL[]{c4298gL1, c4298gL12, c4298gL13, c4298gL14, c4298gL15, c4298gL16, c4298gL17, c4298gL18, c4298gL19, c4298gL110, c4298gL111, c4298gL112, c4298gL113, c4298gL114, c4516hD0, c4516hD02, c4298gL115, abstractC5047jL};
    }
}
