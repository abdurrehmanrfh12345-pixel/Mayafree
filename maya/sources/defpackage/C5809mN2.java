package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.internal.a;

/* renamed from: mN2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5809mN2 extends AbstractC4036fI2 {
    public final IBinder g;
    public final /* synthetic */ a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5809mN2(a aVar, int i, IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // defpackage.AbstractC4036fI2
    public final void b(C8313wP c8313wP) {
        C9126ze2 c9126ze2 = this.h.o;
        if (c9126ze2 != null) {
            ((InterfaceC0455Ej0) c9126ze2.O).b(c8313wP);
        }
        System.currentTimeMillis();
    }

    @Override // defpackage.AbstractC4036fI2
    public final boolean c() {
        IInterface n;
        IBinder iBinder = this.g;
        try {
            AbstractC8082vT2.k(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            a aVar = this.h;
            if (aVar.r().equals(interfaceDescriptor) && (n = aVar.n(iBinder)) != null && (a.u(aVar, 2, 4, n) || a.u(aVar, 3, 4, n))) {
                aVar.s = null;
                C1121Kt2 c1121Kt2 = aVar.n;
                if (c1121Kt2 == null) {
                    return true;
                }
                ((InterfaceC0351Dj0) c1121Kt2.N).c();
                return true;
            }
        } catch (RemoteException unused) {
        }
        return false;
    }
}
