package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: c22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3220c22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C2723a32 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3220c22(CS cs, C2723a32 c2723a32, String str, String str2) {
        super(2, cs);
        this.T = str;
        this.U = str2;
        this.V = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3220c22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3220c22(cs, this.V, this.T, this.U);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d3  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String a;
        Object obj2;
        Object h;
        Object h2;
        InterfaceC8172vq0 interfaceC8172vq0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        String str = this.U;
        C2723a32 c2723a32 = this.V;
        if (i == 0) {
            LX2.c(obj);
            a = DX2.a(this.T);
            if (a == null) {
                return C12.a;
            }
            if (str.length() == 0) {
                return N12.a;
            }
            if (c2723a32.b.e(a) != null) {
                this.S = 1;
                Object h3 = KX2.h(AbstractC7349sY.b, new C6725q22(null, c2723a32, a, str), this);
                return h3 == enumC7579tT ? enumC7579tT : h3;
            }
            Iterator it = ((Iterable) c2723a32.g.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (AbstractC2396Xa2.o(((C6100nY) obj2).a.a, a)) {
                    break;
                }
            }
            C6100nY c6100nY = (C6100nY) obj2;
            if (c6100nY != null && c2723a32.F()) {
                this.R = a;
                this.S = 2;
                h = KX2.h(AbstractC7349sY.b, new C3471d22(c6100nY, c2723a32, str, null), this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            C3160bo0 c3160bo0 = C2723a32.I;
            if (c2723a32.w()) {
                return K12.a;
            }
            C6915qo0 u = c2723a32.u();
            this.R = null;
            this.S = 3;
            h2 = KX2.h(AbstractC7349sY.b, new C5164jo0(a, str, u, null), this);
            if (h2 == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC8172vq0 = (InterfaceC8172vq0) h2;
            if (interfaceC8172vq0 instanceof C7172rq0) {
            }
        } else {
            if (i == 1) {
                LX2.c(obj);
                return obj;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                h2 = obj;
                interfaceC8172vq0 = (InterfaceC8172vq0) h2;
                if (interfaceC8172vq0 instanceof C7172rq0) {
                    return C2723a32.d(c2723a32, interfaceC8172vq0);
                }
                C7172rq0 c7172rq0 = (C7172rq0) interfaceC8172vq0;
                String str2 = c7172rq0.a;
                String str3 = c7172rq0.c;
                if (AbstractC2396Xa2.p(str3)) {
                    str3 = c7172rq0.a;
                }
                String str4 = str3;
                C8704xy0 c8704xy0 = new C8704xy0(1, c7172rq0.e, 1);
                ArrayList arrayList = new ArrayList(UK.t(c8704xy0, 10));
                C8954yy0 it2 = c8704xy0.iterator();
                while (it2.P) {
                    arrayList.add(new C8720y12(it2.a(), 56, c7172rq0.a, "relay", null));
                }
                C8970z12 c8970z12 = new C8970z12(str2, str4, null, null, null, c7172rq0.d, null, c7172rq0.b, false, 3, false, null, arrayList, 27996);
                c2723a32.b.k(c8970z12);
                c2723a32.I();
                c2723a32.u().i();
                return new I12(c8970z12, true);
            }
            a = this.R;
            LX2.c(obj);
            h = obj;
        }
        O12 o12 = (O12) h;
        if (!(o12 instanceof M12)) {
            return o12;
        }
        C3160bo0 c3160bo02 = C2723a32.I;
        if (c2723a32.w()) {
        }
    }
}
