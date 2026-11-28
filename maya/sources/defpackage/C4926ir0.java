package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: ir0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4926ir0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ AbstractC1399Nl1 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ List X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4926ir0(AbstractC1399Nl1 abstractC1399Nl1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, List list, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = abstractC1399Nl1;
        this.T = interfaceC0439Ef0;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = context;
        this.X = list;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4926ir0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4926ir0(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0091  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean booleanValue;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        if (i == 0) {
            LX2.c(obj);
            if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                return c0589Fq2;
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(300L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                Boolean bool = (Boolean) obj;
                booleanValue = bool.booleanValue();
                this.Y.setValue(bool);
                interfaceC1367Nd1.setValue(null);
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                this.Z.setValue(Boolean.valueOf(!booleanValue));
                if (booleanValue) {
                    this.T.a();
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        do {
            AbstractC1399Nl1 abstractC1399Nl1 = this.S;
            if (!abstractC1399Nl1.i.get()) {
                LV lv = AbstractC7349sY.b;
                C4676hr0 c4676hr0 = new C4676hr0(this.W, this.X, null);
                this.R = 3;
                obj = KX2.h(lv, c4676hr0, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                Boolean bool2 = (Boolean) obj;
                booleanValue = bool2.booleanValue();
                this.Y.setValue(bool2);
                interfaceC1367Nd1.setValue(null);
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                this.Z.setValue(Boolean.valueOf(!booleanValue));
                if (booleanValue) {
                }
                return c0589Fq2;
            }
            interfaceC1367Nd1.setValue(abstractC1399Nl1.h());
            this.R = 2;
        } while (AbstractC4040fJ2.d(500L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
