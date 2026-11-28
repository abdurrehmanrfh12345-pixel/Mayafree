package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class OX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OX0(MayaForegroundService mayaForegroundService, List list, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OX0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context applicationContext = this.R.getApplicationContext();
        List l0 = SK.l0(SK.k0(this.S, C1891Se1.c), 400);
        if (l0.isEmpty()) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ContentResolver contentResolver = applicationContext.getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String[] strArr = {"_display_name", "_data", "date_added"};
            String str = "_id IN (" + SK.R(l0, ",", null, null, P31.o0, 30) + ")";
            ArrayList arrayList2 = new ArrayList(UK.t(l0, 10));
            Iterator it = l0.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it.next()).longValue()));
            }
            Cursor query = contentResolver.query(uri, strArr, str, (String[]) arrayList2.toArray(new String[0]), null);
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        String string = query.getString(1);
                        if (string != null) {
                            Long valueOf = Long.valueOf(query.getLong(2));
                            String string2 = query.getString(0);
                            if (string2 == null) {
                                string2 = AbstractC1564Pa2.j0(string, '/', string);
                            }
                            arrayList.add(new C7420sp2(valueOf, string2, string));
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            PZ2.s(query, th);
                            throw th2;
                        }
                    }
                }
                PZ2.s(query, null);
            }
        } catch (Exception unused) {
        }
        List<C7420sp2> l02 = SK.l0(SK.k0(arrayList, new C4528hG0(16)), 5);
        ArrayList arrayList3 = new ArrayList(UK.t(l02, 10));
        for (C7420sp2 c7420sp2 : l02) {
            arrayList3.add(new C1727Qp1(c7420sp2.O, c7420sp2.P));
        }
        return arrayList3;
    }
}
