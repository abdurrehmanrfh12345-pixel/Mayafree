package defpackage;

import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: jZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5104jZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C7996v80 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5104jZ0(MayaForegroundService mayaForegroundService, C7996v80 c7996v80, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = c7996v80;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5104jZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5104jZ0(this.T, this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x01dc  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        List list;
        String str;
        Object obj2;
        String r2;
        String str2;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            this.S = 1;
            if (AbstractC4040fJ2.d(1200L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = this.R;
                    LX2.c(obj);
                    u41 = this.T.O;
                    if (u41 != null) {
                        U41.V(u41, str2, false, false, 6);
                    }
                    return c0589Fq2;
                }
                LX2.c(obj);
                list = (List) obj;
                if (list != null) {
                    return c0589Fq2;
                }
                this.U.a.edit().putLong("open_greet_at", System.currentTimeMillis()).apply();
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    O80 o80 = ((C70) it.next()).b;
                    M80 m80 = o80.a;
                    N80 n80 = o80.b;
                    String str3 = n80 != null ? n80.a : null;
                    String str4 = n80 != null ? n80.b : null;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    str = n80 != null ? n80.c : null;
                    if (str != null) {
                        str5 = str;
                    }
                    arrayList.add(new FA2(m80, str3, str4, str5));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((FA2) next).a == M80.N && (!AbstractC2396Xa2.p(r9.c))) {
                        arrayList2.add(next);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it3.next();
                    if (TX2.b(((FA2) obj2).d, "boss")) {
                        break;
                    }
                }
                FA2 fa2 = (FA2) obj2;
                C2023Tl1 c2023Tl1 = (fa2 == null && (fa2 = (FA2) SK.M(arrayList2)) == null) ? null : new C2023Tl1(fa2.c, fa2.d);
                File file = W5.a;
                int size = list.size();
                boolean z = c2023Tl1 != null;
                boolean z2 = c2023Tl1 != null && TX2.b(c2023Tl1.b, "boss");
                StringBuilder sb = new StringBuilder("GREET glance n=");
                sb.append(size);
                sb.append(" named=");
                sb.append(z);
                sb.append(" owner=");
                AbstractC8452wx2.k(sb, z2);
                if (c2023Tl1 == null) {
                    return c0589Fq2;
                }
                if (TX2.b(c2023Tl1.b, "boss")) {
                    MayaForegroundService mayaForegroundService = this.T;
                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("name", c2023Tl1.a)};
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    mayaForegroundService.getClass();
                    r2 = MayaForegroundService.r2("serviceOpenGreetOwner", c1727Qp1Arr);
                } else {
                    MayaForegroundService mayaForegroundService2 = this.T;
                    C1727Qp1[] c1727Qp1Arr2 = {new C1727Qp1("name", c2023Tl1.a), new C1727Qp1("role", PP2.h(c2023Tl1.b))};
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    mayaForegroundService2.getClass();
                    r2 = MayaForegroundService.r2("serviceOpenGreetPerson", c1727Qp1Arr2);
                }
                if (r2 == null) {
                    boolean b = TX2.b(c2023Tl1.b, "boss");
                    String str6 = c2023Tl1.a;
                    r2 = b ? AT0.i("[SYSTEM EVENT — Boss ne nahi bheja] Boss ne abhi app kholi aur front camera ne unka chehra pehchana (", str6, "). Naam se pyaar se welcome karo — 'Arre ", str6, ", aa gaye!' jaisi ek chhoti line. Tool mat chalao, sirf bolo, fir sun-ne lago.") : AT0.i("[SYSTEM EVENT — Boss ne nahi bheja] App Boss ne nahi, unke saved ", PP2.h(c2023Tl1.b), " ", str6, " ne kholi hai (chehra pehchana). Unhe naam se ek chhoti si hello bolo; Boss ki private baatein, yaadein ya romantic andaaz mat kholo. Tool mat chalao, sirf bolo.");
                }
                MayaForegroundService mayaForegroundService3 = this.T;
                if (mayaForegroundService3.O != null) {
                    this.R = r2;
                    this.S = 3;
                    if (mayaForegroundService3.w1(6000L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str2 = r2;
                    u41 = this.T.O;
                    if (u41 != null) {
                    }
                    return c0589Fq2;
                }
                if (!this.U.a.getBoolean("hello_talk", true) || this.T.k3()) {
                    C50 a2 = this.T.a2();
                    String obj3 = AbstractC1564Pa2.s0(c2023Tl1.a).toString();
                    if (obj3.length() > 0 && !AbstractC1564Pa2.x(obj3, "maya", true)) {
                        str = obj3;
                    }
                    a2.e(str != null ? AbstractC1815Rl1.g("Arre ", str, ", aa gaye!") : "Arre, aa gaye!");
                } else {
                    this.T.K2 = r2;
                    MayaForegroundService.g3(this.T, false, false, 3);
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        C1310Mp0 c1310Mp0 = MainActivity.k0;
        if (MainActivity.l0 && TX2.b(MainActivity.o0, "home") && !this.T.t0 && !this.T.t4) {
            MayaForegroundService mayaForegroundService4 = this.T;
            this.S = 2;
            obj = MayaForegroundService.j0(mayaForegroundService4, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            list = (List) obj;
            if (list != null) {
            }
        }
        return c0589Fq2;
    }
}
