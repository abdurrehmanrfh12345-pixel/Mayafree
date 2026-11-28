package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class WH2 extends a {
    public final C0237Cg2 z;

    public WH2(Context context, Looper looper, C6402ol c6402ol, C0237Cg2 c0237Cg2, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        super(context, looper, 270, c6402ol, interfaceC0351Dj0, interfaceC0455Ej0);
        this.z = c0237Cg2;
    }

    @Override // defpackage.InterfaceC1469Od
    public final int e() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof QH2 ? (QH2) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final C3605da0[] o() {
        return AbstractC3066bQ2.b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle p() {
        C0237Cg2 c0237Cg2 = this.z;
        c0237Cg2.getClass();
        Bundle bundle = new Bundle();
        String str = c0237Cg2.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean t() {
        return true;
    }
}
