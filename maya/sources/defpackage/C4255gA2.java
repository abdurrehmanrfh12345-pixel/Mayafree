package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: gA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4255gA2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public Iterator S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C4506hA2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4255gA2(C4506hA2 c4506hA2, CS cs) {
        super(2, cs);
        this.V = c4506hA2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4255gA2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4255gA2 c4255gA2 = new C4255gA2(this.V, cs);
        c4255gA2.U = obj;
        return c4255gA2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007f -> B:9:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d9 -> B:9:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00f2 -> B:9:0x00f4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f7 -> B:7:0x0100). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC7329sT interfaceC7329sT2;
        C1825Ro c1825Ro;
        ArrayList arrayList;
        Iterator it;
        Object rk1;
        String str;
        Iterator it2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            W5.c("WATCH screen poll on");
        } else if (i == 1) {
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            LX2.c(obj);
            interfaceC7329sT2 = interfaceC7329sT;
            c1825Ro = (C1825Ro) AbstractC4088fV2.f(this.V.a).c;
            if (c1825Ro.a || c1825Ro.c) {
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList a = this.V.d.a(currentTimeMillis);
                arrayList = new ArrayList();
                it = a.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    C2392Wz2 c2392Wz2 = (C2392Wz2) next;
                    if (c2392Wz2.b == EnumC2288Vz2.P && currentTimeMillis < c2392Wz2.h) {
                        long j = c2392Wz2.j;
                        if (j == 0 || currentTimeMillis - j >= 60000) {
                            arrayList.add(next);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    W5.c("WATCH screen poll off — nothing armed");
                    this.V.e = null;
                    return C0589Fq2.a;
                }
                C3707e c3707e = C3707e.a;
                MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                if (mayaAccessibilityService2 != null) {
                    try {
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = mayaAccessibilityService2.F().a;
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    String str2 = (String) rk1;
                    if (str2 != null) {
                        str = str2;
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                        }
                    }
                }
            } else {
                this.U = interfaceC7329sT2;
                this.T = 2;
                if (AbstractC4040fJ2.d(7500L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            interfaceC7329sT = interfaceC7329sT2;
        } else if (i == 2) {
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            LX2.c(obj);
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = this.S;
            String str3 = this.R;
            InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.U;
            LX2.c(obj);
            str = str3;
            interfaceC7329sT2 = interfaceC7329sT3;
            while (it2.hasNext()) {
                C2392Wz2 c2392Wz22 = (C2392Wz2) it2.next();
                if (c2392Wz22.b == EnumC2288Vz2.P) {
                    String str4 = c2392Wz22.d;
                    if ((!AbstractC2396Xa2.p(str4)) && AbstractC3579dT2.e(str4, str)) {
                        C4506hA2 c4506hA2 = this.V;
                        String str5 = c2392Wz22.d;
                        String str6 = c4506hA2.f;
                        if (str6 == null) {
                            str6 = "app";
                        }
                        String i2 = AT0.i("screen pe '", str5, "' dikha (", str6, ")");
                        this.U = interfaceC7329sT2;
                        this.R = str;
                        this.S = it2;
                        this.T = 3;
                        if (C4506hA2.a(c4506hA2, c2392Wz22, i2, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
            }
            interfaceC7329sT = interfaceC7329sT2;
        }
        if (AbstractC5815mP0.d(interfaceC7329sT)) {
            this.U = interfaceC7329sT;
            this.R = null;
            this.S = null;
            this.T = 1;
            if (AbstractC4040fJ2.d(2500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC7329sT2 = interfaceC7329sT;
            c1825Ro = (C1825Ro) AbstractC4088fV2.f(this.V.a).c;
            if (c1825Ro.a) {
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            ArrayList a2 = this.V.d.a(currentTimeMillis2);
            arrayList = new ArrayList();
            it = a2.iterator();
            while (it.hasNext()) {
            }
            if (!arrayList.isEmpty()) {
            }
        }
        this.V.e = null;
        return C0589Fq2.a;
    }
}
