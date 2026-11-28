package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: Nh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1382Nh0 extends AbstractC4461h0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1382Nh0> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected C0693Gq2 unknownFields;

    public AbstractC1382Nh0() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C0693Gq2.f;
    }

    public static AbstractC1382Nh0 g(Class cls) {
        AbstractC1382Nh0 abstractC1382Nh0 = defaultInstanceMap.get(cls);
        if (abstractC1382Nh0 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1382Nh0 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (abstractC1382Nh0 == null) {
            abstractC1382Nh0 = (AbstractC1382Nh0) ((AbstractC1382Nh0) AbstractC9178zr2.b(cls)).f(6);
            if (abstractC1382Nh0 == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC1382Nh0);
        }
        return abstractC1382Nh0;
    }

    public static Object h(Method method, Object obj, Object... objArr) {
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

    public static final boolean i(AbstractC1382Nh0 abstractC1382Nh0, boolean z) {
        byte byteValue = ((Byte) abstractC1382Nh0.f(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        MD1 md1 = MD1.c;
        md1.getClass();
        boolean isInitialized = md1.a(abstractC1382Nh0.getClass()).isInitialized(abstractC1382Nh0);
        if (z) {
            abstractC1382Nh0.f(2);
        }
        return isInitialized;
    }

    public static void m(Class cls, AbstractC1382Nh0 abstractC1382Nh0) {
        abstractC1382Nh0.k();
        defaultInstanceMap.put(cls, abstractC1382Nh0);
    }

    @Override // defpackage.AbstractC4461h0
    public final int a() {
        return b(null);
    }

    @Override // defpackage.AbstractC4461h0
    public final int b(KO1 ko1) {
        int serializedSize;
        int serializedSize2;
        if (j()) {
            if (ko1 == null) {
                MD1 md1 = MD1.c;
                md1.getClass();
                serializedSize2 = md1.a(getClass()).getSerializedSize(this);
            } else {
                serializedSize2 = ko1.getSerializedSize(this);
            }
            if (serializedSize2 >= 0) {
                return serializedSize2;
            }
            throw new IllegalStateException(AbstractC4244g8.j("serialized size must be non-negative, was ", serializedSize2));
        }
        int i = this.memoizedSerializedSize;
        if ((i & Reader.READ_DONE) != Integer.MAX_VALUE) {
            return i & Reader.READ_DONE;
        }
        if (ko1 == null) {
            MD1 md12 = MD1.c;
            md12.getClass();
            serializedSize = md12.a(getClass()).getSerializedSize(this);
        } else {
            serializedSize = ko1.getSerializedSize(this);
        }
        n(serializedSize);
        return serializedSize;
    }

    @Override // defpackage.AbstractC4461h0
    public final void c(PK pk) {
        MD1 md1 = MD1.c;
        md1.getClass();
        KO1 a = md1.a(getClass());
        CP cp = pk.b;
        if (cp == null) {
            cp = new CP(pk);
        }
        a.a(this, cp);
    }

    public final void d() {
        this.memoizedHashCode = 0;
    }

    public final void e() {
        n(Reader.READ_DONE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MD1 md1 = MD1.c;
        md1.getClass();
        return md1.a(getClass()).equals(this, (AbstractC1382Nh0) obj);
    }

    public abstract Object f(int i);

    public final int hashCode() {
        if (j()) {
            MD1 md1 = MD1.c;
            md1.getClass();
            return md1.a(getClass()).hashCode(this);
        }
        if (this.memoizedHashCode == 0) {
            MD1 md12 = MD1.c;
            md12.getClass();
            this.memoizedHashCode = md12.a(getClass()).hashCode(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void k() {
        this.memoizedSerializedSize &= Reader.READ_DONE;
    }

    public final AbstractC1382Nh0 l() {
        return (AbstractC1382Nh0) f(4);
    }

    public final void n(int i) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC4244g8.j("serialized size must be non-negative, was ", i));
        }
        this.memoizedSerializedSize = (i & Reader.READ_DONE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = AbstractC7501t91.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        AbstractC7501t91.c(this, sb, 0);
        return sb.toString();
    }
}
