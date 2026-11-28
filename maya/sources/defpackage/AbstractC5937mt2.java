package defpackage;

/* renamed from: mt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5937mt2 {
    public static final C1265Me a = new C1265Me(C8391wi1.a, 0, 0);

    public static final C0477Eo2 a(InterfaceC2376Wv2 interfaceC2376Wv2, C9119zd c9119zd) {
        InterfaceC8641xi1 interfaceC8641xi1;
        C0477Eo2 b = interfaceC2376Wv2.b(c9119zd);
        int length = c9119zd.N.length();
        C9119zd c9119zd2 = b.a;
        int length2 = c9119zd2.N.length();
        int min = Math.min(length, 100);
        int i = 0;
        while (true) {
            interfaceC8641xi1 = b.b;
            if (i >= min) {
                break;
            }
            b(interfaceC8641xi1.g(i), length2, i);
            i++;
        }
        b(interfaceC8641xi1.g(length), length2, length);
        int min2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < min2; i2++) {
            c(interfaceC8641xi1.e(i2), length, i2);
        }
        c(interfaceC8641xi1.e(length2), length, length2);
        return new C0477Eo2(c9119zd2, new C1265Me(interfaceC8641xi1, c9119zd.N.length(), c9119zd2.N.length()));
    }

    public static final void b(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            throw new IllegalStateException(AbstractC5894mj.l(AbstractC5894mj.p(i3, i, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, "), i2, ']').toString());
        }
    }

    public static final void c(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            throw new IllegalStateException(AbstractC5894mj.l(AbstractC5894mj.p(i3, i, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, "), i2, ']').toString());
        }
    }
}
