package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Kf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1062Kf extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ Uri S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062Kf(Context context, Uri uri, String str, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = uri;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1062Kf) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1062Kf(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Context context;
        C1727Qp1 c1727Qp1;
        Object rk1;
        Object rk12;
        LX2.c(obj);
        C1581Pf c1581Pf = C1581Pf.a;
        List list = C1581Pf.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            boolean z = true;
            context = this.R;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            C1581Pf c1581Pf2 = C1581Pf.a;
            try {
                if (context.getPackageManager().getLaunchIntentForPackage(((C0022Af) next).a) == null) {
                    z = false;
                }
                rk12 = Boolean.valueOf(z);
            } catch (Throwable th) {
                rk12 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj2;
            }
            if (((Boolean) rk12).booleanValue()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            c1727Qp1 = null;
            if (!it2.hasNext()) {
                break;
            }
            C0022Af c0022Af = (C0022Af) it2.next();
            C1581Pf c1581Pf3 = C1581Pf.a;
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/jpeg");
            Uri uri = this.S;
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("android.intent.extra.TEXT", this.T);
            intent.setPackage(c0022Af.a);
            intent.setClipData(ClipData.newUri(context.getContentResolver(), "photo", uri));
            intent.addFlags(268435457);
            try {
                rk1 = context.getPackageManager().queryIntentActivities(intent, 65536);
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            Object obj3 = H30.N;
            if (rk1 instanceof RK1) {
                rk1 = obj3;
            }
            ResolveInfo resolveInfo = (ResolveInfo) SK.M((List) rk1);
            ActivityInfo activityInfo = resolveInfo != null ? resolveInfo.activityInfo : null;
            if (activityInfo == null) {
                intent = null;
            } else {
                intent.setClassName(activityInfo.packageName, activityInfo.name);
                try {
                    context.grantUriPermission(c0022Af.a, uri, 1);
                } catch (Throwable unused) {
                }
            }
            if (intent != null) {
                c1727Qp1 = new C1727Qp1(c0022Af, intent);
            }
        } while (c1727Qp1 == null);
        return c1727Qp1;
    }
}
