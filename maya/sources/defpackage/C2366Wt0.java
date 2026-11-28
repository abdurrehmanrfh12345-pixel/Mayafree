package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import com.google.crypto.tink.subtle.Base64;
import java.io.Serializable;
import java.util.Locale;

/* renamed from: Wt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2366Wt0 implements InterfaceC8641xi1, InterfaceC1443Nw1, InterfaceC3764eD1, InterfaceC5352kY1, OT, InterfaceC5330kT, DY1, InterfaceC4551hM {
    public final /* synthetic */ int N;

    public /* synthetic */ C2366Wt0(int i) {
        this.N = i;
    }

    public static final void f(StringBuilder sb, String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(' ');
        }
        sb.append(obj);
    }

    public static Typeface h(String str, C3370ce0 c3370ce0, int i) {
        if (C2510Yd0.a(i, 0) && TX2.b(c3370ce0, C3370ce0.R) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int a = FS2.a(i, c3370ce0);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(a) : Typeface.create(str, a);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0034. Please report as an issue. */
    public static XC0 p(String str) {
        Object obj;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        C2980b50 c2980b50 = XC0.a0;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((XC0) obj).N, lowerCase)) {
                break;
            }
        }
        XC0 xc0 = (XC0) obj;
        if (xc0 != null) {
            return xc0;
        }
        switch (lowerCase.hashCode()) {
            case -1709767515:
                if (!lowerCase.equals("inquiries")) {
                    return null;
                }
                return XC0.V;
            case -1594254141:
                if (!lowerCase.equals("enquiry")) {
                    return null;
                }
                return XC0.V;
            case -1357714453:
                if (!lowerCase.equals("clicks")) {
                    return null;
                }
                return XC0.U;
            case -1261522924:
                if (!lowerCase.equals("engagements")) {
                    return null;
                }
                return XC0.T;
            case -1247735891:
                if (!lowerCase.equals("website visits")) {
                    return null;
                }
                return XC0.U;
            case -1184259671:
                if (!lowerCase.equals("income")) {
                    return null;
                }
                return XC0.Y;
            case -1067310595:
                if (!lowerCase.equals("traffic")) {
                    return null;
                }
                return XC0.U;
            case -1008770331:
                if (!lowerCase.equals("orders")) {
                    return null;
                }
                return XC0.W;
            case -903566220:
                if (!lowerCase.equals("shares")) {
                    return null;
                }
                return XC0.T;
            case -816227192:
                if (!lowerCase.equals("visits")) {
                    return null;
                }
                return XC0.U;
            case -750846066:
                if (!lowerCase.equals("kharcha")) {
                    return null;
                }
                return XC0.X;
            case -637021096:
                if (!lowerCase.equals("sale value")) {
                    return null;
                }
                return XC0.Y;
            case -602415628:
                if (!lowerCase.equals("comments")) {
                    return null;
                }
                return XC0.T;
            case 96432:
                if (!lowerCase.equals("ads")) {
                    return null;
                }
                return XC0.X;
            case 3059661:
                if (!lowerCase.equals("cost")) {
                    return null;
                }
                return XC0.X;
            case 3317596:
                if (!lowerCase.equals("lead")) {
                    return null;
                }
                return XC0.V;
            case 101814335:
                if (!lowerCase.equals("kamai")) {
                    return null;
                }
                return XC0.Y;
            case 102974396:
                if (!lowerCase.equals("likes")) {
                    return null;
                }
                return XC0.T;
            case 109201676:
                if (!lowerCase.equals("sales")) {
                    return null;
                }
                return XC0.W;
            case 112204398:
                if (!lowerCase.equals("views")) {
                    return null;
                }
                return XC0.S;
            case 120623625:
                if (!lowerCase.equals("impression")) {
                    return null;
                }
                return XC0.S;
            case 135018193:
                if (!lowerCase.equals("turnover")) {
                    return null;
                }
                return XC0.Y;
            case 1130707745:
                if (!lowerCase.equals("ad spend")) {
                    return null;
                }
                return XC0.X;
            case 1141734611:
                if (!lowerCase.equals("budget spent")) {
                    return null;
                }
                return XC0.X;
            case 1225083041:
                if (!lowerCase.equals("enquiries")) {
                    return null;
                }
                return XC0.V;
            case 1332671649:
                if (!lowerCase.equals("interactions")) {
                    return null;
                }
                return XC0.T;
            case 1584683461:
                if (!lowerCase.equals("visitors")) {
                    return null;
                }
                return XC0.U;
            case 1611562069:
                if (!lowerCase.equals("customers")) {
                    return null;
                }
                return XC0.W;
            case 1984987798:
                if (!lowerCase.equals("session")) {
                    return null;
                }
                return XC0.U;
            case 2005271354:
                if (!lowerCase.equals("bookings")) {
                    return null;
                }
                return XC0.W;
            case 2043233558:
                if (!lowerCase.equals("conversion")) {
                    return null;
                }
                return XC0.W;
            default:
                return null;
        }
    }

    public static final AN2 q(Object obj, Object obj2) {
        AN2 an2 = (AN2) obj;
        AN2 an22 = (AN2) obj2;
        if (!an22.isEmpty()) {
            if (!an2.N) {
                an2 = an2.b();
            }
            an2.f();
            if (!an22.isEmpty()) {
                an2.putAll(an22);
            }
        }
        return an2;
    }

    @Override // defpackage.DY1
    public InterfaceC1047Kb0 a(C1880Sb2 c1880Sb2) {
        return new C1774Rb0(new E92(c1880Sb2, null), 1);
    }

    @Override // defpackage.InterfaceC3764eD1
    public void b(int i, Serializable serializable) {
    }

    @Override // defpackage.InterfaceC1443Nw1
    public Typeface c(int i, C3370ce0 c3370ce0) {
        return h(null, c3370ce0, i);
    }

    @Override // defpackage.InterfaceC1443Nw1
    public Typeface d(C1694Qh0 c1694Qh0, C3370ce0 c3370ce0, int i) {
        String str = c1694Qh0.S;
        int i2 = c3370ce0.N / 100;
        if (i2 >= 0 && i2 < 2) {
            str = AbstractC5894mj.j(str, "-thin");
        } else if (2 <= i2 && i2 < 4) {
            str = AbstractC5894mj.j(str, "-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                str = AbstractC5894mj.j(str, "-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                str = AbstractC5894mj.j(str, "-black");
            }
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface h = h(str, c3370ce0, i);
            if (!TX2.b(h, Typeface.create(Typeface.DEFAULT, FS2.a(i, c3370ce0))) && !TX2.b(h, h(null, c3370ce0, i))) {
                typeface = h;
            }
        }
        return typeface == null ? h(c1694Qh0.S, c3370ce0, i) : typeface;
    }

    @Override // defpackage.InterfaceC8641xi1
    public int e(int i) {
        return i;
    }

    @Override // defpackage.InterfaceC8641xi1
    public int g(int i) {
        return i;
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new X50(ok1.f(C0940Ja1.class));
            default:
                return new C9101zY1((Context) ok1.e(Context.class));
        }
    }

    @Override // defpackage.InterfaceC5352kY1
    public AbstractC3661do1 j(long j, HD0 hd0, PW pw) {
        return new C3161bo1(XU2.a(0L, j));
    }

    public C7822uR0 k(Context context) {
        C7822uR0 c7822uR0 = C7822uR0.j;
        if (c7822uR0 == null) {
            synchronized (this) {
                c7822uR0 = C7822uR0.j;
                if (c7822uR0 == null) {
                    c7822uR0 = new C7822uR0(context.getApplicationContext());
                    C7822uR0.j = c7822uR0;
                }
            }
        }
        return c7822uR0;
    }

    public Z71 l(Context context) {
        Z71 z71 = Z71.s;
        if (z71 == null) {
            synchronized (this) {
                z71 = Z71.s;
                if (z71 == null) {
                    z71 = new Z71(context.getApplicationContext());
                    Z71.s = z71;
                }
            }
        }
        return z71;
    }

    public C5682ls1 m(Context context) {
        C5682ls1 c5682ls1 = C5682ls1.j;
        if (c5682ls1 == null) {
            synchronized (this) {
                c5682ls1 = C5682ls1.j;
                if (c5682ls1 == null) {
                    c5682ls1 = new C5682ls1(context.getApplicationContext());
                    C5682ls1.j = c5682ls1;
                }
            }
        }
        return c5682ls1;
    }

    public C4526hF2 n(Context context) {
        C4526hF2 c4526hF2 = C4526hF2.X;
        if (c4526hF2 == null) {
            synchronized (this) {
                c4526hF2 = C4526hF2.X;
                if (c4526hF2 == null) {
                    c4526hF2 = new C4526hF2(context.getApplicationContext(), 4);
                    C4526hF2.X = c4526hF2;
                }
            }
        }
        return c4526hF2;
    }

    public boolean o(CharSequence charSequence) {
        return false;
    }

    public String toString() {
        switch (this.N) {
            case 10:
                return "RectangleShape";
            case TYPE_ENUM_VALUE:
                return "SharingStarted.Lazily";
            default:
                return super.toString();
        }
    }
}
