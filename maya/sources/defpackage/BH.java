package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class BH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ DH S;
    public final /* synthetic */ FI T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BH(DH dh, FI fi, String str, boolean z, CS cs) {
        super(2, cs);
        this.S = dh;
        this.T = fi;
        this.U = str;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BH(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object h;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        FI fi = this.T;
        DH dh = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                LV lv = AbstractC7349sY.b;
                AH ah = new AH(this.S, this.T, this.U, this.V, null);
                this.R = 1;
                h = KX2.h(lv, ah, this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                h = obj;
            }
            InterfaceC7781uH interfaceC7781uH = (InterfaceC7781uH) h;
            FI i2 = dh.c.i(fi.a);
            if (i2 == null) {
                i2 = fi;
            }
            if (interfaceC7781uH instanceof C7281sH) {
                dh.i.i(Boolean.TRUE, i2, ((C7281sH) interfaceC7781uH).a);
            } else if (interfaceC7781uH instanceof C7531tH) {
                dh.i.i(Boolean.FALSE, i2, ((C7531tH) interfaceC7781uH).a);
            } else if (interfaceC7781uH instanceof C7031rH) {
                dh.i.i(Boolean.FALSE, i2, "ASK:" + ((C7031rH) interfaceC7781uH).a);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String s = AbstractC5894mj.s("Coding beech me ruk gayi: ", e2.getMessage());
            C7539tJ.a.c(s);
            C3031bI.a.f(s);
            JK jk = dh.c;
            String str = fi.a;
            jk.getClass();
            C6790qJ c6790qJ = new C6790qJ(new File(jk.j(str), "session.json"));
            synchronized (c6790qJ.b) {
                C6540pJ d = c6790qJ.d();
                c6790qJ.h(C6540pJ.a(d, null, SK.e0(new C6290oJ(System.currentTimeMillis(), "fail", AbstractC1564Pa2.p0(600, s)), d.b), d.c, null, 0, d.f, d.g, null, 153));
                InterfaceC1063Kf0 interfaceC1063Kf0 = dh.i;
                Boolean bool = Boolean.FALSE;
                FI i3 = dh.c.i(fi.a);
                if (i3 != null) {
                    fi = i3;
                }
                interfaceC1063Kf0.i(bool, fi, s);
            }
        }
        return C0589Fq2.a;
    }
}
