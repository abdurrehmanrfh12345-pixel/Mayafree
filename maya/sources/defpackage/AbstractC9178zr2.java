package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: zr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9178zr2 {
    public static final Unsafe a;
    public static final Class b;
    public static final AbstractC8928yr2 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    static {
        Unsafe m = m();
        a = m;
        b = A9.a;
        boolean f2 = f(Long.TYPE);
        boolean f3 = f(Integer.TYPE);
        AbstractC8928yr2 abstractC8928yr2 = null;
        if (m != null) {
            if (!A9.a()) {
                abstractC8928yr2 = new AbstractC8928yr2(m);
            } else if (f2) {
                abstractC8928yr2 = new C8428wr2(m, 1);
            } else if (f3) {
                abstractC8928yr2 = new C8428wr2(m, 0);
            }
        }
        c = abstractC8928yr2;
        d = abstractC8928yr2 == null ? false : abstractC8928yr2.s();
        e = abstractC8928yr2 == null ? false : abstractC8928yr2.r();
        f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field e2 = e();
        if (e2 != null && abstractC8928yr2 != null) {
            abstractC8928yr2.j(e2);
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(AbstractC9178zr2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int c(Class cls) {
        if (e) {
            return c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (e) {
            c.b(cls);
        }
    }

    public static Field e() {
        Field field;
        Field field2;
        if (A9.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static boolean f(Class cls) {
        if (!A9.a()) {
            return false;
        }
        try {
            Class cls2 = b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(byte[] bArr, long j) {
        return c.d(bArr, f + j);
    }

    public static byte h(Object obj, long j) {
        return (byte) ((c.g(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    public static byte i(Object obj, long j) {
        return (byte) ((c.g(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    public static int j(Object obj, long j) {
        return c.g(obj, j);
    }

    public static long k(Object obj, long j) {
        return c.h(obj, j);
    }

    public static Object l(Object obj, long j) {
        return c.i(obj, j);
    }

    public static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C8178vr2());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n(byte[] bArr, long j, byte b2) {
        c.l(bArr, f + j, b2);
    }

    public static void o(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int g2 = c.g(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        q(obj, j2, ((255 & b2) << i) | (g2 & (~(255 << i))));
    }

    public static void p(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        q(obj, j2, ((255 & b2) << i) | (c.g(obj, j2) & (~(255 << i))));
    }

    public static void q(Object obj, long j, int i) {
        c.o(obj, j, i);
    }

    public static void r(Object obj, long j, long j2) {
        c.p(obj, j, j2);
    }

    public static void s(Object obj, long j, Object obj2) {
        c.q(obj, j, obj2);
    }
}
