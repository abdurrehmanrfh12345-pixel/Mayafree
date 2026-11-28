package defpackage;

import java.util.List;

/* renamed from: bQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3064bQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5068jQ0 S;
    public final /* synthetic */ C0272Cp1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3064bQ0(C5068jQ0 c5068jQ0, C0272Cp1 c0272Cp1, CS cs) {
        super(2, cs);
        this.S = c5068jQ0;
        this.T = c0272Cp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3064bQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3064bQ0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            List list = this.T.p;
            this.R = 1;
            List list2 = C5068jQ0.d;
            this.S.getClass();
            obj = AbstractC5815mP0.c(new WP0(list, null), this);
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
