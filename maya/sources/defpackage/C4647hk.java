package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: hk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4647hk extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6648pk P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4647hk(C6648pk c6648pk, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = c6648pk;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C6648pk c6648pk = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                interfaceC1367Nd1.setValue(bool);
                AbstractC4244g8.p(c6648pk.a, "enabled", booleanValue);
                if (booleanValue) {
                    AbstractC4244g8.p(c6648pk.a, "setup_done", true);
                }
                return c0589Fq2;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                interfaceC1367Nd1.setValue(bool2);
                AbstractC4244g8.p(c6648pk.a, "only_asleep", booleanValue2);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(1200, (String) obj));
                c6648pk.n((String) interfaceC1367Nd1.getValue());
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(300, (String) obj));
                c6648pk.a.edit().putString("fallback", AbstractC1564Pa2.p0(300, AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString())).apply();
                return c0589Fq2;
            case 4:
                String str = (String) obj;
                interfaceC1367Nd1.setValue(str);
                List d0 = AbstractC1564Pa2.d0(str, new char[]{','}, 0, 6);
                ArrayList arrayList = new ArrayList(UK.t(d0, 10));
                Iterator it = d0.iterator();
                while (it.hasNext()) {
                    AbstractC8195vw.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList2.add(next);
                    }
                }
                c6648pk.a.edit().putString("allow", SK.R(arrayList2, "|", null, null, C2085Ub.e0, 30)).apply();
                return c0589Fq2;
            case 5:
                String str2 = (String) obj;
                interfaceC1367Nd1.setValue(str2);
                List d02 = AbstractC1564Pa2.d0(str2, new char[]{','}, 0, 6);
                ArrayList arrayList3 = new ArrayList(UK.t(d02, 10));
                Iterator it3 = d02.iterator();
                while (it3.hasNext()) {
                    AbstractC8195vw.w((String) it3.next(), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    if (((String) next2).length() > 0) {
                        arrayList4.add(next2);
                    }
                }
                c6648pk.a.edit().putString("block", SK.R(arrayList4, "|", null, null, C2085Ub.f0, 30)).apply();
                return c0589Fq2;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue3 = bool3.booleanValue();
                interfaceC1367Nd1.setValue(bool3);
                AbstractC4244g8.p(c6648pk.a, "support_unsaved_only", booleanValue3);
                return c0589Fq2;
        }
    }
}
