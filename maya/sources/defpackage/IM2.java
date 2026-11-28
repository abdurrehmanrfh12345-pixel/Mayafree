package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class IM2 extends AbstractC4299gL2 {
    private static final Map zzb = new ConcurrentHashMap();
    protected C6317oP2 zzc;
    private int zzd;

    public IM2() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = C6317oP2.f;
    }

    public static IM2 e(Class cls) {
        Map map = zzb;
        IM2 im2 = (IM2) map.get(cls);
        if (im2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                im2 = (IM2) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (im2 == null) {
            im2 = (IM2) ((IM2) FP2.h(cls)).m(6, null);
            if (im2 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, im2);
        }
        return im2;
    }

    public static Object f(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static void h(Class cls, IM2 im2) {
        im2.g();
        zzb.put(cls, im2);
    }

    public static final boolean j(IM2 im2, boolean z) {
        byte byteValue = ((Byte) im2.m(1, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean h = C3809eO2.c.a(im2.getClass()).h(im2);
        if (z) {
            im2.m(2, true == h ? im2 : null);
        }
        return h;
    }

    @Override // defpackage.NN2
    public final boolean a() {
        return j(this, true);
    }

    @Override // defpackage.AbstractC4299gL2
    public final int b(FO2 fo2) {
        if (k()) {
            int c = fo2.c(this);
            if (c >= 0) {
                return c;
            }
            throw new IllegalStateException(AbstractC4244g8.j("serialized size must be non-negative, was ", c));
        }
        int i = this.zzd & Reader.READ_DONE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int c2 = fo2.c(this);
        if (c2 < 0) {
            throw new IllegalStateException(AbstractC4244g8.j("serialized size must be non-negative, was ", c2));
        }
        this.zzd = (this.zzd & Integer.MIN_VALUE) | c2;
        return c2;
    }

    public final int c() {
        int i;
        if (k()) {
            i = C3809eO2.c.a(getClass()).c(this);
            if (i < 0) {
                throw new IllegalStateException(AbstractC4244g8.j("serialized size must be non-negative, was ", i));
            }
        } else {
            i = this.zzd & Reader.READ_DONE;
            if (i == Integer.MAX_VALUE) {
                i = C3809eO2.c.a(getClass()).c(this);
                if (i < 0) {
                    throw new IllegalStateException(AbstractC4244g8.j("serialized size must be non-negative, was ", i));
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | i;
            }
        }
        return i;
    }

    public final AbstractC8804yM2 d() {
        return (AbstractC8804yM2) m(5, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C3809eO2.c.a(getClass()).g(this, (IM2) obj);
    }

    public final void g() {
        this.zzd &= Reader.READ_DONE;
    }

    public final int hashCode() {
        if (k()) {
            return C3809eO2.c.a(getClass()).i(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int i2 = C3809eO2.c.a(getClass()).i(this);
        this.zza = i2;
        return i2;
    }

    public final void i() {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Reader.READ_DONE;
    }

    public final boolean k() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final void l(PL2 pl2) {
        FO2 a = C3809eO2.c.a(getClass());
        C1121Kt2 c1121Kt2 = pl2.b;
        if (c1121Kt2 == null) {
            c1121Kt2 = new C1121Kt2(pl2);
        }
        a.b(this, c1121Kt2);
    }

    public abstract Object m(int i, IM2 im2);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = QN2.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        QN2.c(this, sb, 0);
        return sb.toString();
    }
}
