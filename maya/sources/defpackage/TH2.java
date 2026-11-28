package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public final /* synthetic */ class TH2 implements MI1 {
    public final /* synthetic */ int N;
    public final /* synthetic */ C6124ne O;

    public /* synthetic */ TH2(UH2 uh2, C6124ne c6124ne, int i) {
        this.N = i;
        this.O = c6124ne;
    }

    @Override // defpackage.MI1
    public final void g(Object obj, Object obj2) {
        C3034bI2 c3034bI2 = (C3034bI2) obj;
        C5885mg2 c5885mg2 = (C5885mg2) obj2;
        switch (this.N) {
            case 0:
                XH2 xh2 = new XH2(c5885mg2, 0);
                JH2 jh2 = (JH2) c3034bI2.q();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(jh2.c);
                AbstractC8534xH2.d(obtain, xh2);
                AbstractC8534xH2.c(obtain, this.O);
                jh2.a(obtain, 1);
                return;
            default:
                XH2 xh22 = new XH2(c5885mg2, 1);
                JH2 jh22 = (JH2) c3034bI2.q();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(jh22.c);
                AbstractC8534xH2.d(obtain2, xh22);
                AbstractC8534xH2.c(obtain2, this.O);
                obtain2.writeStrongBinder(null);
                jh22.a(obtain2, 2);
                return;
        }
    }
}
