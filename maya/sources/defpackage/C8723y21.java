package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: y21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8723y21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ V41 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8723y21(Context context, V41 v41, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = v41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8723y21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8723y21(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C8683xt b = C1221Lt.i.C(this.R).b();
        Map map = AbstractC9182zs2.a;
        String b2 = AbstractC9182zs2.b(this.S.h);
        if (b != null) {
            String str = b.b;
            if (!AbstractC2396Xa2.p(str)) {
                C5040jJ0 c5040jJ0 = new C5040jJ0();
                c5040jJ0.add(MX2.b("Naam", str));
                c5040jJ0.add(MX2.b("Kaam", b.c));
                c5040jJ0.add(MX2.b("Jagah", b.d));
                c5040jJ0.add(MX2.b("Audience", b.e));
                c5040jJ0.add(MX2.b("Services", SK.R(SK.l0(b.f, 6), ", ", null, null, null, 62)));
                c5040jJ0.add(MX2.b("Khaasiyat", SK.R(SK.l0(b.g, 6), ", ", null, null, null, 62)));
                c5040jJ0.add(MX2.b("Offers", SK.R(SK.l0(b.i, 3), ", ", null, null, null, 62)));
                c5040jJ0.add(MX2.b("Tone", b.h));
                C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = e.listIterator(0);
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (!c7910un0.hasNext()) {
                        break;
                    }
                    Object next = c7910un0.next();
                    if (((String) next).length() > 0) {
                        arrayList.add(next);
                    }
                }
                String p0 = AbstractC1564Pa2.p0(700, SK.R(arrayList, "\n", null, null, null, 62));
                String str2 = AbstractC2396Xa2.p(b2) ? "Boss" : b2;
                if (AbstractC2396Xa2.p(b2)) {
                    b2 = "Boss";
                }
                return "\n\n## 💼 " + ((Object) str2) + " KA BUSINESS (active profile)\n" + p0 + "\n\nMarketing, content, customers ya growth ki baat ho to **isi business ke hisaab se** jawab do.\nYe approved jaankari hai — iske bahar ki services, daam ya offers **khud se mat banao**.\nPost/reel/carousel likhna, content calendar, marketing plan, profile badalna: `find_tool` se dhoondo\n(`create_content`, `content_calendar`, `marketing_plan`, `business_profile`). Jo bhi likho wo\n**suggestion** hai — approve " + ((Object) b2) + " karega, tum khud publish nahi karti.\n";
            }
        }
        return "";
    }
}
