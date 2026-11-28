package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract class FP2 {
    public static final Unsafe a;
    public static final Class b;
    public static final CP2 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(17:(1:64)(1:(1:66))|4|(7:42|43|44|45|46|(4:50|51|(1:53)|56)|(14:49|7|(14:35|36|37|38|10|11|12|(3:25|26|(6:30|(1:18)|19|(1:21)|22|23))|14|(2:16|18)|19|(0)|22|23)|9|10|11|12|(0)|14|(0)|19|(0)|22|23))|6|7|(0)|9|10|11|12|(0)|14|(0)|19|(0)|22|23)|3|4|(0)|6|7|(0)|9|10|11|12|(0)|14|(0)|19|(0)|22|23) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0156, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0079, code lost:
    
        if (r0.getType() == java.lang.Long.TYPE) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004d  */
    static {
        CP2 c8316wP2;
        Field field;
        boolean z;
        CP2 cp2;
        boolean z2;
        Field field2;
        Field field3;
        CP2 cp22;
        Unsafe j = j();
        a = j;
        int i = AbstractC6551pL2.a;
        b = Memory.class;
        Class cls = Long.TYPE;
        boolean s = s(cls);
        boolean s2 = s(Integer.TYPE);
        if (j != null) {
            if (s) {
                c8316wP2 = new C9066zP2(j);
            } else if (s2) {
                c8316wP2 = new C8316wP2(j);
            }
            c = c8316wP2;
            if (c8316wP2 != null) {
                try {
                    Class<?> cls2 = ((Unsafe) c8316wP2.N).getClass();
                    cls2.getMethod("objectFieldOffset", Field.class);
                    cls2.getMethod("getLong", Object.class, cls);
                    try {
                        field = Buffer.class.getDeclaredField("effectiveDirectAddress");
                    } catch (Throwable unused) {
                        field = null;
                    }
                    if (field == null) {
                        try {
                            field = Buffer.class.getDeclaredField("address");
                        } catch (Throwable unused2) {
                            field = null;
                        }
                        if (field != null) {
                        }
                        field = null;
                    }
                } catch (Throwable th) {
                    Logger.getLogger(FP2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
                }
                if (field != null) {
                    z = true;
                    d = z;
                    cp2 = c;
                    if (cp2 != null) {
                        try {
                            Class<?> cls3 = ((Unsafe) cp2.N).getClass();
                            cls3.getMethod("objectFieldOffset", Field.class);
                            cls3.getMethod("arrayBaseOffset", Class.class);
                            cls3.getMethod("arrayIndexScale", Class.class);
                            Class cls4 = Long.TYPE;
                            cls3.getMethod("getInt", Object.class, cls4);
                            cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                            cls3.getMethod("getLong", Object.class, cls4);
                            cls3.getMethod("putLong", Object.class, cls4, cls4);
                            cls3.getMethod("getObject", Object.class, cls4);
                            cls3.getMethod("putObject", Object.class, cls4, Object.class);
                            z2 = true;
                        } catch (Throwable th2) {
                            Logger.getLogger(FP2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                        }
                        e = z2;
                        f = u(byte[].class);
                        u(boolean[].class);
                        a(boolean[].class);
                        u(int[].class);
                        a(int[].class);
                        u(long[].class);
                        a(long[].class);
                        u(float[].class);
                        a(float[].class);
                        u(double[].class);
                        a(double[].class);
                        u(Object[].class);
                        a(Object[].class);
                        int i2 = AbstractC6551pL2.a;
                        field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                        if (field2 == null) {
                            try {
                                field2 = Buffer.class.getDeclaredField("address");
                            } catch (Throwable unused3) {
                                field2 = null;
                            }
                            if (field2 == null || field2.getType() != Long.TYPE) {
                                field3 = null;
                                if (field3 != null && (cp22 = c) != null) {
                                    ((Unsafe) cp22.N).objectFieldOffset(field3);
                                }
                                g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                            }
                        }
                        field3 = field2;
                        if (field3 != null) {
                            ((Unsafe) cp22.N).objectFieldOffset(field3);
                        }
                        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                    }
                    z2 = false;
                    e = z2;
                    f = u(byte[].class);
                    u(boolean[].class);
                    a(boolean[].class);
                    u(int[].class);
                    a(int[].class);
                    u(long[].class);
                    a(long[].class);
                    u(float[].class);
                    a(float[].class);
                    u(double[].class);
                    a(double[].class);
                    u(Object[].class);
                    a(Object[].class);
                    int i22 = AbstractC6551pL2.a;
                    field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                    if (field2 == null) {
                    }
                    field3 = field2;
                    if (field3 != null) {
                    }
                    g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
                }
            }
            z = false;
            d = z;
            cp2 = c;
            if (cp2 != null) {
            }
            z2 = false;
            e = z2;
            f = u(byte[].class);
            u(boolean[].class);
            a(boolean[].class);
            u(int[].class);
            a(int[].class);
            u(long[].class);
            a(long[].class);
            u(float[].class);
            a(float[].class);
            u(double[].class);
            a(double[].class);
            u(Object[].class);
            a(Object[].class);
            int i222 = AbstractC6551pL2.a;
            field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            if (field2 == null) {
            }
            field3 = field2;
            if (field3 != null) {
            }
            g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        }
        c8316wP2 = null;
        c = c8316wP2;
        if (c8316wP2 != null) {
        }
        z = false;
        d = z;
        cp2 = c;
        if (cp2 != null) {
        }
        z2 = false;
        e = z2;
        f = u(byte[].class);
        u(boolean[].class);
        a(boolean[].class);
        u(int[].class);
        a(int[].class);
        u(long[].class);
        a(long[].class);
        u(float[].class);
        a(float[].class);
        u(double[].class);
        a(double[].class);
        u(Object[].class);
        a(Object[].class);
        int i2222 = AbstractC6551pL2.a;
        field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        if (field2 == null) {
        }
        field3 = field2;
        if (field3 != null) {
        }
        g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Class cls) {
        if (e) {
            ((Unsafe) c.N).arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j, byte b2) {
        CP2 cp2 = c;
        long j2 = (-4) & j;
        int i = ((Unsafe) cp2.N).getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        ((Unsafe) cp2.N).putInt(obj, j2, ((255 & b2) << i2) | (i & (~(255 << i2))));
    }

    public static void c(Object obj, long j, byte b2) {
        CP2 cp2 = c;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        ((Unsafe) cp2.N).putInt(obj, j2, ((255 & b2) << i) | (((Unsafe) cp2.N).getInt(obj, j2) & (~(255 << i))));
    }

    public static double d(long j, Object obj) {
        return c.r(j, obj);
    }

    public static float e(long j, Object obj) {
        return c.s(j, obj);
    }

    public static int f(long j, Object obj) {
        return ((Unsafe) c.N).getInt(obj, j);
    }

    public static long g(long j, Object obj) {
        return ((Unsafe) c.N).getLong(obj, j);
    }

    public static Object h(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object i(long j, Object obj) {
        return ((Unsafe) c.N).getObject(obj, j);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C7566tP2());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(Object obj, long j, boolean z) {
        c.t(obj, j, z);
    }

    public static void l(Object obj, long j, double d2) {
        c.v(obj, j, d2);
    }

    public static void m(Object obj, long j, float f2) {
        c.w(obj, j, f2);
    }

    public static void n(long j, Object obj, int i) {
        ((Unsafe) c.N).putInt(obj, j, i);
    }

    public static void o(Object obj, long j, long j2) {
        ((Unsafe) c.N).putLong(obj, j, j2);
    }

    public static void p(Object obj, long j, Object obj2) {
        ((Unsafe) c.N).putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean q(long j, Object obj) {
        return ((byte) ((((Unsafe) c.N).getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean r(long j, Object obj) {
        return ((byte) ((((Unsafe) c.N).getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static boolean s(Class cls) {
        int i = AbstractC6551pL2.a;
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

    public static boolean t(long j, Object obj) {
        return c.x(j, obj);
    }

    public static int u(Class cls) {
        if (e) {
            return ((Unsafe) c.N).arrayBaseOffset(cls);
        }
        return -1;
    }
}
