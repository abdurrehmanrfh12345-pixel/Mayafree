package defpackage;

import android.util.Rational;
import android.util.Size;

/* loaded from: classes.dex */
public final class MV {
    public final int a;
    public int b;
    public boolean c;
    public Object d;

    public MV() {
        this.a = 4;
        this.d = new C3886ei();
    }

    public synchronized void a(String str, boolean z) {
        try {
            ((C3886ei) this.d).h(str);
            while (true) {
                C3886ei c3886ei = (C3886ei) this.d;
                if (c3886ei.P <= this.a) {
                    break;
                } else {
                    c3886ei.o();
                }
            }
            this.b++;
            if (z) {
                this.c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        ((C3886ei) this.d).clear();
        this.b = 0;
        this.c = false;
    }

    public Size c(InterfaceC4186fu0 interfaceC4186fu0) {
        int intValue = ((Integer) interfaceC4186fu0.d(InterfaceC4186fu0.m, 0)).intValue();
        Size size = (Size) interfaceC4186fu0.d(InterfaceC4186fu0.p, null);
        if (size == null) {
            return size;
        }
        int b = AbstractC6103nY2.b(AbstractC6103nY2.c(intValue), this.a, 1 == this.b);
        return (b == 90 || b == 270) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public synchronized C1727Qp1 d(C8060vO0 c8060vO0, OO0 oo0, boolean z) {
        String d;
        try {
            if (this.b == 0) {
                return null;
            }
            C3886ei c3886ei = (C3886ei) this.d;
            if (c3886ei.P == 1) {
                String str = (String) c3886ei.last();
                d = AbstractC5894mj.k(AbstractC6717q03.b(c8060vO0, oo0), z ? "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. " : "", "Ek chhoti, mazedaar line bolo (8-12 shabd), apne andaaz me: chhed-chhaad, taana, tareef ya Boss ki kismat pe. Board pe har chaal mat ginao. Koi tool mat chalao. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.", AbstractC8195vw.o("[SYSTEM EVENT - Ludo", z ? " dost ke saath" : "", "] ", str, " "));
            } else {
                d = AbstractC6717q03.d(SK.q0(c3886ei), c8060vO0, oo0, z);
            }
            return new C1727Qp1(d, Integer.valueOf(this.b));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e(int i) {
        int i2;
        try {
            int i3 = this.b - i;
            if (i3 < 0) {
                i3 = 0;
            }
            this.b = i3;
            while (true) {
                C3886ei c3886ei = (C3886ei) this.d;
                int i4 = c3886ei.P;
                i2 = this.b;
                if (i4 <= i2) {
                    break;
                } else {
                    c3886ei.o();
                }
            }
            if (i2 == 0) {
                this.c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public MV(InterfaceC0822Hx interfaceC0822Hx, Rational rational) {
        this.a = interfaceC0822Hx.b();
        this.b = interfaceC0822Hx.c();
        this.d = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.c = z;
    }

    public MV(int i, int i2) {
        switch (i2) {
            case 1:
                this.a = i;
                this.b = -1;
                return;
            default:
                this.a = i;
                this.b = -1;
                this.d = new C2199Vd1(new InterfaceC6275oF0[16]);
                return;
        }
    }
}
