package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: pZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6605pZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6605pZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6605pZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6605pZ0 c6605pZ0 = new C6605pZ0(this.T, cs);
        c6605pZ0.S = obj;
        return c6605pZ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(90000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        MayaForegroundService mayaForegroundService = this.T;
        ArrayList b = I50.b.x(mayaForegroundService.getApplicationContext()).b();
        C7752u92 c7752u92 = C7752u92.a;
        Context applicationContext = mayaForegroundService.getApplicationContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = b.iterator();
        while (it.hasNext()) {
            YK.w(AbstractC2811aP2.c(new EX((EnumC6735q50) it.next(), "", -1, 8)), arrayList);
        }
        List E = SK.E(arrayList);
        this.S = null;
        this.R = 2;
        if (c7752u92.h(applicationContext, E, this) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
