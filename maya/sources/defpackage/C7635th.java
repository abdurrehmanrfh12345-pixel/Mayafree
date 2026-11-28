package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: th, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7635th extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C2313Wg X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7635th(Context context, String str, String str2, String str3, InterfaceC1367Nd1 interfaceC1367Nd1, C2313Wg c2313Wg, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = interfaceC1367Nd1;
        this.X = c2313Wg;
        this.Y = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7635th) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7635th(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
            this.R = 1;
            obj = KX2.h(lv, abstractC8122vd2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Context context = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        if (!booleanValue) {
            interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
            return c0589Fq2;
        }
        C5480l4 c5480l4 = new C5480l4((Object) this.X, (Object) this.Y, (Object) context, interfaceC1367Nd1, 2);
        AbstractC4068fQ2.a(context, this.T, this.U, this.V, c5480l4);
        return c0589Fq2;
    }
}
