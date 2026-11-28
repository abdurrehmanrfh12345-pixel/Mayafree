package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class MD1 {
    public static final MD1 c = new MD1();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final C4804iM1 a = new C4804iM1(3);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [v91] */
    /* JADX WARN: Type inference failed for: r4v7, types: [v91] */
    public final KO1 a(Class cls) {
        C7751u91 s;
        C7751u91 c7751u91;
        Class cls2;
        AbstractC1866Ry0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        KO1 ko1 = (KO1) concurrentHashMap.get(cls);
        if (ko1 != null) {
            return ko1;
        }
        C4804iM1 c4804iM1 = this.a;
        c4804iM1.getClass();
        Class cls3 = OO1.a;
        if (!AbstractC1382Nh0.class.isAssignableFrom(cls) && (cls2 = OO1.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        GE1 messageInfoFor = ((InterfaceC7251s91) c4804iM1.O).messageInfoFor(cls);
        if ((messageInfoFor.d & 2) == 2) {
            boolean isAssignableFrom = AbstractC1382Nh0.class.isAssignableFrom(cls);
            AbstractC4461h0 abstractC4461h0 = messageInfoFor.a;
            if (isAssignableFrom) {
                c7751u91 = new C8001v91(OO1.d, H60.a, abstractC4461h0);
            } else {
                C0797Hq2 c0797Hq2 = OO1.b;
                G60 g60 = H60.b;
                if (g60 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                c7751u91 = new C8001v91(c0797Hq2, g60, abstractC4461h0);
            }
            s = c7751u91;
        } else if (AbstractC1382Nh0.class.isAssignableFrom(cls)) {
            s = messageInfoFor.d() == 1 ? C7751u91.s(messageInfoFor, AbstractC6134ng1.b, AbstractC5791mJ0.b, OO1.d, H60.a, AP0.b) : C7751u91.s(messageInfoFor, AbstractC6134ng1.b, AbstractC5791mJ0.b, OO1.d, null, AP0.b);
        } else if (messageInfoFor.d() == 1) {
            C5884mg1 c5884mg1 = AbstractC6134ng1.a;
            C5291kJ0 c5291kJ0 = AbstractC5791mJ0.a;
            C0797Hq2 c0797Hq22 = OO1.b;
            G60 g602 = H60.b;
            if (g602 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            s = C7751u91.s(messageInfoFor, c5884mg1, c5291kJ0, c0797Hq22, g602, AP0.a);
        } else {
            s = C7751u91.s(messageInfoFor, AbstractC6134ng1.a, AbstractC5791mJ0.a, OO1.c, null, AP0.a);
        }
        KO1 ko12 = (KO1) concurrentHashMap.putIfAbsent(cls, s);
        return ko12 != null ? ko12 : s;
    }
}
