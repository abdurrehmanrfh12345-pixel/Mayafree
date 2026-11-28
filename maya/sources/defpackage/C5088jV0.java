package defpackage;

import android.os.Build;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.telemetry.OpsUploader;

/* renamed from: jV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5088jV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaApplication S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5088jV0(MayaApplication mayaApplication, CS cs) {
        super(2, cs);
        this.S = mayaApplication;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5088jV0 c5088jV0 = (C5088jV0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5088jV0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5088jV0 c5088jV0 = new C5088jV0(this.S, cs);
        c5088jV0.R = obj;
        return c5088jV0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        MayaApplication mayaApplication = this.S;
        LX2.c(obj);
        try {
            new Integer(B02.g.i(mayaApplication).n());
        } catch (Throwable unused) {
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                BP2.f(mayaApplication);
            }
        } catch (Throwable unused2) {
        }
        try {
            C3160bo0 c3160bo0 = OpsUploader.U;
            C3160bo0.A(mayaApplication);
        } catch (Throwable unused3) {
        }
        return C0589Fq2.a;
    }
}
