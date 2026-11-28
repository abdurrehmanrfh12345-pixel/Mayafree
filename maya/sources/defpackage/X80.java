package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public final class X80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X80(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((X80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        X80 x80 = new X80(this.T, cs);
        x80.S = obj;
        return x80;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00f7  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Object h;
        F82 f82;
        InterfaceC3186bu2 interfaceC3186bu2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Object obj2 = S80.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i != 0) {
            if (i == 1) {
                LX2.c(obj);
                do {
                    f82 = Y80.h;
                    if (f82 != null && f82.c()) {
                        P80 p80 = Y80.a;
                        if (Y80.f(this.T)) {
                            this.R = 1;
                        }
                    }
                    P80 p802 = Y80.a;
                    if (!Y80.f(this.T)) {
                        M92 m92 = Y80.i;
                        Object value = Y80.e.getValue();
                        R80 r80 = value instanceof R80 ? (R80) value : null;
                        if (r80 != null) {
                            obj2 = r80;
                        }
                        m92.getClass();
                        m92.j(null, obj2);
                    }
                    return c0589Fq2;
                } while (AbstractC4040fJ2.d(300L, this) != enumC7579tT);
                return enumC7579tT;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            h = obj;
            interfaceC3186bu2 = (InterfaceC3186bu2) h;
            if (interfaceC3186bu2 instanceof C2680Zt2) {
                W5.c("FACE detector ready");
                M92 m922 = Y80.i;
                T80 t80 = T80.a;
                m922.getClass();
                m922.j(null, t80);
                return c0589Fq2;
            }
            File file = W5.a;
            C2680Zt2 c2680Zt2 = (C2680Zt2) interfaceC3186bu2;
            int i2 = c2680Zt2.a;
            W5.c("FACE detector download failed " + AbstractC2628Zg2.v(i2) + " " + c2680Zt2.b);
            M92 m923 = Y80.i;
            int i3 = c2680Zt2.a;
            if (i3 != 6) {
                obj2 = new R80(i3, c2680Zt2.b);
            }
            m923.getClass();
            m923.j(null, obj2);
            return c0589Fq2;
        }
        LX2.c(obj);
        F82 f822 = Y80.h;
        if (f822 != null && f822.c()) {
            M92 m924 = Y80.i;
            Q80 q80 = new Q80(0L, 246892L);
            m924.getClass();
            m924.j(null, q80);
            do {
                f82 = Y80.h;
                if (f82 != null) {
                    P80 p803 = Y80.a;
                    if (Y80.f(this.T)) {
                    }
                }
                P80 p8022 = Y80.a;
                if (!Y80.f(this.T)) {
                }
                return c0589Fq2;
            } while (AbstractC4040fJ2.d(300L, this) != enumC7579tT);
            return enumC7579tT;
        }
        try {
            rk1 = YO2.g("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ==");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "https://getmaya.online";
        }
        String v0 = AbstractC1564Pa2.v0((String) rk1, '/');
        String X = AbstractC1564Pa2.X("https://", v0);
        String l0 = AbstractC1564Pa2.l0(X, '/', X);
        P80 p804 = Y80.a;
        File e = Y80.e(this.T, Y80.a);
        M92 m925 = Y80.i;
        Q80 q802 = new Q80(0L, 246892L);
        m925.getClass();
        m925.j(null, q802);
        C0021Ae2 c0021Ae2 = AbstractC3686du2.a;
        String concat = v0.concat("/models/face/v1/yunet_640.tflite");
        C6060nO c6060nO = C6060nO.o0;
        this.R = 2;
        h = KX2.h(AbstractC7349sY.b, new C3436cu2(concat, l0, e, 246892L, "5ed5fc93b91677fd1e796daf6554c313f2ff8d9b3c5321f71a1a1c60d71051f3", c6060nO, null), this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC3186bu2 = (InterfaceC3186bu2) h;
        if (interfaceC3186bu2 instanceof C2680Zt2) {
        }
    }
}
