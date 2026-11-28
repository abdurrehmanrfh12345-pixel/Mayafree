package defpackage;

import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: jF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5023jF extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5023jF(Object obj, boolean z, int i) {
        super(2);
        this.O = i;
        this.Q = obj;
        this.P = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Object obj3;
        C1727Qp1 c1727Qp1;
        Object obj4;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = this.P;
        Object obj5 = this.Q;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    to.b0(-628379342);
                    if (z) {
                        GZ2.t(0, to);
                    }
                    to.r(false);
                    InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) obj5;
                    if (interfaceC0959Jf0 != null) {
                        interfaceC0959Jf0.j(to, 0);
                    }
                }
                return c0589Fq2;
            case 1:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                long j = ((C7891ui1) obj2).a;
                W02 w02 = W02.a;
                interfaceC2712a10.D(((R02) obj5).a(z, true), interfaceC2712a10.B(W02.b) / 2.0f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : j, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                return c0589Fq2;
            case 2:
                int M = AbstractC1564Pa2.M((CharSequence) obj, (char[]) obj5, ((Number) obj2).intValue(), z);
                if (M < 0) {
                    return null;
                }
                return new C1727Qp1(Integer.valueOf(M), 1);
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                int intValue = ((Number) obj2).intValue();
                List list = (List) obj5;
                boolean z2 = this.P;
                if (z2 || list.size() != 1) {
                    int i = intValue >= 0 ? intValue : 0;
                    C8704xy0 c8704xy0 = new C8704xy0(i, charSequence.length(), 1);
                    boolean z3 = charSequence instanceof String;
                    int i2 = c8704xy0.P;
                    int i3 = c8704xy0.O;
                    if (z3) {
                        if ((i2 > 0 && i <= i3) || (i2 < 0 && i3 <= i)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str = (String) obj4;
                                        if (AbstractC2396Xa2.q(0, i, str.length(), str, (String) charSequence, z2)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str2 = (String) obj4;
                                if (str2 != null) {
                                    c1727Qp1 = new C1727Qp1(Integer.valueOf(i), str2);
                                } else if (i != i3) {
                                    i += i2;
                                }
                            }
                        }
                        c1727Qp1 = null;
                    } else {
                        if ((i2 > 0 && i <= i3) || (i2 < 0 && i3 <= i)) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str3 = (String) obj3;
                                        if (AbstractC1564Pa2.W(str3, 0, charSequence, i, str3.length(), z2)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                String str4 = (String) obj3;
                                if (str4 != null) {
                                    c1727Qp1 = new C1727Qp1(Integer.valueOf(i), str4);
                                } else if (i != i3) {
                                    i += i2;
                                }
                            }
                        }
                        c1727Qp1 = null;
                    }
                } else {
                    String str5 = (String) SK.g0(list);
                    int L = AbstractC1564Pa2.L(charSequence, str5, intValue, false, 4);
                    if (L >= 0) {
                        c1727Qp1 = new C1727Qp1(Integer.valueOf(L), str5);
                    }
                    c1727Qp1 = null;
                }
                if (c1727Qp1 != null) {
                    return new C1727Qp1(c1727Qp1.N, Integer.valueOf(((String) c1727Qp1.O).length()));
                }
                return null;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj5;
                    AbstractC2020Tk2.b(p13.f(z ? R.plurals.shell_yaad_wipe_body_last : R.plurals.shell_yaad_wipe_body, FU2.m(interfaceC1367Nd1), new Object[]{String.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue())}, to2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5023jF(boolean z, Object obj, int i) {
        super(2);
        this.O = i;
        this.P = z;
        this.Q = obj;
    }
}
