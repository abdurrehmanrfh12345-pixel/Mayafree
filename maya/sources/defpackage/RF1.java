package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class RF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RF1(Context context, Context context2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = context2;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC7329sT;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((RF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RF1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean isEqual;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            QF1 qf1 = new QF1(this.T, null);
            this.R = 1;
            obj = KX2.h(lv, qf1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        TU2.c(this.U, false);
        String str = (String) this.V.getValue();
        String e = RU2.e((String) obj);
        if (e.length() == 0) {
            isEqual = false;
        } else {
            String e2 = RU2.e(str);
            Charset charset = GC.a;
            isEqual = MessageDigest.isEqual(e2.getBytes(charset), e.getBytes(charset));
        }
        if (isEqual) {
            TU2.e(this.W, this.X, this.Y, this.T, this.Z, "licence");
        } else {
            this.Y.setValue(AbstractC8320wQ2.h(this.S, R.string.settings_safety_applock_rec_licence_wrong, new Object[0]));
        }
        return C0589Fq2.a;
    }
}
