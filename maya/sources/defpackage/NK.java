package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

/* loaded from: classes.dex */
public final class NK {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public /* synthetic */ NK() {
        this.a = 2;
    }

    public void A(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Long.valueOf(mk.A()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Long.valueOf(mk.A()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void B(int i) {
        if (((MK) this.e).d() != i) {
            throw C8958yz0.e();
        }
    }

    public void C(int i) {
        if ((this.b & 7) != i) {
            throw C8958yz0.b();
        }
    }

    public boolean D() {
        int i;
        MK mk = (MK) this.e;
        if (mk.f() || (i = this.b) == this.c) {
            return false;
        }
        return mk.B(i);
    }

    public int a() {
        return this.d - this.c;
    }

    public int b() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = ((MK) this.e).y();
        }
        int i2 = this.b;
        return (i2 == 0 || i2 == this.c) ? Reader.READ_DONE : i2 >>> 3;
    }

    public int c(int i) {
        return ((C2906an1) this.e).e[this.c + i];
    }

    public Object d(int i) {
        return ((C2906an1) this.e).g[this.d + i];
    }

    public void e(Object obj, KO1 ko1, F60 f60) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            ko1.b(obj, this, f60);
            if (this.b == this.c) {
            } else {
                throw new IOException("Failed to parse the message.");
            }
        } finally {
            this.c = i;
        }
    }

    public void f(Object obj, KO1 ko1, F60 f60) {
        MK mk = (MK) this.e;
        int z = mk.z();
        if (mk.N >= mk.O) {
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int i = mk.i(z);
        mk.N++;
        ko1.b(obj, this, f60);
        mk.c(0);
        mk.N--;
        mk.h(i);
    }

    public float g() {
        int i = this.d;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = this.c;
        float f = ((float[]) this.e)[i2];
        this.c = (i2 + 1) & this.b;
        this.d = i - 1;
        return f;
    }

    public void h(float f) {
        int i = this.d;
        float[] fArr = (float[]) this.e;
        int length = fArr.length;
        int i2 = this.b;
        if (i == length) {
            this.c = (this.c + 1) & i2;
            this.d = i - 1;
        }
        int i3 = this.c;
        int i4 = this.d;
        fArr[(i3 + i4) & i2] = f;
        this.d = i4 + 1;
    }

    public void i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            h(0.0f);
        }
    }

    public void j(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Boolean.valueOf(mk.j()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Boolean.valueOf(mk.j()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public C2573Yt k() {
        C(2);
        return ((MK) this.e).k();
    }

    public void l(List list) {
        int y;
        if ((this.b & 7) != 2) {
            throw C8958yz0.b();
        }
        do {
            list.add(k());
            MK mk = (MK) this.e;
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void m(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 1) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int z = mk.z();
            if ((z & 7) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int d = mk.d() + z;
            do {
                list.add(Double.valueOf(mk.l()));
            } while (mk.d() < d);
            return;
        }
        do {
            list.add(Double.valueOf(mk.l()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void n(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Integer.valueOf(mk.m()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Integer.valueOf(mk.m()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public Object o(EE2 ee2, Class cls, F60 f60) {
        int ordinal = ee2.ordinal();
        MK mk = (MK) this.e;
        switch (ordinal) {
            case 0:
                C(1);
                return Double.valueOf(mk.l());
            case 1:
                C(5);
                return Float.valueOf(mk.p());
            case 2:
                C(0);
                return Long.valueOf(mk.r());
            case 3:
                C(0);
                return Long.valueOf(mk.A());
            case 4:
                C(0);
                return Integer.valueOf(mk.q());
            case 5:
                C(1);
                return Long.valueOf(mk.o());
            case 6:
                C(5);
                return Integer.valueOf(mk.n());
            case 7:
                C(0);
                return Boolean.valueOf(mk.j());
            case 8:
                C(2);
                return mk.x();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                C(2);
                KO1 a = MD1.c.a(cls);
                AbstractC1382Nh0 newInstance = a.newInstance();
                f(newInstance, a, f60);
                a.makeImmutable(newInstance);
                return newInstance;
            case 11:
                return k();
            case 12:
                C(0);
                return Integer.valueOf(mk.z());
            case TYPE_UINT32_VALUE:
                C(0);
                return Integer.valueOf(mk.m());
            case TYPE_ENUM_VALUE:
                C(5);
                return Integer.valueOf(mk.s());
            case 15:
                C(1);
                return Long.valueOf(mk.t());
            case 16:
                C(0);
                return Integer.valueOf(mk.u());
            case TYPE_SINT32_VALUE:
                C(0);
                return Long.valueOf(mk.v());
        }
    }

    public void p(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i == 2) {
            int z = mk.z();
            if ((z & 3) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int d = mk.d() + z;
            do {
                list.add(Integer.valueOf(mk.n()));
            } while (mk.d() < d);
            return;
        }
        if (i != 5) {
            throw C8958yz0.b();
        }
        do {
            list.add(Integer.valueOf(mk.n()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void q(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 1) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int z = mk.z();
            if ((z & 7) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int d = mk.d() + z;
            do {
                list.add(Long.valueOf(mk.o()));
            } while (mk.d() < d);
            return;
        }
        do {
            list.add(Long.valueOf(mk.o()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void r(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i == 2) {
            int z = mk.z();
            if ((z & 3) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int d = mk.d() + z;
            do {
                list.add(Float.valueOf(mk.p()));
            } while (mk.d() < d);
            return;
        }
        if (i != 5) {
            throw C8958yz0.b();
        }
        do {
            list.add(Float.valueOf(mk.p()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void s(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Integer.valueOf(mk.q()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Integer.valueOf(mk.q()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void t(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Long.valueOf(mk.r()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Long.valueOf(mk.r()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i == 2) {
            int z = mk.z();
            if ((z & 3) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int d = mk.d() + z;
            do {
                list.add(Integer.valueOf(mk.s()));
            } while (mk.d() < d);
            return;
        }
        if (i != 5) {
            throw C8958yz0.b();
        }
        do {
            list.add(Integer.valueOf(mk.s()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void v(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 1) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int z = mk.z();
            if ((z & 7) != 0) {
                throw new IOException("Failed to parse the message.");
            }
            int d = mk.d() + z;
            do {
                list.add(Long.valueOf(mk.t()));
            } while (mk.d() < d);
            return;
        }
        do {
            list.add(Long.valueOf(mk.t()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void w(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Integer.valueOf(mk.u()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Integer.valueOf(mk.u()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void x(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Long.valueOf(mk.v()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Long.valueOf(mk.v()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void y(List list, boolean z) {
        String w;
        int y;
        int y2;
        if ((this.b & 7) != 2) {
            throw C8958yz0.b();
        }
        boolean z2 = list instanceof TF0;
        MK mk = (MK) this.e;
        if (z2 && !z) {
            TF0 tf0 = (TF0) list;
            do {
                tf0.c(k());
                if (mk.f()) {
                    return;
                } else {
                    y2 = mk.y();
                }
            } while (y2 == this.b);
            this.d = y2;
            return;
        }
        do {
            if (z) {
                C(2);
                w = mk.x();
            } else {
                C(2);
                w = mk.w();
            }
            list.add(w);
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public void z(List list) {
        int y;
        int i = this.b & 7;
        MK mk = (MK) this.e;
        if (i != 0) {
            if (i != 2) {
                throw C8958yz0.b();
            }
            int d = mk.d() + mk.z();
            do {
                list.add(Integer.valueOf(mk.z()));
            } while (mk.d() < d);
            B(d);
            return;
        }
        do {
            list.add(Integer.valueOf(mk.z()));
            if (mk.f()) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == this.b);
        this.d = y;
    }

    public NK(MK mk) {
        this.a = 0;
        this.d = 0;
        Charset charset = AbstractC1866Ry0.a;
        this.e = mk;
        mk.Q = this;
    }

    public NK(int i) {
        this.a = 1;
        int highestOneBit = Integer.highestOneBit(Math.max(2, i) - 1) << 1;
        this.e = new float[highestOneBit];
        this.b = highestOneBit - 1;
    }

    public NK(C2906an1 c2906an1) {
        this.a = 3;
        this.e = c2906an1;
    }
}
