package defpackage;

import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: l61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5490l61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ List S;
    public final /* synthetic */ V41 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ EnumC2336Wl2 V;
    public final /* synthetic */ MayaWallpaperService W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5490l61(String str, List list, V41 v41, String str2, EnumC2336Wl2 enumC2336Wl2, MayaWallpaperService mayaWallpaperService, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = list;
        this.T = v41;
        this.U = str2;
        this.V = enumC2336Wl2;
        this.W = mayaWallpaperService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5490l61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5490l61(this.R, this.S, this.T, this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005e, code lost:
    
        if (defpackage.AbstractC0570Fm.e(r0) != false) goto L23;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object obj2;
        QY1 qy1;
        LX2.c(obj);
        String str = this.R;
        boolean p = AbstractC2396Xa2.p(str);
        EnumC2336Wl2 enumC2336Wl2 = this.V;
        List list = this.S;
        QY1 qy12 = null;
        MayaWallpaperService mayaWallpaperService = this.W;
        if (!p) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (TX2.b(((C6906qm) obj2).a, str)) {
                    break;
                }
            }
            C6906qm c6906qm = (C6906qm) obj2;
            if (c6906qm != null) {
                Set set = AbstractC1508Om2.a;
                if (!AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.P) && AbstractC1508Om2.b(c6906qm.f) != EnumC2336Wl2.N) {
                    c6906qm = null;
                }
                if (c6906qm != null) {
                    ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
                    LinkedHashSet d = AbstractC0570Fm.d(mayaWallpaperService.getApplicationContext(), c6906qm);
                    qy1 = new QY1(c6906qm, d);
                }
            }
        }
        qy1 = null;
        if (qy1 != null) {
            return qy1;
        }
        C4905im c4905im = C4905im.a;
        Iterator it2 = C4905im.c(list, this.T.V, this.U, enumC2336Wl2).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C6906qm c6906qm2 = (C6906qm) it2.next();
            ConcurrentHashMap concurrentHashMap2 = AbstractC0570Fm.a;
            LinkedHashSet d2 = AbstractC0570Fm.d(mayaWallpaperService.getApplicationContext(), c6906qm2);
            if (AbstractC0570Fm.e(d2)) {
                qy12 = new QY1(c6906qm2, d2);
                break;
            }
        }
        return qy12;
    }
}
