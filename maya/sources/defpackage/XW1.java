package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class XW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XW1(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XW1(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context context = this.R;
        List b = HU2.b(context);
        List p = AbstractC8195vw.p("\\s+", 0, AbstractC1564Pa2.s0(this.S).toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : p) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        String R = SK.R(arrayList, " ", null, null, null, 62);
        if (R.length() >= 2) {
            List singletonList = Collections.singletonList(R);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : b) {
                if (!AbstractC2396Xa2.o((String) obj3, R)) {
                    arrayList2.add(obj3);
                }
            }
            b = SK.l0(SK.d0(arrayList2, singletonList), 8);
        }
        try {
            context.getApplicationContext().getSharedPreferences("maya_settings_search", 0).edit().putString("recent", new JSONArray((Collection) b).toString()).apply();
        } catch (Throwable unused) {
        }
        return b;
    }
}
