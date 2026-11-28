package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Gu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0708Gu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0812Hu1 R;
    public final /* synthetic */ LinkedHashMap S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0708Gu1(C0812Hu1 c0812Hu1, LinkedHashMap linkedHashMap, CS cs) {
        super(2, cs);
        this.R = c0812Hu1;
        this.S = linkedHashMap;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0708Gu1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0708Gu1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Collection collection;
        int i;
        int i2;
        int i3;
        C1227Lu1 c1227Lu1;
        D70 d70;
        LX2.c(obj);
        B70 b70 = D70.m;
        C0812Hu1 c0812Hu1 = this.R;
        D70 b = b70.b(c0812Hu1.a);
        if (b == null) {
            return null;
        }
        C5751m90 c5751m90 = C5751m90.a;
        ArrayList c = C5751m90.c();
        LinkedHashMap linkedHashMap = this.S;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            C4242g71 c4242g71 = (C4242g71) entry.getValue();
            Bitmap o = C8356wZ2.o(c0812Hu1.a, c4242g71.b, 1280);
            if (o == null) {
                collection = H30.N;
            } else {
                try {
                    ArrayList b2 = D70.b(b, o, c);
                    o.recycle();
                    collection = b2;
                } catch (Throwable th) {
                    o.recycle();
                    throw th;
                }
            }
            c0812Hu1.b.l(collection);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collection) {
                if (((C70) obj2).b.a == M80.N) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                N80 n80 = ((C70) it.next()).b.b;
                if (n80 == null) {
                    d70 = b;
                    c1227Lu1 = null;
                } else {
                    C5751m90 c5751m902 = C5751m90.a;
                    String str2 = n80.a;
                    C8610xa2 a = C5751m90.a(str2);
                    String str3 = a != null ? a.g : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    d70 = b;
                    c1227Lu1 = new C1227Lu1(str2, n80.b, str3, TX2.b(n80.c, "boss"));
                }
                if (c1227Lu1 != null) {
                    arrayList3.add(c1227Lu1);
                }
                b = d70;
            }
            D70 d702 = b;
            int i4 = 0;
            if (collection.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = collection.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    if (((C70) it2.next()).b.a == M80.O && (i5 = i5 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
                i = i5;
            }
            if (collection.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it3 = collection.iterator();
                int i6 = 0;
                while (it3.hasNext()) {
                    if (((C70) it3.next()).b.a == M80.P && (i6 = i6 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
                i2 = i6;
            }
            if (collection.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it4 = collection.iterator();
                while (it4.hasNext()) {
                    if (((C70) it4.next()).b.a == M80.Q && (i4 = i4 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
                i3 = i4;
            }
            arrayList.add(new C0916Iu1(c4242g71.a, str, arrayList3, i, i2, i3));
            b = d702;
        }
        return arrayList;
    }
}
