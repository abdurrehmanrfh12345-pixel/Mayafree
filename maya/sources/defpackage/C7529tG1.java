package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;

/* renamed from: tG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7529tG1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ IG1 R;
    public final /* synthetic */ C4278gG1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7529tG1(MayaAccessibilityService mayaAccessibilityService, String str, C4278gG1 c4278gG1, IG1 ig1) {
        super(0);
        this.P = mayaAccessibilityService;
        this.Q = str;
        this.S = c4278gG1;
        this.R = ig1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object obj;
        switch (this.O) {
            case 0:
                MayaAccessibilityService mayaAccessibilityService = this.P;
                String k = mayaAccessibilityService.k();
                String str = this.Q;
                if (TX2.b(k, str)) {
                    return IG1.j;
                }
                this.S.getClass();
                Iterator it = mayaAccessibilityService.z("Reels").iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        C4831iT0 c4831iT0 = (C4831iT0) obj;
                        if (mayaAccessibilityService.y(c4831iT0.a)) {
                            this.R.getClass();
                            AccessibilityNodeInfo accessibilityNodeInfo = c4831iT0.a;
                            if (IG1.n(accessibilityNodeInfo, "Reels")) {
                                CharSequence packageName = accessibilityNodeInfo.getPackageName();
                                if (!TX2.b(packageName != null ? packageName.toString() : null, str)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        obj = null;
                    }
                }
                C4831iT0 c4831iT02 = (C4831iT0) obj;
                if (c4831iT02 != null) {
                    return c4831iT02.a;
                }
                return null;
            default:
                MayaAccessibilityService mayaAccessibilityService2 = this.P;
                if (TX2.b(mayaAccessibilityService2.k(), this.Q)) {
                    C4278gG1 c4278gG1 = this.S;
                    String str2 = c4278gG1.b;
                    this.R.getClass();
                    if (IG1.i(mayaAccessibilityService2, c4278gG1, str2, c4278gG1.c) != null || IG1.p(mayaAccessibilityService2, c4278gG1)) {
                        return Boolean.TRUE;
                    }
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7529tG1(MayaAccessibilityService mayaAccessibilityService, String str, IG1 ig1, C4278gG1 c4278gG1) {
        super(0);
        this.P = mayaAccessibilityService;
        this.Q = str;
        this.R = ig1;
        this.S = c4278gG1;
    }
}
