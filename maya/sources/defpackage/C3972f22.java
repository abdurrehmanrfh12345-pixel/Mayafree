package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* renamed from: f22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3972f22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C2723a32 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3972f22(CS cs, C2723a32 c2723a32, String str, String str2) {
        super(2, cs);
        this.T = str;
        this.U = str2;
        this.V = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3972f22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3972f22(cs, this.V, this.T, this.U);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c;
        String str;
        int i;
        C5839mV0 c5839mV0;
        String str2;
        C3455cz1 c3455cz1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        EnumC6418op enumC6418op = EnumC6418op.Z;
        String str3 = this.U;
        C2723a32 c2723a32 = this.V;
        if (i2 == 0) {
            LX2.c(obj);
            C6089nV0 c6089nV0 = C6089nV0.a;
            String a = C6089nV0.a(this.T);
            if (a == null) {
                return new D12(enumC6418op);
            }
            C4416gp c4416gp = new C4416gp(str3 == null ? "admin" : str3, str3 == null);
            C3160bo0 c3160bo0 = C2723a32.I;
            C1621Pp t = c2723a32.t();
            this.R = a;
            this.S = 1;
            c = t.c(a, c4416gp, this);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
            str = a;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.R;
            LX2.c(obj);
            c = obj;
        }
        InterfaceC7417sp interfaceC7417sp = (InterfaceC7417sp) c;
        if (interfaceC7417sp instanceof C6918qp) {
            C6918qp c6918qp = (C6918qp) interfaceC7417sp;
            int ordinal = c6918qp.a.ordinal();
            J12 j12 = J12.a;
            return ordinal != 5 ? ordinal != 9 ? ordinal != 10 ? new D12(c6918qp.a) : j12 : new G12(60) : str3 == null ? j12 : N12.a;
        }
        if (!(interfaceC7417sp instanceof C7167rp)) {
            throw new RuntimeException();
        }
        C7167rp c7167rp = (C7167rp) interfaceC7417sp;
        C5589lV0 c5589lV0 = c7167rp.b;
        if (c5589lV0 == null) {
            return new D12(enumC6418op);
        }
        C3455cz1 c3455cz12 = c2723a32.b;
        String str4 = c5589lV0.a;
        C8970z12 e = c3455cz12.e(str4);
        C5839mV0 c5839mV02 = c7167rp.a;
        C3455cz1 c3455cz13 = c2723a32.b;
        int i3 = c5589lV0.d;
        if (e != null) {
            c3455cz13.g(new C3721e22((C7167rp) interfaceC7417sp, c5589lV0, str, 0), str4);
            i = i3;
            c3455cz1 = c3455cz13;
            c5839mV0 = c5839mV02;
            str2 = str4;
        } else {
            String str5 = c5589lV0.b;
            String str6 = AbstractC2396Xa2.p(str5) ? str4 : str5;
            boolean z = c5839mV02.c;
            C8704xy0 c8704xy0 = new C8704xy0(1, i3, 1);
            ArrayList arrayList = new ArrayList(UK.t(c8704xy0, 10));
            C8954yy0 it = c8704xy0.iterator();
            while (it.P) {
                int a2 = it.a();
                arrayList.add(new C8720y12(a2, 24, c5589lV0.a, "relay", c5839mV02.b(a2) ? "on" : "off"));
            }
            i = i3;
            c5839mV0 = c5839mV02;
            str2 = str4;
            C8970z12 c8970z12 = new C8970z12(c5589lV0.a, str6, null, null, null, c5589lV0.c, null, c7167rp.c, false, c5589lV0.e, z, str, arrayList, 24924);
            c3455cz1 = c3455cz13;
            c3455cz1.k(c8970z12);
        }
        String str7 = str2;
        String lowerCase = str7.toLowerCase(Locale.ROOT);
        c2723a32.s.remove(lowerCase);
        c2723a32.t.remove(lowerCase);
        c2723a32.k(str7, c5839mV0.a(i));
        c2723a32.I();
        c2723a32.u().i();
        C8970z12 e2 = c3455cz1.e(str7);
        if (e2 == null) {
            return new D12(enumC6418op);
        }
        return new I12(e2, e == null);
    }
}
