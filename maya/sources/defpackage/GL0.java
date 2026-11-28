package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class GL0 implements LocationListener {
    public final /* synthetic */ LL0 a;
    public final /* synthetic */ InterfaceC1761Qy b;
    public final /* synthetic */ LocationManager c;

    public GL0(LL0 ll0, C1865Ry c1865Ry, LocationManager locationManager) {
        this.a = ll0;
        this.b = c1865Ry;
        this.c = locationManager;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            this.c.removeUpdates(this);
        } catch (Throwable unused) {
        }
        AtomicBoolean atomicBoolean = LL0.c;
        this.a.m(location);
        InterfaceC1761Qy interfaceC1761Qy = this.b;
        if (interfaceC1761Qy.c()) {
            interfaceC1761Qy.k(location);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        try {
            this.c.removeUpdates(this);
        } catch (Throwable unused) {
        }
        InterfaceC1761Qy interfaceC1761Qy = this.b;
        if (interfaceC1761Qy.c()) {
            interfaceC1761Qy.k(null);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
