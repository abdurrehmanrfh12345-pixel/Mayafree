package defpackage;

/* renamed from: wv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8443wv1 {
    public boolean a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1) {
        abstractC8443wv1.getClass();
        if (abstractC8693xv1 instanceof InterfaceC2503Yb1) {
            ((InterfaceC2503Yb1) abstractC8693xv1).Q(abstractC8443wv1.a);
        }
    }

    public static void d(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, int i, int i2) {
        abstractC8443wv1.getClass();
        long a = MX2.a(i, i2);
        a(abstractC8443wv1, abstractC8693xv1);
        abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), 0.0f, null);
    }

    public static void e(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, long j) {
        abstractC8443wv1.getClass();
        a(abstractC8443wv1, abstractC8693xv1);
        abstractC8693xv1.p0(C8454wy0.c(j, abstractC8693xv1.R), 0.0f, null);
    }

    public static void f(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, int i, int i2) {
        long a = MX2.a(i, i2);
        if (abstractC8443wv1.b() == HD0.N || abstractC8443wv1.c() == 0) {
            a(abstractC8443wv1, abstractC8693xv1);
            abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), 0.0f, null);
        } else {
            long a2 = MX2.a((abstractC8443wv1.c() - abstractC8693xv1.N) - ((int) (a >> 32)), (int) (a & 4294967295L));
            a(abstractC8443wv1, abstractC8693xv1);
            abstractC8693xv1.p0(C8454wy0.c(a2, abstractC8693xv1.R), 0.0f, null);
        }
    }

    public static void g(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, int i, int i2) {
        int i3 = AbstractC8943yv1.b;
        C5690lu1 c5690lu1 = C5690lu1.Y;
        long a = MX2.a(i, i2);
        if (abstractC8443wv1.b() == HD0.N || abstractC8443wv1.c() == 0) {
            a(abstractC8443wv1, abstractC8693xv1);
            abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), 0.0f, c5690lu1);
        } else {
            long a2 = MX2.a((abstractC8443wv1.c() - abstractC8693xv1.N) - ((int) (a >> 32)), (int) (a & 4294967295L));
            a(abstractC8443wv1, abstractC8693xv1);
            abstractC8693xv1.p0(C8454wy0.c(a2, abstractC8693xv1.R), 0.0f, c5690lu1);
        }
    }

    public static void h(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, long j) {
        int i = AbstractC8943yv1.b;
        C5690lu1 c5690lu1 = C5690lu1.Y;
        if (abstractC8443wv1.b() == HD0.N || abstractC8443wv1.c() == 0) {
            a(abstractC8443wv1, abstractC8693xv1);
            abstractC8693xv1.p0(C8454wy0.c(j, abstractC8693xv1.R), 0.0f, c5690lu1);
        } else {
            long a = MX2.a((abstractC8443wv1.c() - abstractC8693xv1.N) - ((int) (j >> 32)), (int) (j & 4294967295L));
            a(abstractC8443wv1, abstractC8693xv1);
            abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), 0.0f, c5690lu1);
        }
    }

    public static void i(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, int i, int i2, InterfaceC0543Ff0 interfaceC0543Ff0, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = AbstractC8943yv1.b;
            interfaceC0543Ff0 = C5690lu1.Y;
        }
        abstractC8443wv1.getClass();
        long a = MX2.a(i, i2);
        a(abstractC8443wv1, abstractC8693xv1);
        abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), 0.0f, interfaceC0543Ff0);
    }

    public static void j(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, long j) {
        int i = AbstractC8943yv1.b;
        C5690lu1 c5690lu1 = C5690lu1.Y;
        abstractC8443wv1.getClass();
        a(abstractC8443wv1, abstractC8693xv1);
        abstractC8693xv1.p0(C8454wy0.c(j, abstractC8693xv1.R), 0.0f, c5690lu1);
    }

    public abstract HD0 b();

    public abstract int c();
}
