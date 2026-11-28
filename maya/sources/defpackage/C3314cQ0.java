package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: cQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3314cQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3314cQ0(String str, String str2, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3314cQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3314cQ0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            AB2 ab2 = AB2.a;
            String g = AbstractC6454oy.g(new StringBuilder(), this.S, "/robots.txt");
            this.R = 1;
            obj = ab2.d(g, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        String str = (String) obj;
        boolean z = false;
        if (str == null) {
            return new IL1(false, false, false, H30.N);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        for (String str2 : AbstractC1564Pa2.S(str)) {
            String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(str2, '#', str2)).toString();
            int K = AbstractC1564Pa2.K(obj2, ':', 0, false, 6);
            if (K > 0) {
                String lowerCase = AbstractC1564Pa2.s0(obj2.substring(0, K)).toString().toLowerCase(Locale.ROOT);
                String obj3 = AbstractC1564Pa2.s0(obj2.substring(K + 1)).toString();
                switch (lowerCase.hashCode()) {
                    case 92906313:
                        if (lowerCase.equals("allow") && z2 && obj3.length() > 0) {
                            arrayList3.add(obj3);
                            break;
                        }
                        break;
                    case 271239035:
                        if (lowerCase.equals("disallow") && z2 && obj3.length() > 0) {
                            arrayList2.add(obj3);
                            break;
                        }
                        break;
                    case 486342275:
                        if (lowerCase.equals("user-agent")) {
                            z2 = z3 ? z2 || TX2.b(obj3, "*") : TX2.b(obj3, "*");
                            z3 = true;
                            break;
                        } else {
                            break;
                        }
                    case 2100014261:
                        if (lowerCase.equals("sitemap") && AbstractC2396Xa2.u(obj3, "http", false)) {
                            arrayList.add(obj3);
                            break;
                        }
                        break;
                }
                z3 = false;
            }
        }
        String str3 = this.T;
        if (AbstractC2396Xa2.p(str3)) {
            str3 = "/";
        }
        int b = OX2.b(str3, arrayList2);
        boolean z4 = b >= 0 && b > OX2.b(str3, arrayList3);
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                if (TX2.b(str4, "/") || TX2.b(str4, "/*")) {
                    if (arrayList3.isEmpty()) {
                        z = true;
                    }
                }
            }
        }
        return new IL1(true, z, z4, SK.E(arrayList));
    }
}
