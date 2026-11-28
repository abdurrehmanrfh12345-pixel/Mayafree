package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.browser.BrowserActivity;

/* loaded from: classes.dex */
public final class HV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HV0(CS cs, Context context, String str) {
        super(2, cs);
        this.S = context;
        this.T = str;
    }

    public static final boolean x(Context context, Uri uri, String str) {
        Object rk1;
        try {
            Intent addCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE");
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            addCategory.putExtras(bundle);
            addCategory.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
            if (!(context instanceof Activity)) {
                addCategory.addFlags(268435456);
            }
            if (str != null) {
                addCategory.setPackage(str);
            }
            context.startActivity(addCategory);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HV0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        HV0 hv0 = new HV0(cs, this.S, this.T);
        hv0.R = obj;
        return hv0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MV0 mv0 = MV0.a;
        Object e = MV0.e();
        if (e == null || !((BrowserActivity) e).l0) {
            e = null;
        }
        Context context = e instanceof Context ? (Context) e : null;
        if (context == null) {
            C3707e c3707e = C3707e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            context = MayaAccessibilityService.U;
            if (context == null) {
                context = this.S;
            }
        }
        Uri parse = Uri.parse(this.T);
        return Boolean.valueOf(x(context, parse, "com.android.chrome") || x(context, parse, null));
    }
}
