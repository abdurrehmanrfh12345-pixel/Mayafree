package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;

/* loaded from: classes.dex */
public final class S3 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ IW1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S3(boolean z, boolean z2, AS as, Context context, C7797uL c7797uL, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(0);
        this.O = z;
        this.P = z2;
        this.Q = as;
        this.R = context;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = iw1;
        this.W = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        if (this.O) {
            InterfaceC7329sT interfaceC7329sT = this.Q;
            boolean z = this.P;
            IW1 iw1 = this.V;
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
            Context context = this.R;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.W;
            if (z) {
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                KX2.d(interfaceC7329sT, null, 0, new R3(iw1, null), 3);
                if (((C1825Ro) interfaceC1367Nd13.getValue()).a && !((C1825Ro) interfaceC1367Nd13.getValue()).e) {
                    AbstractC4088fV2.g(context, "keep_character", true);
                    interfaceC1367Nd13.setValue(AbstractC4088fV2.c(context));
                }
                if (!Settings.canDrawOverlays(context)) {
                    try {
                        context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                    } catch (Throwable unused) {
                    }
                }
            } else {
                Boolean bool = Boolean.FALSE;
                interfaceC1367Nd12.setValue(bool);
                interfaceC1367Nd1.setValue(bool);
                KX2.d(interfaceC7329sT, null, 0, new Q3(iw1, null), 3);
                if (((C1825Ro) interfaceC1367Nd13.getValue()).a && !((C1825Ro) interfaceC1367Nd13.getValue()).e) {
                    AbstractC4088fV2.g(context, "keep_character", true);
                    interfaceC1367Nd13.setValue(AbstractC4088fV2.c(context));
                }
            }
        } else {
            this.S.setValue(Boolean.TRUE);
        }
        return C0589Fq2.a;
    }
}
