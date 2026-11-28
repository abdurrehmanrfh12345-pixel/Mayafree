package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class B31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ C6100nY T;
    public final /* synthetic */ C7486t52 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B31(C2723a32 c2723a32, C6100nY c6100nY, C7486t52 c7486t52, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = c6100nY;
        this.U = c7486t52;
        this.V = context;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((B31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new B31(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        O12 o12;
        C7164ro0 c7164ro0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C7486t52 c7486t52 = this.U;
        C6100nY c6100nY = this.T;
        try {
            try {
                if (i == 0) {
                    LX2.c(obj);
                    C2723a32 c2723a32 = this.S;
                    this.R = 1;
                    C3160bo0 c3160bo0 = C2723a32.I;
                    c2723a32.getClass();
                    obj = KX2.h(AbstractC7349sY.b, new C3471d22(c6100nY, c2723a32, null, null), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                o12 = (O12) obj;
                c7164ro0 = c6100nY.a;
            } catch (Exception unused) {
                o12 = M12.a;
                c7164ro0 = c6100nY.a;
            }
            c7486t52.remove(c7164ro0.a);
            boolean z = o12 instanceof I12;
            Context context = this.V;
            if (z) {
                L03.m(context, this.W, (I12) o12);
            } else if (TX2.b(o12, J12.a)) {
                this.X.setValue(null);
                this.Y.setValue(c6100nY);
            } else {
                String a = EX2.a(o12);
                if (a == null) {
                    a = "";
                }
                L03.h(context, a);
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            c7486t52.remove(c6100nY.a.a);
            throw th;
        }
    }
}
