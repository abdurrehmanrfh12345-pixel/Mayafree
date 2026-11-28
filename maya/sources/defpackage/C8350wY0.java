package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* renamed from: wY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8350wY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8350wY0(String str, Context context, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = context;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C8350wY0 c8350wY0 = (C8350wY0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c8350wY0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8350wY0 c8350wY0 = new C8350wY0(this.S, this.T, this.U, cs);
        c8350wY0.R = obj;
        return c8350wY0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        List list;
        MayaForegroundService mayaForegroundService = this.U;
        LX2.c(obj);
        Uri parse = Uri.parse(this.S);
        Context context = this.T;
        Bitmap o = C8356wZ2.o(context, parse, 1080);
        byte[] z = o != null ? C8356wZ2.z(o, 0, 6) : null;
        if (o != null) {
            o.recycle();
        }
        try {
            rk1 = MayaForegroundService.v(mayaForegroundService, parse);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C4662hn2 c4662hn2 = (C4662hn2) rk1;
        String str = (c4662hn2 == null || (list = c4662hn2.b) == null) ? null : (String) SK.M(list);
        if (str == null) {
            str = "";
        }
        VJ2.a(context, "guardian", str, "guardian_lock", z);
        try {
            new Integer(mayaForegroundService.getContentResolver().delete(parse, null, null));
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
