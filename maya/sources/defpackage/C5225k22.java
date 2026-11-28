package defpackage;

import java.util.Locale;

/* renamed from: k22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5225k22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C8970z12 R;
    public C2558Yp0 S;
    public int T;
    public final /* synthetic */ C2723a32 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5225k22(C2723a32 c2723a32, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.U = c2723a32;
        this.V = str;
        this.W = str2;
        this.X = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5225k22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5225k22(this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0094, code lost:
    
        if (r0 != false) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C8970z12 c8970z12;
        Object r;
        C8970z12 c8970z122;
        InterfaceC3418cq0 interfaceC3418cq0;
        Object h;
        InterfaceC3418cq0 interfaceC3418cq02;
        Object d;
        InterfaceC3418cq0 interfaceC3418cq03;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C2723a32 c2723a32 = this.U;
        String str = this.V;
        if (i == 0) {
            LX2.c(obj);
            C8970z12 e = c2723a32.b.e(str);
            if (e == null) {
                return C2454Xp0.a;
            }
            C2558Yp0 c2558Yp0 = C2558Yp0.a;
            if (!c2723a32.F()) {
                c8970z12 = e;
                interfaceC3418cq02 = c2558Yp0;
                if (!(interfaceC3418cq02 instanceof C2454Xp0)) {
                }
                interfaceC3418cq03 = interfaceC3418cq02;
                if (c8970z12.c()) {
                }
                if (!(interfaceC3418cq03 instanceof C2662Zp0)) {
                }
                return interfaceC3418cq03;
            }
            this.R = e;
            this.S = c2558Yp0;
            this.T = 1;
            r = c2723a32.r(e, this);
            if (r == enumC7579tT) {
                return enumC7579tT;
            }
            c8970z122 = e;
            interfaceC3418cq0 = c2558Yp0;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8970z12 c8970z123 = this.R;
                    LX2.c(obj);
                    c8970z12 = c8970z123;
                    d = obj;
                    interfaceC3418cq03 = (InterfaceC3418cq0) d;
                    if (!(interfaceC3418cq03 instanceof C2662Zp0)) {
                        String str2 = ((C2662Zp0) interfaceC3418cq03).a;
                        Boolean bool = Boolean.FALSE;
                        C3160bo0 c3160bo0 = C2723a32.I;
                        c2723a32.P(bool, str, str2);
                    } else if (TX2.b(interfaceC3418cq03, C2246Vp0.a)) {
                        String str3 = c8970z12.h;
                        C3160bo0 c3160bo02 = C2723a32.I;
                        c2723a32.z(str, str3, false);
                    }
                    return interfaceC3418cq03;
                }
                C8970z12 c8970z124 = this.R;
                LX2.c(obj);
                c8970z122 = c8970z124;
                h = obj;
                interfaceC3418cq0 = (InterfaceC3418cq0) h;
                c8970z12 = c8970z122;
                interfaceC3418cq02 = interfaceC3418cq0;
                if (!(interfaceC3418cq02 instanceof C2454Xp0)) {
                    boolean z = interfaceC3418cq02 instanceof C2558Yp0;
                    interfaceC3418cq03 = interfaceC3418cq02;
                }
                interfaceC3418cq03 = interfaceC3418cq02;
                if (c8970z12.c()) {
                    interfaceC3418cq03 = interfaceC3418cq02;
                    if (!c2723a32.q.contains(c8970z12.a.toLowerCase(Locale.ROOT))) {
                        C6915qo0 u = c2723a32.u();
                        this.R = c8970z12;
                        this.S = null;
                        this.T = 3;
                        d = u.d(c8970z12.a, c8970z12.h, this.W, this.X, this);
                        if (d == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC3418cq03 = (InterfaceC3418cq0) d;
                    }
                }
                if (!(interfaceC3418cq03 instanceof C2662Zp0)) {
                }
                return interfaceC3418cq03;
            }
            interfaceC3418cq0 = this.S;
            C8970z12 c8970z125 = this.R;
            LX2.c(obj);
            c8970z122 = c8970z125;
            r = obj;
        }
        String str4 = (String) r;
        if (str4 != null) {
            C2909ao0 c2909ao0 = c2723a32.c;
            this.R = c8970z122;
            this.S = null;
            this.T = 2;
            c2909ao0.getClass();
            h = KX2.h(AbstractC7349sY.b, new C2134Un0(c2909ao0, str4, this.W, this.X, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC3418cq0 = (InterfaceC3418cq0) h;
        }
        c8970z12 = c8970z122;
        interfaceC3418cq02 = interfaceC3418cq0;
        if (!(interfaceC3418cq02 instanceof C2454Xp0)) {
        }
        interfaceC3418cq03 = interfaceC3418cq02;
        if (c8970z12.c()) {
        }
        if (!(interfaceC3418cq03 instanceof C2662Zp0)) {
        }
        return interfaceC3418cq03;
    }
}
