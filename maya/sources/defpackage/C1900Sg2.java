package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Sg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1900Sg2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ UJ0 R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1900Sg2(CS cs, UJ0 uj0, Context context) {
        super(2, cs);
        this.R = uj0;
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1900Sg2 c1900Sg2 = (C1900Sg2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1900Sg2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1900Sg2(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Long valueOf;
        LX2.c(obj);
        List list = (List) C2212Vg2.c.getValue();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            valueOf = Long.valueOf(((UJ0) it.next()).a);
            while (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((UJ0) it.next()).a);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
        } else {
            valueOf = null;
        }
        long longValue = valueOf != null ? valueOf.longValue() : Long.MIN_VALUE;
        UJ0 uj0 = this.R;
        UJ0 a = UJ0.a(uj0, Math.max(uj0.i, longValue + 1), null, 0, 4094);
        List<C0341Dg2> list2 = a.j;
        int size = list2.size();
        int i = a.l;
        if (size > 4000) {
            i += list2.size() - 4000;
            list2 = SK.m0(4000, list2);
        }
        int i2 = 0;
        for (C0341Dg2 c0341Dg2 : list2) {
            i2 += (c0341Dg2.b.size() * 16) + c0341Dg2.a.length() + 24;
        }
        int i3 = 0;
        while (i2 > 800000 && i3 < list2.size() - 1) {
            i2 -= ((((C0341Dg2) list2.get(i3)).b.size() * 16) + ((C0341Dg2) list2.get(i3)).a.length()) + 24;
            i3++;
        }
        if (i3 > 0) {
            i += i3;
            list2 = SK.F(list2, i3);
        }
        ArrayList arrayList = new ArrayList(SK.m0(20, SK.e0(UJ0.a(a, 0L, list2, i, 1535), list)));
        while (arrayList.size() > 1) {
            Iterator it2 = arrayList.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                i4 += KZ2.e((UJ0) it2.next()).toString().length();
            }
            if (i4 <= 5242880) {
                break;
            }
            arrayList.remove(0);
        }
        boolean z = C2212Vg2.f;
        boolean isEmpty = arrayList.isEmpty();
        if ((!z || !isEmpty) && AbstractC4084fU2.j(new File(this.S.getApplicationContext().getFilesDir(), "terminal/history.json"), KZ2.d(arrayList))) {
            C2212Vg2.f = false;
        }
        M92 m92 = C2212Vg2.c;
        m92.getClass();
        m92.j(null, arrayList);
        return C0589Fq2.a;
    }
}
