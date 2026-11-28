package defpackage;

/* loaded from: classes.dex */
public final class BB1 extends AbstractC1382Nh0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final BB1 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC4422gq1 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int bitField0_;
    private int valueCase_ = 0;
    private Object value_;

    static {
        BB1 bb1 = new BB1();
        DEFAULT_INSTANCE = bb1;
        AbstractC1382Nh0.m(BB1.class, bb1);
    }

    public static AB1 G() {
        return (AB1) ((AbstractC1175Lh0) DEFAULT_INSTANCE.f(5));
    }

    public static void o(BB1 bb1, long j) {
        bb1.valueCase_ = 4;
        bb1.value_ = Long.valueOf(j);
    }

    public static void p(BB1 bb1, String str) {
        bb1.getClass();
        str.getClass();
        bb1.valueCase_ = 5;
        bb1.value_ = str;
    }

    public static void q(BB1 bb1, C9009zB1 c9009zB1) {
        bb1.getClass();
        bb1.value_ = c9009zB1;
        bb1.valueCase_ = 6;
    }

    public static void r(BB1 bb1, double d) {
        bb1.valueCase_ = 7;
        bb1.value_ = Double.valueOf(d);
    }

    public static void s(BB1 bb1, C2573Yt c2573Yt) {
        bb1.getClass();
        bb1.valueCase_ = 8;
        bb1.value_ = c2573Yt;
    }

    public static void t(BB1 bb1, boolean z) {
        bb1.valueCase_ = 1;
        bb1.value_ = Boolean.valueOf(z);
    }

    public static void u(BB1 bb1, float f) {
        bb1.valueCase_ = 2;
        bb1.value_ = Float.valueOf(f);
    }

    public static void v(BB1 bb1, int i) {
        bb1.valueCase_ = 3;
        bb1.value_ = Integer.valueOf(i);
    }

    public static BB1 y() {
        return DEFAULT_INSTANCE;
    }

    public final float A() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public final int B() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long C() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public final String D() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final C9009zB1 E() {
        return this.valueCase_ == 6 ? (C9009zB1) this.value_ : C9009zB1.p();
    }

    public final int F() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    /* JADX WARN: Type inference failed for: r4v15, types: [gq1, java.lang.Object] */
    @Override // defpackage.AbstractC1382Nh0
    public final Object f(int i) {
        switch (AbstractC8195vw.C(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new GE1(DEFAULT_INSTANCE, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001်\u0000\u0002ဴ\u0000\u0003့\u0000\u0004ဵ\u0000\u0005ျ\u0000\u0006ြ\u0000\u0007ဳ\u0000\bွ\u0000", new Object[]{"value_", "valueCase_", "bitField0_", C9009zB1.class});
            case 3:
                return new BB1();
            case 4:
                return new AbstractC1175Lh0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC4422gq1 interfaceC4422gq1 = PARSER;
                InterfaceC4422gq1 interfaceC4422gq12 = interfaceC4422gq1;
                if (interfaceC4422gq1 == null) {
                    synchronized (BB1.class) {
                        try {
                            InterfaceC4422gq1 interfaceC4422gq13 = PARSER;
                            InterfaceC4422gq1 interfaceC4422gq14 = interfaceC4422gq13;
                            if (interfaceC4422gq13 == null) {
                                ?? obj = new Object();
                                PARSER = obj;
                                interfaceC4422gq14 = obj;
                            }
                        } finally {
                        }
                    }
                }
                return interfaceC4422gq12;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean w() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final C2573Yt x() {
        return this.valueCase_ == 8 ? (C2573Yt) this.value_ : C2573Yt.P;
    }

    public final double z() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }
}
