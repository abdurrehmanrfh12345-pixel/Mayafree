package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class EX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EX0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new EX0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        HashMap hashMap;
        int i = 1;
        LX2.c(obj);
        Uri uri = AbstractC3867ed0.a;
        Context context = this.R;
        String str = Build.VERSION.SDK_INT >= 29 ? "relative_path" : "_data";
        String[] strArr = {"bucket_id", "bucket_display_name", str};
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        try {
            hashMap = hashMap3;
            try {
                Cursor query = context.getContentResolver().query(AbstractC3867ed0.a, strArr, null, null, null);
                if (query != null) {
                    try {
                        int columnIndexOrThrow = query.getColumnIndexOrThrow("bucket_id");
                        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("bucket_display_name");
                        int columnIndexOrThrow3 = query.getColumnIndexOrThrow(str);
                        while (query.moveToNext()) {
                            long j = query.getLong(columnIndexOrThrow);
                            Long valueOf = Long.valueOf(j);
                            Integer num = (Integer) hashMap2.get(Long.valueOf(j));
                            if (num == null) {
                                num = 0;
                            }
                            hashMap2.put(valueOf, Integer.valueOf(num.intValue() + i));
                            if (!hashMap.containsKey(Long.valueOf(j))) {
                                String string = query.getString(columnIndexOrThrow2);
                                if (string == null) {
                                    string = "";
                                }
                                String string2 = query.getString(columnIndexOrThrow3);
                                if (string2 == null) {
                                    string2 = "";
                                }
                                if (Build.VERSION.SDK_INT < 29) {
                                    String n0 = AbstractC1564Pa2.n0(string2, '/', "");
                                    string2 = (AbstractC2396Xa2.u(n0, "/storage/emulated/0/", false) ? AbstractC1564Pa2.X("/storage/emulated/0/", n0) : AbstractC1564Pa2.x0(n0, '/')) + "/";
                                }
                                Long valueOf2 = Long.valueOf(j);
                                if (AbstractC2396Xa2.p(string)) {
                                    String v0 = AbstractC1564Pa2.v0(string2, '/');
                                    string = AbstractC1564Pa2.j0(v0, '/', v0);
                                }
                                hashMap.put(valueOf2, new C1727Qp1(string, string2));
                                i = 1;
                            }
                        }
                        PZ2.s(query, null);
                    } finally {
                    }
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            hashMap = hashMap3;
        }
        ArrayList arrayList = new ArrayList(hashMap2.size());
        for (Map.Entry entry : hashMap2.entrySet()) {
            long longValue = ((Number) entry.getKey()).longValue();
            int intValue = ((Number) entry.getValue()).intValue();
            C1727Qp1 c1727Qp1 = (C1727Qp1) hashMap.get(Long.valueOf(longValue));
            if (c1727Qp1 == null) {
                c1727Qp1 = new C1727Qp1("", "");
            }
            arrayList.add(new C4369gd0(intValue, longValue, (String) c1727Qp1.N, (String) c1727Qp1.O));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!AbstractC2396Xa2.p(((C4369gd0) next).b)) {
                arrayList2.add(next);
            }
        }
        return SK.k0(arrayList2, new IT(13));
    }
}
