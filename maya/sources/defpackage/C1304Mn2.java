package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: Mn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1304Mn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0993Jn2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1304Mn2(C0993Jn2 c0993Jn2, CS cs) {
        super(2, cs);
        this.R = c0993Jn2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1304Mn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1304Mn2(this.R, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List, java.lang.Iterable] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List c;
        ?? l0;
        List c2;
        LX2.c(obj);
        C0993Jn2 c0993Jn2 = this.R;
        long j = c0993Jn2.b.getLong("armed_at", 0L);
        Long valueOf = Long.valueOf(j);
        Integer num = null;
        if (j <= 0) {
            valueOf = null;
        }
        if (valueOf != null) {
            long longValue = valueOf.longValue();
            synchronized (C0993Jn2.d) {
                c2 = c0993Jn2.c();
            }
            l0 = new ArrayList();
            for (Object obj2 : c2) {
                if (((C0889In2) obj2).a >= longValue) {
                    l0.add(obj2);
                }
            }
        } else {
            synchronized (C0993Jn2.d) {
                c = c0993Jn2.c();
            }
            l0 = SK.l0(c, c0993Jn2.b.getInt("since_armed", 0));
        }
        C0889In2 c0889In2 = (C0889In2) SK.M(l0);
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        int size = l0.size();
        String b = c0889In2 != null ? C0161Bn2.b(c0889In2.b) : null;
        if (b == null) {
            b = "";
        }
        String format = c0889In2 != null ? new SimpleDateFormat("h:mm a, d MMM", Locale.US).format(new Date(c0889In2.a)) : null;
        if (format == null) {
            format = "";
        }
        Iterator it = l0.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((C0889In2) it.next()).e.size();
        }
        C0161Bn2 c0161Bn22 = C0161Bn2.a;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = l0.iterator();
        while (it2.hasNext()) {
            YK.w(((C0889In2) it2.next()).g, arrayList);
        }
        Iterator it3 = l0.iterator();
        if (it3.hasNext()) {
            num = new Integer(((C0889In2) it3.next()).h);
            while (it3.hasNext()) {
                Integer num2 = new Integer(((C0889In2) it3.next()).h);
                if (num.compareTo(num2) < 0) {
                    num = num2;
                }
            }
        }
        String f = C0161Bn2.f(num != null ? num.intValue() : 0, arrayList);
        if (size <= 0) {
            return "Jab tak touch guard on tha, phone ko kisi ne haath nahi lagaya.";
        }
        String f2 = size == 1 ? "Ek baar phone ko haath lagaya gaya" : AbstractC8195vw.f(size, " baar phone ko haath lagaya gaya");
        String g = AbstractC2396Xa2.p(format) ^ true ? AbstractC1815Rl1.g(" - last ", format, " pe") : "";
        String g2 = AbstractC2396Xa2.p(b) ^ true ? AbstractC1815Rl1.g(" (", b, ")") : "";
        String i2 = i <= 0 ? " Photo nahi le paayi." : i == 1 ? " Ek photo gallery me hai." : AbstractC5894mj.i(" ", i, " photo gallery me hain.");
        String concat = true ^ AbstractC2396Xa2.p(f) ? " ".concat(f) : "";
        StringBuilder h = AbstractC8232w42.h(f2, g, g2, ".", i2);
        h.append(concat);
        return h.toString();
    }
}
