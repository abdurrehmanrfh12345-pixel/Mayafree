package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class MH extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ OH T;
    public final /* synthetic */ Uri U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MH(String str, OH oh, Uri uri, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = oh;
        this.U = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((MH) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        MH mh = new MH(this.S, this.T, this.U, cs);
        mh.R = obj;
        return mh;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        Object rk1;
        LX2.c(obj);
        Locale locale = Locale.ROOT;
        String str = this.S;
        String lowerCase = str.toLowerCase(locale);
        List list = OH.h;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.m(lowerCase, (String) it.next(), false)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        try {
            InputStream openInputStream = this.T.a.getContentResolver().openInputStream(this.U);
            if (openInputStream != null) {
                try {
                    if (!z) {
                        if (!BI.c(str)) {
                            List list2 = OH.i;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (AbstractC2396Xa2.m(lowerCase, (String) it2.next(), false)) {
                                    }
                                }
                            }
                            rk1 = null;
                        }
                        rk1 = new EH(str, AbstractC1564Pa2.p0(40000, new String(TX2.g(openInputStream), GC.a)), "");
                        break;
                    }
                    List G = AbstractC6140ni.G(4194304, TX2.g(openInputStream));
                    byte[] bArr = new byte[G.size()];
                    Iterator it3 = G.iterator();
                    while (it3.hasNext()) {
                        bArr[i] = ((Number) it3.next()).byteValue();
                        i++;
                    }
                    rk1 = new EH(str, "", Base64.encodeToString(bArr, 2));
                    PZ2.s(openInputStream, null);
                } finally {
                }
            } else {
                rk1 = null;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
