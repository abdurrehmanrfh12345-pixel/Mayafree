package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class CN2 implements InterfaceC2631Zh1 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final C4106fa0 g = new C4106fa0("key", AbstractC8452wx2.h(AbstractC8452wx2.g(InterfaceC8808yN2.class, new C5559lN2(1))));
    public static final C4106fa0 h = new C4106fa0("value", AbstractC8452wx2.h(AbstractC8452wx2.g(InterfaceC8808yN2.class, new C5559lN2(2))));
    public static final C7504tA0 i = new C7504tA0(3);
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final InterfaceC2527Yh1 d;
    public final WI2 e = new WI2(this, 1);

    public CN2(ByteArrayOutputStream byteArrayOutputStream, Map map, Map map2, InterfaceC2527Yh1 interfaceC2527Yh1) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = interfaceC2527Yh1;
    }

    public static int e(C4106fa0 c4106fa0) {
        InterfaceC8808yN2 interfaceC8808yN2 = (InterfaceC8808yN2) ((Annotation) c4106fa0.b.get(InterfaceC8808yN2.class));
        if (interfaceC8808yN2 != null) {
            return ((C5559lN2) interfaceC8808yN2).a;
        }
        throw new RuntimeException("Field has no @Protobuf config");
    }

    @Override // defpackage.InterfaceC2631Zh1
    public final InterfaceC2631Zh1 a(C4106fa0 c4106fa0, Object obj) {
        b(c4106fa0, obj, true);
        return this;
    }

    public final void b(C4106fa0 c4106fa0, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            g((e(c4106fa0) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            g(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(c4106fa0, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(i, c4106fa0, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (z && doubleValue == 0.0d) {
                return;
            }
            g((e(c4106fa0) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (z && floatValue == 0.0f) {
                return;
            }
            g((e(c4106fa0) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long longValue = ((Number) obj).longValue();
            if (z && longValue == 0) {
                return;
            }
            InterfaceC8808yN2 interfaceC8808yN2 = (InterfaceC8808yN2) ((Annotation) c4106fa0.b.get(InterfaceC8808yN2.class));
            if (interfaceC8808yN2 == null) {
                throw new RuntimeException("Field has no @Protobuf config");
            }
            g(((C5559lN2) interfaceC8808yN2).a << 3);
            h(longValue);
            return;
        }
        if (obj instanceof Boolean) {
            c(c4106fa0, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            g((e(c4106fa0) << 3) | 2);
            g(bArr.length);
            this.a.write(bArr);
            return;
        }
        InterfaceC2527Yh1 interfaceC2527Yh1 = (InterfaceC2527Yh1) this.b.get(obj.getClass());
        if (interfaceC2527Yh1 != null) {
            f(interfaceC2527Yh1, c4106fa0, obj, z);
            return;
        }
        InterfaceC6187nt2 interfaceC6187nt2 = (InterfaceC6187nt2) this.c.get(obj.getClass());
        if (interfaceC6187nt2 != null) {
            WI2 wi2 = this.e;
            wi2.b = false;
            wi2.d = c4106fa0;
            wi2.c = z;
            interfaceC6187nt2.a(obj, wi2);
            return;
        }
        if (obj instanceof InterfaceC7808uN2) {
            c(c4106fa0, ((InterfaceC7808uN2) obj).a(), true);
        } else if (obj instanceof Enum) {
            c(c4106fa0, ((Enum) obj).ordinal(), true);
        } else {
            f(this.d, c4106fa0, obj, z);
        }
    }

    public final void c(C4106fa0 c4106fa0, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        InterfaceC8808yN2 interfaceC8808yN2 = (InterfaceC8808yN2) ((Annotation) c4106fa0.b.get(InterfaceC8808yN2.class));
        if (interfaceC8808yN2 == null) {
            throw new RuntimeException("Field has no @Protobuf config");
        }
        g(((C5559lN2) interfaceC8808yN2).a << 3);
        g(i2);
    }

    @Override // defpackage.InterfaceC2631Zh1
    public final InterfaceC2631Zh1 d(C4106fa0 c4106fa0, long j) {
        if (j != 0) {
            InterfaceC8808yN2 interfaceC8808yN2 = (InterfaceC8808yN2) ((Annotation) c4106fa0.b.get(InterfaceC8808yN2.class));
            if (interfaceC8808yN2 == null) {
                throw new RuntimeException("Field has no @Protobuf config");
            }
            g(((C5559lN2) interfaceC8808yN2).a << 3);
            h(j);
        }
        return this;
    }

    public final void f(InterfaceC2527Yh1 interfaceC2527Yh1, C4106fa0 c4106fa0, Object obj, boolean z) {
        C7788uI2 c7788uI2 = new C7788uI2(1);
        c7788uI2.O = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = c7788uI2;
            try {
                interfaceC2527Yh1.a(obj, this);
                this.a = outputStream;
                long j = c7788uI2.O;
                c7788uI2.close();
                if (z && j == 0) {
                    return;
                }
                g((e(c4106fa0) << 3) | 2);
                h(j);
                interfaceC2527Yh1.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c7788uI2.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void g(int i2) {
        while (true) {
            int i3 = i2 & 127;
            if ((i2 & (-128)) == 0) {
                this.a.write(i3);
                return;
            } else {
                this.a.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void h(long j) {
        while (true) {
            int i2 = ((int) j) & 127;
            if (((-128) & j) == 0) {
                this.a.write(i2);
                return;
            } else {
                this.a.write(i2 | 128);
                j >>>= 7;
            }
        }
    }
}
