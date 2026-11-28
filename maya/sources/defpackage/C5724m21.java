package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: m21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5724m21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C4536hI0 T;
    public final /* synthetic */ V41 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5724m21(MayaForegroundService mayaForegroundService, C4536hI0 c4536hI0, V41 v41, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = c4536hI0;
        this.U = v41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5724m21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5724m21(this.S, this.T, this.U, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00af, code lost:
    
        if (r5 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bd, code lost:
    
        if (android.provider.Settings.canDrawOverlays(r13.S.getApplicationContext()) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0167, code lost:
    
        if (r14 != null) goto L79;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        QY1 qy1;
        String str;
        String str2;
        Object d;
        C6906qm c6906qm;
        String str3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            C6656pm c6656pm = C6656pm.a;
            Context applicationContext = this.S.getApplicationContext();
            this.R = 1;
            obj = c6656pm.a(applicationContext, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) this.T.p.N.getValue();
        C4905im c4905im = C4905im.a;
        String str4 = this.U.V;
        String str5 = this.S.J2.N;
        MayaForegroundService mayaForegroundService = this.S;
        Iterator it = C4905im.c((List) obj, str4, str5, enumC2336Wl2).iterator();
        while (true) {
            if (!it.hasNext()) {
                qy1 = null;
                break;
            }
            C6906qm c6906qm2 = (C6906qm) it.next();
            ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
            LinkedHashSet d2 = AbstractC0570Fm.d(mayaForegroundService.getApplicationContext(), c6906qm2);
            if (AbstractC0570Fm.e(d2)) {
                qy1 = new QY1(c6906qm2, d2);
                break;
            }
        }
        boolean a = AbstractC3211c03.a(this.S.getApplicationContext());
        boolean z2 = !AbstractC4088fV2.f(this.S.getApplicationContext()).b();
        V41 v41 = this.U;
        boolean z3 = v41.U || (a && !v41.Y) || z2;
        boolean z4 = v41.X;
        boolean z5 = v41.Z;
        if (z4) {
            Set set = AbstractC1508Om2.a;
            if (AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.P)) {
                if (a) {
                }
                if (!z2) {
                }
            }
        }
        z = false;
        C6906qm c6906qm3 = MayaWallpaperService.N;
        C6906qm c6906qm4 = MayaWallpaperService.N;
        C6906qm c6906qm5 = qy1 != null ? qy1.a : null;
        if (c6906qm5 == null || (z3 && !z)) {
            c6906qm5 = c6906qm4 == null ? null : c6906qm4;
        }
        File file = W5.a;
        String str6 = "(nobody)";
        if (c6906qm5 == null || (str = c6906qm5.a) == null) {
            str = "(nobody)";
        }
        if (qy1 != null && (c6906qm = qy1.a) != null && (str3 = c6906qm.a) != null) {
            str6 = str3;
        }
        if (c6906qm4 == null || (str2 = c6906qm4.a) == null) {
            str2 = "(none)";
        }
        String str7 = this.U.V;
        if (AbstractC2396Xa2.p(str7)) {
            str7 = "(default)";
        }
        String str8 = this.S.J2.N;
        String lowerCase = enumC2336Wl2.name().toLowerCase(Locale.ROOT);
        StringBuilder o = AbstractC8195vw.o("AVATAR prompt described=", str, " shown=", str6, " home_orb=");
        o.append(z3);
        o.append(" overlay=");
        o.append(z);
        o.append(" wallpaper=");
        o.append(str2);
        o.append(" wanted=");
        o.append((Object) str7);
        o.append(" persona=");
        o.append(str8);
        o.append(" tier=");
        o.append(lowerCase);
        W5.c(o.toString());
        if (c6906qm5 == null) {
            d = M30.N;
        } else {
            if (qy1 != null) {
                if (!TX2.b(qy1.a.a, c6906qm5.a)) {
                    qy1 = null;
                }
                if (qy1 != null) {
                    d = qy1.b;
                }
            }
            ConcurrentHashMap concurrentHashMap2 = AbstractC0570Fm.a;
            d = AbstractC0570Fm.d(this.S.getApplicationContext(), c6906qm5);
        }
        String str9 = c6906qm5 != null ? c6906qm5.e : null;
        if (str9 == null) {
            str9 = "";
        }
        return new C1727Qp1(str9, d);
    }
}
