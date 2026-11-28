package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class XT2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static OD1 a(String str) {
        if (str.equals("http/1.0")) {
            return OD1.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return OD1.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return OD1.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return OD1.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return OD1.SPDY_3;
        }
        if (str.equals("quic")) {
            return OD1.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return CP0.a(interfaceC0216Cb1, new C7809uO(3, 14));
    }

    public static final InterfaceC0216Cb1 c(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return CP0.a(interfaceC0216Cb1, new C7809uO(3, 15));
    }

    public static final InterfaceC0216Cb1 d(InterfaceC0216Cb1 interfaceC0216Cb1) {
        return CP0.a(interfaceC0216Cb1, new C7809uO(3, 17));
    }
}
