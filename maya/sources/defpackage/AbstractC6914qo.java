package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: qo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6914qo {
    public static volatile C0123Be0 a;
    public static volatile InterfaceC1167Lf0 b;
    public static volatile int c;
    public static volatile int d;
    public static final AtomicInteger e = new AtomicInteger(0);
    public static volatile int f;
    public static volatile InterfaceC0543Ff0 g;
    public static volatile InterfaceC0959Jf0 h;

    public static boolean a(int i, boolean z, String str, C6414oo c6414oo) {
        InterfaceC1167Lf0 interfaceC1167Lf0;
        if (i > 0 && (interfaceC1167Lf0 = b) != null) {
            return ((Boolean) interfaceC1167Lf0.q(Integer.valueOf(i), Boolean.valueOf(z), str, c6414oo)).booleanValue();
        }
        return false;
    }

    public static C5611la2 b(int i) {
        C0123Be0 c0123Be0;
        C5611la2 c5611la2 = null;
        if (i > 0 && (c0123Be0 = a) != null && i != 0 && ((C8176vr0) c0123Be0.O).s == i) {
            c5611la2 = new C5611la2(((C8176vr0) c0123Be0.O).t, ((C8176vr0) c0123Be0.O).u, ((C8176vr0) c0123Be0.O).v, ((C8176vr0) c0123Be0.O).w, ((C8176vr0) c0123Be0.O).w == 0 ? -1L : ((Number) ((C8176vr0) c0123Be0.O).c.a()).longValue() - ((C8176vr0) c0123Be0.O).x);
        }
        return c5611la2;
    }

    public static void c(int i) {
        C0123Be0 c0123Be0;
        if (i <= 0 || (c0123Be0 = a) == null) {
            return;
        }
        ((C8176vr0) c0123Be0.O).y = i;
    }
}
