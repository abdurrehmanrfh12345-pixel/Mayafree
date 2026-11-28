package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: om, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6406om extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6406om(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6406om) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6406om(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            C0868Ii1 c0868Ii1 = (C0868Ii1) C6656pm.c.getValue();
            OJ1 oj1 = new OJ1();
            oj1.f("https://getmaya.online/avatar/catalog.json");
            JK1 f = c0868Ii1.b(oj1.a()).f();
            try {
                if (!f.c()) {
                    C5406km c5406km = new C5406km("HTTP " + f.Q);
                    PZ2.s(f, null);
                    return c5406km;
                }
                YE1 ye1 = f.T;
                String y = ye1 != null ? ye1.y() : null;
                PZ2.s(f, null);
                C5155jm c5155jm = C5155jm.a;
                if (y == null) {
                    return c5155jm;
                }
                C4905im c4905im = C4905im.a;
                ArrayList f2 = C4905im.f(y);
                if (f2 == null) {
                    return c5155jm;
                }
                AbstractC4084fU2.j(new File(this.R.getFilesDir(), "avatar_catalog.json"), y);
                List e = C4905im.e(f2);
                C6656pm.b = e;
                return new C5656lm(e.size());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            String message = th3.getMessage();
            if (message == null) {
                message = "no connection";
            }
            return new C5406km(message);
        }
    }
}
