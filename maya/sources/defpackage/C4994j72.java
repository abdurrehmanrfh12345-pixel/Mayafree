package defpackage;

import java.util.List;

/* renamed from: j72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4994j72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6986r52 S;
    public final /* synthetic */ C3354ca0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4994j72(C6986r52 c6986r52, C3354ca0 c3354ca0, CS cs) {
        super(2, cs);
        this.S = c6986r52;
        this.T = c3354ca0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4994j72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4994j72(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C4745i72 c4745i72 = new C4745i72(this.T, null);
            this.R = 1;
            obj = KX2.h(lv, c4745i72, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C6986r52 c6986r52 = this.S;
        c6986r52.clear();
        c6986r52.addAll((List) obj);
        return C0589Fq2.a;
    }
}
