package defpackage;

import android.content.Context;
import java.util.Iterator;

/* renamed from: e80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3743e80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C8610xa2 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ QL0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3743e80(Context context, QL0 ql0, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = ql0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3743e80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3743e80(this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        C8610xa2 c8610xa2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C5751m90 c5751m90 = C5751m90.a;
            C5751m90.e(this.T);
            Iterator it = C5751m90.j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                C8610xa2 c8610xa22 = (C8610xa2) obj2;
                if (TX2.b(c8610xa22.c, "boss") && TX2.b(c8610xa22.d, "yunet640-sfacew8-v1")) {
                    break;
                }
            }
            C8610xa2 c8610xa23 = (C8610xa2) obj2;
            if (c8610xa23 == null) {
                return MB1.Q;
            }
            P80 p80 = Y80.a;
            if (!Y80.g(this.T)) {
                Y80.c(this.T);
                return MB1.R;
            }
            RV rv = AbstractC7349sY.a;
            C3493d80 c3493d80 = new C3493d80(this.T, null);
            this.R = c8610xa23;
            this.S = 1;
            Object h = KX2.h(rv, c3493d80, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            c8610xa2 = c8610xa23;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8610xa2 = this.R;
            LX2.c(obj);
        }
        if (obj == null) {
            return MB1.S;
        }
        QL0 ql0 = this.U;
        C5751m90 c5751m902 = C5751m90.a;
        ql0.c = C5751m90.c();
        this.U.d = c8610xa2.a;
        return MB1.O;
    }
}
