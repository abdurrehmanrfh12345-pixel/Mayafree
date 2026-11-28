package defpackage;

import java.util.List;
import java.util.Locale;

/* renamed from: fQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4066fQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public Object S;
    public String T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ C5068jQ0 Y;
    public final /* synthetic */ C0272Cp1 Z;
    public final /* synthetic */ C6761qB2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4066fQ0(String str, String str2, C5068jQ0 c5068jQ0, C0272Cp1 c0272Cp1, C6761qB2 c6761qB2, CS cs) {
        super(2, cs);
        this.W = str;
        this.X = str2;
        this.Y = c5068jQ0;
        this.Z = c0272Cp1;
        this.a0 = c6761qB2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4066fQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4066fQ0 c4066fQ0 = new C4066fQ0(this.W, this.X, this.Y, this.Z, this.a0, cs);
        c4066fQ0.V = obj;
        return c4066fQ0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x019b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0187 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0166  */
    /* JADX WARN: Type inference failed for: r9v11, types: [lW] */
    /* JADX WARN: Type inference failed for: r9v14, types: [lW] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C5842mW b;
        InterfaceC5592lW b2;
        Object x;
        Object h;
        String str;
        IL1 il1;
        C5842mW c5842mW;
        AbstractC5761mB2 abstractC5761mB2;
        C5842mW c5842mW2;
        C5606lZ1 c5606lZ1;
        C5606lZ1 c5606lZ12;
        Object J;
        InterfaceC5592lW interfaceC5592lW;
        IL1 il12;
        List list;
        Object J2;
        IL1 il13;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        String str2 = this.W;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.V;
            C5842mW b3 = KX2.b(interfaceC7329sT, null, new C3314cQ0(str2, this.X, null), 3);
            b = KX2.b(interfaceC7329sT, null, new C3064bQ0(this.Y, this.Z, null), 3);
            b2 = KX2.b(interfaceC7329sT, null, new C3815eQ0(this.a0, null), 3);
            this.V = b;
            this.R = b2;
            this.U = 1;
            x = b3.x(this);
            if (x == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i == 1) {
            b2 = (InterfaceC5592lW) this.R;
            ?? r9 = (InterfaceC5592lW) this.V;
            LX2.c(obj);
            b = r9;
            x = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) this.S;
                    c5606lZ12 = (C5606lZ1) this.R;
                    il13 = (IL1) this.V;
                    LX2.c(obj);
                    J2 = obj;
                    return new SP0(il13, c5606lZ12, list, (C5249k82) J2);
                }
                c5606lZ12 = (C5606lZ1) this.S;
                il12 = (IL1) this.R;
                interfaceC5592lW = (InterfaceC5592lW) this.V;
                LX2.c(obj);
                J = obj;
                list = (List) J;
                this.V = il12;
                this.R = c5606lZ12;
                this.S = list;
                this.U = 4;
                J2 = interfaceC5592lW.J(this);
                if (J2 != enumC7579tT) {
                    return enumC7579tT;
                }
                il13 = il12;
                return new SP0(il13, c5606lZ12, list, (C5249k82) J2);
            }
            String str3 = this.T;
            il1 = (IL1) this.S;
            InterfaceC5592lW interfaceC5592lW2 = (InterfaceC5592lW) this.R;
            ?? r92 = (InterfaceC5592lW) this.V;
            LX2.c(obj);
            str = str3;
            b2 = interfaceC5592lW2;
            c5842mW = r92;
            h = obj;
            abstractC5761mB2 = (AbstractC5761mB2) h;
            if (abstractC5761mB2 instanceof C5261kB2) {
                c5842mW2 = c5842mW;
                c5606lZ1 = new C5606lZ1(0, 62, null, null, false, false, false);
            } else {
                C5261kB2 c5261kB2 = (C5261kB2) abstractC5761mB2;
                String str4 = c5261kB2.a;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int I = AbstractC1564Pa2.I(i3, str4, "<loc", true);
                    if (I < 0) {
                        break;
                    }
                    i2++;
                    i3 = I + 4;
                }
                if (i2 == 0) {
                    String lowerCase = c5261kB2.c.toLowerCase(Locale.ROOT);
                    c5606lZ1 = new C5606lZ1(0, 44, str, (AbstractC1564Pa2.x(lowerCase, "gzip", false) || AbstractC1564Pa2.x(lowerCase, "zip", false) || (str4.length() > 0 && str4.charAt(0) == 31)) ? "gzip file hai, XML nahi" : AbstractC1564Pa2.x(str4, "<html", true) ? "HTML page mila, sitemap nahi" : AbstractC2396Xa2.p(str4) ? "file khaali thi" : "isme koi <loc> URL nahi mila", false, false, false);
                    c5842mW2 = c5842mW;
                } else {
                    c5842mW2 = c5842mW;
                    c5606lZ1 = new C5606lZ1(i2, 16, str, null, true, AbstractC1564Pa2.x(str4, "<sitemapindex", true), c5261kB2.b);
                }
            }
            c5606lZ12 = c5606lZ1;
            this.V = b2;
            this.R = il1;
            this.S = c5606lZ12;
            this.T = null;
            this.U = 3;
            J = c5842mW2.J(this);
            if (J != enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC5592lW = b2;
            il12 = il1;
            list = (List) J;
            this.V = il12;
            this.R = c5606lZ12;
            this.S = list;
            this.U = 4;
            J2 = interfaceC5592lW.J(this);
            if (J2 != enumC7579tT) {
            }
        }
        IL1 il14 = (IL1) x;
        String str5 = (String) SK.M(il14.d);
        String j = str5 == null ? AbstractC5894mj.j(str2, "/sitemap.xml") : str5;
        AB2 ab2 = AB2.a;
        this.V = b;
        this.R = b2;
        this.S = il14;
        this.T = j;
        this.U = 2;
        h = KX2.h(AbstractC7349sY.b, new C7760uB2(j, null), this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        str = j;
        il1 = il14;
        c5842mW = b;
        abstractC5761mB2 = (AbstractC5761mB2) h;
        if (abstractC5761mB2 instanceof C5261kB2) {
        }
        c5606lZ12 = c5606lZ1;
        this.V = b2;
        this.R = il1;
        this.S = c5606lZ12;
        this.T = null;
        this.U = 3;
        J = c5842mW2.J(this);
        if (J != enumC7579tT) {
        }
    }
}
