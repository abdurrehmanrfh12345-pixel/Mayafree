package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: i21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4724i21 extends AbstractC8122vd2 implements InterfaceC1167Lf0 {
    public int R;
    public /* synthetic */ String S;
    public /* synthetic */ String T;
    public /* synthetic */ String U;
    public final /* synthetic */ MayaForegroundService V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4724i21(MayaForegroundService mayaForegroundService, CS cs) {
        super(4, cs);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        C4724i21 c4724i21 = new C4724i21(this.V, (CS) obj4);
        c4724i21.S = (String) obj;
        c4724i21.T = (String) obj2;
        c4724i21.U = (String) obj3;
        return c4724i21.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.S;
            String str2 = this.T;
            String str3 = this.U;
            LV lv = AbstractC7349sY.b;
            C4473h21 c4473h21 = new C4473h21(this.V, str, str2, str3, null);
            this.S = null;
            this.T = null;
            this.R = 1;
            obj = KX2.h(lv, c4473h21, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
