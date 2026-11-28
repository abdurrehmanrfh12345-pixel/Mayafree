package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: r4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6979r4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6979r4(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6979r4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6979r4(cs, this.S, this.R);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [M30] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.HashSet] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Context context;
        Object obj2;
        LX2.c(obj);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        List list = (List) interfaceC1367Nd1.getValue();
        int e = CP0.e(UK.t(list, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(e);
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            context = this.R;
            if (!hasNext) {
                break;
            }
            C6906qm c6906qm = (C6906qm) it.next();
            linkedHashMap.put(c6906qm.a, Boolean.valueOf(AbstractC0570Fm.e(AbstractC0570Fm.d(context, c6906qm))));
        }
        C1994Te0 c1994Te0 = C1994Te0.a;
        List list2 = (List) interfaceC1367Nd1.getValue();
        ArrayList arrayList = new ArrayList(UK.t(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C6906qm) it2.next()).a);
        }
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_free_character", 0);
            obj2 = new HashSet();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                String str = (String) next;
                if (sharedPreferences.getInt("tries_" + str, 0) > 0) {
                    if (!TX2.b(sharedPreferences.getString("result_" + str, ""), "done")) {
                        obj2.add(next);
                    }
                }
            }
        } catch (Throwable unused) {
            obj2 = M30.N;
        }
        return new C1727Qp1(linkedHashMap, obj2);
    }
}
