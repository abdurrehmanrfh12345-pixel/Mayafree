package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: e72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3741e72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ List S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3354ca0 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ C6986r52 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3741e72(List list, Context context, C3354ca0 c3354ca0, InterfaceC1367Nd1 interfaceC1367Nd1, AS as, C6986r52 c6986r52, CS cs) {
        super(2, cs);
        this.S = list;
        this.T = context;
        this.U = c3354ca0;
        this.V = interfaceC1367Nd1;
        this.W = as;
        this.X = c6986r52;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3741e72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3741e72(this.S, this.T, this.U, this.V, (AS) this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3354ca0 c3354ca0 = this.U;
        List list = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3491d72 c3491d72 = new C3491d72(c3354ca0, list, null);
            this.R = 1;
            obj = KX2.h(lv, c3491d72, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        int intValue = ((Number) obj).intValue();
        int size = list.size();
        Context context = this.T;
        this.V.setValue(intValue == size ? AbstractC8320wQ2.g(context, R.plurals.settings_safety_sos_bulk_added, intValue, String.valueOf(intValue)) : AbstractC8320wQ2.h(context, R.string.settings_safety_sos_bulk_partial, String.valueOf(intValue), String.valueOf(list.size() - intValue)));
        AbstractC7966v03.g(this.W, this.X, c3354ca0);
        return C0589Fq2.a;
    }
}
