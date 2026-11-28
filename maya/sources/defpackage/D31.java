package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class D31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ C8970z12 T;
    public final /* synthetic */ C8720y12 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ C7486t52 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ Context Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D31(C2723a32 c2723a32, C8970z12 c8970z12, C8720y12 c8720y12, boolean z, C7486t52 c7486t52, String str, Context context, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = c8970z12;
        this.U = c8720y12;
        this.V = z;
        this.W = c7486t52;
        this.X = str;
        this.Y = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((D31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new D31(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.X;
        C7486t52 c7486t52 = this.W;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2723a32 c2723a32 = this.S;
                String str2 = this.T.a;
                int i2 = this.U.b;
                String str3 = this.V ? "on" : "off";
                this.R = 1;
                c2723a32.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C6475p22(c2723a32, str2, str3, i2, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            T12 t12 = (T12) obj;
            if (t12 instanceof R12) {
                L03.h(this.Y, ((R12) t12).a());
            }
            c7486t52.remove(str);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c7486t52.remove(str);
            throw th;
        }
    }
}
