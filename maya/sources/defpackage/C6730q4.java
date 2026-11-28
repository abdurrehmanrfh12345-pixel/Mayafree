package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: q4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6730q4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6730q4(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6730q4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6730q4(cs, this.U, this.T);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
        Context context = this.T;
        if (i == 0) {
            LX2.c(obj);
            C6656pm c6656pm = C6656pm.a;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = c6656pm.a(context, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd12 = this.R;
                    LX2.c(obj);
                    interfaceC1367Nd12.setValue((List) obj);
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                C6656pm c6656pm2 = C6656pm.a;
                this.R = interfaceC1367Nd12;
                this.S = 3;
                obj = c6656pm2.a(context, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd12.setValue((List) obj);
                return C0589Fq2.a;
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((List) obj);
        C6656pm c6656pm3 = C6656pm.a;
        this.R = null;
        this.S = 2;
        if (KX2.h(AbstractC7349sY.b, new C6406om(context, null), this) == enumC7579tT) {
            return enumC7579tT;
        }
        C6656pm c6656pm22 = C6656pm.a;
        this.R = interfaceC1367Nd12;
        this.S = 3;
        obj = c6656pm22.a(context, this);
        if (obj == enumC7579tT) {
        }
        interfaceC1367Nd12.setValue((List) obj);
        return C0589Fq2.a;
    }
}
