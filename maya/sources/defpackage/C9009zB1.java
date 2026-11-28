package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: zB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9009zB1 extends AbstractC1382Nh0 {
    private static final C9009zB1 DEFAULT_INSTANCE;
    private static volatile InterfaceC4422gq1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC1762Qy0 strings_ = ND1.Q;

    static {
        C9009zB1 c9009zB1 = new C9009zB1();
        DEFAULT_INSTANCE = c9009zB1;
        AbstractC1382Nh0.m(C9009zB1.class, c9009zB1);
    }

    public static void o(C9009zB1 c9009zB1, Iterable iterable) {
        InterfaceC1762Qy0 interfaceC1762Qy0 = c9009zB1.strings_;
        if (!((AbstractC5963n0) interfaceC1762Qy0).N) {
            int size = interfaceC1762Qy0.size();
            c9009zB1.strings_ = interfaceC1762Qy0.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        }
        List list = c9009zB1.strings_;
        Charset charset = AbstractC1866Ry0.a;
        iterable.getClass();
        if (iterable instanceof TF0) {
            List underlyingElements = ((TF0) iterable).getUnderlyingElements();
            TF0 tf0 = (TF0) list;
            int size2 = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (tf0.size() - size2) + " is null.";
                    for (int size3 = tf0.size() - 1; size3 >= size2; size3--) {
                        tf0.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof C2573Yt) {
                    tf0.c((C2573Yt) obj);
                } else {
                    tf0.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC7513tC1) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size4 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size4) + " is null.";
                for (int size5 = list.size() - 1; size5 >= size4; size5--) {
                    list.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public static C9009zB1 p() {
        return DEFAULT_INSTANCE;
    }

    public static C8759yB1 r() {
        return (C8759yB1) ((AbstractC1175Lh0) DEFAULT_INSTANCE.f(5));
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
                return new GE1(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new C9009zB1();
            case 4:
                return new AbstractC1175Lh0(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC4422gq1 interfaceC4422gq1 = PARSER;
                InterfaceC4422gq1 interfaceC4422gq12 = interfaceC4422gq1;
                if (interfaceC4422gq1 == null) {
                    synchronized (C9009zB1.class) {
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

    public final InterfaceC1762Qy0 q() {
        return this.strings_;
    }
}
