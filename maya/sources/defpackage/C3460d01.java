package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: d01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3460d01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ List T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3460d01(MayaForegroundService mayaForegroundService, List list, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3460d01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3460d01(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            MayaForegroundService mayaForegroundService = this.S;
            if (mayaForegroundService.O == null) {
                if (!mayaForegroundService.t0) {
                    C50 a2 = this.S.a2();
                    List list = this.T;
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        AbstractC8195vw.w((String) it.next(), arrayList);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        String str = (String) next;
                        if (str.length() > 0 && !AbstractC1564Pa2.x(str, "maya", true)) {
                            arrayList2.add(next);
                        }
                    }
                    a2.e(arrayList2.isEmpty() ? "Darwaze pe koi anjaan aaya hai." : AbstractC1815Rl1.g("Darwaze pe koi anjaan aaya hai, ", SK.R(arrayList2, " aur ", null, null, null, 62), " ke saath."));
                }
                return C0589Fq2.a;
            }
            this.R = 1;
            if (mayaForegroundService.w1(6000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        List list2 = this.T;
        String concat = list2.isEmpty() ? "" : ", saath me saved: ".concat(SK.R(list2, ", ", null, null, null, 62));
        MayaForegroundService mayaForegroundService2 = this.S;
        C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("names", concat)};
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService2.getClass();
        String r2 = MayaForegroundService.r2("serviceWatchmanStranger", c1727Qp1Arr);
        if (r2 == null) {
            List list3 = this.T;
            r2 = AbstractC1815Rl1.g("[SYSTEM EVENT — Boss ne nahi bheja] Watchman camera ne darwaze pe ek ANJAAN chehra dekha", list3.isEmpty() ? "" : ", saath me saved: ".concat(SK.R(list3, ", ", null, null, null, 62)), ". Boss ko ek chhoti line me batao, jaise 'Darwaze pe koi anjaan aaya hai'. Tool mat chalao, sirf bolo.");
        }
        U41 u41 = this.S.O;
        if (u41 != null) {
            U41.V(u41, r2, false, false, 6);
        }
        return C0589Fq2.a;
    }
}
