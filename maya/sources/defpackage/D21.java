package defpackage;

import android.app.NotificationManager;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class D21 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D21(InterfaceC7329sT interfaceC7329sT, String str, C4536hI0 c4536hI0, boolean z, VU1 vu1) {
        super(0);
        this.O = 0;
        this.P = str;
        this.R = c4536hI0;
        this.Q = z;
        this.S = vu1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        String str;
        String str2 = this.P;
        Object obj = this.S;
        Object obj2 = this.R;
        boolean z = this.Q;
        switch (this.O) {
            case 0:
                String str3 = this.P;
                VU1 vu1 = (VU1) obj;
                try {
                    EnumC2336Wl2 u = ((C4536hI0) obj2).u();
                    if (u == null) {
                        u = z ? EnumC2336Wl2.P : null;
                    }
                    rk1 = RZ2.c(str3, u, vu1.a, vu1.b, vu1.c, vu1.e, vu1.d);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                boolean z2 = rk1 instanceof RK1;
                Object obj3 = rk1;
                if (z2) {
                    obj3 = "";
                }
                return (String) obj3;
            case 1:
                List list = C2954az1.a;
                C4199fx1 c4199fx1 = (C4199fx1) ((AbstractC4701hx1) obj2);
                JSONObject optJSONObject = c4199fx1.a.optJSONObject("room");
                C3299cM1 q = optJSONObject != null ? C2954az1.q(optJSONObject) : null;
                C0204By1 c0204By1 = (C0204By1) obj;
                C6502p91 c6502p91 = c0204By1.y;
                if (q == null || (str = q.a) == null) {
                    String optString = c4199fx1.a.optString("room");
                    str = optString.length() == 0 ? null : optString;
                }
                LinkedHashMap linkedHashMap = c6502p91.a;
                C0623Fz0 c0623Fz0 = (C0623Fz0) linkedHashMap.get(str2);
                if (c0623Fz0 != null && !c0623Fz0.f.O) {
                    EnumC0831Hz0 enumC0831Hz0 = z ? EnumC0831Hz0.T : EnumC0831Hz0.U;
                    if (str == null) {
                        str = c0623Fz0.g;
                    }
                    linkedHashMap.put(str2, C0623Fz0.a(c0623Fz0, null, null, false, null, null, enumC0831Hz0, str, 0L, 0L, null, 927));
                }
                try {
                    Object systemService = c0204By1.a.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str2.hashCode() & 1048575) + 61100000);
                    }
                } catch (Throwable unused) {
                }
                if (q != null) {
                    c0204By1.f(new C2179Uy1(q));
                }
                c0204By1.C();
                return C0589Fq2.a;
            default:
                AbstractC7601tY1 y = ((C9014zC2) obj2).y((MayaAccessibilityService) obj, str2, z);
                if (!(y instanceof C7101rY1)) {
                    return y;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D21(Object obj, Object obj2, String str, boolean z, int i) {
        super(0);
        this.O = i;
        this.R = obj;
        this.S = obj2;
        this.P = str;
        this.Q = z;
    }
}
