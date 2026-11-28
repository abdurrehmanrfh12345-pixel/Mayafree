package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;

/* renamed from: oe1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6376oe1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ AbstractC2054Tt0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6376oe1(Context context, AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = abstractC2054Tt0;
        this.U = interfaceC0439Ef0;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6376oe1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6376oe1(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        try {
            if (i == 0) {
                LX2.c(obj);
                Integer num = new Integer(R.string.toolsui_images_working);
                DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                interfaceC1367Nd12.setValue(num);
                C1538Ou0 c1538Ou0 = C1538Ou0.a;
                Context context = this.S;
                AbstractC2054Tt0 abstractC2054Tt0 = this.T;
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C1123Ku0(null, abstractC2054Tt0, context), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            AbstractC0395Du0 abstractC0395Du0 = (AbstractC0395Du0) obj;
            interfaceC1367Nd12.setValue(new Integer(AbstractC8375we1.h(abstractC0395Du0)));
            boolean z = abstractC0395Du0 instanceof C0187Bu0;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.W;
            if (z) {
                interfaceC1367Nd13.setValue(((C0187Bu0) abstractC0395Du0).a);
                this.U.a();
            } else if ((abstractC0395Du0 instanceof C8188vu0) && ((C8188vu0) abstractC0395Du0).a.length() > 0) {
                interfaceC1367Nd13.setValue(((C8188vu0) abstractC0395Du0).a);
            }
            AbstractC8375we1.f(interfaceC1367Nd1, false);
            return C0589Fq2.a;
        } catch (Throwable th) {
            AbstractC8375we1.f(interfaceC1367Nd1, false);
            throw th;
        }
    }
}
