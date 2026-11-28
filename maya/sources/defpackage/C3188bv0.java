package defpackage;

import android.content.ContentUris;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: bv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3188bv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ AbstractC0084Au1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3188bv0(C1438Nv0 c1438Nv0, AbstractC0084Au1 abstractC0084Au1, int i, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = abstractC0084Au1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3188bv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3188bv0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c2162Uu0;
        C1746Qu0 a;
        C4242g71 e;
        C8610xa2 b;
        Object rk1;
        List q0;
        C4242g71 e2;
        LX2.c(obj);
        C1438Nv0 c1438Nv0 = this.R;
        AbstractC0084Au1 abstractC0084Au1 = this.S;
        int i = this.T;
        c1438Nv0.getClass();
        if (abstractC0084Au1 instanceof C9189zu1) {
            return new C2162Uu0(AbstractC1815Rl1.g("'", ((C9189zu1) abstractC0084Au1).e, "' Termux ke private folder me hai — wahan ki file main khol nahi sakti. Pehle termux_run se use /sdcard/Pictures/ me copy karo (cp), phir usi naye path ke saath edit_photo dobara chalao. Abhi edit NAHI hua."), "needs_input");
        }
        if (abstractC0084Au1 instanceof C8189vu1) {
            C8189vu1 c8189vu1 = (C8189vu1) abstractC0084Au1;
            C4242g71 e3 = c1438Nv0.c.e(c8189vu1.e);
            if (e3 == null) {
                return new C2162Uu0(AbstractC1815Rl1.g("'", c8189vu1.e, "' pe koi photo nahi mili — path galat hai, ya wo file gallery ko dikh nahi rahi. Sahi path do, ya find_files se photo ka naam dekh lo."), "not_found");
            }
            c2162Uu0 = new C2266Vu0(e3);
        } else {
            Object obj2 = null;
            Object obj3 = null;
            if (abstractC0084Au1 instanceof C8689xu1) {
                String str = ((C8689xu1) abstractC0084Au1).e;
                List b2 = c1438Nv0.c.b(str, EnumC3991f71.N, i);
                C4242g71 c4242g71 = (C4242g71) SK.N(i - 1, b2);
                if (c4242g71 != null) {
                    return new C2266Vu0(c4242g71);
                }
                if (true ^ b2.isEmpty()) {
                    return new C2162Uu0(AbstractC5894mj.m(AbstractC5894mj.q("'", b2.size(), str, "' jaisi sirf ", " photo mili — number "), i, " wali nahi hai."), "not_found");
                }
                List p = AbstractC8195vw.p("\\W+", 0, str.toLowerCase(Locale.ROOT));
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : p) {
                    if (((String) obj4).length() > 2) {
                        arrayList.add(obj4);
                    }
                }
                synchronized (C1850Ru0.a) {
                    q0 = SK.q0(C1850Ru0.b);
                }
                Iterator it = q0.iterator();
                loop1: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C1746Qu0 c1746Qu0 = (C1746Qu0) next;
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC1564Pa2.x(c1746Qu0.b.toLowerCase(Locale.ROOT), (String) it2.next(), false)) {
                                obj2 = next;
                                break loop1;
                            }
                        }
                    }
                }
                C1746Qu0 c1746Qu02 = (C1746Qu0) obj2;
                if (c1746Qu02 == null || (e2 = c1438Nv0.c.e(c1746Qu02.a)) == null) {
                    return new C2162Uu0(AbstractC1815Rl1.g("'", str, "' naam ki koi photo gallery me nahi mili. Kisi ki photo chahiye to person me unka naam do (apni ke liye 'me'), ya find_files se sahi naam dekh lo."), "not_found");
                }
                c2162Uu0 = new C2266Vu0(e2);
            } else if (abstractC0084Au1 instanceof C8939yu1) {
                String str2 = ((C8939yu1) abstractC0084Au1).e;
                C5751m90 c5751m90 = C5751m90.a;
                C5751m90.e(c1438Nv0.a);
                List list = C5751m90.j;
                if (list.isEmpty()) {
                    return new C2162Uu0("Koi chehra save nahi hai, isliye photo chehre se nahi dhoondh sakti. User pehle 'mera chehra save karo' bole (enroll_face) — ya photo ka naam ya path de.", "needs_input");
                }
                if (AbstractC2396Xa2.p(str2)) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        if (TX2.b(((C8610xa2) next2).c, "boss")) {
                            obj3 = next2;
                            break;
                        }
                    }
                    b = (C8610xa2) obj3;
                } else {
                    b = C5751m90.b(str2);
                }
                if (b == null) {
                    c2162Uu0 = new C2162Uu0(AbstractC2628Zg2.l(AbstractC2396Xa2.p(str2) ? "Owner ka apna chehra saved nahi hai" : AbstractC1815Rl1.g("'", str2, "' naam se koi chehra saved nahi hai"), ", isliye unki photo chehre se nahi dhoondh sakti. Saved: ", SK.R(list, null, null, null, C7652tl0.r0, 31), "."), "not_found");
                } else {
                    Iterator it4 = QJ2.j(c1438Nv0.a, b.a).iterator();
                    int i2 = 0;
                    while (it4.hasNext()) {
                        C4242g71 f = c1438Nv0.c.f(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, ((Number) it4.next()).longValue()));
                        if (f != null && (i2 = i2 + 1) == i) {
                            return new C2266Vu0(f);
                        }
                    }
                    if (i2 > 0) {
                        return new C2162Uu0(b.b + " ki sirf " + i2 + " photo mili hain — number " + i + " wali nahi hai.", "not_found");
                    }
                    try {
                        C6383og0 c6383og0 = C6383og0.a;
                        rk1 = Integer.valueOf(C6383og0.d(c1438Nv0.a));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    boolean z = rk1 instanceof RK1;
                    Object obj5 = rk1;
                    if (z) {
                        obj5 = 0;
                    }
                    int intValue = ((Number) obj5).intValue();
                    c2162Uu0 = intValue > 0 ? new C2162Uu0(IB0.g(intValue, b.b, " ki photo abhi tak nahi mili — gallery ki ", " photos chehre ke liye check hona baaki hain. Pehle photos_of_person chalao (usse scan shuru hota hai aur wo khud batata hai kab poora hua), phir edit_photo dobara chalao. Abhi edit NAHI hua."), "needs_input") : new C2162Uu0(AbstractC1815Rl1.g("Gallery ki nayi 1500 photos me ", b.b, " ki koi photo nahi mili. Photo ka naam ya path do to wahi edit kar dungi."), "not_found");
                }
            } else {
                if (!TX2.b(abstractC0084Au1, C8439wu1.e)) {
                    throw new RuntimeException();
                }
                C4493h71 c4493h71 = c1438Nv0.c;
                if (i == 1 && (a = C1850Ru0.a.a()) != null) {
                    C1746Qu0 c1746Qu03 = System.currentTimeMillis() - a.d < 900000 ? a : null;
                    if (c1746Qu03 != null && (e = c4493h71.e(c1746Qu03.a)) != null) {
                        return new C2266Vu0(e);
                    }
                }
                List b3 = c4493h71.b("", EnumC3991f71.N, i);
                C4242g71 c4242g712 = (C4242g71) SK.N(i - 1, b3);
                if (c4242g712 != null) {
                    return new C2266Vu0(c4242g712);
                }
                c2162Uu0 = new C2162Uu0(b3.isEmpty() ? "Gallery me koi photo nahi mili." : AbstractC5894mj.i("Gallery me itni photos nahi hain — number ", i, " wali nahi mili."), "not_found");
            }
        }
        return c2162Uu0;
    }
}
