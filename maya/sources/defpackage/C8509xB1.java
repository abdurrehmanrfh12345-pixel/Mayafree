package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* renamed from: xB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8509xB1 extends AbstractC1382Nh0 {
    private static final C8509xB1 DEFAULT_INSTANCE;
    private static volatile InterfaceC4422gq1 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C8814yP0 preferences_ = C8814yP0.O;

    static {
        C8509xB1 c8509xB1 = new C8509xB1();
        DEFAULT_INSTANCE = c8509xB1;
        AbstractC1382Nh0.m(C8509xB1.class, c8509xB1);
    }

    public static C8814yP0 o(C8509xB1 c8509xB1) {
        C8814yP0 c8814yP0 = c8509xB1.preferences_;
        if (!c8814yP0.N) {
            c8509xB1.preferences_ = c8814yP0.b();
        }
        return c8509xB1.preferences_;
    }

    public static C8009vB1 q() {
        return (C8009vB1) ((AbstractC1175Lh0) DEFAULT_INSTANCE.f(5));
    }

    public static C8509xB1 r(InputStream inputStream) {
        MK lk;
        C8509xB1 c8509xB1 = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = AbstractC1866Ry0.b;
            int length = bArr.length;
            lk = new KK(bArr, 0, length, false);
            try {
                lk.i(length);
            } catch (C8958yz0 e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            lk = new LK(inputStream);
        }
        F60 a = F60.a();
        AbstractC1382Nh0 l = c8509xB1.l();
        try {
            MD1 md1 = MD1.c;
            md1.getClass();
            KO1 a2 = md1.a(l.getClass());
            NK nk = (NK) lk.Q;
            if (nk == null) {
                nk = new NK(lk);
            }
            a2.b(l, nk, a);
            a2.makeImmutable(l);
            if (AbstractC1382Nh0.i(l, true)) {
                return (C8509xB1) l;
            }
            throw new IOException(new C0277Cq2().getMessage());
        } catch (C0277Cq2 e2) {
            throw new IOException(e2.getMessage());
        } catch (C8958yz0 e3) {
            if (e3.N) {
                throw new IOException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof C8958yz0) {
                throw ((C8958yz0) e4.getCause());
            }
            throw new IOException(e4.getMessage(), e4);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof C8958yz0) {
                throw ((C8958yz0) e5.getCause());
            }
            throw e5;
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
                return new GE1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", AbstractC8259wB1.a});
            case 3:
                return new C8509xB1();
            case 4:
                return new AbstractC1175Lh0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC4422gq1 interfaceC4422gq1 = PARSER;
                InterfaceC4422gq1 interfaceC4422gq12 = interfaceC4422gq1;
                if (interfaceC4422gq1 == null) {
                    synchronized (C8509xB1.class) {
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

    public final Map p() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
