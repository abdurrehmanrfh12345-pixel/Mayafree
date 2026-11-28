package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class XX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XX0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0767Hj0 c0767Hj0 = C7996v80.b;
        MayaForegroundService mayaForegroundService = this.R;
        long j = c0767Hj0.F(mayaForegroundService.getApplicationContext()).a.getLong("watch_started_at", 0L);
        List c = VJ2.c(mayaForegroundService.getApplicationContext());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : c) {
            C7958uz0 c7958uz0 = (C7958uz0) obj2;
            if (TX2.b(c7958uz0.e, "watchman") && c7958uz0.b >= j) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7958uz0 c7958uz02 = (C7958uz0) it.next();
            arrayList2.add(new EA2(c7958uz02.b, c7958uz02.d));
        }
        TimeZone timeZone = TimeZone.getDefault();
        if (arrayList2.isEmpty()) {
            return "Watchman ke saamne ab tak koi nahi aaya.";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap hashMap = new HashMap();
        for (EA2 ea2 : SK.k0(arrayList2, new Z52(21))) {
            String obj3 = AbstractC1564Pa2.s0(ea2.b).toString();
            ArrayList arrayList3 = new ArrayList();
            if (obj3.length() == 0 || AbstractC2396Xa2.u(obj3, "Unknown face", false)) {
                arrayList3.add("anjaan");
            }
            String obj4 = AbstractC1564Pa2.s0(AbstractC1564Pa2.X("+", AbstractC1564Pa2.s0(AbstractC1564Pa2.X("Unknown face", obj3)).toString())).toString();
            if (obj4.length() > 0) {
                List e0 = AbstractC1564Pa2.e0(obj4, new String[]{","});
                ArrayList arrayList4 = new ArrayList(UK.t(e0, 10));
                Iterator it2 = e0.iterator();
                while (it2.hasNext()) {
                    AbstractC8195vw.w((String) it2.next(), arrayList4);
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (((String) next).length() > 0) {
                        arrayList5.add(next);
                    }
                }
                YK.w(arrayList5, arrayList3);
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                String str = (String) it4.next();
                Integer num = (Integer) linkedHashMap.get(str);
                if (num == null) {
                    num = 0;
                }
                linkedHashMap.put(str, Integer.valueOf(num.intValue() + 1));
                hashMap.put(str, Long.valueOf(ea2.a));
            }
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        return AbstractC1815Rl1.g("Watchman ne dekha: ", SK.R(linkedHashMap.entrySet(), ", ", null, null, new C6401ok2(13, simpleDateFormat, hashMap), 30), ".");
    }
}
